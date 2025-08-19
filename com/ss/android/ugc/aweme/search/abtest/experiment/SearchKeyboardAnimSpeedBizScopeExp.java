package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_keyboard_anim_speed_biz_scope")
/* loaded from: classes20.dex */
public final class SearchKeyboardAnimSpeedBizScopeExp {

    @Group(isDefault = true, value = "除生服、电商")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{LiveAudienceAvatarConfig.DEFAULT, "experience_search", "user_profile", "history"});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(522));
}
