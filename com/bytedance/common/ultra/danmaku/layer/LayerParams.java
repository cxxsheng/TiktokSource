package com.bytedance.common.ultra.danmaku.layer;

import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LayerParams {
    public static final int $stable = 8;
    public final DanmakuContext context;
    public final float layoutWidth;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), this.context, Float.valueOf(this.layoutWidth)};
    }

    public final LayerParams copy(int i, DanmakuContext context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LayerParams(i, context, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LayerParams) {
            return CheckNpe.checkEqual(((LayerParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LayerParams:%s,%s,%s", getObjects());
    }

    public final DanmakuContext getContext() {
        return this.context;
    }

    public final float getLayoutWidth() {
        return this.layoutWidth;
    }

    public final int getType() {
        return this.type;
    }

    public LayerParams(int i, DanmakuContext context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.type = i;
        this.context = context;
        this.layoutWidth = f;
    }
}
