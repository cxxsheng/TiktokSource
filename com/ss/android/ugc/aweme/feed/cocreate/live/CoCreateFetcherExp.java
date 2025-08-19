package com.ss.android.ugc.aweme.feed.cocreate.live;

import X.C548970LYe;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

@ABKey("union_video_live_status_config")
/* loaded from: classes6.dex */
public final class CoCreateFetcherExp {

    @Group(isDefault = true, value = "默认10s")
    public static final C548970LYe LIZ = new C548970LYe(false, 10, CollectionsKt__CollectionsKt.mutableListOf("homepage_hot", "homepage_follow", "homepage_familiar", "homepage_fresh"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(107));

    @JvmStatic
    public static final boolean LIZ(String enterType) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        Lazy lazy = LIZIZ;
        if (((C548970LYe) lazy.getValue()).LIZ() && ((C548970LYe) lazy.getValue()).LIZIZ().contains(enterType)) {
            return true;
        }
        return false;
    }
}
