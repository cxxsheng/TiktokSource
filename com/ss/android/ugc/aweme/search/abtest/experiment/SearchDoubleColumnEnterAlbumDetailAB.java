package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

@ABKey("search_dual_column_card_enter_album_detail_optimize")
/* loaded from: classes4.dex */
public final class SearchDoubleColumnEnterAlbumDetailAB {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"general_search_scan", "search_question_scan"});

    @Group(isDefault = true, value = "线上对照")
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(452));
}
