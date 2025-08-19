package com.bytedance.bdp.app.miniapp.se.video;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FileNotExistError extends VideoProcessError {
    public final String videoPath;

    public final String getVideoPath() {
        return this.videoPath;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileNotExistError(String videoPath, String errorMsg) {
        super(errorMsg);
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.videoPath = videoPath;
    }
}
