package com.bytedance.creationkit.domainservice.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class ILAVidaAES {
    public final float score;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.score)};
    }

    public final ILAVidaAES copy(float f) {
        return new ILAVidaAES(f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ILAVidaAES) {
            return CheckNpe.checkEqual(((ILAVidaAES) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ILAVidaAES:%s", getObjects());
    }

    public final float getScore() {
        return this.score;
    }

    public ILAVidaAES() {
        this(0.0f);
    }

    public ILAVidaAES(float f) {
        this.score = f;
    }
}
