package com.ss.android.ugc.aweme.common;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoImageExtractBean implements Serializable {
    public final long cutDuration;
    public final String sourcePath;
    public final long startPosition;

    public final long getCutDuration() {
        return this.cutDuration;
    }

    public final String getSourcePath() {
        return this.sourcePath;
    }

    public final long getStartPosition() {
        return this.startPosition;
    }

    public VideoImageExtractBean() {
        this("", 0L, 0L);
    }

    public VideoImageExtractBean(String sourcePath, long j, long j2) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        this.sourcePath = sourcePath;
        this.startPosition = j;
        this.cutDuration = j2;
    }
}
