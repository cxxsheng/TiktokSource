package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C0GYV;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("vision_search_image_compression_strategy")
/* loaded from: classes2.dex */
public final class VSearchRequestOptForImgStrategy {

    @Group(isDefault = true, value = "线上对照")
    public static final List<C0GYV> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(459));
}
