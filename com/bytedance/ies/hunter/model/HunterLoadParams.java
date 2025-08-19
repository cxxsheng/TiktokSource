package com.bytedance.ies.hunter.model;

import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HunterLoadParams {
    public IHunterView.LoadType LIZ = IHunterView.LoadType.LOAD_URI;
    public HunterLoadStatus LIZIZ = HunterLoadStatus.SUCCESS;
    public Throwable LIZJ;

    public enum HunterLoadStatus {
        SUCCESS,
        FAILED
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load_type = ");
        sb.append(this.LIZ);
        sb.append(", status = ");
        sb.append(this.LIZIZ);
        sb.append(", error = ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(IHunterView.LoadType loadType) {
        Intrinsics.checkNotNullParameter(loadType, "<set-?>");
        this.LIZ = loadType;
    }

    public final void LIZIZ(HunterLoadStatus hunterLoadStatus) {
        Intrinsics.checkNotNullParameter(hunterLoadStatus, "<set-?>");
        this.LIZIZ = hunterLoadStatus;
    }
}
