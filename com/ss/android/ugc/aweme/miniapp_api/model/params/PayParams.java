package com.ss.android.ugc.aweme.miniapp_api.model.params;

/* loaded from: classes50.dex */
public class PayParams {
    public boolean isWxMiniPay;
    public String mAppId;
    public int mMiniprogramType;
    public String mPath;
    public String mUserName;

    public String getAppId() {
        return this.mAppId;
    }

    public int getMiniprogramType() {
        return this.mMiniprogramType;
    }

    public String getPath() {
        return this.mPath;
    }

    public String getUserName() {
        return this.mUserName;
    }

    public boolean isWxMiniPay() {
        return this.isWxMiniPay;
    }

    public static final class PayParamsBuilder {
        public boolean isWxMiniPay;
        public String mAppId;
        public int mMiniprogramType;
        public String mPath;
        public String mUserName;

        public static PayParamsBuilder payParams() {
            return new PayParamsBuilder();
        }

        public PayParams build() {
            PayParams payParams = new PayParams();
            payParams.mAppId = this.mAppId;
            payParams.mPath = this.mPath;
            payParams.isWxMiniPay = this.isWxMiniPay;
            payParams.mMiniprogramType = this.mMiniprogramType;
            payParams.mUserName = this.mUserName;
            return payParams;
        }

        public PayParamsBuilder appId(String str) {
            this.mAppId = str;
            return this;
        }

        public PayParamsBuilder isWxMiniPay(boolean z) {
            this.isWxMiniPay = z;
            return this;
        }

        public PayParamsBuilder miniprogramType(int i) {
            this.mMiniprogramType = i;
            return this;
        }

        public PayParamsBuilder path(String str) {
            this.mPath = str;
            return this;
        }

        public PayParamsBuilder userName(String str) {
            this.mUserName = str;
            return this;
        }
    }

    public void setAppId(String str) {
        this.mAppId = str;
    }

    public void setMiniprogramType(int i) {
        this.mMiniprogramType = i;
    }

    public void setPath(String str) {
        this.mPath = str;
    }

    public void setUserName(String str) {
        this.mUserName = str;
    }

    public void setWxMiniPay(boolean z) {
        this.isWxMiniPay = z;
    }
}
