package com.ss.android.ugc.aweme.account.bean;

import android.text.TextUtils;
import java.io.Serializable;

/* loaded from: classes13.dex */
public class OneLoginPhoneBean implements Serializable {
    public String accessCode;
    public String from;
    public String fromMobLabel;
    public String mobile;

    public String getFrom() {
        return this.from;
    }

    public String getFromMobLabel() {
        return this.fromMobLabel;
    }

    public String getAccessCode() {
        String str = this.accessCode;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getMobile() {
        String str = this.mobile;
        if (str == null) {
            return "";
        }
        return str;
    }

    public boolean isValidate() {
        return !TextUtils.isEmpty(this.mobile);
    }

    public OneLoginPhoneBean() {
        this.mobile = "";
        this.from = "";
        this.fromMobLabel = "";
        this.accessCode = "";
    }

    public void setAccessCode(String str) {
        this.accessCode = str;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public OneLoginPhoneBean(String str, String str2, String str3) {
        this.accessCode = "";
        this.mobile = str;
        this.from = str2;
        this.fromMobLabel = str3;
    }
}
