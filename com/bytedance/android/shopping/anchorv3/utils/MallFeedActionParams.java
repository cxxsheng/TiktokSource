package com.bytedance.android.shopping.anchorv3.utils;

import com.bytedance.android.shopping.data.api.AddCartListener;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes53.dex */
public final class MallFeedActionParams {
    public final AddCartListener LIZ;
    public final long LIZIZ;

    public MallFeedActionParams() {
        this(null, 0L, 3, null);
    }

    public final AddCartListener getAddCartListener() {
        return this.LIZ;
    }

    public final long getTag() {
        return this.LIZIZ;
    }

    public MallFeedActionParams(AddCartListener addCartListener, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        addCartListener = (i & 1) != 0 ? null : addCartListener;
        j = (i & 2) != 0 ? 10L : j;
        this.LIZ = addCartListener;
        this.LIZIZ = j;
    }
}
