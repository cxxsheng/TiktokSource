package com.bytedance.frankie.model;

import O.O;
import X.C2331051G6i;
import X.C2331061G6j;
import X.C2331171G6u;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class PatchFetchInfo {

    @SerializedName("update_version_code")
    public String hostAppVersion;

    @SerializedName("async_load")
    public boolean isAsyncLoad = true;

    @SerializedName("support_sub_process")
    public boolean isSupportSubProcess;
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
        return O.C("{patchName = ", this.patchName, ", patchId = ", Integer.valueOf(this.patchId), ", md5 = ", this.md5, ", hostAppVersion = ", this.hostAppVersion, ", isAsyncLoad = ", Boolean.valueOf(this.isAsyncLoad), ", isSupportSubProcess = ", Boolean.valueOf(this.isSupportSubProcess), "}");
    }

    public void setAsyncLoad(boolean z) {
        this.isAsyncLoad = z;
    }

    public void setHostAppVersion(String str) {
        this.hostAppVersion = str;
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

    public boolean equals(C2331051G6i c2331051G6i) {
        if (TextUtils.equals(String.valueOf(this.patchId), c2331051G6i.LJIIJ) && TextUtils.equals(this.md5, c2331051G6i.LJIIIIZZ) && TextUtils.equals(String.valueOf(this.versionCode), c2331051G6i.LJIIIZ) && TextUtils.equals(this.hostAppVersion, c2331051G6i.LJIIJJI) && this.isAsyncLoad == c2331051G6i.LJIIL && this.isSupportSubProcess == c2331051G6i.LJIILIIL) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PatchFetchInfo patchFetchInfo = (PatchFetchInfo) obj;
        if (TextUtils.equals(this.md5, patchFetchInfo.md5) && TextUtils.equals(this.hostAppVersion, patchFetchInfo.hostAppVersion) && TextUtils.equals(this.url, patchFetchInfo.url) && this.versionCode == patchFetchInfo.versionCode && this.patchId == patchFetchInfo.patchId && this.isAsyncLoad == patchFetchInfo.isAsyncLoad && this.isSupportSubProcess == patchFetchInfo.isSupportSubProcess) {
            return true;
        }
        return false;
    }

    public C2331061G6j convertToUpdateRequest(File file, JSONObject jSONObject) {
        C2331171G6u c2331171G6u = new C2331171G6u();
        c2331171G6u.LIZ = file;
        c2331171G6u.LIZIZ = getMd5();
        c2331171G6u.LIZJ = String.valueOf(this.versionCode);
        c2331171G6u.LIZLLL = String.valueOf(this.patchId);
        c2331171G6u.LJ = this.hostAppVersion;
        c2331171G6u.LJFF = this.isAsyncLoad;
        c2331171G6u.LJI = isSupportSubProcess();
        c2331171G6u.LJII = jSONObject;
        if (c2331171G6u.LIZ != null) {
            if (!TextUtils.isEmpty(c2331171G6u.LIZIZ)) {
                if (!TextUtils.isEmpty(c2331171G6u.LJ)) {
                    C2331061G6j c2331061G6j = new C2331061G6j();
                    c2331061G6j.LIZ = c2331171G6u.LIZ;
                    c2331061G6j.LIZIZ = c2331171G6u.LIZIZ;
                    c2331061G6j.LIZJ = c2331171G6u.LIZJ;
                    c2331061G6j.LIZLLL = c2331171G6u.LIZLLL;
                    c2331061G6j.LJ = c2331171G6u.LJ;
                    c2331061G6j.LJFF = c2331171G6u.LJFF;
                    c2331061G6j.LJI = c2331171G6u.LJI;
                    c2331061G6j.LJII = c2331171G6u.LJII;
                    return c2331061G6j;
                }
                throw new IllegalArgumentException("host app version is empty");
            }
            throw new IllegalArgumentException("patch md5 is empty");
        }
        throw new IllegalArgumentException("patch file is null");
    }
}
