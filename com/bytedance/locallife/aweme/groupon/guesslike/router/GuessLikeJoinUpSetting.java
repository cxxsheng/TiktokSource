package com.bytedance.locallife.aweme.groupon.guesslike.router;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("guess_like_saas_join_up_setting")
/* loaded from: classes45.dex */
public final class GuessLikeJoinUpSetting {

    @Group(isDefault = true)
    public static final ChannelConfig LIZ = new ChannelConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"life_trade_c_order_detail", "poi_lynx_trade_rebuy_recommendation", "poi_lynx_trade_payment_complete", "poi_lynx_trade_verification_complete"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(126));
}
