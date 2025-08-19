package com.ss.ugc.android.cachalot.core.renderpipeline;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class RenderCombinedType {
    public static final Companion Companion = new Companion();
    public final String cardType;
    public final RenderPipeline pipeline;
    public final String renderType;
    public final String viewType;
    public final int viewTypeInt;

    public static final class Companion {
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final RenderPipeline getPipeline() {
        return this.pipeline;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public final String getViewType() {
        return this.viewType;
    }

    public final int getViewTypeInt() {
        return this.viewTypeInt;
    }

    public int hashCode() {
        String str = this.viewType;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderCombinedType(pipeline=");
        sb.append(this.pipeline);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(", viewType=");
        sb.append(this.viewType);
        sb.append(", viewTypeInt=");
        sb.append(this.viewTypeInt);
        sb.append(", renderType=");
        sb.append(this.renderType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RenderCombinedType)) {
            return false;
        }
        RenderCombinedType renderCombinedType = (RenderCombinedType) obj;
        if (!Intrinsics.areEqual(this.pipeline, renderCombinedType.pipeline) || !Intrinsics.areEqual(this.cardType, renderCombinedType.cardType) || !Intrinsics.areEqual(this.viewType, renderCombinedType.viewType) || this.viewTypeInt != renderCombinedType.viewTypeInt) {
            return false;
        }
        return true;
    }

    public RenderCombinedType(RenderPipeline renderPipeline, String str, String str2, int i, String str3) {
        this.pipeline = renderPipeline;
        this.cardType = str;
        this.viewType = str2;
        this.viewTypeInt = i;
        this.renderType = str3;
        if (renderPipeline == null && str == null) {
            CachalotALog.LIZJ("RenderCombinedType", "creating a empty RenderCombinedType", new Throwable());
        }
    }
}
