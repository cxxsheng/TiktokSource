package com.ss.android.ugc.aweme.search.performance.async;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_lynx_forbid_modify")
/* loaded from: classes15.dex */
public final class SearchLynxForbidModify {

    @Group("不禁止")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    @Group(isDefault = true, value = "屏蔽直播")
    public static final List<String> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("search-replay-video");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(544));
    public static HashSet<String> LIZLLL;
}
