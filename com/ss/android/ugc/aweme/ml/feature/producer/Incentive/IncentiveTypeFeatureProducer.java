package com.ss.android.ugc.aweme.ml.feature.producer.Incentive;

import X.C135X;
import X.C13BD;
import X.C13BE;
import X.C13BF;
import X.C13BG;
import X.C19948612uf;
import X.C199875132g;
import X.C595102Dq;
import X.InterfaceC594602Dl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService;
import com.ss.android.ugc.aweme.ml.infra.FeatureIncentiveConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class IncentiveTypeFeatureProducer extends C19948612uf {
    public static final IncentiveTypeFeatureProducer b = new IncentiveTypeFeatureProducer();
    public static boolean c = true;
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(372));

    public static IDyliteAssistantService LJIIJ() {
        return (IDyliteAssistantService) d.getValue();
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureIncentiveConfig fIncentiveType;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fIncentiveType = features.getFIncentiveType()) != null && c) {
            c = false;
            if (fIncentiveType.getEnable() && fIncentiveType.containSubType("incentive")) {
                C13BG c13bg = C13BG.LIZIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c13bg.getClass();
                C13BG.LIZJ = jCurrentTimeMillis;
                C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.13BC
                    public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"luckybag_assistant_show", "luckybag_assistant_click", "luckybag_assistant_close", "dylite_assistant_dismiss"});
                    public static final Set<String> c = SetsKt__SetsKt.setOf((Object[]) new String[]{"big_red_packet_show", "big_red_packet_click", "close_big_packet"});
                    public static final Set<String> d = SetsKt__SetsKt.setOf((Object[]) new String[]{"long_sign_in_pop_show", "long_sign_in_pop_click"});

                    @Override // X.InterfaceC594602Dl
                    public final Set<String> LIZ() {
                        return SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set) b, (Iterable) c), (Iterable) d);
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // X.InterfaceC594602Dl
                    public final void LIZIZ(String event, C19948512ue params) {
                        Object objLIZIZ;
                        C13BD c13bd;
                        C13BD c13bd2;
                        C13BD c13bd3;
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (b.contains(event)) {
                            if (!Intrinsics.areEqual(event, "dylite_assistant_dismiss")) {
                                objLIZIZ = params.LIZIZ("log_id");
                                if (objLIZIZ == null) {
                                    return;
                                }
                            } else {
                                objLIZIZ = "";
                            }
                            String logId = objLIZIZ.toString();
                            switch (event.hashCode()) {
                                case -2112333907:
                                    if (event.equals("dylite_assistant_dismiss")) {
                                        C13BH c13bh = C13BD.LIZIZ;
                                        String first = C13BD.LIZLLL.getFirst();
                                        if (first != null && (c13bd3 = C13BD.LIZJ.get(first)) != null && c13bd3.LIZLLL("is_click") == null) {
                                            c13bd3.LJI("is_dismiss", 1, false);
                                        }
                                        C13BG.LIZIZ.LIZ("assistant_dismiss", 1, false);
                                        break;
                                    }
                                    break;
                                case -1496101443:
                                    if (event.equals("luckybag_assistant_show")) {
                                        Intrinsics.checkNotNullParameter(C13BD.LIZIZ, "<this>");
                                        Intrinsics.checkNotNullParameter(logId, "logId");
                                        ConcurrentHashMap<String, C13BD> concurrentHashMap = C13BD.LIZJ;
                                        C13BD c13bd4 = concurrentHashMap.get(logId);
                                        if (c13bd4 == null) {
                                            c13bd4 = new C13BD(logId);
                                            concurrentHashMap.put(logId, c13bd4);
                                        }
                                        c13bd4.LJFF(params.LJIIIZ("position"), "position");
                                        c13bd4.LJFF(params.LJIIIZ("type"), "type");
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        C13BG c13bg2 = C13BG.LIZIZ;
                                        c13bg2.getClass();
                                        c13bd4.LJI("enter_foreground_time_gap", Long.valueOf(jCurrentTimeMillis2 - C13BG.LIZJ), false);
                                        c13bd4.LJI("show_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                                        C13BD.LIZLLL.push(logId);
                                        c13bg2.LIZ("assistant_show", 1, false);
                                        break;
                                    }
                                    break;
                                case 850832072:
                                    if (event.equals("luckybag_assistant_click")) {
                                        C13BH c13bh2 = C13BD.LIZIZ;
                                        if (logId != null && (c13bd2 = C13BD.LIZJ.get(logId)) != null) {
                                            c13bd2.LJI("is_click", 1, false);
                                            c13bd2.LJI("click_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                                        }
                                        C13BG.LIZIZ.LIZ("assistant_click", 1, false);
                                        break;
                                    }
                                    break;
                                case 850838328:
                                    if (event.equals("luckybag_assistant_close")) {
                                        C13BH c13bh3 = C13BD.LIZIZ;
                                        if (logId != null && (c13bd = C13BD.LIZJ.get(logId)) != null) {
                                            c13bd.LJI("close_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                                        }
                                        C13BG.LIZIZ.LIZ("assistant_close", 1, false);
                                        break;
                                    }
                                    break;
                            }
                            return;
                        }
                        if (c.contains(event)) {
                            Object objLIZIZ2 = params.LIZIZ("task_id");
                            if (objLIZIZ2 == null) {
                                return;
                            }
                            String taskId = objLIZIZ2.toString();
                            int iHashCode = event.hashCode();
                            if (iHashCode != -2052695714) {
                                if (iHashCode != -897026969) {
                                    if (iHashCode == 131119438 && event.equals("close_big_packet")) {
                                        C13BI c13bi = C13BE.LIZIZ;
                                        Intrinsics.checkNotNullParameter(taskId, "taskId");
                                        C13BE c13be = C13BE.LIZJ.get(taskId);
                                        if (c13be != null) {
                                            c13be.LJI("close_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                                        }
                                        C13BG.LIZIZ.LIZ("big_red_packet_close", 1, false);
                                        return;
                                    }
                                    return;
                                }
                                if (!event.equals("big_red_packet_show")) {
                                    return;
                                }
                                Intrinsics.checkNotNullParameter(C13BE.LIZIZ, "<this>");
                                Intrinsics.checkNotNullParameter(taskId, "taskId");
                                ConcurrentHashMap<String, C13BE> concurrentHashMap2 = C13BE.LIZJ;
                                C13BE c13be2 = concurrentHashMap2.get(taskId);
                                if (c13be2 == null) {
                                    c13be2 = new C13BE(taskId);
                                    concurrentHashMap2.put(taskId, c13be2);
                                }
                                c13be2.LJFF(taskId, "task_id");
                                c13be2.LJFF(params.LJIIIZ("red_packet_style"), "red_packet_style");
                                c13be2.LJFF(params.LJIIIZ("if_retry"), "if_retry");
                                c13be2.LJFF(params.LJIIIZ("enter_from"), "enter_from");
                                c13be2.LJFF(params.LJIIIZ("is_login"), "is_login");
                                c13be2.LJFF(params.LJIIIZ("is_k_plan"), "is_k_plan");
                                c13be2.LJFF(params.LJIIIZ("red_packet_position"), "red_packet_position");
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                C13BG c13bg3 = C13BG.LIZIZ;
                                c13bg3.getClass();
                                c13be2.LJI("enter_foreground_time_gap", Long.valueOf(jCurrentTimeMillis3 - C13BG.LIZJ), false);
                                c13be2.LJI("show_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                                C13BE.LIZLLL.push(taskId);
                                c13bg3.LIZ("big_red_packet_show", 1, false);
                                return;
                            }
                            if (!event.equals("big_red_packet_click")) {
                                return;
                            }
                            C13BI c13bi2 = C13BE.LIZIZ;
                            Intrinsics.checkNotNullParameter(taskId, "taskId");
                            C13BE c13be3 = C13BE.LIZJ.get(taskId);
                            if (c13be3 != null) {
                                c13be3.LJI("is_click", 1, false);
                                c13be3.LJI("click_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                            }
                            C13BG.LIZIZ.LIZ("big_red_packet_click", 1, false);
                            return;
                        }
                        if (d.contains(event)) {
                            if (Intrinsics.areEqual(event, "long_sign_in_pop_show")) {
                                Intrinsics.checkNotNullParameter(C13BF.LIZIZ, "<this>");
                                C13BF c13bf = new C13BF();
                                C13BF.LIZJ.addFirst(c13bf);
                                c13bf.LJFF(params.LJIIIZ("pop_cartoon"), "pop_cartoon");
                                c13bf.LJFF(params.LJIIIZ("bonus_availabledaily"), "bonus_availabledaily");
                                c13bf.LJFF(params.LJIIIZ("cash_amount"), "cash_amount");
                                c13bf.LJFF(params.LJIIIZ("sign_type"), "sign_type");
                                c13bf.LJFF(params.LJIIIZ("reward_type"), "reward_type");
                                c13bf.LJFF(params.LJIIIZ("is_sign_in"), "is_sign_in");
                                c13bf.LJFF(params.LJIIIZ("open_status"), "open_status");
                                c13bf.LJFF(params.LJIIIZ("other_coins"), "other_coins");
                                c13bf.LJFF(params.LJIIIZ("coins"), "coins");
                                c13bf.LJFF(params.LJIIIZ("button_name"), "button_name");
                                c13bf.LJFF(params.LJIIIZ("stage"), "stage");
                                c13bf.LJFF(params.LJIIIZ(Scene.SCENE_SERVICE), Scene.SCENE_SERVICE);
                                c13bf.LJFF("show", "action");
                                c13bf.LJI("show_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                                long jCurrentTimeMillis4 = System.currentTimeMillis();
                                C13BG c13bg4 = C13BG.LIZIZ;
                                c13bg4.getClass();
                                c13bf.LJI("enter_foreground_time_gap", Long.valueOf(jCurrentTimeMillis4 - C13BG.LIZJ), false);
                                c13bg4.LIZ("sign_in_show", 1, false);
                                return;
                            }
                            if (Intrinsics.areEqual(event, "long_sign_in_pop_click")) {
                                Intrinsics.checkNotNullParameter(C13BF.LIZIZ, "<this>");
                                C13BF c13bf2 = new C13BF();
                                C13BF.LIZJ.addFirst(c13bf2);
                                c13bf2.LJFF(params.LJIIIZ("bonus_availabledaily"), "bonus_availabledaily");
                                c13bf2.LJFF(params.LJIIIZ("cash_amount"), "cash_amount");
                                c13bf2.LJFF(params.LJIIIZ("sign_type"), "sign_type");
                                c13bf2.LJFF(params.LJIIIZ("reward_type"), "reward_type");
                                c13bf2.LJFF(params.LJIIIZ("is_sign_in"), "is_sign_in");
                                c13bf2.LJFF(params.LJIIIZ("open_status"), "open_status");
                                c13bf2.LJFF(params.LJIIIZ("other_coins"), "other_coins");
                                c13bf2.LJFF(params.LJIIIZ("coins"), "coins");
                                c13bf2.LJFF(params.LJIIIZ("button_name"), "button_name");
                                c13bf2.LJFF(params.LJIIIZ("stage"), "stage");
                                c13bf2.LJFF(params.LJIIIZ(Scene.SCENE_SERVICE), Scene.SCENE_SERVICE);
                                if (Intrinsics.areEqual(params.LJIIIZ("position"), "4")) {
                                    c13bf2.LJFF("close", "action");
                                    c13bf2.LJI("close_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                                    C13BG.LIZIZ.LIZ("sign_in_close", 1, false);
                                } else {
                                    c13bf2.LJFF("click", "action");
                                    c13bf2.LJI("click_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                                    C13BG.LIZIZ.LIZ("sign_in_click", 1, false);
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureIncentiveConfig fIncentiveType;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fIncentiveType = features.getFIncentiveType()) != null) {
            Map<String, Object> mapLIZLLL = inputData.LIZLLL();
            if (fIncentiveType.containSubType("incentive")) {
                int range = fIncentiveType.getRange();
                if (fIncentiveType.getEnable() && range > 0) {
                    Iterator<String> it = C13BD.LIZLLL.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    int i = range;
                    while (it.hasNext()) {
                        String next = it.next();
                        if (i < 0) {
                            break;
                        }
                        C13BD c13bd = C13BD.LIZJ.get(next);
                        if (c13bd != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("a_log_id_");
                            sb.append(i);
                            mapLIZLLL.put(StringBuilderCache.release(sb), next);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("a_show_timestamp_");
                            sb2.append(i);
                            mapLIZLLL.put(StringBuilderCache.release(sb2), c13bd.LIZLLL("show_timestamp"));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("a_position_");
                            sb3.append(i);
                            mapLIZLLL.put(StringBuilderCache.release(sb3), c13bd.LIZLLL("position"));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("a_is_dismiss_");
                            sb4.append(i);
                            mapLIZLLL.put(StringBuilderCache.release(sb4), c13bd.LIZLLL("is_dismiss"));
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("a_is_click_");
                            sb5.append(i);
                            mapLIZLLL.put(StringBuilderCache.release(sb5), c13bd.LIZLLL("is_click"));
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("a_type_");
                            sb6.append(i);
                            mapLIZLLL.put(StringBuilderCache.release(sb6), c13bd.LIZLLL("type"));
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("a_enter_foreground_time_gap_");
                            sb7.append(i);
                            mapLIZLLL.put(StringBuilderCache.release(sb7), c13bd.LIZLLL("enter_foreground_time_gap"));
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("a_close_timestamp_");
                            sb8.append(i);
                            mapLIZLLL.put(StringBuilderCache.release(sb8), c13bd.LIZLLL("close_timestamp"));
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("a_click_timestamp_");
                            sb9.append(i);
                            mapLIZLLL.put(StringBuilderCache.release(sb9), c13bd.LIZLLL("click_timestamp"));
                        }
                        i--;
                    }
                    C13BG c13bg = C13BG.LIZIZ;
                    mapLIZLLL.put("a_assistant_show_cnt", c13bg.LIZLLL("assistant_show"));
                    mapLIZLLL.put("a_assistant_click_cnt", c13bg.LIZLLL("assistant_click"));
                    mapLIZLLL.put("a_assistant_close_cnt", c13bg.LIZLLL("assistant_close"));
                    mapLIZLLL.put("a_assistant_dismiss_cnt", c13bg.LIZLLL("assistant_dismiss"));
                    Iterator<String> it2 = C13BE.LIZLLL.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    int i2 = range;
                    while (it2.hasNext()) {
                        String next2 = it2.next();
                        if (i2 < 0) {
                            break;
                        }
                        C13BE c13be = C13BE.LIZJ.get(next2);
                        if (c13be != null) {
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("brp_task_id_");
                            sb10.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb10), next2);
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("brp_red_packet_style_");
                            sb11.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb11), c13be.LIZLLL("red_packet_style"));
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("brp_is_login_");
                            sb12.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb12), c13be.LIZLLL("is_login"));
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append("brp_is_click_");
                            sb13.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb13), c13be.LIZLLL("is_click"));
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append("brp_if_retry_");
                            sb14.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb14), c13be.LIZLLL("if_retry"));
                            StringBuilder sb15 = StringBuilderCache.get();
                            sb15.append("brp_enter_from_");
                            sb15.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb15), c13be.LIZLLL("enter_from"));
                            StringBuilder sb16 = StringBuilderCache.get();
                            sb16.append("brp_enter_foreground_time_gap_");
                            sb16.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb16), c13be.LIZLLL("enter_foreground_time_gap"));
                            StringBuilder sb17 = StringBuilderCache.get();
                            sb17.append("brp_click_timestamp_");
                            sb17.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb17), c13be.LIZLLL("click_timestamp"));
                            StringBuilder sb18 = StringBuilderCache.get();
                            sb18.append("brp_show_timestamp_");
                            sb18.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb18), c13be.LIZLLL("show_timestamp"));
                            StringBuilder sb19 = StringBuilderCache.get();
                            sb19.append("brp_close_timestamp_");
                            sb19.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb19), c13be.LIZLLL("close_timestamp"));
                            StringBuilder sb20 = StringBuilderCache.get();
                            sb20.append("brp_red_packet_position_");
                            sb20.append(i2);
                            mapLIZLLL.put(StringBuilderCache.release(sb20), c13be.LIZLLL("red_packet_position"));
                        }
                        i2--;
                    }
                    C13BG c13bg2 = C13BG.LIZIZ;
                    mapLIZLLL.put("big_red_packet_show_cnt", c13bg2.LIZLLL("big_red_packet_show"));
                    mapLIZLLL.put("big_red_packet_click_cnt", c13bg2.LIZLLL("big_red_packet_click"));
                    mapLIZLLL.put("big_red_packet_close_cnt", c13bg2.LIZLLL("big_red_packet_close"));
                    Iterator<C13BF> it3 = C13BF.LIZJ.iterator();
                    while (it3.hasNext()) {
                        C13BF next3 = it3.next();
                        if (range >= 0) {
                            StringBuilder sb21 = StringBuilderCache.get();
                            sb21.append("si_is_sign_in_");
                            sb21.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb21), next3.LIZLLL("is_sign_in"));
                            StringBuilder sb22 = StringBuilderCache.get();
                            sb22.append("si_sign_type_");
                            sb22.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb22), next3.LIZLLL("sign_type"));
                            StringBuilder sb23 = StringBuilderCache.get();
                            sb23.append("si_cash_amount_");
                            sb23.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb23), next3.LIZLLL("cash_amount"));
                            StringBuilder sb24 = StringBuilderCache.get();
                            sb24.append("si_bonus_availabledaily_");
                            sb24.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb24), next3.LIZLLL("bonus_availabledaily"));
                            StringBuilder sb25 = StringBuilderCache.get();
                            sb25.append("si_reward_type_");
                            sb25.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb25), next3.LIZLLL("reward_type"));
                            StringBuilder sb26 = StringBuilderCache.get();
                            sb26.append("si_coins_");
                            sb26.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb26), next3.LIZLLL("coins"));
                            StringBuilder sb27 = StringBuilderCache.get();
                            sb27.append("si_open_status_");
                            sb27.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb27), next3.LIZLLL("open_status"));
                            StringBuilder sb28 = StringBuilderCache.get();
                            sb28.append("si_other_coins_");
                            sb28.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb28), next3.LIZLLL("other_coins"));
                            StringBuilder sb29 = StringBuilderCache.get();
                            sb29.append("si_pop_cartoon_");
                            sb29.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb29), next3.LIZLLL("pop_cartoon"));
                            StringBuilder sb30 = StringBuilderCache.get();
                            sb30.append("si_button_name_");
                            sb30.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb30), next3.LIZLLL("button_name"));
                            StringBuilder sb31 = StringBuilderCache.get();
                            sb31.append("si_stage_");
                            sb31.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb31), next3.LIZLLL("stage"));
                            StringBuilder sb32 = StringBuilderCache.get();
                            sb32.append("si_scene_");
                            sb32.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb32), next3.LIZLLL(Scene.SCENE_SERVICE));
                            StringBuilder sb33 = StringBuilderCache.get();
                            sb33.append("si_action_");
                            sb33.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb33), next3.LIZLLL("action"));
                            StringBuilder sb34 = StringBuilderCache.get();
                            sb34.append("si_show_timestamp_");
                            sb34.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb34), next3.LIZLLL("show_timestamp"));
                            StringBuilder sb35 = StringBuilderCache.get();
                            sb35.append("si_click_timestamp_");
                            sb35.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb35), next3.LIZLLL("click_timestamp"));
                            StringBuilder sb36 = StringBuilderCache.get();
                            sb36.append("si_close_timestamp_");
                            sb36.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb36), next3.LIZLLL("close_timestamp"));
                            StringBuilder sb37 = StringBuilderCache.get();
                            sb37.append("si_enter_foreground_time_gap_");
                            sb37.append(range);
                            mapLIZLLL.put(StringBuilderCache.release(sb37), next3.LIZLLL("enter_foreground_time_gap"));
                            range--;
                        }
                    }
                    C13BG c13bg3 = C13BG.LIZIZ;
                    mapLIZLLL.put("sign_in_show_cnt", c13bg3.LIZLLL("sign_in_show"));
                    mapLIZLLL.put("sign_in_click_cnt", c13bg3.LIZLLL("sign_in_click"));
                    mapLIZLLL.put("sign_in_close_cnt", c13bg3.LIZLLL("sign_in_close"));
                    mapLIZLLL.put("assistant_show_cnt", Integer.valueOf(LJIIJ().getTipsShowCounts()));
                    mapLIZLLL.put("assistant_max_show_cnt", Integer.valueOf(LJIIJ().getMaxShowCounts()));
                    mapLIZLLL.put("assistant_task_list", LJIIJ().getTaskList());
                    mapLIZLLL.put("assistant_protect_time", Integer.valueOf(LJIIJ().getProtectTime()));
                    mapLIZLLL.put("assistant_delay_seconds", Integer.valueOf(LJIIJ().getDelaySeconds()));
                    mapLIZLLL.put("assistant_request_interval", Integer.valueOf(LJIIJ().getRequestInterval()));
                } else {
                    return;
                }
            }
            if (fIncentiveType.containSubType("incentive_cnt")) {
                mapLIZLLL.put("task_page_open_cnt", Integer.valueOf(C135X.b));
                mapLIZLLL.put("task_page_close_cnt", Integer.valueOf(C135X.c));
            }
        }
    }
}
