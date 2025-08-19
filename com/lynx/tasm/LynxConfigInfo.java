package com.lynx.tasm;

import com.GlobalProxyLancet;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class LynxConfigInfo {
    public final String mCliVersion;
    public final boolean mCssAlignWithLegacyW3c;
    public final String mCustomData;
    public final boolean mEnableCSSParser;
    public final boolean mEnableLepusNG;
    public final String mLepusVersion;
    public final String mPageType;
    public final String mPageVersion;
    public final String mRadonMode;
    public final String mReactVersion;
    public final Set<String> mRegisteredComponent;
    public final String mTargetSdkVersion;
    public final String mTemplateUrl;
    public final ThreadStrategyForRendering mThreadStrategyForRendering;

    public String getCliVersion() {
        return this.mCliVersion;
    }

    public boolean getCssAlignWithLegacyW3c() {
        return this.mCssAlignWithLegacyW3c;
    }

    public String getCustomData() {
        return this.mCustomData;
    }

    public String getLepusVersion() {
        return this.mLepusVersion;
    }

    public String getPageType() {
        return this.mPageType;
    }

    public String getPageVersion() {
        return this.mPageVersion;
    }

    public String getRadonMode() {
        return this.mRadonMode;
    }

    public String getReactVersion() {
        return this.mReactVersion;
    }

    public Set<String> getRegisteredComponent() {
        return this.mRegisteredComponent;
    }

    public String getTargetSdkVersion() {
        return this.mTargetSdkVersion;
    }

    public String getTemplateUrl() {
        return this.mTemplateUrl;
    }

    public ThreadStrategyForRendering getThreadStrategyForRendering() {
        return this.mThreadStrategyForRendering;
    }

    public boolean isEnableLepusNG() {
        return this.mEnableLepusNG;
    }

    public static class Builder {
        public boolean mCssAlignWithLegacyW3c;
        public boolean mEnableCSSParser;
        public boolean mEnableLepusNG;
        public Set<String> mRegisteredComponent;
        public ThreadStrategyForRendering mThreadStrategyForRendering;
        public String mPageVersion = "error";
        public String mPageType = "error";
        public String mCliVersion = "error";
        public String mCustomData = "error";
        public String mTemplateUrl = "error";
        public String mTargetSdkVersion = "error";
        public String mLepusVersion = "error";
        public String mRadonMode = "error";
        public String mReactVersion = "error";

        public LynxConfigInfo buildLynxConfigInfo() {
            return new LynxConfigInfo(this);
        }

        public Builder setCliVersion(String str) {
            this.mCliVersion = str;
            return this;
        }

        public Builder setCssAlignWithLegacyW3c(boolean z) {
            this.mCssAlignWithLegacyW3c = z;
            return this;
        }

        public Builder setCustomData(String str) {
            this.mCustomData = str;
            return this;
        }

        public Builder setEnableCSSParser(boolean z) {
            this.mEnableCSSParser = z;
            return this;
        }

        public Builder setEnableLepusNG(boolean z) {
            this.mEnableLepusNG = z;
            return this;
        }

        public Builder setLepusVersion(String str) {
            this.mLepusVersion = str;
            return this;
        }

        public Builder setPageType(String str) {
            this.mPageType = str;
            return this;
        }

        public Builder setPageVersion(String str) {
            this.mPageVersion = str;
            return this;
        }

        public Builder setRadonMode(String str) {
            this.mRadonMode = str;
            return this;
        }

        public Builder setReactVersion(String str) {
            this.mReactVersion = str;
            return this;
        }

        public Builder setRegisteredComponent(Set<String> set) {
            this.mRegisteredComponent = set;
            return this;
        }

        public Builder setTargetSdkVersion(String str) {
            this.mTargetSdkVersion = str;
            return this;
        }

        public Builder setTemplateUrl(String str) {
            this.mTemplateUrl = str;
            return this;
        }

        public Builder setThreadStrategyForRendering(ThreadStrategyForRendering threadStrategyForRendering) {
            this.mThreadStrategyForRendering = threadStrategyForRendering;
            return this;
        }
    }

    public JSONObject toJson() {
        int iId;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pageVersion", this.mPageVersion);
            jSONObject.put("pageType", this.mPageType);
            jSONObject.put("cliVersion", this.mCliVersion);
            jSONObject.put("customData", this.mCustomData);
            jSONObject.put("templateUrl", this.mTemplateUrl);
            jSONObject.put("targetSdkVersion", this.mTargetSdkVersion);
            jSONObject.put("lepusVersion", this.mLepusVersion);
            jSONObject.put("isEnableLepusNG", this.mEnableLepusNG);
            jSONObject.put("radonMode", this.mRadonMode);
            jSONObject.put("reactVersion", this.mReactVersion);
            ThreadStrategyForRendering threadStrategyForRendering = this.mThreadStrategyForRendering;
            if (threadStrategyForRendering != null) {
                iId = threadStrategyForRendering.id();
            } else {
                iId = 0;
            }
            jSONObject.put("threadStrategyForRendering", iId);
            jSONObject.put("registeredComponent", this.mRegisteredComponent);
            jSONObject.put("cssAlignWithLegacyW3c", this.mCssAlignWithLegacyW3c);
            jSONObject.put("cssParser", this.mEnableCSSParser);
            return jSONObject;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    public LynxConfigInfo(Builder builder) {
        this.mPageVersion = builder.mPageVersion;
        this.mPageType = builder.mPageType;
        this.mCliVersion = builder.mCliVersion;
        this.mCustomData = builder.mCustomData;
        this.mTemplateUrl = builder.mTemplateUrl;
        this.mTargetSdkVersion = builder.mTargetSdkVersion;
        this.mLepusVersion = builder.mLepusVersion;
        this.mThreadStrategyForRendering = builder.mThreadStrategyForRendering;
        this.mEnableLepusNG = builder.mEnableLepusNG;
        this.mRadonMode = builder.mRadonMode;
        this.mReactVersion = builder.mReactVersion;
        this.mRegisteredComponent = builder.mRegisteredComponent;
        this.mCssAlignWithLegacyW3c = builder.mCssAlignWithLegacyW3c;
        this.mEnableCSSParser = builder.mEnableCSSParser;
    }
}
