package com.bytedance.minigame.bdp.unitycontainer.loading;

import com.byted.mgl.merge.local.BuildConfig;

/* loaded from: classes50.dex */
public enum LoadingErrorCode {
    NETWORK_ERROR(10001, "网络错误"),
    EXTERNAL_STORAGE_NA(BuildConfig.VERSION_CODE, "磁盘写入错误"),
    META_SERVICE_ERROR(20001, "meta服务错误"),
    OFFLINE(20002, "游戏已下线"),
    MIS_MATCH_HOST(20003, "游戏不支持当前宿主"),
    QRCODE_EXPIRED(20004, "预览二维码已过期"),
    NOT_ONLINE_IN_HOST(20005, "游戏在当前宿主未上线"),
    PACKAGE_DOWNLOAD_ERROR(30001, "游戏包下载错误"),
    PKG_MD5_INVALID(30002, "游戏包校验失败，无法进入游戏"),
    PKG_UNZIP_EMPTY(30003, "游戏包解压错误，无法进入游戏"),
    PKG_UNZIP_EXCEPTION(30004, "游戏包解压异常，无法进入游戏"),
    PKG_UNZIP_CLOSE_EXCEPTION(30005, "游戏包解压异常，无法进入游戏"),
    PKG_PREPARE_ERROR(30006, "资源准备错误"),
    PKG_LINK_ERROR(30007, "文件链接出错"),
    JSON_CONFIG_INVALID(30008, "配置信息拉取失败"),
    JSON_CONFIG_LINK_INVALID(30009, "配置信息拉取失败"),
    JSON_CONFIG_DOWNLOAD_FAILED(30010, "配置信息拉取失败"),
    ENGINE_CODE_INVALID(30011, "游戏引擎配值错误"),
    PKG_UNZIP_FILE_BROKEN(30012, "游戏包解压异常，解压的文件损坏"),
    GAME_SETUP_ERROR(40001, "游戏启动失败，无法进入游戏"),
    PLUGIN_NEEDS_UPDATE(40002, "当前版本无法运行游戏，请升级应用"),
    HARDWARE_NOT_SUPPORT(40003, "抱歉，当前手机不支持"),
    ANDROID_OS_BELOW_21(40004, "Android系统太低"),
    ANDROID_32BIT_NOT_SUPPORT(40005, "当前32位应用不支持"),
    WEBGL_PACKAGE_INVALID(50001, "WebGL包无效"),
    WEBGL_RUNTIME_LIBS_INVALID(50002, "WebGL动态库配置无效"),
    WEBGL_RUNTIME_LIBS_PREPARE_FAILED(50003, "WebGL动态库设置失败"),
    WEBGL_PACKAGE_DOWNLOAD_FAILED(50004, "WebGL包下载失败"),
    WEBGL_PACKAGE_UNZIP_FAILED(50005, "WebGL包解压失败"),
    WEBGL_PACKAGE_INDEX_NOT_EXISTS(50006, "WebGL入口文件不存在"),
    WEBGL_RUNTIME_LOAD_FAILED(50007, "游戏加载出错"),
    CLOUD_GAME_PLUGIN_LOAD_FAILED(60001, "云游戏加载失败,无法进入游戏"),
    CLOUD_GAME_NO_LOGIN_FAILED(60002, "未登录无法进入游戏,");

    public final String desc;
    public final int value;

    public final String getDesc() {
        return this.desc;
    }

    public final int getValue() {
        return this.value;
    }

    LoadingErrorCode(int i, String str) {
        this.value = i;
        this.desc = str;
    }
}
