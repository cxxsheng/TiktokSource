package com.ss.android.downloadad.api.download;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdDownloadController implements DownloadController {
    public boolean mDefaultControllerSign;
    public int mDownloadMode;
    public boolean mEnableClickStartOptForGameUnion;
    public boolean mEnableDownloadHandlerTaskKey;
    public boolean mEnableShowComplianceDialogInFeed;
    public boolean mEnableSpecialShowComplianceDialog;
    public Object mExtraClickOperation;
    public JSONObject mExtraJson;
    public Object mExtraObject;
    public int mInterceptFlag;
    public boolean mIsAddToDownloadManage;
    public boolean mIsAutoDownloadOnCardShow;
    public boolean mIsEnableBackDialog;
    public boolean mIsOrderDownload;
    public int mLinkMode;
    public boolean mShouldUseNewWebView;
    public boolean mEnableShowComplianceDialog = true;
    public boolean mEnableNewActivity = true;
    public boolean mEnableAH = true;
    public boolean mEnableAM = true;
    public boolean mEnableOppoAutoDownload = true;
    public String certId = "";
    public String bizParamsJson = "";

    public interface JsonKey {
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public int getDowloadChunkCount() {
        return 1;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean isEnableMultipleDownload() {
        return false;
    }

    public static final class Builder {
        public AdDownloadController controller = new AdDownloadController();

        public Builder setDowloadChunkCount(int i) {
            return this;
        }

        public Builder setIsEnableMultipleDownload(boolean z) {
            return this;
        }

        public AdDownloadController build() {
            return this.controller;
        }

        public Builder setBizParamsJson(String str) {
            this.controller.bizParamsJson = str;
            return this;
        }

        public Builder setCertId(String str) {
            this.controller.certId = str;
            return this;
        }

        public Builder setDefaultControllerSign(boolean z) {
            this.controller.mDefaultControllerSign = z;
            return this;
        }

        public Builder setDownloadMode(int i) {
            this.controller.mDownloadMode = i;
            return this;
        }

        public Builder setEnableAH(boolean z) {
            this.controller.mEnableAH = z;
            return this;
        }

        public Builder setEnableAM(boolean z) {
            this.controller.mEnableAM = z;
            return this;
        }

        public Builder setEnableBackDialog(boolean z) {
            this.controller.mIsEnableBackDialog = z;
            return this;
        }

        public Builder setEnableClickStartOptForGameUnion(boolean z) {
            this.controller.mEnableClickStartOptForGameUnion = z;
            return this;
        }

        public Builder setEnableDownloadHandlerTaskKey(boolean z) {
            this.controller.mEnableDownloadHandlerTaskKey = z;
            return this;
        }

        public Builder setEnableNewActivity(boolean z) {
            this.controller.mEnableNewActivity = z;
            return this;
        }

        public Builder setEnableOppoAutoDownload(boolean z) {
            this.controller.mEnableOppoAutoDownload = z;
            return this;
        }

        public Builder setEnableShowComplianceDialog(boolean z) {
            this.controller.mEnableShowComplianceDialog = z;
            return this;
        }

        public Builder setEnableShowComplianceDialogInFeed(boolean z) {
            this.controller.mEnableShowComplianceDialogInFeed = z;
            return this;
        }

        public Builder setEnableSpecialShowComplianceDialog(boolean z) {
            this.controller.mEnableSpecialShowComplianceDialog = z;
            return this;
        }

        public Builder setExtraJson(JSONObject jSONObject) {
            this.controller.mExtraJson = jSONObject;
            return this;
        }

        public Builder setExtraObject(Object obj) {
            this.controller.mExtraObject = obj;
            return this;
        }

        public Builder setExtraOperation(Object obj) {
            this.controller.mExtraClickOperation = obj;
            return this;
        }

        public Builder setInterceptFlag(int i) {
            this.controller.mInterceptFlag = i;
            return this;
        }

        public Builder setIsAddToDownloadManage(boolean z) {
            this.controller.mIsAddToDownloadManage = z;
            return this;
        }

        public Builder setIsAutoDownloadOnCardShow(boolean z) {
            this.controller.mIsAutoDownloadOnCardShow = z;
            return this;
        }

        public Builder setIsEnableBackDialog(boolean z) {
            this.controller.mIsEnableBackDialog = z;
            return this;
        }

        public Builder setIsOrderDownload(boolean z) {
            this.controller.mIsOrderDownload = z;
            return this;
        }

        public Builder setLinkMode(int i) {
            this.controller.mLinkMode = i;
            return this;
        }

        public Builder setShouldUseNewWebView(boolean z) {
            this.controller.mShouldUseNewWebView = z;
            return this;
        }
    }

    public boolean defaultControllerSign() {
        return this.mDefaultControllerSign;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean enableAH() {
        return this.mEnableAH;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean enableAM() {
        return this.mEnableAM;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean enableNewActivity() {
        return this.mEnableNewActivity;
    }

    public boolean enableOppoAutoDownload() {
        return this.mEnableOppoAutoDownload;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean enableShowComplianceDialog() {
        return this.mEnableShowComplianceDialog;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public String getBizParamsJson() {
        return this.bizParamsJson;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public String getCertId() {
        return this.certId;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public int getDownloadMode() {
        return this.mDownloadMode;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public Object getExtraClickOperation() {
        return this.mExtraClickOperation;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public JSONObject getExtraJson() {
        return this.mExtraJson;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public Object getExtraObject() {
        return this.mExtraObject;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public int getInterceptFlag() {
        return this.mInterceptFlag;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public int getLinkMode() {
        return this.mLinkMode;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean isAddToDownloadManage() {
        return this.mIsAddToDownloadManage;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean isAutoDownloadOnCardShow() {
        return this.mIsAutoDownloadOnCardShow;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean isEnableBackDialog() {
        return this.mIsEnableBackDialog;
    }

    public boolean isEnableClickStartOptForGameUnion() {
        return this.mEnableClickStartOptForGameUnion;
    }

    public boolean isEnableDownloadHandlerTaskKey() {
        return this.mEnableDownloadHandlerTaskKey;
    }

    public boolean isEnableShowComplianceDialogInFeed() {
        return this.mEnableShowComplianceDialogInFeed;
    }

    public boolean isEnableSpecialShowComplianceDialog() {
        return this.mEnableSpecialShowComplianceDialog;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean isOrderDownload() {
        return this.mIsOrderDownload;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public boolean shouldUseNewWebView() {
        return this.mShouldUseNewWebView;
    }

    public JSONObject toJson() throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("link_mode", Integer.valueOf(this.mLinkMode));
            jSONObject.putOpt("download_mode", Integer.valueOf(this.mDownloadMode));
            int i15 = 1;
            if (this.mIsEnableBackDialog) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("enable_back_dialog", Integer.valueOf(i));
            if (this.mIsAddToDownloadManage) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.putOpt("add_to_manage", Integer.valueOf(i2));
            if (this.mShouldUseNewWebView) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.putOpt("use_new_webview", Integer.valueOf(i3));
            jSONObject.putOpt("intercept_flag", Integer.valueOf(this.mInterceptFlag));
            if (this.mEnableShowComplianceDialog) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            jSONObject.putOpt("enable_show_compliance_dialog", Integer.valueOf(i4));
            if (this.mIsAutoDownloadOnCardShow) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            jSONObject.putOpt("is_auto_download_on_card_show", Integer.valueOf(i5));
            jSONObject.putOpt(MiPushMessage.KEY_EXTRA, this.mExtraJson);
            if (this.mEnableNewActivity) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            jSONObject.putOpt("enable_new_activity", Integer.valueOf(i6));
            if (this.mEnableAH) {
                i7 = 1;
            } else {
                i7 = 0;
            }
            jSONObject.putOpt("enable_ah", Integer.valueOf(i7));
            if (this.mEnableAM) {
                i8 = 1;
            } else {
                i8 = 0;
            }
            jSONObject.putOpt("enable_am", Integer.valueOf(i8));
            if (this.mEnableShowComplianceDialogInFeed) {
                i9 = 1;
            } else {
                i9 = 0;
            }
            jSONObject.putOpt("enable_compliance_dialog_in_feed", Integer.valueOf(i9));
            if (this.mEnableDownloadHandlerTaskKey) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            jSONObject.putOpt("enable_download_handler_taskkey", Integer.valueOf(i10));
            if (this.mEnableOppoAutoDownload) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            jSONObject.putOpt("enable_oppo_auto_download", Integer.valueOf(i11));
            if (this.mEnableClickStartOptForGameUnion) {
                i12 = 1;
            } else {
                i12 = 0;
            }
            jSONObject.putOpt("enable_click_start_opt_for_game_union", Integer.valueOf(i12));
            if (this.mEnableSpecialShowComplianceDialog) {
                i13 = 1;
            } else {
                i13 = 0;
            }
            jSONObject.putOpt("enable_special_show_compliance_dialog", Integer.valueOf(i13));
            if (this.mDefaultControllerSign) {
                i14 = 1;
            } else {
                i14 = 0;
            }
            jSONObject.putOpt("default_controller_sign", Integer.valueOf(i14));
            if (!this.mIsOrderDownload) {
                i15 = 0;
            }
            jSONObject.putOpt("is_order_download", Integer.valueOf(i15));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.downloadad.api.do.AdDownloadController", "tj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "AdDownloadController toJson");
            return jSONObject;
        }
    }

    public void setBizParamsJson(String str) {
        this.bizParamsJson = str;
    }

    public void setCertId(String str) {
        this.certId = str;
    }

    public void setDefaultControllerSign(boolean z) {
        this.mDefaultControllerSign = z;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public void setDownloadMode(int i) {
        this.mDownloadMode = i;
    }

    public void setEnableBackDialog(boolean z) {
        this.mIsEnableBackDialog = z;
    }

    public void setEnableClickStartOptForGameUnion(boolean z) {
        this.mEnableClickStartOptForGameUnion = z;
    }

    public void setEnableDownloadHandlerTaskKey(boolean z) {
        this.mEnableDownloadHandlerTaskKey = z;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public void setEnableNewActivity(boolean z) {
        this.mEnableNewActivity = z;
    }

    public void setEnableOppoAutoDownload(boolean z) {
        this.mEnableOppoAutoDownload = z;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public void setEnableShowComplianceDialog(boolean z) {
        this.mEnableShowComplianceDialog = z;
    }

    public void setEnableShowComplianceDialogInFeed(boolean z) {
        this.mEnableShowComplianceDialogInFeed = z;
    }

    public void setEnableSpecialShowComplianceDialog(boolean z) {
        this.mEnableSpecialShowComplianceDialog = z;
    }

    public void setExtraJson(JSONObject jSONObject) {
        this.mExtraJson = jSONObject;
    }

    public void setExtraObject(Object obj) {
        this.mExtraObject = obj;
    }

    public void setIsAutoDownloadOnCardShow(boolean z) {
        this.mIsAutoDownloadOnCardShow = z;
    }

    @Override // com.ss.android.download.api.download.DownloadController
    public void setLinkMode(int i) {
        this.mLinkMode = i;
    }

    public static AdDownloadController fromJson(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            builder.setLinkMode(jSONObject.optInt("link_mode"));
            builder.setDownloadMode(jSONObject.optInt("download_mode"));
            boolean z15 = false;
            if (jSONObject.optInt("enable_back_dialog") == 1) {
                z = true;
            } else {
                z = false;
            }
            builder.setIsEnableBackDialog(z);
            if (jSONObject.optInt("add_to_manage") == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            builder.setIsAddToDownloadManage(z2);
            if (jSONObject.optInt("use_new_webview") == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            builder.setShouldUseNewWebView(z3);
            builder.setInterceptFlag(jSONObject.optInt("intercept_flag"));
            if (jSONObject.optInt("enable_show_compliance_dialog", 1) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            builder.setEnableShowComplianceDialog(z4);
            if (jSONObject.optInt("is_auto_download_on_card_show") == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            builder.setIsAutoDownloadOnCardShow(z5);
            if (jSONObject.optInt("enable_new_activity", 1) == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            builder.setEnableNewActivity(z6);
            if (jSONObject.optInt("enable_ah", 1) == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            builder.setEnableAH(z7);
            if (jSONObject.optInt("enable_am", 1) == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            builder.setEnableAM(z8);
            builder.setExtraJson(jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA));
            if (jSONObject.optInt("enable_compliance_dialog_in_feed", 1) == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            builder.setEnableShowComplianceDialogInFeed(z9);
            if (jSONObject.optInt("enable_oppo_auto_download", 1) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            builder.setEnableOppoAutoDownload(z10);
            if (jSONObject.optInt("enable_download_handler_taskkey", 1) == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            builder.setEnableDownloadHandlerTaskKey(z11);
            if (jSONObject.optInt("enable_click_start_opt_for_game_union", 0) == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            builder.setEnableClickStartOptForGameUnion(z12);
            if (jSONObject.optInt("enable_special_show_compliance_dialog", 0) == 1) {
                z13 = true;
            } else {
                z13 = false;
            }
            builder.setEnableSpecialShowComplianceDialog(z13);
            if (jSONObject.optInt("default_controller_sign", 0) == 1) {
                z14 = true;
            } else {
                z14 = false;
            }
            builder.setDefaultControllerSign(z14);
            if (jSONObject.optInt("is_order_download", 0) == 1) {
                z15 = true;
            }
            builder.setIsOrderDownload(z15);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.downloadad.api.do.AdDownloadController", "fj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "AdDownloadController fromJson");
        }
        return builder.build();
    }
}
