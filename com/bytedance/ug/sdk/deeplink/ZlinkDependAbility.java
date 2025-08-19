package com.bytedance.ug.sdk.deeplink;

import X.C1255740ifp;
import X.C455620Hn3;
import android.app.Application;
import com.bytedance.ug.sdk.deeplink.fission.CallbackForFission;
import java.util.List;

/* loaded from: classes21.dex */
public class ZlinkDependAbility {
    public Application mApplication;
    public boolean mAutoCheck;
    public CallBackForAppLink mCallBackForAppLink;
    public CallbackForFission mCallbackForFission;
    public boolean mEnableClipboardOutside;
    public boolean mEnableHuaWeiReferrer;
    public boolean mEnableLaunchLogForAppLink;
    public String mEntranceOfLaunchLogForAppLink;
    public List<String> mForbiddenActivityList;
    public boolean mForbiddenCheckClipBoard;
    public boolean mIsDebug;
    public String mMarketHost;
    public String mSettingHost;
    public IZlinkDepend mZlinkDepend;

    public boolean enableLaunchLogForAppLink() {
        return this.mEnableLaunchLogForAppLink;
    }

    public String entranceOfLaunchLogForAppLink() {
        return this.mEntranceOfLaunchLogForAppLink;
    }

    public Application getApplication() {
        return this.mApplication;
    }

    public boolean getAutoCheck() {
        return this.mAutoCheck;
    }

    public CallBackForAppLink getCallBackForAppLink() {
        return this.mCallBackForAppLink;
    }

    public CallbackForFission getCallbackForFission() {
        return this.mCallbackForFission;
    }

    public boolean getEnableClipboardOutside() {
        return this.mEnableClipboardOutside;
    }

    public List<String> getForbiddenActivityList() {
        return this.mForbiddenActivityList;
    }

    public String getMarketHost() {
        return this.mMarketHost;
    }

    public String getSettingHost() {
        return this.mSettingHost;
    }

    public IZlinkDepend getZlinkDepend() {
        return this.mZlinkDepend;
    }

    public boolean isDebug() {
        return this.mIsDebug;
    }

    public boolean isEnableHuaWeiReferrer() {
        return this.mEnableHuaWeiReferrer;
    }

    public boolean isForbiddenCheckClipBoard() {
        return this.mForbiddenCheckClipBoard;
    }

    public static final class Builder {
        public Application mApplication;
        public boolean mAutoCheck;
        public CallBackForAppLink mCallBackForAppLink;
        public CallbackForFission mCallbackForFission;
        public boolean mEnableClipboardOutside;
        public boolean mEnableHuaWeiReferrer = true;
        public boolean mEnableLaunchLogForAppLink;
        public String mEntranceOfLaunchLogForAppLink;
        public List<String> mForbiddenActivityList;
        public boolean mForbiddenCheckClipBoard;
        public boolean mIsDebug;
        public String mMarketHost;
        public String mSettingHost;
        public IZlinkDepend mZlinkDepend;

        public ZlinkDependAbility build() {
            return new ZlinkDependAbility(this);
        }

        public Builder withAutoCheck(boolean z) {
            this.mAutoCheck = z;
            return this;
        }

        public Builder withDebug(boolean z) {
            this.mIsDebug = z;
            return this;
        }

        public Builder withEnableClipboardOutside(boolean z) {
            this.mEnableClipboardOutside = z;
            return this;
        }

        public Builder withForbiddenCheckClipBoard(boolean z) {
            this.mForbiddenCheckClipBoard = z;
            return this;
        }

        public Builder withHuaWeiReferrer(boolean z) {
            this.mEnableHuaWeiReferrer = z;
            return this;
        }

        public Builder withMarketHost(String str) {
            this.mMarketHost = str;
            return this;
        }

        public Builder withSettingHost(String str) {
            this.mSettingHost = str;
            return this;
        }

        public Builder withApplication(Application application) {
            if (application != null) {
                this.mApplication = application;
            }
            return this;
        }

        public Builder withCallBackForAppLink(CallBackForAppLink callBackForAppLink) {
            if (callBackForAppLink != null) {
                this.mCallBackForAppLink = callBackForAppLink;
            }
            return this;
        }

        public Builder withCallbackForFission(CallbackForFission callbackForFission) {
            if (callbackForFission != null) {
                this.mCallbackForFission = callbackForFission;
            }
            return this;
        }

        public Builder withZlinkDepend(IZlinkDepend iZlinkDepend) {
            if (iZlinkDepend != null) {
                this.mZlinkDepend = iZlinkDepend;
            }
            return this;
        }

        public Builder withForbiddenActivityList(List<String> list) {
            if (!C1255740ifp.LIZ(list)) {
                this.mForbiddenActivityList = list;
            }
            return this;
        }

        public <T, K extends T> Builder withService(Class<T> cls, K k) {
            C455620Hn3.LIZIZ(cls, k);
            return this;
        }

        public Builder withLaunchLogForAppLink(boolean z, String str) {
            this.mEnableLaunchLogForAppLink = z;
            this.mEntranceOfLaunchLogForAppLink = str;
            return this;
        }
    }

    public void setForbiddenClipboardByHost(boolean z) {
        this.mForbiddenCheckClipBoard = z;
    }

    public ZlinkDependAbility(Builder builder) {
        if (builder != null) {
            this.mIsDebug = builder.mIsDebug;
            this.mAutoCheck = builder.mAutoCheck;
            this.mEnableHuaWeiReferrer = builder.mEnableHuaWeiReferrer;
            this.mForbiddenCheckClipBoard = builder.mForbiddenCheckClipBoard;
            this.mEnableClipboardOutside = builder.mEnableClipboardOutside;
            this.mApplication = builder.mApplication;
            this.mZlinkDepend = builder.mZlinkDepend;
            this.mCallBackForAppLink = builder.mCallBackForAppLink;
            this.mCallbackForFission = builder.mCallbackForFission;
            this.mForbiddenActivityList = builder.mForbiddenActivityList;
            this.mEnableLaunchLogForAppLink = builder.mEnableLaunchLogForAppLink;
            this.mEntranceOfLaunchLogForAppLink = builder.mEntranceOfLaunchLogForAppLink;
            this.mSettingHost = builder.mSettingHost;
            this.mMarketHost = builder.mMarketHost;
        }
    }
}
