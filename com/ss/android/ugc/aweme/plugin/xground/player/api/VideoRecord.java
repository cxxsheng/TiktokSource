package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class VideoRecord {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public String LJ;
    public long LJFF;
    public long LJI;

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final String getRecordId() {
        return this.LIZ;
    }

    public final int getStatus() {
        return this.LIZLLL;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoRecord:%s", this.LIZ);
    }

    public final void setDuration(long j) {
        this.LJI = j;
    }

    public final void setMaxSupportRecordTime(long j) {
        this.LIZJ = j;
    }

    public final void setSize(long j) {
        this.LJFF = j;
    }

    public final void setStartRecordTime(long j) {
        this.LIZIZ = j;
    }

    public final void setStatus(int i) {
        this.LIZLLL = i;
    }

    public final void setTos(String str) {
        this.LJ = str;
    }

    public VideoRecord(String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        this.LIZ = recordId;
        this.LIZIZ = -1L;
        this.LIZJ = -1L;
        this.LJFF = -1L;
        this.LJI = -1L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoRecord)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((VideoRecord) obj).LIZ}, new Object[]{this.LIZ});
    }
}
