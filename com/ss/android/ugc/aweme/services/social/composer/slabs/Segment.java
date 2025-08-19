package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Segment implements Slab {
    public long timeFrom;
    public String path = "";
    public long timeTo = -1;

    public final String getPath() {
        return this.path;
    }

    public final long getTimeFrom() {
        return this.timeFrom;
    }

    public final long getTimeTo() {
        return this.timeTo;
    }

    public final void setTimeFrom(long j) {
        this.timeFrom = j;
    }

    public final void setTimeTo(long j) {
        this.timeTo = j;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }
}
