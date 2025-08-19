package com.bytedance.reparo.model;

import O.O;
import X.C1G7B;
import X.C1G7C;
import X.C1G7R;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.File;

/* loaded from: classes47.dex */
public class PatchFetchInfo {

    @SerializedName("update_version_code")
    public String hostAppVersion;

    @SerializedName("async_load")
    public boolean isAsyncLoad = true;

    @SerializedName("support_sub_process")
    public boolean isSupportSubProcess;

    @SerializedName("hotfix_id")
    public String issueId;
    public String md5;
    public String name;
    public boolean offline;

    @SerializedName("patch_id")
    public int patchId;

    @SerializedName("patch_name")
    public String patchName;
    public String url;

    @SerializedName("versioncode")
    public int versionCode;
    public boolean wifiOnly;

    public String getHostAppVersion() {
        return this.hostAppVersion;
    }

    public String getIssueId() {
        return this.issueId;
    }

    public String getName() {
        return this.name;
    }

    public int getPatchId() {
        return this.patchId;
    }

    public String getPatchName() {
        return this.patchName;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public boolean isAsyncLoad() {
        return this.isAsyncLoad;
    }

    public boolean isOffline() {
        return this.offline;
    }

    public boolean isSupportSubProcess() {
        return this.isSupportSubProcess;
    }

    public boolean isWifiOnly() {
        return this.wifiOnly;
    }

    public String getMd5() {
        String str = this.md5;
        if (str == null) {
            return "";
        }
        return str.toLowerCase();
    }

    public int hashCode() {
        return 527 + getMd5().hashCode();
    }

    public String toString() {
        return O.C("{patchName = ", this.patchName, ", patchId = ", Integer.valueOf(this.patchId), ", issueId = ", this.issueId, ", md5 = ", this.md5, ", hostAppVersion = ", this.hostAppVersion, ", isAsyncLoad = ", Boolean.valueOf(this.isAsyncLoad), ", isSupportSubProcess = ", Boolean.valueOf(this.isSupportSubProcess), "}");
    }

    public void setAsyncLoad(boolean z) {
        this.isAsyncLoad = z;
    }

    public void setHostAppVersion(String str) {
        this.hostAppVersion = str;
    }

    public void setIssueId(String str) {
        this.issueId = str;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOffline(boolean z) {
        this.offline = z;
    }

    public void setPatchId(int i) {
        this.patchId = i;
    }

    public void setPatchName(String str) {
        this.patchName = str;
    }

    public void setSupportSubProcess(boolean z) {
        this.isSupportSubProcess = z;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVersionCode(int i) {
        this.versionCode = i;
    }

    public void setWifiOnly(boolean z) {
        this.wifiOnly = z;
    }

    public boolean equals(C1G7C c1g7c) {
        return TextUtils.equals(String.valueOf(this.patchId), c1g7c.LJIIIZ);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PatchFetchInfo patchFetchInfo = (PatchFetchInfo) obj;
        if (TextUtils.equals(this.md5, patchFetchInfo.md5) && TextUtils.equals(this.issueId, patchFetchInfo.issueId) && TextUtils.equals(this.hostAppVersion, patchFetchInfo.hostAppVersion) && TextUtils.equals(this.url, patchFetchInfo.url) && this.versionCode == patchFetchInfo.versionCode && this.patchId == patchFetchInfo.patchId && this.isAsyncLoad == patchFetchInfo.isAsyncLoad && this.isSupportSubProcess == patchFetchInfo.isSupportSubProcess) {
            return true;
        }
        return false;
    }

    public C1G7B convertToUpdateRequest(File file) {
        C1G7R c1g7r = new C1G7R();
        c1g7r.LIZ = file;
        c1g7r.LIZIZ = getMd5();
        c1g7r.LIZJ = String.valueOf(this.versionCode);
        c1g7r.LIZLLL = String.valueOf(this.patchId);
        c1g7r.LJ = this.issueId;
        c1g7r.LJFF = this.hostAppVersion;
        c1g7r.LJI = this.isAsyncLoad;
        c1g7r.LJII = isSupportSubProcess();
        if (c1g7r.LIZ != null) {
            if (!TextUtils.isEmpty(c1g7r.LIZIZ)) {
                if (!TextUtils.isEmpty(c1g7r.LJFF)) {
                    C1G7B c1g7b = new C1G7B();
                    c1g7b.LIZ = c1g7r.LIZ;
                    c1g7b.LIZIZ = c1g7r.LIZIZ;
                    c1g7b.LIZJ = c1g7r.LIZJ;
                    c1g7b.LIZLLL = c1g7r.LIZLLL;
                    c1g7b.LJ = c1g7r.LJ;
                    c1g7b.LJFF = c1g7r.LJFF;
                    c1g7b.LJI = c1g7r.LJI;
                    c1g7b.LJII = c1g7r.LJII;
                    return c1g7b;
                }
                throw new IllegalArgumentException("host app version is empty");
            }
            throw new IllegalArgumentException("patch md5 is empty");
        }
        throw new IllegalArgumentException("patch file is null");
    }
}
