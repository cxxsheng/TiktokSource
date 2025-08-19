package com.bytedance.sonic.media_recorder;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RecordingVideoPath {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecordingVideoPath) {
            return CheckNpe.checkEqual(((RecordingVideoPath) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordingVideoPath:%s,%s", LIZ());
    }

    public RecordingVideoPath(String filePath, String ttFilePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(ttFilePath, "ttFilePath");
        this.LIZ = filePath;
        this.LIZIZ = ttFilePath;
    }
}
