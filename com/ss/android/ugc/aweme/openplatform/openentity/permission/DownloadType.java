package com.ss.android.ugc.aweme.openplatform.openentity.permission;

/* loaded from: classes5.dex */
public enum DownloadType {
    AllowDownload(1),
    DenyDownload(2);

    public final int type;

    public static DownloadType getDownloadType(int i) {
        for (DownloadType downloadType : values()) {
            if (downloadType.type == i) {
                return downloadType;
            }
        }
        return null;
    }

    DownloadType(int i) {
        this.type = i;
    }
}
