package com.ss.android.ugc.aweme.listen.v2.view;

import X.C960570azk;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CachePlayState implements Serializable {
    public static final C960570azk Companion = new Object() { // from class: X.0azk
    };
    public final long playingPosition;
    public final String selectAid;
    public final float speed;

    public final Object[] LIZ() {
        return new Object[]{this.selectAid, Long.valueOf(this.playingPosition), Float.valueOf(this.speed)};
    }

    public final CachePlayState copy(String selectAid, long j, float f) {
        Intrinsics.checkNotNullParameter(selectAid, "selectAid");
        return new CachePlayState(selectAid, j, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CachePlayState) {
            return CheckNpe.checkEqual(((CachePlayState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CachePlayState:%s,%s,%s", LIZ());
    }

    public final long getPlayingPosition() {
        return this.playingPosition;
    }

    public final String getSelectAid() {
        return this.selectAid;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public CachePlayState(String selectAid, long j, float f) {
        Intrinsics.checkNotNullParameter(selectAid, "selectAid");
        this.selectAid = selectAid;
        this.playingPosition = j;
        this.speed = f;
    }
}
