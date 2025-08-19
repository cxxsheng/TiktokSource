package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1855450yH6;
import X.C1FZT;
import X.C1FZW;
import X.C779580UbJ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_mango_incentive_chat_settings")
/* loaded from: classes47.dex */
public final class IMIncentiveMangoConfigSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C1FZW LIZ;
    public static final Lazy LIZIZ;

    public static C1FZW LIZ() {
        return (C1FZW) LIZIZ.getValue();
    }

    static {
        C1855450yH6 c1855450yH6 = new C1855450yH6(true, 5, "和朋友春节聊天开红包，最高得 88 元 ", "邀请对方", "education_panel_schema", "education_panel_schema", "mango25_guide_notice", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "mango25_guide_notice")));
        C1855450yH6 c1855450yH62 = new C1855450yH6(false, -1, "聊天开红包活动春节版已开启 ", "去查看", "task_panel_schema", "education_panel_schema", "mango25_daily_to_spring_notice", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "mango25_daily_to_spring_notice")));
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{1736784000L, 1737475200L, 1737993600L, 1738080000L, 1738252800L, 1738425600L});
        DefaultFlavorService.LIZIZ().LJJIIZ();
        LIZ = new C1FZW(c1855450yH6, c1855450yH62, new C779580UbJ(listListOf, 0L), new C1FZT(4, 3, 10, true));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(693));
    }
}
