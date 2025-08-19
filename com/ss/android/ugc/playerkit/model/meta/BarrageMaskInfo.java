package com.ss.android.ugc.playerkit.model.meta;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class BarrageMaskInfo implements Serializable {
    public String barrageMaskUrl;
    public int bitrate;
    public String fileHash;
    public String fileId;
    public int fileSize;
    public int headLen;
    public String version;

    public String getBarrageMaskUrl() {
        return this.barrageMaskUrl;
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public String getFileHash() {
        return this.fileHash;
    }

    public String getFileId() {
        return this.fileId;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    public int getHeadLen() {
        return this.headLen;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.barrageMaskUrl) && !TextUtils.isEmpty(this.fileId)) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageMaskInfo{fileId='");
        sb.append(this.fileId);
        sb.append('\'');
        sb.append(", fileHash='");
        sb.append(this.fileHash);
        sb.append('\'');
        sb.append(", barrageMaskUrl='");
        sb.append(this.barrageMaskUrl);
        sb.append('\'');
        sb.append(", version='");
        sb.append(this.version);
        sb.append('\'');
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", headLen=");
        sb.append(this.headLen);
        sb.append(", bitrate=");
        sb.append(this.bitrate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBarrageMaskUrl(String str) {
        this.barrageMaskUrl = str;
    }

    public void setBitrate(int i) {
        this.bitrate = i;
    }

    public void setFileHash(String str) {
        this.fileHash = str;
    }

    public void setFileId(String str) {
        this.fileId = str;
    }

    public void setFileSize(int i) {
        this.fileSize = i;
    }

    public void setHeadLen(int i) {
        this.headLen = i;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public BarrageMaskInfo(String str, String str2, int i) {
        this.fileId = str;
        this.barrageMaskUrl = str2;
        this.headLen = i;
    }
}
