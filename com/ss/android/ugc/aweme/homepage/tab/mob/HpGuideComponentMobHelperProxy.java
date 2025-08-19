package com.ss.android.ugc.aweme.homepage.tab.mob;

import O.O;
import X.AbstractC1022410cbU;
import X.C1022090cay;
import X.C1022110cb0;
import X.C1022170cb6;
import X.C1022180cb7;
import X.C1022190cb8;
import X.C1022200cb9;
import X.C1022210cbA;
import X.C1022610cbo;
import X.C1022620cbp;
import X.C1022630cbq;
import X.C10NL;
import X.C10NT;
import X.C1112320ewV;
import X.C1259950imc;
import X.C2248621Csz;
import X.C968730bCu;
import X.C997103oM;
import X.InterfaceC2306861FBh;
import android.app.Activity;
import android.os.SystemClock;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.tab.ab.HomepageBubbleFailMobAB;
import com.ss.android.ugc.aweme.homepage.tab.ab.HomepageRedDotHideMobAB;
import com.ss.android.ugc.aweme.homepage.tab.ab.MsgReachTrackShowTimeDetailsMobOpt;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachService;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFixMobExtraParamExp;
import com.ss.android.ugc.aweme.main.experiment.HomeRejectDefaultComponentMonitorAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class HpGuideComponentMobHelperProxy implements InterfaceC2306861FBh {
    public static final HpGuideComponentMobHelperProxy LIZ = new HpGuideComponentMobHelperProxy();
    public static final C1022610cbo LIZIZ = new C1022610cbo();
    public static final C1022610cbo LIZJ = new C1022610cbo();

    public static String LJIILL() {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        String strCurrentShowTab3;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (strCurrentShowTab3 = topTabAbility.currentShowTab(true)) != null) {
                return strCurrentShowTab3;
            }
        } else {
            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility2 != null && (strCurrentShowTab2 = bottomTabAbility2.currentShowTab()) != null) {
                return strCurrentShowTab2;
            }
        }
        return "";
    }

    @Override // X.InterfaceC2306861FBh
    public final String LJII(AbstractC1022410cbU abstractC1022410cbU) {
        Integer num;
        if (abstractC1022410cbU != null && (num = abstractC1022410cbU.LJI) != null) {
            int iIntValue = num.intValue();
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity != null && (abstractC1022410cbU instanceof C1022180cb7) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mainActivity, iIntValue) == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55")) {
                return "popover_text_red";
            }
        }
        if (abstractC1022410cbU instanceof C1022180cb7) {
            return "popover_text_default";
        }
        if (abstractC1022410cbU instanceof C1022210cbA) {
            return "popover_avatar_single";
        }
        if (abstractC1022410cbU instanceof C1022200cb9) {
            return "popover_avatar_double";
        }
        if (abstractC1022410cbU instanceof C1022190cb8) {
            return "popover_img";
        }
        if (!(abstractC1022410cbU instanceof C1022110cb0) && !(abstractC1022410cbU instanceof C1022620cbp)) {
            if (abstractC1022410cbU instanceof C10NT) {
                return "popover_icon_red";
            }
            if (abstractC1022410cbU instanceof C1022630cbq) {
                return "popover_compound";
            }
            if (abstractC1022410cbU instanceof C1112320ewV) {
                return "popover_link";
            }
            if (abstractC1022410cbU instanceof C1022170cb6) {
                return "popover_avatar_live";
            }
            if (abstractC1022410cbU instanceof C10NL) {
                return "popover_image";
            }
            if (abstractC1022410cbU instanceof C1022090cay) {
                return "popover_ecom_order";
            }
            return "popover_unknown_type";
        }
        return "popover_icon";
    }

    @Override // X.InterfaceC2306861FBh
    public final void LJ(float f, String componentId, String tabId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new HpGuideComponentMobHelperProxy$mobHomepageRedDotIntercept$1(componentId, tabId, f, "tab_show", null), 2, null);
    }

    public static void LJIIJJI(EventMapBuilder eventMapBuilder, String str, Map map) {
        if (map != null) {
            try {
                if (eventMapBuilder.builder().containsKey("biz_extra")) {
                    EnsureManager.ensureNotReachHere(str.concat(" 埋点存在 BIZ_EXTRA 字段冲突"));
                } else {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    eventMapBuilder.appendParam("biz_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.mob.HpGuideComponentMobHelperProxy", "appendBizExtra-0E7RQCE", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    @Override // X.InterfaceC2306861FBh
    public final void LIZLLL(final int i, final String str, final String str2, final String str3) {
        if (!((Boolean) HomeRejectDefaultComponentMonitorAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.01y8
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                String str4 = str;
                if (str4 == null) {
                    str4 = "";
                }
                jSONObject.put("tab_id", str4);
                jSONObject.put("type", String.valueOf(i));
                jSONObject.put("biz_id", str2);
                jSONObject.put("text", str3);
                ApmAgent.monitorEvent("home_reject_default_component", jSONObject, null, null);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC2306861FBh
    public final void LIZJ(String tabId, String interceptReason, String interceptDetailReason, String source) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(interceptReason, "interceptReason");
        Intrinsics.checkNotNullParameter(interceptDetailReason, "interceptDetailReason");
        Intrinsics.checkNotNullParameter(source, "source");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("intercept_reason", interceptReason);
        eventMapBuilderNewBuilder.appendParam("intercept_detail_reason", interceptDetailReason);
        eventMapBuilderNewBuilder.appendParam("source", source);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_bubble_intercept", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "mobHomepageBubbleIntercept", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIL(EventMapBuilder eventMapBuilder, String str, Map map, Function0 function0) {
        Map map2;
        if (map != null) {
            try {
                if (eventMapBuilder.builder().containsKey(MiPushMessage.KEY_EXTRA)) {
                    EnsureManager.ensureNotReachHere(str.concat(" 埋点存在 EXTRA 字段冲突"));
                } else {
                    JSONObject jSONObject = new JSONObject();
                    for (String str2 : IMsgReachService.l1.LJIIIIZZ()) {
                        if (map.containsKey(str2)) {
                            jSONObject.put(str2, map.get(str2));
                        }
                    }
                    for (String str3 : IMsgReachService.l1.LJIIL()) {
                        if (map.containsKey(str3)) {
                            jSONObject.put(str3, map.get(str3));
                        }
                    }
                    if (function0 != null && (map2 = (Map) function0.invoke()) != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            C2248621Csz c2248621Csz = IMsgReachService.l1;
                            if (!c2248621Csz.LJIIIIZZ().contains(entry.getKey()) && !c2248621Csz.LJIIL().contains(entry.getKey())) {
                                eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
                            } else {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    eventMapBuilder.appendParam(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.mob.HpGuideComponentMobHelperProxy", "apext9bwljw6a", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    public static void LJIILIIL(EventMapBuilder eventMapBuilder, String str, Map map, Map map2) {
        try {
            if (!eventMapBuilder.builder().containsKey(MiPushMessage.KEY_EXTRA) && !eventMapBuilder.builder().containsKey("analysis_extra")) {
                JSONObject jSONObject = new JSONObject();
                for (String str2 : IMsgReachService.l1.LJIIIIZZ()) {
                    if (map != null && map.containsKey(str2)) {
                        jSONObject.put(str2, map.get(str2));
                    }
                    if (map2 != null && map2.containsKey(str2)) {
                        jSONObject.put(str2, map2.get(str2));
                    }
                }
                eventMapBuilder.appendParam(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                JSONObject jSONObject2 = new JSONObject();
                for (String str3 : IMsgReachService.l1.LJIIL()) {
                    if (map != null && map.containsKey(str3)) {
                        jSONObject2.put(str3, map.get(str3));
                    }
                    if (map2 != null && map2.containsKey(str3)) {
                        jSONObject2.put(str3, map2.get(str3));
                    }
                }
                eventMapBuilder.appendParam("analysis_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        C2248621Csz c2248621Csz = IMsgReachService.l1;
                        if (!c2248621Csz.LJIIIIZZ().contains(entry.getKey()) && !c2248621Csz.LJIIL().contains(entry.getKey())) {
                            if (eventMapBuilder.builder().keySet().contains(entry.getKey())) {
                                new StringBuilder();
                                eventMapBuilder.appendParam(O.C("hpb_", (String) entry.getKey()), entry.getValue());
                            } else {
                                eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
                            }
                        }
                    }
                }
                if (map2 != null) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        C2248621Csz c2248621Csz2 = IMsgReachService.l1;
                        if (!c2248621Csz2.LJIIIIZZ().contains(entry2.getKey()) && !c2248621Csz2.LJIIL().contains(entry2.getKey())) {
                            if (eventMapBuilder.builder().keySet().contains(entry2.getKey())) {
                                new StringBuilder();
                                eventMapBuilder.appendParam(O.C("hpb_", (String) entry2.getKey()), entry2.getValue());
                            } else {
                                eventMapBuilder.appendParam((String) entry2.getKey(), entry2.getValue());
                            }
                        }
                    }
                }
            } else {
                EnsureManager.ensureNotReachHere(str.concat(" 埋点存在 EXTRA 或 ANALYSIS_EXTRA 字段冲突"));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.mob.HpGuideComponentMobHelperProxy", "appendReachExtra-BWLJW6A", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIILJJIL(EventMapBuilder eventMapBuilder, C1022610cbo c1022610cbo, String tabId, String str, long j) {
        long j2;
        int iIntValue;
        boolean z;
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        c1022610cbo.getClass();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C968730bCu c968730bCu = c1022610cbo.LIZIZ.get(tabId);
        long j3 = -1;
        if (c968730bCu != null) {
            j2 = j - c968730bCu.LIZJ;
        } else {
            j2 = -1;
        }
        jSONObject.put("tab_duration_since_last_show", j2);
        C968730bCu c968730bCu2 = c1022610cbo.LIZ;
        if (c968730bCu2 != null) {
            j3 = j - c968730bCu2.LIZJ;
        }
        jSONObject.put("global_duration_since_last_show", j3);
        Integer num = c1022610cbo.LIZLLL.get(tabId);
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        jSONObject.put("tab_show_index", iIntValue + 1);
        jSONObject.put("global_show_index", c1022610cbo.LIZJ + 1);
        C1259950imc c1259950imc = C997103oM.LIZ;
        int i = c1259950imc.LJJIIZ;
        if (i == 2) {
            z = true;
        } else {
            if (c1259950imc.LJIIJ("app_start_to_main_focus")) {
                i = 1;
            } else {
                i = 0;
            }
            z = false;
        }
        jSONObject.put("is_feed_ready", z);
        if (i != 1 && i != 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        jSONObject.put("is_cold_launch", z2);
        eventMapBuilder.appendParam("show_time_details", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C968730bCu c968730bCu3 = new C968730bCu(tabId, str, j);
        c1022610cbo.LIZ = c968730bCu3;
        c1022610cbo.LIZJ++;
        c1022610cbo.LIZIZ.put(c968730bCu3.LIZ, c968730bCu3);
        ConcurrentHashMap<String, Integer> concurrentHashMap = c1022610cbo.LIZLLL;
        String str2 = c968730bCu3.LIZ;
        Integer num2 = concurrentHashMap.get(str2);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        concurrentHashMap.put(str2, Integer.valueOf(iIntValue2 + 1));
    }

    @Override // X.InterfaceC2306861FBh
    public final void LJFF(long j, String tabId, String bizId, String bubbleType, String componentId, String actionType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIILL());
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("biz_id", bizId);
        eventMapBuilderNewBuilder.appendParam("bubble_type", bubbleType);
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_bubble_disappear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "mobHomepageBubbleDisappear", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "0");
    }

    @Override // X.InterfaceC2306861FBh
    public final void LJI(String tabId, String bizId, String bubbleType, String componentId, String failType, String str) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(failType, "failType");
        Lazy lazy = HomepageBubbleFailMobAB.LIZ;
        if (((Boolean) HomepageBubbleFailMobAB.LIZ.getValue()).booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new HpGuideComponentMobHelperProxy$mobHomepageBubbleShowFail$1(tabId, bizId, bubbleType, componentId, failType, str, null), 2, null);
        }
    }

    @Override // X.InterfaceC2306861FBh
    public final void LIZ(long j, String enterFrom, String tabId, String bizId, String clickType, String componentId, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("biz_id", bizId);
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        eventMapBuilderNewBuilder.appendParam("biz_sub_id", str);
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        eventMapBuilderNewBuilder.appendParam("last_caption_time", SystemClock.elapsedRealtime() - j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_foreignization_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "mobNavigationForeignizationClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC2306861FBh
    public final void LJIIIIZZ(long j, String tabId, int i, String str, String dotType, String componentId, String actionType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (((Boolean) HomepageRedDotHideMobAB.LIZ.getValue()).booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new HpGuideComponentMobHelperProxy$mobHomepageRedDotHide$1(tabId, str, dotType, componentId, actionType, j, i, null), 2, null);
        }
    }

    @Override // X.InterfaceC2306861FBh
    public final void LJIIIZ(String tabId, String bizId, String foreignizationType, String componentId, String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(foreignizationType, "foreignizationType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = LJIILL();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("biz_id", bizId);
        eventMapBuilderNewBuilder.appendParam("foreignization_type", foreignizationType);
        eventMapBuilderNewBuilder.appendParam("biz_sub_id", str2);
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        if (map != null && !map.isEmpty()) {
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            for (Map.Entry entry : map.entrySet()) {
                Intrinsics.checkNotNull(mapBuilder);
                if (mapBuilder.containsKey(entry.getKey())) {
                    eventMapBuilderNewBuilder.appendParam(O.C("hpb_", (String) entry.getKey()), entry.getValue());
                } else {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_foreignization_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "mobHomepageForeignizationShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC2306861FBh
    public final void LIZIZ(String tabId, String bizId, String bubbleType, String componentId, Map<String, ? extends Object> map, Function0<? extends Map<String, ? extends Object>> function0, Map<String, ? extends Object> map2) {
        Map<String, ? extends Object> mapInvoke;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIILL());
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("biz_id", bizId);
        eventMapBuilderNewBuilder.appendParam("bubble_type", bubbleType);
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        eventMapBuilderNewBuilder.appendParam("cold_time_consuming", jCurrentTimeMillis - C997103oM.LIZ.LJIIIIZZ);
        if (((Boolean) MsgReachFixMobExtraParamExp.LIZ.getValue()).booleanValue()) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            if (function0 != null) {
                mapInvoke = function0.invoke();
            } else {
                mapInvoke = null;
            }
            LJIILIIL(eventMapBuilderNewBuilder, "mobHomepageBubbleShow", map, mapInvoke);
        } else {
            if (map != null && !map.isEmpty()) {
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    C2248621Csz c2248621Csz = IMsgReachService.l1;
                    if (!c2248621Csz.LJIIIIZZ().contains(entry.getKey()) && !c2248621Csz.LJIIL().contains(entry.getKey())) {
                        Intrinsics.checkNotNull(mapBuilder);
                        if (mapBuilder.containsKey(entry.getKey())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("hpb_");
                            sb.append(entry.getKey());
                            eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb), entry.getValue());
                        } else {
                            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJIIL(eventMapBuilderNewBuilder, "mobHomepageBubbleShow", map, function0);
        }
        LJIIJJI(eventMapBuilderNewBuilder, "mobHomepageBubbleShow", map2);
        if (((Boolean) MsgReachTrackShowTimeDetailsMobOpt.LIZ.getValue()).booleanValue()) {
            LJIILJJIL(eventMapBuilderNewBuilder, LIZJ, tabId, componentId, jCurrentTimeMillis);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy", "mobHomepageBubbleShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Ljava/util/Map;)V", "0");
    }

    @Override // X.InterfaceC2306861FBh
    public final void LJIIJ(String tabId, String bizId, String dotType, String componentId, String dotText, String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, int i, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(dotText, "dotText");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new HpGuideComponentMobHelperProxy$mobHomepageRedDotShow$1(tabId, bizId, dotType, dotText, str, componentId, i, z, System.currentTimeMillis(), map, map2, null), 2, null);
    }
}
