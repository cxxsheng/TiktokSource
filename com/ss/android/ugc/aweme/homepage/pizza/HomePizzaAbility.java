package com.ss.android.ugc.aweme.homepage.pizza;

import X.C1765930vwi;
import X.C1790310wa2;
import X.C1790490waK;
import X.C1790680wad;
import X.C1791600wc7;
import X.C1BTH;
import X.C1BTI;
import X.C1BTJ;
import X.C1BTK;
import X.C20199513u2;
import X.C2208631BPm;
import X.C2254751D6w;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.pizza_api.PzDomainName;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomePizzaAbility implements IHomePizzaAbility {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS309S0000000_12.get$arr$(163));
    public InterfaceC1791130wbM b;

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final ExecutorService ay0() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final InterfaceC1791130wbM getEngine() {
        if (this.b == null) {
            C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
            PzDomainName pzDomainName = PzDomainName.HomePage;
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1790490waK("app_startup_topmall", "bubble", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_mall", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("pz_bubble_homepage_mall", "bubble", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_mall", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("pz_badge_homepage_mall", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_mall", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("follow_content_update", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("pz_badge_homepage_follow", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("follow_live_text_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("follow_special_text_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("pz_badge_homepage_familiar", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_familiar", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("message_notice_number", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_notification", "bottom_bar", "top_bar"}), null, null, null), new C1790490waK("pz_badge_homepage_profile", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_profile", "bottom_bar"}), null, null, null), new C1790490waK("follow_pin_top_feed_snack_bar", "pin_top_feed_snack_bar", CollectionsKt__CollectionsJVMKt.listOf("homepage_hot"), null, null, null), new C1790490waK("pz_bubble_homepage_profile", "bubble", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_profile", "bottom_bar"}), null, null, null), new C1790490waK("pz_bubble_homepage_hot_container", "bubble", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot_container", "top_bar"}), null, null, null), new C1790490waK("familiar_new_update_number_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_familiar", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("familiar_new_message_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_familiar", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("familiar_new_message_number_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_familiar", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("mall_promotion_text_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_mall", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("profile_login_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_profile", "bottom_bar"}), null, null, null), new C1790490waK("profile_interaction_number_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_profile", "bottom_bar"}), null, null, null), new C1790490waK("groupon_mall_draw_prize_text_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_groupon", "top_bar"}), null, null, null), new C1790490waK("nearby_mall_draw_prize_text_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_nearby", "top_bar"}), null, null, null), new C1790490waK("right_search_event_gold_bubble", "bubble", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_right_search", "top_bar"}), null, null, null), new C1790490waK("right_search_routine_gold_bubble", "bubble", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_right_search", "top_bar"}), null, null, null), new C1790490waK("message_red_packet_text_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_notification", "bottom_bar"}), null, null, null), new C1790490waK("edit_panel_sort_success", "edit_panel_sort", null, null, null, null), new C1790490waK("profile_newfriends_number_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_profile", "bottom_bar"}), null, null, null), new C1790490waK("left_sidebar_customer_service_number_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_left_sidebar", "top_bar"}), null, null, null), new C1790490waK("left_sidebar_customer_service_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_left_sidebar", "top_bar"}), null, null, null), new C1790490waK("left_sidebar_notification_module_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_left_sidebar", "top_bar"}), null, null, null), new C1790490waK("left_sidebar_notification_module_number_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_left_sidebar", "top_bar"}), null, null, null), new C1790490waK("follow_pin_top_snack_bar", "pin_top_snack_bar", CollectionsKt__CollectionsJVMKt.listOf("homepage_follow"), null, null, null), new C1790490waK("mall_order_update_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_mall", "top_bar", "bottom_bar"}), null, null, null), new C1790490waK("feed_attachment_subscription_caption", "side_bar_entrance_caption", null, null, null, null), new C1790490waK("activity_formal23_red_packet_bubble", "bubble", null, null, null, null), new C1790490waK("familiar_friend_recommend_text_dot", "badge", null, null, null, null), new C1790490waK("familiar_friend_recommend_bubble", "bubble", null, null, null, null), new C1790490waK("activity_formal24_collecting_text_dot", "badge", null, null, null, null), new C1790490waK("activity_formal24_dragon_text_dot", "badge", null, null, null, null), new C1790490waK("activity_formal24_collecting_bubble", "bubble", null, null, null, null), new C1790490waK("activity_formal24_dragon_bubble", "bubble", null, null, null, null), new C1790490waK("padhot_breaking_news_bubble", "bubble", null, null, null, null), new C1790490waK("hlg_rehearsal_jk_material", "tab_lottie", null, null, null, null), new C1790490waK("hlg_rehearsal_zcsl_material", "tab_lottie", null, null, null, null), new C1790490waK("hlg_rehearsal_sjjhy_material", "tab_lottie", null, null, null, null), new C1790490waK("hlg_rehearsal_xczbj_material", "tab_lottie", null, null, null, null), new C1790490waK("hlg_rehearsal_zfhb_material", "tab_lottie", null, null, null, null), new C1790490waK("activity_formal24_blessing_bubble", "bubble", null, null, null, null), new C1790490waK("activity_formal24_blessing_dot", "badge", null, null, null, null), new C1790490waK("theater_unread_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_theater", "bottom_bar"}), null, null, null), new C1790490waK("familiar_recommend_update_dot", "badge", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_duoshan_discovery", "bottom_bar"}), null, null, null));
            listMutableListOf.addAll(LegouBizServiceDefault.LJJIJLIJ().LJI());
            c2254751D6w.LIZ(pzDomainName, new C1790310wa2(listMutableListOf, new ArrayList()));
            this.b = c2254751D6w.LJIIIZ("homepage", null);
        }
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final void Q4(InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        InterfaceC1791130wbM engine = getEngine();
        if (engine != null) {
            engine.Q4(component);
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final void fd(InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        InterfaceC1791130wbM engine = getEngine();
        if (engine != null) {
            engine.fd(component);
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final C1791600wc7 Zx(InterfaceC1790950wb4 interfaceC1790950wb4) {
        C1791600wc7 c1791600wc7LJI;
        InterfaceC1791130wbM engine = getEngine();
        if (engine == null || (c1791600wc7LJI = engine.LJI(interfaceC1790950wb4)) == null) {
            return new C1791600wc7(0, "engine null");
        }
        return c1791600wc7LJI;
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final InterfaceC1790950wb4 hd(C1790680wad config) {
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC1791130wbM engine = getEngine();
        if (engine != null) {
            return engine.hd(config);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final String U5(C20199513u2 c20199513u2) {
        if ((c20199513u2 instanceof C1BTJ) || (c20199513u2 instanceof C1BTH) || (c20199513u2 instanceof C1BTK)) {
            return "top_bar";
        }
        if (c20199513u2 instanceof C1BTI) {
            return "bottom_bar";
        }
        C2208631BPm c2208631BPm = C2208631BPm.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLocsByLocation, unknown tab location:");
        sb.append(c20199513u2);
        c2208631BPm.LIZ("HomePizzaAbility", StringBuilderCache.release(sb));
        return "unknown";
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final boolean ka(InterfaceC1790950wb4 interfaceC1790950wb4) {
        if (interfaceC1790950wb4 == null) {
            return false;
        }
        if (Intrinsics.areEqual(interfaceC1790950wb4.state(), "show")) {
            C2208631BPm c2208631BPm = C2208631BPm.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onShow repeat.\tcomponentId:");
            sb.append(interfaceC1790950wb4.id());
            c2208631BPm.LJIIIIZZ("HomePizzaAbility", StringBuilderCache.release(sb));
            return false;
        }
        InterfaceC1791130wbM engine = getEngine();
        if (engine == null) {
            return false;
        }
        return engine.ka(interfaceC1790950wb4);
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final boolean M7(InterfaceC1790950wb4 interfaceC1790950wb4) {
        if (interfaceC1790950wb4 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(interfaceC1790950wb4.state(), "none") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "added") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "consume")) {
            InterfaceC1791130wbM engine = getEngine();
            if (engine == null) {
                return false;
            }
            return engine.M7(interfaceC1790950wb4);
        }
        C2208631BPm c2208631BPm = C2208631BPm.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConsume state error:");
        sb.append(interfaceC1790950wb4.state());
        sb.append(".\tcomponentId:");
        sb.append(interfaceC1790950wb4.id());
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c2208631BPm.getClass();
            PLog.LJFF("HomePizzaAbility", strRelease);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final boolean z9(InterfaceC1790950wb4 interfaceC1790950wb4) {
        if (interfaceC1790950wb4 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(interfaceC1790950wb4.state(), "none") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "added") && !Intrinsics.areEqual(interfaceC1790950wb4.state(), "hide")) {
            InterfaceC1791130wbM engine = getEngine();
            if (engine == null) {
                return false;
            }
            return engine.z9(interfaceC1790950wb4);
        }
        C2208631BPm c2208631BPm = C2208631BPm.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHide state error:");
        sb.append(interfaceC1790950wb4.state());
        sb.append(".\tcomponentId:");
        sb.append(interfaceC1790950wb4.id());
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c2208631BPm.getClass();
            PLog.LJFF("HomePizzaAbility", strRelease);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ability.IHomePizzaAbility
    public final void jR0(InterfaceC1790950wb4 interfaceC1790950wb4, Function1<? super C1791600wc7, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1791130wbM engine = getEngine();
        if (engine != null) {
            engine.LIZLLL(interfaceC1790950wb4, new ALambdaS919S0100000_35(callback, (Function1<? super C1765930vwi, Unit>) 141));
        } else {
            callback.invoke(new C1791600wc7(0, "engine null"));
        }
    }
}
