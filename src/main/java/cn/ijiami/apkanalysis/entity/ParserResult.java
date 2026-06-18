//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package cn.ijiami.apkanalysis.entity;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ParserResult {
    private String packageMd5;
    public static final String APP_PACKAGE_NAME_KEY = "CFBundleIdentifier";
    public static final String APP_NAME_KEY = "CFBundleName";
    public static final String APP_VERSION_KEY = "CFBundleShortVersionString";
    public static final String APP_DISPLAY_NAME_KEY = "CFBundleDisplayName";
    public static final String APP_ICONS_KEY = "CFBundleIcons";
    public static final String APP_ICONS_IPAD_KEY = "CFBundleIcons~ipad";
    public static final String APP_ICON_FILES_KEY = "CFBundleIconFiles";
    public static String APP_ICON_FILE_KEY = "CFBundleIconFile";
    public static final String APP_ICON_PRIMARY_ICON_KEY = "CFBundlePrimaryIcon";
    private String appName;
    private String signMd5;
    private String appDisplayName;
    private String appPackageName;
    private String appVersion;
    private String appSign;
    private String deviceType;
    private String icon;
    private String appPermissions;
    private String reinforceInfo;
    //private String isReinforce = "0";
    private byte[] bundleIcon;
    public static final String APPLICATION_ICON_120 = "application-icon-120";
    public static final String APPLICATION_ICON_160 = "application-icon-160";
    public static final String APPLICATION_ICON_240 = "application-icon-240";
    public static final String APPLICATION_ICON_320 = "application-icon-320";
    public static final String[] APPLICATIONS = new String[]{"application-icon-320", "application-icon-240", "application-icon-160", "application-icon-120"};
    private String versionCode = null;
    private String versionName = null;
    private String packageName = null;
    private String minSdkVersion = null;
    private List<String> usesPermissions = null;
    private String sdkVersion;
    private String targetSdkVersion;
    private String applicationLable;
    private Map<String, String> applicationIcons;
    private String applicationIcon;
    private List<String> features;
    private ApkSignInfo apkSignInfo;


}
