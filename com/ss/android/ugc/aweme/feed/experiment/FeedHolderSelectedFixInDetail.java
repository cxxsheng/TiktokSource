package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("feed_holder_selected_fix_in_detail_block")
/* loaded from: classes6.dex */
public final class FeedHolderSelectedFixInDetail {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("personal_homepage", "chat", "close_friends_moment", "trending_page", "playlet", "compilation_play", "media_history", "search_middle_page", "theater_detaillist");

    @Group(isDefault = true, value = "blockList")
    public static final List<String> LIZIZ = new ArrayList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(113));
}
