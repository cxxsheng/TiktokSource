package com.ss.android.ugc.aweme.services.bean;

import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FaceDetectResult {
    public final RectF rect;
    public final float score;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.score), this.rect};
    }

    public final FaceDetectResult copy(float f, RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return new FaceDetectResult(f, rect);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FaceDetectResult) {
            return CheckNpe.checkEqual(((FaceDetectResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FaceDetectResult:%s,%s", getObjects());
    }

    public final RectF getRect() {
        return this.rect;
    }

    public final float getScore() {
        return this.score;
    }

    public FaceDetectResult(float f, RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.score = f;
        this.rect = rect;
    }
}
