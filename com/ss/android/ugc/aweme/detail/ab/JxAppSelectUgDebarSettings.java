package com.ss.android.ugc.aweme.detail.ab;

import X.C0G2P;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("select_ug_debar_setting")
/* loaded from: classes2.dex */
public final class JxAppSelectUgDebarSettings {

    @Group(isDefault = true, value = "默认场景")
    public static final C0G2P LIZ = new C0G2P(CollectionsKt__CollectionsKt.arrayListOf("jx_daily_rank", "jx_weekly_page", "jx_weekly_rank", "yumme_week_recommend", "homepage_mediumvideo"), CollectionsKt__CollectionsKt.arrayListOf("jx_daily_rank", "jx_daily_rank_pure", "jx_weekly_page", "jx_weekly_rank", "yumme_week_recommend"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(178));
}
