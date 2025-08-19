package com.ss.android.ugc.aweme.feed.panel;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VideoInfo {
    public final int cacheSize;
    public final String des;
    public final String sourceId;

    private Object[] getObjects() {
        return new Object[]{this.sourceId, Integer.valueOf(this.cacheSize), this.des};
    }

    public final VideoInfo copy(String sourceId, int i, String des) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(des, "des");
        return new VideoInfo(sourceId, i, des);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoInfo) {
            return CheckNpe.checkEqual(((VideoInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoInfo:%s,%s,%s", getObjects());
    }

    public final int getCacheSize() {
        return this.cacheSize;
    }

    public final String getDes() {
        return this.des;
    }

    public final String getSourceId() {
        return this.sourceId;
    }

    public VideoInfo(String sourceId, int i, String des) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(des, "des");
        this.sourceId = sourceId;
        this.cacheSize = i;
        this.des = des;
    }
}
