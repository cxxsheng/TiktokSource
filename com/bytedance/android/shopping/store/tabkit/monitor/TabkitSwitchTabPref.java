package com.bytedance.android.shopping.store.tabkit.monitor;

import X.C603320Neh;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabkitSwitchTabPref extends TabkitFramePref {
    public static final C603320Neh Companion = new Object() { // from class: X.0Neh
    };
    public boolean reported;

    public TabkitSwitchTabPref() {
    }

    public final boolean getReported() {
        return this.reported;
    }

    public final void setReported(boolean z) {
        this.reported = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabkitSwitchTabPref(Map<String, Long> map) {
        this();
        Intrinsics.checkNotNullParameter(map, "map");
        putAll(map);
    }
}
