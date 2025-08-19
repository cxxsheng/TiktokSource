package com.bytedance.android.livesdkapi.performance;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class Performance {
    public final float fps;
    public final String roomId;
    public final float stallUiModerateRate;
    public final float stallUiSeriousRate;
    public final float stallUiSlightRate;
    public final float stallVideoRate;

    private Object[] getObjects() {
        return new Object[]{this.roomId, Float.valueOf(this.stallUiSeriousRate), Float.valueOf(this.stallUiModerateRate), Float.valueOf(this.stallUiSlightRate), Float.valueOf(this.fps), Float.valueOf(this.stallVideoRate)};
    }

    public final Performance copy(String roomId, float f, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return new Performance(roomId, f, f2, f3, f4, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Performance) {
            return CheckNpe.checkEqual(((Performance) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Performance:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final float getFps() {
        return this.fps;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final float getStallUiModerateRate() {
        return this.stallUiModerateRate;
    }

    public final float getStallUiSeriousRate() {
        return this.stallUiSeriousRate;
    }

    public final float getStallUiSlightRate() {
        return this.stallUiSlightRate;
    }

    public final float getStallVideoRate() {
        return this.stallVideoRate;
    }

    public Performance(String roomId, float f, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.roomId = roomId;
        this.stallUiSeriousRate = f;
        this.stallUiModerateRate = f2;
        this.stallUiSlightRate = f3;
        this.fps = f4;
        this.stallVideoRate = f5;
    }
}
