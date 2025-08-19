package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_input_box_cursor_strategy_scope")
/* loaded from: classes15.dex */
public final class SearchInputBoxCursorScopeExp {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{LiveAudienceAvatarConfig.DEFAULT, "user_profile", "history"});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(429));
}
