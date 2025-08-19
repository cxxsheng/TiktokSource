package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes13.dex */
public class VCDV1ConfigStruct {

    @SerializedName("app_icon")
    public UrlModel appIcon;

    @SerializedName("app_icon_big")
    public UrlModel appIconBig;

    @SerializedName("app_name")
    public String appName;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public Integer appVersion;

    @SerializedName("text_auth_alert")
    public String textAuthAlert;

    @SerializedName("text_first_auth")
    public String textFirstAuth;

    @SerializedName("text_low_version")
    public String textLowVersion;

    @SerializedName("text_not_install")
    public String textNotInstall;

    @SerializedName("text_open_auth")
    public String textOpenAuth;

    @SerializedName("text_open_privacy")
    public String textOpenPrivacy;

    @SerializedName("title_auth_alert")
    public String titleAuthAlert;

    @SerializedName("title_first_auth")
    public String titleFirstAuth;

    @SerializedName("title_low_version")
    public String titleLowVersion;

    @SerializedName("title_not_install")
    public String titleNotInstall;

    @SerializedName("title_open_auth")
    public String titleOpenAuth;

    @SerializedName("title_open_privacy")
    public String titleOpenPrivacy;

    public UrlModel getAppIcon() throws NullValueException {
        UrlModel urlModel = this.appIcon;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public UrlModel getAppIconBig() throws NullValueException {
        UrlModel urlModel = this.appIconBig;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public String getAppName() throws NullValueException {
        String str = this.appName;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Integer getAppVersion() throws NullValueException {
        Integer num = this.appVersion;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getTextAuthAlert() throws NullValueException {
        String str = this.textAuthAlert;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTextFirstAuth() throws NullValueException {
        String str = this.textFirstAuth;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTextLowVersion() throws NullValueException {
        String str = this.textLowVersion;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTextNotInstall() throws NullValueException {
        String str = this.textNotInstall;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTextOpenAuth() throws NullValueException {
        String str = this.textOpenAuth;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTextOpenPrivacy() throws NullValueException {
        String str = this.textOpenPrivacy;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTitleAuthAlert() throws NullValueException {
        String str = this.titleAuthAlert;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTitleFirstAuth() throws NullValueException {
        String str = this.titleFirstAuth;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTitleLowVersion() throws NullValueException {
        String str = this.titleLowVersion;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTitleNotInstall() throws NullValueException {
        String str = this.titleNotInstall;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTitleOpenAuth() throws NullValueException {
        String str = this.titleOpenAuth;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTitleOpenPrivacy() throws NullValueException {
        String str = this.titleOpenPrivacy;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
