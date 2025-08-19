package com.bytedance.android.livesdkapi.vsplayer.preload;

import X.C391601Xj;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class VideoPositionInfo {
    public static final C391601Xj Companion = new Object() { // from class: X.01Xj
    };
    public final boolean highlightFirst;
    public final boolean standardHighlight;
    public final long startHighlight;
    public final long startPosition;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.startPosition), Long.valueOf(this.startHighlight), Boolean.valueOf(this.standardHighlight), Boolean.valueOf(this.highlightFirst)};
    }

    public final VideoPositionInfo copy(long j, long j2, boolean z, boolean z2) {
        return new VideoPositionInfo(j, j2, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoPositionInfo) {
            return CheckNpe.checkEqual(((VideoPositionInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoPositionInfo:%s,%s,%s,%s", getObjects());
    }

    public final boolean getHighlightFirst() {
        return this.highlightFirst;
    }

    public final boolean getStandardHighlight() {
        return this.standardHighlight;
    }

    public final long getStartHighlight() {
        return this.startHighlight;
    }

    public final long getStartPosition() {
        return this.startPosition;
    }

    public VideoPositionInfo(long j, long j2, boolean z, boolean z2) {
        this.startPosition = j;
        this.startHighlight = j2;
        this.standardHighlight = z;
        this.highlightFirst = z2;
    }
}
