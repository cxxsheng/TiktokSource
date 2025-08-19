package com.ss.android.excitingvideo.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ExcitingDownloadAdEventModel {
    public JSONObject mAppPkgInfo;
    public Builder mBuilder;
    public String mClickButtonTag;
    public String mClickContinueLabel;
    public String mClickContinueTag;
    public String mClickInstallLabel;
    public String mClickInstallTag;
    public String mClickItemTag;
    public String mClickLabel;
    public String mClickOpenLabel;
    public String mClickOpenTag;
    public String mClickPauseLabel;
    public String mClickPauseTag;
    public String mClickRefer;
    public String mClickStartLabel;
    public String mClickStartTag;
    public String mClickTag;
    public String mCompletedEventTag;
    public String mDetailAdTag;
    public int mDownloadScene;
    public Object mExtraEventObject;
    public JSONObject mExtraJson;
    public boolean mHasShowPkgInfo;
    public boolean mIsClickButton;
    public boolean mIsDynamic;
    public boolean mIsEnableClickEvent;
    public boolean mIsEnableCompletedEvent;
    public boolean mIsEnableNoChargeClickEvent;
    public boolean mIsEnableV3Event;
    public String mOpenLabel;
    public String mOpenTag;
    public String mQuickAppEventTag;

    public JSONObject getAppPkgInfo() {
        return this.mAppPkgInfo;
    }

    public Builder getBuilder() {
        return this.mBuilder;
    }

    public String getClickButtonTag() {
        return this.mClickButtonTag;
    }

    public String getClickContinueLabel() {
        return this.mClickContinueLabel;
    }

    public String getClickContinueTag() {
        return this.mClickContinueTag;
    }

    public String getClickInstallLabel() {
        return this.mClickInstallLabel;
    }

    public String getClickInstallTag() {
        return this.mClickInstallTag;
    }

    public String getClickItemTag() {
        return this.mClickItemTag;
    }

    public String getClickLabel() {
        return this.mClickLabel;
    }

    public String getClickOpenLabel() {
        return this.mClickOpenLabel;
    }

    public String getClickOpenTag() {
        return this.mClickOpenTag;
    }

    public String getClickPauseLabel() {
        return this.mClickPauseLabel;
    }

    public String getClickPauseTag() {
        return this.mClickPauseTag;
    }

    public String getClickRefer() {
        return this.mClickRefer;
    }

    public String getClickStartLabel() {
        return this.mClickStartLabel;
    }

    public String getClickStartTag() {
        return this.mClickStartTag;
    }

    public String getClickTag() {
        return this.mClickTag;
    }

    public String getCompletedEventTag() {
        return this.mCompletedEventTag;
    }

    public String getDetailAdTag() {
        return this.mDetailAdTag;
    }

    public int getDownloadScene() {
        return this.mDownloadScene;
    }

    public Object getExtraEventObject() {
        return this.mExtraEventObject;
    }

    public JSONObject getExtraJson() {
        return this.mExtraJson;
    }

    public boolean getHasShowPkgInfo() {
        return this.mHasShowPkgInfo;
    }

    public String getOpenLabel() {
        return this.mOpenLabel;
    }

    public String getOpenTag() {
        return this.mOpenTag;
    }

    public String getQuickAppEventTag() {
        return this.mQuickAppEventTag;
    }

    public boolean isClickButton() {
        return this.mIsClickButton;
    }

    public boolean isDynamic() {
        return this.mIsDynamic;
    }

    public boolean isEnableClickEvent() {
        return this.mIsEnableClickEvent;
    }

    public boolean isEnableCompletedEvent() {
        return this.mIsEnableCompletedEvent;
    }

    public boolean isEnableNoChargeClickEvent() {
        return this.mIsEnableNoChargeClickEvent;
    }

    public boolean isEnableV3Event() {
        return this.mIsEnableV3Event;
    }

    public static final class Builder {
        public JSONObject mAppPkgInfo;
        public String mClickButtonTag;
        public String mClickContinueLabel;
        public String mClickContinueTag;
        public String mClickInstallLabel;
        public String mClickInstallTag;
        public String mClickItemTag;
        public String mClickLabel;
        public String mClickOpenLabel;
        public String mClickOpenTag;
        public String mClickPauseLabel;
        public String mClickPauseTag;
        public String mClickRefer;
        public String mClickStartLabel;
        public String mClickStartTag;
        public String mClickTag;
        public String mCompletedEventTag;
        public String mDetailAdTag;
        public int mDownloadScene;
        public Object mExtraEventObject;
        public JSONObject mExtraJson;
        public boolean mHasShowPkgInfo;
        public boolean mIsClickButton;
        public boolean mIsDynamic;
        public boolean mIsEnableV3Event;
        public String mOpenLabel;
        public String mOpenTag;
        public String mQuickAppEventTag;
        public boolean mIsEnableClickEvent = true;
        public boolean mIsEnableNoChargeClickEvent = true;
        public boolean mIsEnableCompletedEvent = true;

        public ExcitingDownloadAdEventModel build() {
            return new ExcitingDownloadAdEventModel(this);
        }

        public Builder setAppPkgInfo(JSONObject jSONObject) {
            this.mAppPkgInfo = jSONObject;
            return this;
        }

        public Builder setClickButtonTag(String str) {
            this.mClickButtonTag = str;
            return this;
        }

        public Builder setClickContinueLabel(String str) {
            this.mClickContinueLabel = str;
            return this;
        }

        public Builder setClickContinueTag(String str) {
            this.mClickContinueTag = str;
            return this;
        }

        public Builder setClickInstallLabel(String str) {
            this.mClickInstallLabel = str;
            return this;
        }

        public Builder setClickInstallTag(String str) {
            this.mClickInstallTag = str;
            return this;
        }

        public Builder setClickItemTag(String str) {
            this.mClickItemTag = str;
            return this;
        }

        public Builder setClickLabel(String str) {
            this.mClickLabel = str;
            return this;
        }

        public Builder setClickOpenLabel(String str) {
            this.mClickOpenLabel = str;
            return this;
        }

        public Builder setClickOpenTag(String str) {
            this.mClickOpenTag = str;
            return this;
        }

        public Builder setClickPauseLabel(String str) {
            this.mClickPauseLabel = str;
            return this;
        }

        public Builder setClickPauseTag(String str) {
            this.mClickPauseTag = str;
            return this;
        }

        public Builder setClickRefer(String str) {
            this.mClickRefer = str;
            return this;
        }

        public Builder setClickStartLabel(String str) {
            this.mClickStartLabel = str;
            return this;
        }

        public Builder setClickStartTag(String str) {
            this.mClickStartTag = str;
            return this;
        }

        public Builder setClickTag(String str) {
            this.mClickTag = str;
            return this;
        }

        public Builder setCompletedEventTag(String str) {
            this.mCompletedEventTag = str;
            return this;
        }

        public Builder setDetailAdTag(String str) {
            this.mDetailAdTag = str;
            return this;
        }

        public Builder setDownloadScene(int i) {
            this.mDownloadScene = i;
            return this;
        }

        public Builder setExtraEventObject(Object obj) {
            this.mExtraEventObject = obj;
            return this;
        }

        public Builder setExtraJson(JSONObject jSONObject) {
            this.mExtraJson = jSONObject;
            return this;
        }

        public Builder setHasShowPkgInfo(boolean z) {
            this.mHasShowPkgInfo = z;
            return this;
        }

        public Builder setIsClickButton(boolean z) {
            this.mIsClickButton = z;
            return this;
        }

        public Builder setIsDynamic(boolean z) {
            this.mIsDynamic = z;
            return this;
        }

        public Builder setIsEnableClickEvent(boolean z) {
            this.mIsEnableClickEvent = z;
            return this;
        }

        public Builder setIsEnableCompletedEvent(boolean z) {
            this.mIsEnableCompletedEvent = z;
            return this;
        }

        public Builder setIsEnableNoChargeClickEvent(boolean z) {
            this.mIsEnableNoChargeClickEvent = z;
            return this;
        }

        public Builder setIsEnableV3Event(boolean z) {
            this.mIsEnableV3Event = z;
            return this;
        }

        public Builder setOpenLabel(String str) {
            this.mOpenLabel = str;
            return this;
        }

        public Builder setOpenTag(String str) {
            this.mOpenTag = str;
            return this;
        }

        public Builder setQuickAppEventTag(String str) {
            this.mQuickAppEventTag = str;
            return this;
        }
    }

    public ExcitingDownloadAdEventModel() {
    }

    public JSONObject toJson() throws JSONException {
        int i;
        int i2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("click_button_tag", this.mClickButtonTag);
            jSONObject.put("click_item_tag", this.mClickItemTag);
            jSONObject.put("event_refer", this.mClickRefer);
            jSONObject.put("click_start_label", this.mClickStartLabel);
            jSONObject.put("click_pause_label", this.mClickPauseLabel);
            jSONObject.put("click_continue_label", this.mClickContinueLabel);
            jSONObject.put("click_install_label", this.mClickInstallLabel);
            int i3 = 1;
            if (this.mIsEnableClickEvent) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("enable_click_event", i);
            if (this.mIsEnableV3Event) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("enable_v3_event", i2);
            jSONObject.put("extra_json", this.mExtraJson);
            jSONObject.put("extra_data", this.mExtraEventObject);
            if (!this.mIsDynamic) {
                i3 = 0;
            }
            jSONObject.put("is_dynamic", i3);
            jSONObject.put("has_show_pkg_info", this.mHasShowPkgInfo);
            jSONObject.put("app_pkg_info", this.mAppPkgInfo);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mo.ExcitingDownloadAdEventModel", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public void setExtraEventObject(Object obj) {
        this.mExtraEventObject = obj;
    }

    public ExcitingDownloadAdEventModel(Builder builder) {
        this.mClickButtonTag = builder.mClickButtonTag;
        this.mClickItemTag = builder.mClickItemTag;
        this.mCompletedEventTag = builder.mCompletedEventTag;
        this.mClickTag = builder.mClickTag;
        this.mClickStartTag = builder.mClickStartTag;
        this.mClickPauseTag = builder.mClickPauseTag;
        this.mClickContinueTag = builder.mClickContinueTag;
        this.mClickInstallTag = builder.mClickInstallTag;
        this.mClickOpenTag = builder.mClickOpenTag;
        this.mOpenTag = builder.mOpenTag;
        this.mClickLabel = builder.mClickLabel;
        this.mClickRefer = builder.mClickRefer;
        this.mClickStartLabel = builder.mClickStartLabel;
        this.mClickPauseLabel = builder.mClickPauseLabel;
        this.mClickContinueLabel = builder.mClickContinueLabel;
        this.mClickInstallLabel = builder.mClickInstallLabel;
        this.mClickOpenLabel = builder.mClickOpenLabel;
        this.mOpenLabel = builder.mOpenLabel;
        this.mExtraJson = builder.mExtraJson;
        this.mExtraEventObject = builder.mExtraEventObject;
        this.mDownloadScene = builder.mDownloadScene;
        this.mIsEnableClickEvent = builder.mIsEnableClickEvent;
        this.mIsEnableNoChargeClickEvent = builder.mIsEnableNoChargeClickEvent;
        this.mIsEnableCompletedEvent = builder.mIsEnableCompletedEvent;
        this.mIsEnableV3Event = builder.mIsEnableV3Event;
        this.mIsClickButton = builder.mIsClickButton;
        this.mDetailAdTag = builder.mDetailAdTag;
        this.mQuickAppEventTag = builder.mQuickAppEventTag;
        this.mIsDynamic = builder.mIsDynamic;
        this.mHasShowPkgInfo = builder.mHasShowPkgInfo;
        this.mAppPkgInfo = builder.mAppPkgInfo;
        this.mBuilder = builder;
    }

    public static ExcitingDownloadAdEventModel fromJson(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        builder.setClickButtonTag(jSONObject.optString("click_button_tag"));
        builder.setClickItemTag(jSONObject.optString("click_item_tag"));
        builder.setClickRefer(jSONObject.optString("event_refer"));
        builder.setClickStartLabel(jSONObject.optString("click_start_label"));
        builder.setClickPauseLabel(jSONObject.optString("click_pause_label"));
        builder.setClickContinueLabel(jSONObject.optString("click_continue_label"));
        builder.setClickInstallLabel(jSONObject.optString("click_install_label"));
        boolean z3 = false;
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
        builder.setExtraJson(jSONObject.optJSONObject("extra_json"));
        builder.setExtraEventObject(jSONObject.opt("extra_data"));
        if (jSONObject.optInt("is_dynamic") == 1) {
            z3 = true;
        }
        builder.setIsDynamic(z3);
        builder.setHasShowPkgInfo(jSONObject.optBoolean("has_show_pkg_info"));
        builder.setAppPkgInfo(jSONObject.optJSONObject("app_pkg_info"));
        return builder.build();
    }
}
