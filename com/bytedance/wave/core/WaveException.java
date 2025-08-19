package com.bytedance.wave.core;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class WaveException extends RuntimeException {
    public final int code;
    public final String extraMsg;
    public final Object nodeTag;

    /* renamed from: t, reason: collision with root package name */
    public final Throwable f8146t;

    public final Object[] LIZ() {
        return new Object[]{this.nodeTag, this.f8146t, Integer.valueOf(this.code), this.extraMsg};
    }

    public final WaveException copy(Object nodeTag, Throwable t2, int i, String extraMsg) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        return new WaveException(nodeTag, t2, i, extraMsg);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WaveException) {
            return CheckNpe.checkEqual(((WaveException) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // java.lang.Throwable
    public String toString() {
        return CheckNpe.toStringFormat("WaveException:%s,%s,%s,%s", LIZ());
    }

    public final int getCode() {
        return this.code;
    }

    public final String getExtraMsg() {
        return this.extraMsg;
    }

    public final Object getNodeTag() {
        return this.nodeTag;
    }

    public final Throwable getT() {
        return this.f8146t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveException(Object nodeTag, Throwable t2, int i, String extraMsg) {
        super(t2);
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        this.nodeTag = nodeTag;
        this.f8146t = t2;
        this.code = i;
        this.extraMsg = extraMsg;
    }
}
