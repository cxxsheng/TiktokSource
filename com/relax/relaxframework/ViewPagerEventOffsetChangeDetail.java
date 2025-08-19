package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ViewPagerEventOffsetChangeDetail {
    public String offset;

    public final String getOffset() {
        return this.offset;
    }

    public final void setOffset(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offset = str;
    }

    public ViewPagerEventOffsetChangeDetail(String offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.offset = offset;
    }
}
