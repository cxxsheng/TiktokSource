package com.ss.android.ugc.aweme.c2page.common.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_title_opt")
/* loaded from: classes42.dex */
public final class C2TitleOpt {
    public static final C2TitleOpt LIZ = new C2TitleOpt();

    @Group(isDefault = true, value = "默认")
    public static final C2TitleOptConfig LIZIZ = new C2TitleOptConfig(false, false, CollectionsKt__CollectionsJVMKt.listOf(C2Scene.FEED_RECOMMEND_PAGE.getValue()), -1);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(109));
}
