package com.ss.android.ugc.aweme.experiment;

import X.C20346914ci;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.adapter.load.LoadFactoryEnum;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("view_holder_slide_preload_exp")
/* loaded from: classes37.dex */
public final class ViewHolderSlidePreloadExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(258));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(257));
    public static final List<LoadFactoryEnum> LIZJ = CollectionsKt__CollectionsJVMKt.listOf(LoadFactoryEnum.ONLY_VIEW);

    @Group(isDefault = true, value = "默认")
    public static final C20346914ci LIZLLL = new C20346914ci();

    public static C20346914ci LIZ() {
        return (C20346914ci) LIZ.getValue();
    }
}
