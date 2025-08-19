package com.ss.android.downloadad.api.download;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.download.api.utils.ToolUtils;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdDownloadModel implements DownloadModel {
    public BizLineType bizLineType;
    public String mAppIcon;
    public String mAppName;
    public boolean mAutoInstallWithoutNotification;
    public List<String> mBackupUrls;
    public int mCallScene;
    public List<String> mClickTrackUrl;
    public String mComplianceData;
    public DeepLink mDeepLink;
    public boolean mDistinctDir;
    public long mDownloadFinishDate;
    public String mDownloadHandlerTaskKey;
    public JSONObject mDownloadSettings;
    public long mDownloadStartDate;
    public String mDownloadUrl;
    public long mExpectFileLength;
    public JSONObject mExtra;
    public long mExtraValue;
    public String mFileName;
    public String mFilePath;
    public IDownloadFileUriProvider mFileUriProvider;
    public int mHasDoInstallation;
    public boolean mHasSendClickIdByContentProvider;
    public Map<String, String> mHeaders;
    public long mId;
    public boolean mIgnoreIntercept;
    public boolean mIndependentProcess;
    public long mInstalledDate;
    public boolean mIsDownloadManagement;
    public boolean mIsInExternalPublicDir;
    public boolean mIsOrderAndShelved;
    public int mIsOrderDownload;
    public String mLogExtra;
    public String mMd5;
    public String mMimeType;
    public int mModelType;
    public boolean mNeedWifi;
    public String mNotificationJumpUrl;
    public String mOrderId;
    public String mPackageName;
    public QuickAppModel mQuickAppModel;
    public String mSdkMonitorScene;
    public String mStartToast;
    public JSONObject mTaskKeyObject;
    public long mThrottleNetSpeed;
    public int mVersionCode;
    public String mVersionName;
    public boolean mIsAd = true;
    public boolean mIsShowToast = true;
    public boolean mIsShowNotification = true;
    public boolean mAutoInstall = true;
    public int mExecutorGroup = 2;
    public boolean mEnablePause = true;
    public int mFunnelType = 1;
    public boolean isComplianceDataFromLogExtra = true;
    public int mTaskKeyCallScene = -1;

    public interface JsonKey {
        public static final String VERSION_CODE = "version_code";
        public static final String VERSION_NAME = "version_name";
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public void forceHideNotification() {
        this.mIsShowNotification = false;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public void forceHideToast() {
        this.mIsShowToast = false;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public void forceWifi() {
        this.mNeedWifi = true;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean isVisibleInDownloadsUi() {
        return true;
    }

    public static final class Builder {
        public AdDownloadModel model = new AdDownloadModel();

        public AdDownloadModel build() {
            return this.model;
        }

        public Builder setAdId(long j) {
            setId(j);
            return this;
        }

        public Builder setAppIcon(String str) {
            this.model.mAppIcon = str;
            return this;
        }

        public Builder setAppName(String str) {
            this.model.mAppName = str;
            return this;
        }

        public Builder setAutoInstall(boolean z) {
            this.model.mAutoInstall = z;
            return this;
        }

        public Builder setAutoInstallWithoutNotification(boolean z) {
            this.model.mAutoInstallWithoutNotification = z;
            return this;
        }

        public Builder setBackupUrls(List<String> list) {
            this.model.mBackupUrls = list;
            return this;
        }

        public Builder setBizLineType(BizLineType bizLineType) {
            this.model.bizLineType = bizLineType;
            return this;
        }

        public Builder setCallScene(int i) {
            this.model.mCallScene = i;
            return this;
        }

        public Builder setClickTrackUrl(List<String> list) {
            this.model.mClickTrackUrl = list;
            return this;
        }

        public Builder setComplianceData(String str) {
            this.model.mComplianceData = str;
            return this;
        }

        public Builder setDeepLink(DeepLink deepLink) {
            this.model.mDeepLink = deepLink;
            return this;
        }

        public Builder setDistinctDir(boolean z) {
            this.model.mDistinctDir = z;
            return this;
        }

        public Builder setDownloadFinishDate(long j) {
            this.model.mDownloadFinishDate = j;
            return this;
        }

        public Builder setDownloadHandlerTaskKey(String str) {
            this.model.mDownloadHandlerTaskKey = str;
            return this;
        }

        public Builder setDownloadSettings(JSONObject jSONObject) {
            this.model.mDownloadSettings = jSONObject;
            return this;
        }

        public Builder setDownloadStartDate(long j) {
            this.model.mDownloadStartDate = j;
            return this;
        }

        public Builder setDownloadUrl(String str) {
            this.model.mDownloadUrl = str;
            return this;
        }

        public Builder setEnablePause(boolean z) {
            this.model.mEnablePause = z;
            return this;
        }

        public Builder setExecutorGroup(int i) {
            this.model.mExecutorGroup = i;
            return this;
        }

        public Builder setExpectFileLength(long j) {
            this.model.mExpectFileLength = j;
            return this;
        }

        public Builder setExtra(JSONObject jSONObject) {
            this.model.mExtra = jSONObject;
            return this;
        }

        public Builder setExtraValue(long j) {
            this.model.mExtraValue = j;
            return this;
        }

        public Builder setFileName(String str) {
            this.model.mFileName = str;
            return this;
        }

        public Builder setFilePath(String str) {
            this.model.mFilePath = str;
            return this;
        }

        public Builder setFileUriProvider(IDownloadFileUriProvider iDownloadFileUriProvider) {
            this.model.mFileUriProvider = iDownloadFileUriProvider;
            return this;
        }

        public Builder setFunnelType(int i) {
            this.model.mFunnelType = i;
            return this;
        }

        public Builder setHasDoInstallation(int i) {
            this.model.mHasDoInstallation = i;
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            this.model.mHeaders = map;
            return this;
        }

        public Builder setId(long j) {
            this.model.mId = j;
            return this;
        }

        public Builder setIgnoreIntercept(boolean z) {
            this.model.mIgnoreIntercept = z;
            return this;
        }

        public Builder setInstalledDate(long j) {
            this.model.mInstalledDate = j;
            return this;
        }

        public Builder setIsAd(boolean z) {
            this.model.mIsAd = z;
            return this;
        }

        public Builder setIsDownloadManagement(boolean z) {
            this.model.mIsDownloadManagement = z;
            return this;
        }

        public Builder setIsInExternalPublicDir(boolean z) {
            this.model.mIsInExternalPublicDir = z;
            return this;
        }

        public Builder setIsOrderDownload(int i) {
            this.model.mIsOrderDownload = i;
            return this;
        }

        public Builder setIsShowNotification(boolean z) {
            this.model.mIsShowNotification = z;
            return this;
        }

        public Builder setIsShowToast(boolean z) {
            this.model.mIsShowToast = z;
            return this;
        }

        public Builder setLogExtra(String str) {
            this.model.mLogExtra = str;
            return this;
        }

        public Builder setMd5(String str) {
            this.model.mMd5 = str;
            return this;
        }

        public Builder setMimeType(String str) {
            this.model.mMimeType = str;
            return this;
        }

        public Builder setModelType(int i) {
            this.model.mModelType = i;
            return this;
        }

        public Builder setNeedIndependentProcess(boolean z) {
            this.model.mIndependentProcess = z;
            return this;
        }

        public Builder setNeedWifi(boolean z) {
            this.model.mNeedWifi = z;
            return this;
        }

        public Builder setNotificationJumpUrl(String str) {
            this.model.mNotificationJumpUrl = str;
            return this;
        }

        public Builder setOrderId(String str) {
            this.model.mOrderId = str;
            return this;
        }

        public Builder setPackageName(String str) {
            this.model.mPackageName = str;
            return this;
        }

        public Builder setQuickAppModel(QuickAppModel quickAppModel) {
            this.model.mQuickAppModel = quickAppModel;
            return this;
        }

        public Builder setSdkMonitorScene(String str) {
            this.model.mSdkMonitorScene = str;
            return this;
        }

        public Builder setStartToast(String str) {
            this.model.mStartToast = str;
            return this;
        }

        public Builder setTaskKeyCallScene(int i) {
            this.model.mTaskKeyCallScene = i;
            return this;
        }

        public Builder setTaskKeyObject(JSONObject jSONObject) {
            this.model.mTaskKeyObject = jSONObject;
            return this;
        }

        public Builder setThrottleNetSpeed(long j) {
            this.model.mThrottleNetSpeed = j;
            return this;
        }

        public Builder setVersionCode(int i) {
            this.model.mVersionCode = i;
            return this;
        }

        public Builder setVersionName(String str) {
            this.model.mVersionName = str;
            return this;
        }
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean autoInstallWithoutNotification() {
        return this.mAutoInstallWithoutNotification;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean distinctDir() {
        return this.mDistinctDir;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean enablePause() {
        return this.mEnablePause;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getAppIcon() {
        return this.mAppIcon;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public List<String> getBackupUrls() {
        return this.mBackupUrls;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public BizLineType getBizLineType() {
        return this.bizLineType;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public int getCallScene() {
        return this.mCallScene;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public List<String> getClickTrackUrl() {
        return this.mClickTrackUrl;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public DeepLink getDeepLink() {
        return this.mDeepLink;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public IDownloadFileUriProvider getDownloadFileUriProvider() {
        return this.mFileUriProvider;
    }

    public long getDownloadFinishDate() {
        return this.mDownloadFinishDate;
    }

    public String getDownloadHandlerTaskKey() {
        return this.mDownloadHandlerTaskKey;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public JSONObject getDownloadSettings() {
        return this.mDownloadSettings;
    }

    public long getDownloadStartDate() {
        return this.mDownloadStartDate;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getDownloadUrl() {
        return this.mDownloadUrl;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public int getExecutorGroup() {
        return this.mExecutorGroup;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public long getExpectFileLength() {
        return this.mExpectFileLength;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public JSONObject getExtra() {
        return this.mExtra;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public long getExtraValue() {
        return this.mExtraValue;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getFileName() {
        return this.mFileName;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getFilePath() {
        return this.mFilePath;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public int getFunnelType() {
        return this.mFunnelType;
    }

    public int getHasDoInstallation() {
        return this.mHasDoInstallation;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public Map<String, String> getHeaders() {
        return this.mHeaders;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public long getId() {
        return this.mId;
    }

    public long getInstalledDate() {
        return this.mInstalledDate;
    }

    public int getIsOrderDownload() {
        return this.mIsOrderDownload;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getLogExtra() {
        return this.mLogExtra;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getMd5() {
        return this.mMd5;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getMimeType() {
        return this.mMimeType;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public int getModelType() {
        return this.mModelType;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getName() {
        return this.mAppName;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getNotificationJumpUrl() {
        return this.mNotificationJumpUrl;
    }

    public String getOrderId() {
        return this.mOrderId;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getPackageName() {
        return this.mPackageName;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public QuickAppModel getQuickAppModel() {
        return this.mQuickAppModel;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getSdkMonitorScene() {
        return this.mSdkMonitorScene;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getStartToast() {
        return this.mStartToast;
    }

    public int getTaskKeyCallScene() {
        return this.mTaskKeyCallScene;
    }

    public JSONObject getTaskKeyObject() {
        return this.mTaskKeyObject;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public long getThrottleNetSpeed() {
        return this.mThrottleNetSpeed;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public int getVersionCode() {
        return this.mVersionCode;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getVersionName() {
        return this.mVersionName;
    }

    public boolean hasSendClickIdByContentProvider() {
        return this.mHasSendClickIdByContentProvider;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean ignoreIntercept() {
        return this.mIgnoreIntercept;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean isAd() {
        return this.mIsAd;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean isAutoInstall() {
        return this.mAutoInstall;
    }

    public boolean isComplianceDataFromLogExtra() {
        return this.isComplianceDataFromLogExtra;
    }

    public boolean isFromDownloadManagement() {
        return this.mIsDownloadManagement;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean isInExternalPublicDir() {
        return this.mIsInExternalPublicDir;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean isNeedWifi() {
        return this.mNeedWifi;
    }

    public boolean isOrderAndShelved() {
        return this.mIsOrderAndShelved;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean isShowNotification() {
        return this.mIsShowNotification;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean isShowToast() {
        return this.mIsShowToast;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean needIndependentProcess() {
        return this.mIndependentProcess;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public String getComplianceData() {
        if (isAd() && TextUtils.isEmpty(this.mComplianceData)) {
            this.mComplianceData = ToolUtils.getComplianceDataFromLogExtra(getLogExtra());
            this.isComplianceDataFromLogExtra = true;
        }
        return this.mComplianceData;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public boolean shouldDownloadWithPatchApply() {
        return ToolUtils.shouldDownloadWithPatchApply(DownloadSetting.obtain(getDownloadSettings()), getMimeType());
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
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.mId);
            int i10 = 1;
            if (this.mIsAd) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_ad", i);
            jSONObject.putOpt("model_type", Integer.valueOf(this.mModelType));
            jSONObject.putOpt("mime_type", this.mMimeType);
            jSONObject.putOpt("ext_value", Long.valueOf(this.mExtraValue));
            jSONObject.putOpt("log_extra", this.mLogExtra);
            jSONObject.putOpt(Constants.PACKAGE_NAME, this.mPackageName);
            jSONObject.putOpt("download_url", this.mDownloadUrl);
            jSONObject.putOpt("app_name", this.mAppName);
            jSONObject.putOpt("app_icon", this.mAppIcon);
            if (this.mIsShowToast) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.putOpt("is_show_toast", Integer.valueOf(i2));
            if (this.mIsShowNotification) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.putOpt("show_notification", Integer.valueOf(i3));
            if (this.mNeedWifi) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            jSONObject.put("need_wifi", i4);
            jSONObject.put("md5", this.mMd5);
            jSONObject.put("expect_file_length", this.mExpectFileLength);
            if (this.mIndependentProcess) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            jSONObject.put("independent_process", i5);
            jSONObject.put("version_code", this.mVersionCode);
            jSONObject.putOpt("version_name", this.mVersionName);
            jSONObject.putOpt("file_path", this.mFilePath);
            jSONObject.putOpt("file_name", this.mFileName);
            jSONObject.putOpt("notification_jump_url", this.mNotificationJumpUrl);
            if (this.mAutoInstallWithoutNotification) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            jSONObject.putOpt("auto_install_without_notify", Integer.valueOf(i6));
            jSONObject.putOpt("executor_group", Integer.valueOf(this.mExecutorGroup));
            jSONObject.putOpt("start_toast", this.mStartToast);
            jSONObject.putOpt("sdk_monitor_scene", this.mSdkMonitorScene);
            if (this.mAutoInstall) {
                i7 = 1;
            } else {
                i7 = 0;
            }
            jSONObject.putOpt("auto_install", Integer.valueOf(i7));
            if (this.mDistinctDir) {
                i8 = 1;
            } else {
                i8 = 0;
            }
            jSONObject.putOpt("distinct_dir", Integer.valueOf(i8));
            if (this.mEnablePause) {
                i9 = 1;
            } else {
                i9 = 0;
            }
            jSONObject.putOpt("enable_pause", Integer.valueOf(i9));
            jSONObject.putOpt("call_scene", Integer.valueOf(this.mCallScene));
            jSONObject.putOpt("ignore_intercept", Boolean.valueOf(this.mIgnoreIntercept));
            jSONObject.putOpt("compliance_data", this.mComplianceData);
            jSONObject.putOpt("installed_date", Long.valueOf(this.mInstalledDate));
            jSONObject.putOpt("download_start_date", Long.valueOf(this.mDownloadStartDate));
            jSONObject.putOpt("download_finish_date", Long.valueOf(this.mDownloadFinishDate));
            jSONObject.putOpt("has_do_installation", Integer.valueOf(this.mHasDoInstallation));
            if (!this.mIsDownloadManagement) {
                i10 = 0;
            }
            jSONObject.putOpt("is_download_management", Integer.valueOf(i10));
            jSONObject.putOpt("taskkey_call_scene", Integer.valueOf(this.mTaskKeyCallScene));
            jSONObject.putOpt("is_order_download", Integer.valueOf(this.mIsOrderDownload));
            jSONObject.putOpt("order_id", this.mOrderId);
            jSONObject.putOpt("biz_line_type", this.bizLineType);
            Object obj = this.mTaskKeyObject;
            if (obj != null) {
                jSONObject.putOpt("taskkey_object", obj);
            }
            jSONObject.putOpt("download_handler_taskkey", this.mDownloadHandlerTaskKey);
            Object obj2 = this.mDownloadSettings;
            if (obj2 != null) {
                jSONObject.put("download_settings", obj2);
            }
            List<String> list = this.mBackupUrls;
            if (list != null && !list.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (String str : this.mBackupUrls) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray.put(str);
                    }
                }
                jSONObject.put("backup_urls", jSONArray);
            }
            DeepLink deepLink = this.mDeepLink;
            if (deepLink != null) {
                if (!TextUtils.isEmpty(deepLink.getOpenUrl())) {
                    jSONObject.put("open_url", this.mDeepLink.getOpenUrl());
                }
                if (!TextUtils.isEmpty(this.mDeepLink.getWebUrl())) {
                    jSONObject.put("web_url", this.mDeepLink.getWebUrl());
                }
            }
            QuickAppModel quickAppModel = this.mQuickAppModel;
            if (quickAppModel != null) {
                jSONObject.putOpt("quick_app_url", quickAppModel.getQuickOpenUrl());
            }
            List<String> list2 = this.mClickTrackUrl;
            if (list2 != null && !list2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = this.mClickTrackUrl.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("click_track_urls", jSONArray2);
            }
            Object obj3 = this.mExtra;
            if (obj3 != null) {
                jSONObject.put(MiPushMessage.KEY_EXTRA, obj3);
            }
            Map<String, String> map = this.mHeaders;
            if (map != null && !map.isEmpty()) {
                JSONArray jSONArray3 = new JSONArray();
                JSONArray jSONArray4 = new JSONArray();
                for (Map.Entry<String, String> entry : this.mHeaders.entrySet()) {
                    jSONArray3.put(entry.getKey());
                    jSONArray4.put(entry.getKey());
                }
                jSONObject.put("header_keys", jSONArray3);
                jSONObject.put("header_values", jSONArray4);
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.downloadad.api.do.AdDownloadModel", "tj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "AdDownloadModel toJson");
        }
        return jSONObject;
    }

    public AdDownloadModel setAppIcon(String str) {
        this.mAppIcon = str;
        return this;
    }

    public void setAppName(String str) {
        this.mAppName = str;
    }

    public AdDownloadModel setAutoInstallWithoutNotification(boolean z) {
        this.mAutoInstallWithoutNotification = z;
        return this;
    }

    public AdDownloadModel setBackupUrls(List<String> list) {
        this.mBackupUrls = list;
        return this;
    }

    public void setBizLineType(BizLineType bizLineType) {
        this.bizLineType = bizLineType;
    }

    public AdDownloadModel setCallScene(int i) {
        this.mCallScene = i;
        return this;
    }

    public AdDownloadModel setClickTrackUrl(List<String> list) {
        this.mClickTrackUrl = list;
        return this;
    }

    public AdDownloadModel setDeepLink(DeepLink deepLink) {
        this.mDeepLink = deepLink;
        return this;
    }

    public void setDistinctDir(boolean z) {
        this.mDistinctDir = z;
    }

    public AdDownloadModel setDownloadFinishDate(long j) {
        this.mDownloadFinishDate = j;
        return this;
    }

    public void setDownloadHandlerTaskKey(String str) {
        this.mDownloadHandlerTaskKey = str;
    }

    public void setDownloadSettings(JSONObject jSONObject) {
        this.mDownloadSettings = jSONObject;
    }

    public AdDownloadModel setDownloadStartDate(long j) {
        this.mDownloadStartDate = j;
        return this;
    }

    public AdDownloadModel setDownloadUrl(String str) {
        this.mDownloadUrl = str;
        return this;
    }

    public void setExpectFileLength(long j) {
        this.mExpectFileLength = j;
    }

    public void setExtra(JSONObject jSONObject) {
        this.mExtra = jSONObject;
    }

    public void setExtraValue(long j) {
        this.mExtraValue = j;
    }

    public AdDownloadModel setFileName(String str) {
        this.mFileName = str;
        return this;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public AdDownloadModel setFilePath(String str) {
        this.mFilePath = str;
        return this;
    }

    public AdDownloadModel setFileUriProvider(IDownloadFileUriProvider iDownloadFileUriProvider) {
        this.mFileUriProvider = iDownloadFileUriProvider;
        return this;
    }

    public AdDownloadModel setFunnelType(int i) {
        this.mFunnelType = i;
        return this;
    }

    public AdDownloadModel setHasDoInstallation(int i) {
        this.mHasDoInstallation = i;
        return this;
    }

    public void setHasSendClickIdByContentProvider(boolean z) {
        this.mHasSendClickIdByContentProvider = z;
    }

    public AdDownloadModel setHeaders(Map<String, String> map) {
        this.mHeaders = map;
        return this;
    }

    public AdDownloadModel setId(long j) {
        this.mId = j;
        return this;
    }

    public void setIgnoreIntercept(boolean z) {
        this.mIgnoreIntercept = z;
    }

    public AdDownloadModel setInstalledDate(long j) {
        this.mInstalledDate = j;
        return this;
    }

    public AdDownloadModel setIsAd(boolean z) {
        this.mIsAd = z;
        return this;
    }

    public AdDownloadModel setIsDownloadManagement(boolean z) {
        this.mIsDownloadManagement = z;
        return this;
    }

    public void setIsOrderAndShelved(boolean z) {
        this.mIsOrderAndShelved = z;
    }

    public void setIsOrderDownload(int i) {
        this.mIsOrderDownload = i;
    }

    public AdDownloadModel setIsShowNotification(boolean z) {
        this.mIsShowNotification = z;
        return this;
    }

    public void setIsShowToast(boolean z) {
        this.mIsShowToast = z;
    }

    public AdDownloadModel setLogExtra(String str) {
        this.mLogExtra = str;
        return this;
    }

    public void setMd5(String str) {
        this.mMd5 = str;
    }

    public AdDownloadModel setMimeType(String str) {
        this.mMimeType = str;
        return this;
    }

    public AdDownloadModel setModelType(int i) {
        this.mModelType = i;
        return this;
    }

    public AdDownloadModel setNeedIndependentProcess(boolean z) {
        this.mIndependentProcess = z;
        return this;
    }

    public void setNeedWifi(boolean z) {
        this.mNeedWifi = z;
    }

    public AdDownloadModel setNotificationJumpUrl(String str) {
        this.mNotificationJumpUrl = str;
        return this;
    }

    public void setOrderId(String str) {
        this.mOrderId = str;
    }

    public AdDownloadModel setPackageName(String str) {
        this.mPackageName = str;
        return this;
    }

    public AdDownloadModel setQuickAppModel(QuickAppModel quickAppModel) {
        this.mQuickAppModel = quickAppModel;
        return this;
    }

    public void setSdkMonitorScene(String str) {
        this.mSdkMonitorScene = str;
    }

    public void setStartToast(String str) {
        this.mStartToast = str;
    }

    public void setTaskKeyCallScene(int i) {
        this.mTaskKeyCallScene = i;
    }

    public void setTaskKeyObject(JSONObject jSONObject) {
        this.mTaskKeyObject = jSONObject;
    }

    public AdDownloadModel setVersionCode(int i) {
        this.mVersionCode = i;
        return this;
    }

    public AdDownloadModel setVersionName(String str) {
        this.mVersionName = str;
        return this;
    }

    public AdDownloadModel setAdId(long j) {
        setId(j);
        return this;
    }

    public AdDownloadModel setComplianceData(String str) {
        this.mComplianceData = str;
        this.isComplianceDataFromLogExtra = false;
        return this;
    }

    @Override // com.ss.android.download.api.download.DownloadModel
    public /* bridge */ /* synthetic */ DownloadModel setFilePath(String str) {
        setFilePath(str);
        return this;
    }

    public static AdDownloadModel fromJson(JSONObject jSONObject) {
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
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            builder.setAdId(ToolUtils.optLong(jSONObject, "id"));
            boolean z11 = true;
            if (jSONObject.optInt("is_ad", 1) == 1) {
                z = true;
            } else {
                z = false;
            }
            builder.setIsAd(z);
            builder.setModelType(jSONObject.optInt("model_type"));
            builder.setMimeType(jSONObject.optString("mime_type"));
            builder.setExtraValue(ToolUtils.optLong(jSONObject, "ext_value"));
            builder.setLogExtra(jSONObject.optString("log_extra"));
            builder.setPackageName(jSONObject.optString(Constants.PACKAGE_NAME));
            builder.setDownloadUrl(jSONObject.optString("download_url"));
            builder.setAppName(jSONObject.optString("app_name"));
            builder.setAppIcon(jSONObject.optString("app_icon"));
            if (jSONObject.optInt("is_show_toast", 1) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            builder.setIsShowToast(z2);
            if (jSONObject.optInt("show_notification", 1) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            builder.setIsShowNotification(z3);
            builder.setExecutorGroup(jSONObject.optInt("executor_group"));
            if (jSONObject.optInt("need_wifi") == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            builder.setNeedWifi(z4);
            builder.setMd5(jSONObject.optString("md5"));
            builder.setExpectFileLength(jSONObject.optLong("expect_file_length"));
            if (jSONObject.optInt("independent_process") == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            builder.setNeedIndependentProcess(z5);
            builder.setVersionCode(jSONObject.optInt("version_code"));
            builder.setVersionName(jSONObject.optString("version_name"));
            builder.setFilePath(jSONObject.optString("file_path"));
            builder.setFileName(jSONObject.optString("file_name"));
            builder.setNotificationJumpUrl(jSONObject.optString("notification_jump_url"));
            if (jSONObject.optInt("auto_install_without_notify") == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            builder.setAutoInstallWithoutNotification(z6);
            builder.setDownloadSettings(jSONObject.optJSONObject("download_settings"));
            builder.setExtra(jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA));
            builder.setStartToast(jSONObject.optString("start_toast"));
            builder.setSdkMonitorScene(jSONObject.optString("sdk_monitor_scene"));
            if (jSONObject.optInt("auto_install", 1) == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            builder.setAutoInstall(z7);
            if (jSONObject.optInt("distinct_dir") == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            builder.setDistinctDir(z8);
            if (jSONObject.optInt("enable_pause", 1) == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            builder.setEnablePause(z9);
            builder.setCallScene(jSONObject.optInt("call_scene", 0));
            if (jSONObject.optInt("ignore_intercept", 0) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            builder.setIgnoreIntercept(z10);
            builder.setComplianceData(jSONObject.optString("compliance_data"));
            builder.setInstalledDate(jSONObject.optLong("installed_date"));
            builder.setDownloadStartDate(jSONObject.optLong("download_start_date"));
            builder.setDownloadFinishDate(jSONObject.optLong("download_finish_date"));
            builder.setHasDoInstallation(jSONObject.optInt("has_do_installation", 0));
            if (jSONObject.optInt("is_download_management", 0) != 1) {
                z11 = false;
            }
            builder.setIsDownloadManagement(z11);
            builder.setTaskKeyCallScene(jSONObject.optInt("taskkey_call_scene", -1));
            builder.setTaskKeyObject(jSONObject.optJSONObject("taskkey_object"));
            builder.setDownloadHandlerTaskKey(jSONObject.optString("download_handler_taskkey"));
            builder.setIsOrderDownload(jSONObject.optInt("is_order_download"));
            builder.setOrderId(jSONObject.optString("order_id"));
            appendDeepLinkFromJson(jSONObject, builder);
            appendQuickAppUrlFromJson(jSONObject, builder);
            appendTrackUrlFromJson(jSONObject, builder);
            appendHeaderMapFromJson(jSONObject, builder);
            appendBackupUrlsFromJson(jSONObject, builder);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.downloadad.api.do.AdDownloadModel", "fj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "AdDownloadModel fromJson");
        }
        return builder.build();
    }

    public static void appendDeepLinkFromJson(JSONObject jSONObject, Builder builder) {
        builder.setDeepLink(new DeepLink(jSONObject.optString("open_url"), jSONObject.optString("web_url"), null));
    }

    public static void appendQuickAppUrlFromJson(JSONObject jSONObject, Builder builder) {
        String strOptString = jSONObject.optString("quick_app_url");
        if (!TextUtils.isEmpty(strOptString)) {
            QuickAppModel.Builder builder2 = new QuickAppModel.Builder();
            builder2.setOpenUrl(strOptString);
            builder.setQuickAppModel(builder2.build());
        }
    }

    public static void appendBackupUrlsFromJson(JSONObject jSONObject, Builder builder) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("backup_urls");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            builder.setBackupUrls(arrayList);
        }
    }

    public static void appendHeaderMapFromJson(JSONObject jSONObject, Builder builder) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("header_keys");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("header_values");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null) {
            HashMap map = new HashMap();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                map.put(jSONArrayOptJSONArray.optString(i), jSONArrayOptJSONArray2.optString(i));
            }
            builder.setHeaders(map);
        }
    }

    public static void appendTrackUrlFromJson(JSONObject jSONObject, Builder builder) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_urls");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            builder.setClickTrackUrl(arrayList);
        }
    }
}
