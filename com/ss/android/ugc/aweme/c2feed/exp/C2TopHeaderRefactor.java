package com.ss.android.ugc.aweme.c2feed.exp;

import X.C2206301BGn;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("dc_feed_search_bar_config")
/* loaded from: classes42.dex */
public final class C2TopHeaderRefactor {

    @Group(isDefault = true, value = "线上对照")
    public static final C2206301BGn LIZ = new C2206301BGn(0, 0, 3, 5, "发现", "", "", 1, -1, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(91));

    public static boolean LIZ() {
        if (LIZIZ().LIZ() == 1) {
            return true;
        }
        return false;
    }

    public static C2206301BGn LIZIZ() {
        return (C2206301BGn) LIZIZ.getValue();
    }
}
