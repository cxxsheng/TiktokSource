package com.ss.android.ugc.aweme.tools.biz.render;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class RenderChangeFrom implements Serializable {
    public final RenderBuz buz;
    public final RenderOp op;

    public final Object[] LIZ() {
        return new Object[]{this.buz, this.op};
    }

    public final RenderChangeFrom copy(RenderBuz buz, RenderOp op) {
        Intrinsics.checkNotNullParameter(buz, "buz");
        Intrinsics.checkNotNullParameter(op, "op");
        return new RenderChangeFrom(buz, op);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RenderChangeFrom) {
            return CheckNpe.checkEqual(((RenderChangeFrom) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RenderChangeFrom:%s,%s", LIZ());
    }

    public final RenderBuz getBuz() {
        return this.buz;
    }

    public final RenderOp getOp() {
        return this.op;
    }

    public RenderChangeFrom(RenderBuz buz, RenderOp op) {
        Intrinsics.checkNotNullParameter(buz, "buz");
        Intrinsics.checkNotNullParameter(op, "op");
        this.buz = buz;
        this.op = op;
    }
}
