package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_reorder_tab_black_list")
/* loaded from: classes20.dex */
public final class SearchTabReorderBlackListExperiment {

    @Group(isDefault = true, value = "空配置")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    @Group("打开配置")
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(563));
}
