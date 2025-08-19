package com.ss.android.downloadad.api.download;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdDownloadEventConfig implements DownloadEventConfig {
    public JSONObject mAdExtraDataObject;
    public JSONObject mAppPkgInfo;
    public String mClickButtonTag;
    public String mClickContinueLabel;
    public String mClickInstallLabel;
    public String mClickItemTag;
    public String mClickLabel;
    public String mClickPauseLabel;
    public String mClickStartLabel;
    public boolean mDefaultEventConfigSign;
    public int mDownloadScene;
    public transient Object mExtraEventObject;
    public JSONObject mExtraJson;
    public boolean mHasShowPkgInfo;
    public boolean mIsEnableClickEvent;
    public boolean mIsEnableV3Event;
    public JSONObject mParamsJson;
    public String mRefer;
    public String mStorageDenyLabel;

    public interface JsonKey {
    }

    public void setQuickAppEventTag(String str) {
    }

    public static final class Builder {
        public AdDownloadEventConfig eventConfig = new AdDownloadEventConfig();

        public Builder setClickContinueTag(String str) {
            return this;
        }

        public Builder setClickInstallTag(String str) {
            return this;
        }

        public Builder setClickOpenLabel(String str) {
            return this;
        }

        public Builder setClickOpenTag(String str) {
            return this;
        }

        public Builder setClickPauseTag(String str) {
            return this;
        }

        public Builder setClickStartTag(String str) {
            return this;
        }

        public Builder setClickTag(String str) {
            return this;
        }

        public Builder setCompletedEventTag(String str) {
            return this;
        }

        public Builder setDownloadFailedLabel(String str) {
            return this;
        }

        public Builder setIsEnableCompletedEvent(boolean z) {
            return this;
        }

        public Builder setIsEnableNoChargeClickEvent(boolean z) {
            return this;
        }

        public Builder setOpenLabel(String str) {
            return this;
        }

        public Builder setOpenTag(String str) {
            return this;
        }

        public Builder setQuickAppEventTag(String str) {
            return this;
        }

        public Builder setStorageDenyTag(String str) {
            return this;
        }

        public AdDownloadEventConfig build() {
            return this.eventConfig;
        }

        public Builder hasShowPkgInfo(boolean z) {
            this.eventConfig.mHasShowPkgInfo = z;
            return this;
        }

        public Builder setAdExtraDataObject(JSONObject jSONObject) {
            this.eventConfig.mAdExtraDataObject = jSONObject;
            return this;
        }

        public Builder setAppPkgInfo(JSONObject jSONObject) {
            this.eventConfig.mAppPkgInfo = jSONObject;
            return this;
        }

        public Builder setClickButtonTag(String str) {
            this.eventConfig.mClickButtonTag = str;
            return this;
        }

        public Builder setClickContinueLabel(String str) {
            this.eventConfig.mClickContinueLabel = str;
            return this;
        }

        public Builder setClickInstallLabel(String str) {
            this.eventConfig.mClickInstallLabel = str;
            return this;
        }

        public Builder setClickItemTag(String str) {
            this.eventConfig.mClickItemTag = str;
            return this;
        }

        public Builder setClickLabel(String str) {
            this.eventConfig.mClickLabel = str;
            return this;
        }

        public Builder setClickPauseLabel(String str) {
            this.eventConfig.mClickPauseLabel = str;
            return this;
        }

        public Builder setClickStartLabel(String str) {
            this.eventConfig.mClickStartLabel = str;
            return this;
        }

        public Builder setDefaultEventConfigSign(boolean z) {
            this.eventConfig.mDefaultEventConfigSign = z;
            return this;
        }

        public Builder setDownloadScene(int i) {
            this.eventConfig.mDownloadScene = i;
            return this;
        }

        public Builder setExtraEventObject(Object obj) {
            this.eventConfig.mExtraEventObject = obj;
            return this;
        }

        public Builder setExtraJson(JSONObject jSONObject) {
            this.eventConfig.mExtraJson = jSONObject;
            return this;
        }

        public Builder setIsEnableClickEvent(boolean z) {
            this.eventConfig.mIsEnableClickEvent = z;
            return this;
        }

        public Builder setIsEnableV3Event(boolean z) {
            this.eventConfig.mIsEnableV3Event = z;
            return this;
        }

        public Builder setParamsJson(JSONObject jSONObject) {
            this.eventConfig.mParamsJson = jSONObject;
            return this;
        }

        public Builder setRefer(String str) {
            this.eventConfig.mRefer = str;
            return this;
        }

        public Builder setStorageDenyLabel(String str) {
            this.eventConfig.mStorageDenyLabel = str;
            return this;
        }
    }

    public boolean defaultEventConfigSign() {
        return this.mDefaultEventConfigSign;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public JSONObject getAdExtraDataObject() {
        return this.mAdExtraDataObject;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public JSONObject getAppPkgInfo() {
        return this.mAppPkgInfo;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public String getClickButtonTag() {
        return this.mClickButtonTag;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public String getClickContinueLabel() {
        return this.mClickContinueLabel;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public String getClickInstallLabel() {
        return this.mClickInstallLabel;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public String getClickItemTag() {
        return this.mClickItemTag;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public String getClickLabel() {
        return this.mClickLabel;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public String getClickPauseLabel() {
        return this.mClickPauseLabel;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public String getClickStartLabel() {
        return this.mClickStartLabel;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public int getDownloadScene() {
        return this.mDownloadScene;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public Object getExtraEventObject() {
        return this.mExtraEventObject;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public JSONObject getExtraJson() {
        return this.mExtraJson;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public JSONObject getParamsJson() {
        return this.mParamsJson;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public String getRefer() {
        return this.mRefer;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public String getStorageDenyLabel() {
        return this.mStorageDenyLabel;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public boolean hasShowPkgInfo() {
        return this.mHasShowPkgInfo;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public boolean isEnableClickEvent() {
        return this.mIsEnableClickEvent;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public boolean isEnableV3Event() {
        return this.mIsEnableV3Event;
    }

    public AdDownloadEventConfig() {
        this.mIsEnableClickEvent = true;
    }

    public JSONObject toJson() throws JSONException {
        int i;
        int i2;
        int i3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("click_button_tag", this.mClickButtonTag);
            jSONObject.putOpt("click_item_tag", this.mClickItemTag);
            jSONObject.putOpt("click_label", this.mClickLabel);
            jSONObject.putOpt("click_start_label", this.mClickStartLabel);
            jSONObject.putOpt("click_continue_label", this.mClickContinueLabel);
            jSONObject.putOpt("click_pause_label", this.mClickPauseLabel);
            jSONObject.putOpt("click_install_label", this.mClickInstallLabel);
            jSONObject.putOpt("storage_deny_label", this.mStorageDenyLabel);
            jSONObject.putOpt("refer", this.mRefer);
            jSONObject.putOpt("download_scene", Integer.valueOf(this.mDownloadScene));
            int i4 = 1;
            if (this.mIsEnableClickEvent) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("enable_click_event", Integer.valueOf(i));
            if (this.mIsEnableV3Event) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.putOpt("enable_v3_event", Integer.valueOf(i2));
            jSONObject.putOpt(MiPushMessage.KEY_EXTRA, this.mExtraJson);
            jSONObject.putOpt("params_json", this.mParamsJson);
            jSONObject.putOpt("extra_event_object", this.mExtraEventObject);
            jSONObject.putOpt("ad_extra_data_object", this.mAdExtraDataObject);
            if (this.mHasShowPkgInfo) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.putOpt("has_shown_pkg_info", Integer.valueOf(i3));
            jSONObject.putOpt("app_pkg_info", this.mAppPkgInfo);
            if (!this.mDefaultEventConfigSign) {
                i4 = 0;
            }
            jSONObject.putOpt("default_event_config_sign", Integer.valueOf(i4));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.downloadad.api.do.AdDownloadEventConfig", "tj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "AdDownloadEventConfig toJson");
            return jSONObject;
        }
    }

    public void setClickButtonTag(String str) {
        this.mClickButtonTag = str;
    }

    public void setClickItemTag(String str) {
        this.mClickItemTag = str;
    }

    public void setDefaultEventConfigSign(boolean z) {
        this.mDefaultEventConfigSign = z;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public void setDownloadScene(int i) {
        this.mDownloadScene = i;
    }

    public void setExtraEventObject(JSONObject jSONObject) {
        this.mAdExtraDataObject = jSONObject;
    }

    public void setExtraJson(JSONObject jSONObject) {
        this.mExtraJson = jSONObject;
    }

    public void setParamsJson(JSONObject jSONObject) {
        this.mParamsJson = jSONObject;
    }

    @Override // com.ss.android.download.api.download.DownloadEventConfig
    public void setRefer(String str) {
        this.mRefer = str;
    }

    public void setExtraEventObject(Object obj) {
        this.mExtraEventObject = obj;
    }

    public AdDownloadEventConfig(AdDownloadEventConfig adDownloadEventConfig) {
        this.mIsEnableClickEvent = true;
        if (adDownloadEventConfig == null) {
            return;
        }
        this.mClickButtonTag = adDownloadEventConfig.mClickButtonTag;
        this.mClickItemTag = adDownloadEventConfig.mClickItemTag;
        this.mClickLabel = adDownloadEventConfig.mClickLabel;
        this.mClickStartLabel = adDownloadEventConfig.mClickStartLabel;
        this.mClickPauseLabel = adDownloadEventConfig.mClickPauseLabel;
        this.mClickContinueLabel = adDownloadEventConfig.mClickContinueLabel;
        this.mClickInstallLabel = adDownloadEventConfig.mClickInstallLabel;
        this.mStorageDenyLabel = adDownloadEventConfig.mStorageDenyLabel;
        this.mDownloadScene = adDownloadEventConfig.mDownloadScene;
        this.mIsEnableClickEvent = adDownloadEventConfig.mIsEnableClickEvent;
        this.mIsEnableV3Event = adDownloadEventConfig.mIsEnableV3Event;
        this.mRefer = adDownloadEventConfig.mRefer;
        this.mExtraJson = adDownloadEventConfig.mExtraJson;
        this.mParamsJson = adDownloadEventConfig.mParamsJson;
        this.mHasShowPkgInfo = adDownloadEventConfig.mHasShowPkgInfo;
        this.mAppPkgInfo = adDownloadEventConfig.mAppPkgInfo;
    }

    public static AdDownloadEventConfig fromJson(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            builder.setClickButtonTag(jSONObject.optString("click_button_tag"));
            builder.setClickItemTag(jSONObject.optString("click_item_tag"));
            builder.setClickLabel(jSONObject.optString("click_label"));
            builder.setClickStartLabel(jSONObject.optString("click_start_label"));
            builder.setClickContinueLabel(jSONObject.optString("click_continue_label"));
            builder.setClickPauseLabel(jSONObject.optString("click_pause_label"));
            builder.setClickInstallLabel(jSONObject.optString("click_install_label"));
            builder.setStorageDenyLabel(jSONObject.optString("storage_deny_label"));
            builder.setRefer(jSONObject.optString("refer"));
            builder.setDownloadScene(jSONObject.optInt("download_scene"));
            boolean z4 = false;
            if (jSONObject.optInt("enable_click_event") == 1) {
                z = true;
            } else {
                z = false;
            }
            builder.setIsEnableClickEvent(z);
            if (jSONObject.optInt("enable_v3_event") == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            builder.setIsEnableV3Event(z2);
            builder.setExtraJson(jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA));
            builder.setParamsJson(jSONObject.optJSONObject("params_json"));
            builder.setExtraEventObject(jSONObject.opt("extra_event_object"));
            if (jSONObject.optInt("has_shown_pkg_info") == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            builder.hasShowPkgInfo(z3);
            builder.setAppPkgInfo(jSONObject.optJSONObject("app_pkg_info"));
            if (jSONObject.optInt("default_event_config_sign") == 1) {
                z4 = true;
            }
            builder.setDefaultEventConfigSign(z4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.downloadad.api.do.AdDownloadEventConfig", "fj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "AdDownloadEventConfig fromJson");
        }
        return builder.build();
    }
}
