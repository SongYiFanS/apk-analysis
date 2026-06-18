package cn.ijiami.apkanalysis;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Assert;
import cn.ijiami.apkanalysis.entity.ApkSignInfo;
import cn.ijiami.apkanalysis.entity.ParserResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.android.apksig.ApkVerifier;
import com.android.apksig.apk.ApkFormatException;
import net.dongliu.apk.parser.ApkFile;
import net.dongliu.apk.parser.bean.ApkMeta;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;

public class ApkAnalysis {

    public static ParserResult analyze(String apkFilePath) {
        File file = new File(apkFilePath);
        if (!file.exists() || !file.isFile()) {
            Assert.isNull("请输入正确的地址");
        }

        ParserResult result = new ParserResult();
        try {
            ApkFile apkFile = new ApkFile(file);
            apkFile.setPreferredLocale(Locale.SIMPLIFIED_CHINESE);
            ApkMeta apkMeta = apkFile.getApkMeta();
            result.setPackageMd5(getFileMd5(file));
            result.setPackageName(apkMeta.getPackageName());
            result.setAppName(apkMeta.getLabel());
            result.setAppVersion(apkMeta.getVersionName());
            //result.setVersionName(apkMeta.getVersionName());
            //result.setVersionCode(String.valueOf(apkMeta.getVersionCode()));
            //result.setTargetSdkVersion(apkMeta.getTargetSdkVersion());
            //result.setMinSdkVersion(apkMeta.getMinSdkVersion());
            //result.setTargetSdkVersion(apkMeta.getTargetSdkVersion());
            //result.setApplicationIcon(apkMeta.getIcon());
            //result.setAppDisplayName(apkMeta.getLabel());
            //ApkSignInfo apkSignInfo =null;
            /*try {

                 apkSignInfo = unSignByApkFile(file);
            } catch (Exception e) {
            }*/
            //result.setApkSignInfo(apkSignInfo);

            //String signMd5 = ApkUtil.getApkSign(filePath);
            String signMd5 = cn.ijiami.framework.apk.util.ApkUtil.getApkSign(apkFilePath);
            result.setSignMd5(signMd5);
        } catch (Exception var7) {
            var7.printStackTrace();
        }
        return result;
    }


    public static String getFileMd5(File file) throws NoSuchAlgorithmException {
        byte[] bytes = FileUtil.readBytes(file);
        MessageDigest md5 = MessageDigest.getInstance("MD5");
        return HexEncoding.encode(md5.digest(bytes));
    }


    public static ApkSignInfo unSignByApkFile(File file) {

        ApkSignInfo signApkInfo = new ApkSignInfo();
        ApkVerifier.Builder apkVerifierBuilder = new ApkVerifier.Builder(file);
        ApkVerifier apkVerifier = apkVerifierBuilder.build();
        ApkVerifier.Result verify = null;
        try {
            verify = apkVerifier.verify();
            List<X509Certificate> signerCerts = verify.getSignerCertificates();
            String name = "a";
            for (X509Certificate cert : signerCerts) {
                MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
                MessageDigest sha1 = MessageDigest.getInstance("SHA-1");
                MessageDigest md5 = MessageDigest.getInstance("MD5");
                signApkInfo.setSignSubjectName(cert.getSubjectDN().getName());
                signApkInfo.setSignIssuerName(cert.getIssuerDN().getName());
                signApkInfo.setSignVersion(cert.getVersion());
                //signApkInfo.setValidDateBegin(cert.getNotBefore());
                //signApkInfo.setValidDateEnd(cert.getNotAfter());
                signApkInfo.setCertificateSerialNumber(cert.getSerialNumber());
                signApkInfo.setSigAlgName(cert.getSigAlgName());
                signApkInfo.setApkEncryptedDigest(Base64.getEncoder().encodeToString(cert.getEncoded()));
                byte[] encodedCert = cert.getEncoded();
                signApkInfo.setSignSha256(HexEncoding.encode(sha256.digest(encodedCert)));
                signApkInfo.setSignSha1(HexEncoding.encode(sha1.digest(encodedCert)));
                signApkInfo.setPackageMd5(HexEncoding.encode(md5.digest(encodedCert)));
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ApkFormatException e) {
            e.printStackTrace();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (CertificateEncodingException e) {
            e.printStackTrace();
        }


        return signApkInfo;

    }

    public static String getSingBase64(File file) {
        ApkVerifier.Builder apkVerifierBuilder = new ApkVerifier.Builder(file);
        ApkVerifier apkVerifier = apkVerifierBuilder.build();
        ApkVerifier.Result verify = null;
        try {
            verify = apkVerifier.verify();
            List<X509Certificate> signerCerts = verify.getSignerCertificates();
            String name = "a";
            for (X509Certificate cert : signerCerts) {
                byte[] encoded = cert.getEncoded();
                return Base64.getEncoder().encodeToString(encoded);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ApkFormatException e) {
            e.printStackTrace();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (CertificateEncodingException e) {
            e.printStackTrace();
        }


        return null;

    }


    public void test() {
        //base64字符串
        String base64Str = "OhG89CWXu6L2JgtYG04N6Mf3lTo=";
        //16进制字符串
        String hexStr = "6145e2858e94fff966165e645a0b530d";
        /**
         * jdk 自带版本进行转换.
         */
        //base64转16进制
        byte[] srcBytes = Base64.getDecoder().decode(base64Str);
        StringBuilder stringBuilder = new StringBuilder();
        for (byte b : srcBytes) {
            //小写x为 16进制小写 大写X为16进制大写
            stringBuilder.append(String.format("%02x", b));
        }
        System.out.println("这是base64Str参数对应的16进制字符串：" + stringBuilder.toString());

        //16进制转base64
        byte[] bytes = new byte[hexStr.length() / 2];
        for (int i = 0; i < hexStr.length(); i += 2) {
            bytes[i / 2] = (byte) ((Character.digit(hexStr.charAt(i), 16) << 4)
                    + Character.digit(hexStr.charAt(i + 1), 16));
        }
        String s = Base64.getEncoder().encodeToString(bytes);
        System.out.println("这是hexStr参数对应的base64字符串：" + s);
    }

    public static String parse16tBase64(String hexStr) {
        byte[] bytes = new byte[hexStr.length() / 2];
        for (int i = 0; i < hexStr.length(); i += 2) {
            bytes[i / 2] = (byte) ((Character.digit(hexStr.charAt(i), 16) << 4)
                    + Character.digit(hexStr.charAt(i + 1), 16));
        }
        return Base64.getEncoder().encodeToString(bytes);
    }
}

class HexEncoding {
    private static final char[] HEX_DIGITS = "0123456789abcdef".toCharArray();

    public static String encode(byte[] data, int offset, int length) {
        StringBuilder result = new StringBuilder(length * 2);
        for (int i = 0; i < length; i++) {
            byte b = data[offset + i];
            result.append(HEX_DIGITS[b >>> 4 & 0xF]);
            result.append(HEX_DIGITS[b & 0xF]);
        }
        return result.toString();
    }

    public static String encode(byte[] data) {
        return encode(data, 0, data.length);
    }

}