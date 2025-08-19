package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("effect_support_async_ai_black_list")
/* loaded from: classes9.dex */
public final class EffectSupportAsyncBlackListExperiment {

    @Group(isDefault = true)
    public static final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("comment_video_page", "comment_page", "im_ecommerce_story", "im_story", "cell", "cell_shortcut", "birthday_card", "im_shoot", "sticker_shoot", "detail_page_sticker_shoot", "im_album", "im_ecommerce_story");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(198));
}
