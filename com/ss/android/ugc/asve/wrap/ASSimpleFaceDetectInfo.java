package com.ss.android.ugc.asve.wrap;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ASSimpleFaceDetectInfo {
    public final Rect LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ASSimpleFaceDetectInfo) {
            return CheckNpe.checkEqual(((ASSimpleFaceDetectInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ASSimpleFaceDetectInfo:%s,%s", LIZ());
    }

    public final Rect getRect() {
        return this.LIZ;
    }

    public final float getScore() {
        return this.LIZIZ;
    }

    public ASSimpleFaceDetectInfo(Rect rect, float f) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.LIZ = rect;
        this.LIZIZ = f;
    }
}
