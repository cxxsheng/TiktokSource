package com.ss.android.ugc.aweme.feed.detail_page_panel.preload;

import X.C1700210uEi;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@ABKey("single_column_related_preload_ab")
/* loaded from: classes44.dex */
public final class SingleColumnFeedPreloadOptAB {

    @Group(isDefault = true, value = "默认值")
    public static final C1700210uEi LIZ = new C1700210uEi();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(152));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(153));

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (Intrinsics.areEqual("homepage_hot", str) && ((Boolean) LIZJ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
