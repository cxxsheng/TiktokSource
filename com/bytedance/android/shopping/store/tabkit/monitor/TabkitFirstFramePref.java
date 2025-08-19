package com.bytedance.android.shopping.store.tabkit.monitor;

import X.C604060Nft;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabkitFirstFramePref extends TabkitFramePref {
    public static final C604060Nft Companion = new Object() { // from class: X.0Nft
    };

    public TabkitFirstFramePref() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabkitFirstFramePref(Map<String, Long> map) {
        this();
        Intrinsics.checkNotNullParameter(map, "map");
        putAll(map);
    }
}
