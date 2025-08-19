package com.ss.android.ugc.aweme.dpf.scenario;

import X.C457180HpZ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

@ABKey("low_interactive_class_preload_ab")
/* loaded from: classes3.dex */
public final class LowInteractiveClassPreloadAB {

    @Group(isDefault = true, value = "disable")
    public static final C457180HpZ LIZ = new C457180HpZ(false, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ;

    static {
        new C457180HpZ(true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"snapboost_camera_record_noplugin.txt", "snapboost_ecom_search.txt", "snapboost_mall.txt", "snapboost_search_brief.txt"}));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(172));
    }
}
