package com.ss.bytertc.ktv.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class DownloadResult {
    public String filePath;
    public DownloadFileType fileType;
    public String musicId;

    public String toString() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadResult{musicId='");
        sb.append(this.musicId);
        sb.append('\'');
        sb.append(", fileType=");
        sb.append(this.fileType);
        if (DownloadFileType.MUSIC == this.fileType) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", filePath='");
            sb2.append(this.filePath);
            sb2.append('\'');
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public DownloadResult(String str, DownloadFileType downloadFileType, String str2) {
        this.musicId = str;
        this.fileType = downloadFileType;
        this.filePath = str2;
    }
}
