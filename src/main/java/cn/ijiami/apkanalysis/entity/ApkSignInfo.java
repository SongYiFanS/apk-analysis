package cn.ijiami.apkanalysis.entity;

import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

/**
 * apk 签名信息
 * Created by hadoop on 2017/9/12/012.
 */
@Data
public class ApkSignInfo extends ParserResult {

    /**
     * apk 包体签名放式：MD5值
     */
    private String packageMd5 = null;
    /**
     * apk 包体签名放式：SHA-1值
     */
    private String signSha1 = null;
    /**
     * apk 包体签名放式：SHA-256值
     */
    private String signSha256 = null;

    private String signBase64 = null;
    /**
     * apk 发布者
     */
    private String signIssuerName = null;
    /**
     * apk 拥有者
     */
    private String signSubjectName = null;
    /**
     * apk 公钥；字节数组经由BASE64编码处理而得到的字符串形式
     */
    private String signPublicKey = null;
    /**
     * apk 签名版本
     */
    private Integer signVersion = null;
    /**
     * apk证书序列数值
     */
    private BigInteger certificateSerialNumber = null;
    /**
     * apk 签名算法；例如：SHA-1
     */
    private String sigAlgName = null;
    /**
     * apk 签名时加密算法；例如：RSA
     */
    private String apkDigestEncryptionAlgorithmId = null;
    /**
     * apk 加密后的签名；字节数组经由BASE64编码处理而得到的字符串形式
     */
    private String apkEncryptedDigest = null;


    /**
     * 有效期开始时间
     */
    private Date validDateBegin;
    /**
     * 有效期结束时间
     */
    private Date validDateEnd;

}
