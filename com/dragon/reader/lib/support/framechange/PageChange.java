package com.dragon.reader.lib.support.framechange;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes43.dex */
public class PageChange extends IFrameChange {
    public PageChange() {
        this(false, false, 3, null);
    }

    public PageChange(Object obj) {
        super(true, true);
    }

    public PageChange(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
    }
}
