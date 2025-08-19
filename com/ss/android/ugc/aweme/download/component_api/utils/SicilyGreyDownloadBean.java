package com.ss.android.ugc.aweme.download.component_api.utils;

import android.os.Parcel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SicilyGreyDownloadBean {

    @SerializedName("code")
    public int code;

    @SerializedName("data")
    public Data data;
    public String logId;

    @SerializedName("message")
    public String message;

    /* loaded from: classes35.dex */
    public static final class Data {

        @SerializedName(Constants.APP_ID)
        public int appID;

        @SerializedName("debug_info")
        public String debugInfo;

        @SerializedName("force_update")
        public boolean isForceUpgrade;

        @SerializedName("size")
        public long length;

        @SerializedName("backup_urls")
        public List<String> newApkBackupDownloadUrls;

        @SerializedName("url")
        public String newApkDownloadUrl;

        @SerializedName("md5")
        public String newApkMD5;

        @SerializedName("update_version_code")
        public int newApkUpdateVersionCode;

        @SerializedName("pkg_id")
        public int packageID;

        @SerializedName(Constants.PACKAGE_NAME)
        public String packageName;

        @SerializedName("package_type")
        public int packageType;

        @SerializedName("diff_package_info")
        public PatchInfo patchInfo;

        @SerializedName("update_tips")
        public String updateTips;

        @SerializedName("update_title")
        public String updateTitle;

        @SerializedName("update_type")
        public int updateType;

        public final int getAppID() {
            return this.appID;
        }

        public final String getDebugInfo() {
            return this.debugInfo;
        }

        public final long getLength() {
            return this.length;
        }

        public final List<String> getNewApkBackupDownloadUrls() {
            return this.newApkBackupDownloadUrls;
        }

        public final String getNewApkDownloadUrl() {
            return this.newApkDownloadUrl;
        }

        public final String getNewApkMD5() {
            return this.newApkMD5;
        }

        public final int getNewApkUpdateVersionCode() {
            return this.newApkUpdateVersionCode;
        }

        public final int getPackageID() {
            return this.packageID;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getPackageType() {
            return this.packageType;
        }

        public final PatchInfo getPatchInfo() {
            return this.patchInfo;
        }

        public final String getUpdateTips() {
            return this.updateTips;
        }

        public final String getUpdateTitle() {
            return this.updateTitle;
        }

        public final int getUpdateType() {
            return this.updateType;
        }

        public final boolean isForceUpgrade() {
            return this.isForceUpgrade;
        }

        public final void setAppID(int i) {
            this.appID = i;
        }

        public final void setDebugInfo(String str) {
            this.debugInfo = str;
        }

        public final void setForceUpgrade(boolean z) {
            this.isForceUpgrade = z;
        }

        public final void setLength(long j) {
            this.length = j;
        }

        public final void setNewApkBackupDownloadUrls(List<String> list) {
            this.newApkBackupDownloadUrls = list;
        }

        public final void setNewApkDownloadUrl(String str) {
            this.newApkDownloadUrl = str;
        }

        public final void setNewApkMD5(String str) {
            this.newApkMD5 = str;
        }

        public final void setNewApkUpdateVersionCode(int i) {
            this.newApkUpdateVersionCode = i;
        }

        public final void setPackageID(int i) {
            this.packageID = i;
        }

        public final void setPackageName(String str) {
            this.packageName = str;
        }

        public final void setPackageType(int i) {
            this.packageType = i;
        }

        public final void setPatchInfo(PatchInfo patchInfo) {
            this.patchInfo = patchInfo;
        }

        public final void setUpdateTips(String str) {
            this.updateTips = str;
        }

        public final void setUpdateTitle(String str) {
            this.updateTitle = str;
        }

        public final void setUpdateType(int i) {
            this.updateType = i;
        }
    }

    /* loaded from: classes2.dex */
    public static final class PatchInfo {

        @SerializedName("alg")
        public String alg;

        @SerializedName("size")
        public long length;

        @SerializedName("old_pkg_id")
        public int oldPackageID;

        @SerializedName("old_pkg_update_version")
        public int oldPackageUpdateVersion;

        @SerializedName("backup_urls")
        public List<String> patchDownloadBackupUrls;

        @SerializedName("url")
        public String patchDownloadUrl;

        @SerializedName("md5")
        public String patchMD5;

        public final String getAlg() {
            return this.alg;
        }

        public final long getLength() {
            return this.length;
        }

        public final int getOldPackageID() {
            return this.oldPackageID;
        }

        public final int getOldPackageUpdateVersion() {
            return this.oldPackageUpdateVersion;
        }

        public final List<String> getPatchDownloadBackupUrls() {
            return this.patchDownloadBackupUrls;
        }

        public final String getPatchDownloadUrl() {
            return this.patchDownloadUrl;
        }

        public final String getPatchMD5() {
            return this.patchMD5;
        }

        public final void setAlg(String str) {
            this.alg = str;
        }

        public final void setLength(long j) {
            this.length = j;
        }

        public final void setOldPackageID(int i) {
            this.oldPackageID = i;
        }

        public final void setOldPackageUpdateVersion(int i) {
            this.oldPackageUpdateVersion = i;
        }

        public final void setPatchDownloadBackupUrls(List<String> list) {
            this.patchDownloadBackupUrls = list;
        }

        public final void setPatchDownloadUrl(String str) {
            this.patchDownloadUrl = str;
        }

        public final void setPatchMD5(String str) {
            this.patchMD5 = str;
        }

        public PatchInfo(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            this.patchMD5 = parcel.readString();
            this.alg = parcel.readString();
            this.patchDownloadUrl = parcel.readString();
            this.patchDownloadBackupUrls = parcel.createStringArrayList();
            this.oldPackageID = parcel.readInt();
            this.oldPackageUpdateVersion = parcel.readInt();
            this.length = parcel.readLong();
        }
    }

    public final int getCode() {
        return this.code;
    }

    public final Data getData() {
        return this.data;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }
}
