package com.ss.android.ugc.aweme.familiar.canvas;

import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CanvasSegment implements Serializable {

    @DraftTransMark
    public String sourcePath;
    public final long timeIn;
    public final long timeOut;

    private Object[] getObjects() {
        return new Object[]{this.sourcePath, Long.valueOf(this.timeIn), Long.valueOf(this.timeOut)};
    }

    public final CanvasSegment copy(String sourcePath, long j, long j2) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        return new CanvasSegment(sourcePath, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CanvasSegment) {
            return CheckNpe.checkEqual(((CanvasSegment) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CanvasSegment:%s,%s,%s", getObjects());
    }

    public final String getSourcePath() {
        return this.sourcePath;
    }

    public final long getTimeIn() {
        return this.timeIn;
    }

    public final long getTimeOut() {
        return this.timeOut;
    }

    public final void setSourcePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourcePath = str;
    }

    public CanvasSegment(String sourcePath, long j, long j2) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        this.sourcePath = sourcePath;
        this.timeIn = j;
        this.timeOut = j2;
    }
}
