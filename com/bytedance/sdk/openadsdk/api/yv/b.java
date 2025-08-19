package com.bytedance.sdk.openadsdk.api.yv;

import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.ss.android.download.api.model.DownloadShortInfo;

/* loaded from: classes35.dex */
public class b implements Bridge {
    public DownloadShortInfo yv;

    public long b() {
        DownloadShortInfo downloadShortInfo = this.yv;
        if (downloadShortInfo != null) {
            return downloadShortInfo.currentBytes;
        }
        return -1L;
    }

    public int dz() {
        DownloadShortInfo downloadShortInfo = this.yv;
        if (downloadShortInfo != null) {
            return downloadShortInfo.failStatus;
        }
        return 0;
    }

    public int fo() {
        DownloadShortInfo downloadShortInfo = this.yv;
        if (downloadShortInfo != null) {
            return downloadShortInfo.status;
        }
        return -1;
    }

    public int hashCode() {
        DownloadShortInfo downloadShortInfo = this.yv;
        if (downloadShortInfo != null) {
            return downloadShortInfo.hashCode();
        }
        return 0;
    }

    public boolean q() {
        DownloadShortInfo downloadShortInfo = this.yv;
        if (downloadShortInfo != null) {
            return downloadShortInfo.onlyWifi;
        }
        return false;
    }

    public String rh() {
        DownloadShortInfo downloadShortInfo = this.yv;
        if (downloadShortInfo != null) {
            return downloadShortInfo.fileName;
        }
        return "";
    }

    public long yv() {
        DownloadShortInfo downloadShortInfo = this.yv;
        if (downloadShortInfo != null) {
            return downloadShortInfo.id;
        }
        return -1L;
    }

    public long z() {
        DownloadShortInfo downloadShortInfo = this.yv;
        if (downloadShortInfo != null) {
            return downloadShortInfo.totalBytes;
        }
        return -1L;
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
        bVarYv.yv(223702, yv());
        bVarYv.yv(223703, fo());
        bVarYv.yv(223704, z());
        bVarYv.yv(223705, b());
        bVarYv.yv(223706, rh());
        bVarYv.yv(223707, dz());
        bVarYv.yv(223708, q());
        return bVarYv.fo();
    }

    public b(DownloadShortInfo downloadShortInfo) {
        this.yv = downloadShortInfo;
    }

    public boolean equals(Object obj) {
        DownloadShortInfo downloadShortInfo = this.yv;
        if (downloadShortInfo != null) {
            return downloadShortInfo.equals(obj);
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        switch (i) {
            case 223700:
                return (T) Boolean.valueOf(equals(valueSet.objectValue(223709, Object.class)));
            case 223701:
                hashCode();
                return null;
            default:
                return null;
        }
    }
}
