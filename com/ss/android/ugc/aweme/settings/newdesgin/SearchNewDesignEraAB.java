package com.ss.android.ugc.aweme.settings.newdesgin;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchNewDesignEraAB {
    public static final SearchNewDesignEraAB INSTANCE = new SearchNewDesignEraAB();

    public final boolean enable() {
        if (((Number) SearchNewDesignSwitch.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZ(String str) {
        if (enable() && Intrinsics.areEqual(str, "search_order_center")) {
            return true;
        }
        return false;
    }
}
