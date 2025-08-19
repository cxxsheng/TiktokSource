package com.ss.android.ugc.aweme.ml.impl.user_activity;

import X.C03W1;
import X.C131T;
import X.C133Z;
import X.C19951012v3;
import X.C19968312xq;
import X.C19975512z0;
import X.C199895133a;
import X.InterfaceC19936012sd;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.user_activity.SmartUserActivityServiceImpl;
import com.ss.android.ugc.aweme.ml.infra.BlockTimeConfigItem;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartUserActivityServiceImpl extends C19968312xq {
    public static final /* synthetic */ int w = 0;
    public List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11323m;
    public int n;
    public boolean o;
    public int p;
    public int q;
    public List<Float> r;
    public List<String> s;

    /* renamed from: t, reason: collision with root package name */
    public String f11324t;
    public final C133Z u;
    public final SmartUserActivityServiceImpl$historyFeatureBuildHelper$1 v;

    public final String LJIJJ() {
        return this.f11324t;
    }

    public final boolean LJJ() {
        return this.f11323m;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.133Z] */
    public SmartUserActivityServiceImpl() {
        super("smart_user_activity_service");
        this.p = 5;
        this.q = 5;
        this.f11324t = "";
        this.u = new InterfaceC19936012sd() { // from class: X.133Z
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // X.InterfaceC19936012sd
            public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
                List<String> list;
                List<String> list2;
                List<String> list3;
                List<String> list4;
                List<String> list5;
                List<String> list6;
                Intrinsics.checkNotNullParameter(event, "event");
                String str = this.a.f11324t;
                boolean z = true;
                switch (event.hashCode()) {
                    case -1944031366:
                        if (event.equals("enter_video_shoot_page")) {
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl = this.a;
                            smartUserActivityServiceImpl.f11323m = false;
                            smartUserActivityServiceImpl.f11324t = "shoot_page";
                            break;
                        }
                        break;
                    case -1813506550:
                        if (event.equals("enter_listen_video")) {
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl2 = this.a;
                            smartUserActivityServiceImpl2.f11323m = false;
                            smartUserActivityServiceImpl2.f11324t = "listen_video";
                            break;
                        }
                        break;
                    case -1704536429:
                        if (event.equals("play_first_frame") && c19948512ue != null && (list6 = this.a.l) != null && !list6.isEmpty()) {
                            String strValueOf = String.valueOf(c19948512ue.LJIIIZ("enterType"));
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl3 = this.a;
                            List<String> list7 = smartUserActivityServiceImpl3.l;
                            if (list7 == null || !list7.contains(strValueOf)) {
                                z = false;
                            }
                            smartUserActivityServiceImpl3.f11323m = z;
                            this.a.f11324t = strValueOf;
                            break;
                        }
                        break;
                    case -1311716065:
                        if (event.equals("search_open_schema")) {
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl4 = this.a;
                            smartUserActivityServiceImpl4.f11323m = false;
                            smartUserActivityServiceImpl4.f11324t = "search_page";
                            break;
                        }
                        break;
                    case -1250378328:
                        if (event.equals("leave_personal_detail") && c19948512ue != null && (list5 = this.a.l) != null && !list5.isEmpty()) {
                            String strValueOf2 = String.valueOf(c19948512ue.LJIIIZ("previous_page"));
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl5 = this.a;
                            List<String> list8 = smartUserActivityServiceImpl5.l;
                            if (list8 == null || !list8.contains(strValueOf2)) {
                                z = false;
                            }
                            smartUserActivityServiceImpl5.f11323m = z;
                            this.a.f11324t = strValueOf2;
                            break;
                        }
                        break;
                    case -1182871609:
                        if (event.equals("bar_stay_time") && c19948512ue != null && (list4 = this.a.l) != null && !list4.isEmpty()) {
                            String strValueOf3 = String.valueOf(c19948512ue.LJIIIZ("enter_from"));
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl6 = this.a;
                            List<String> list9 = smartUserActivityServiceImpl6.l;
                            if (list9 == null || !list9.contains(strValueOf3)) {
                                z = false;
                            }
                            smartUserActivityServiceImpl6.f11323m = z;
                            this.a.f11324t = strValueOf3;
                            break;
                        }
                        break;
                    case -795864119:
                        if (event.equals("enter_personal_detail")) {
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl7 = this.a;
                            smartUserActivityServiceImpl7.f11323m = false;
                            smartUserActivityServiceImpl7.f11324t = "personal_detail";
                            break;
                        }
                        break;
                    case -346218984:
                        if (event.equals("homepage_navigation_exit") && c19948512ue != null && (list3 = this.a.l) != null && !list3.isEmpty()) {
                            String strValueOf4 = String.valueOf(c19948512ue.LJIIIZ("show_page"));
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl8 = this.a;
                            List<String> list10 = smartUserActivityServiceImpl8.l;
                            if (list10 == null || !list10.contains(strValueOf4)) {
                                z = false;
                            }
                            smartUserActivityServiceImpl8.f11323m = z;
                            this.a.f11324t = strValueOf4;
                            break;
                        }
                        break;
                    case 241086145:
                        if (event.equals("search_back_to_feed") && c19948512ue != null && (list2 = this.a.l) != null && !list2.isEmpty()) {
                            String strValueOf5 = String.valueOf(c19948512ue.LJIIIZ("enter_from"));
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl9 = this.a;
                            List<String> list11 = smartUserActivityServiceImpl9.l;
                            if (list11 == null || !list11.contains(strValueOf5)) {
                                z = false;
                            }
                            smartUserActivityServiceImpl9.f11323m = z;
                            this.a.f11324t = strValueOf5;
                            break;
                        }
                        break;
                    case 1499179894:
                        if (event.equals("livesdk_live_play")) {
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl10 = this.a;
                            smartUserActivityServiceImpl10.f11323m = false;
                            smartUserActivityServiceImpl10.f11324t = "live_play";
                            break;
                        }
                        break;
                    case 1550932427:
                        if (event.equals("enter_homepage_tab") && c19948512ue != null && (list = this.a.l) != null && !list.isEmpty()) {
                            String strValueOf6 = String.valueOf(c19948512ue.LJIIIZ("tab_id"));
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl11 = this.a;
                            List<String> list12 = smartUserActivityServiceImpl11.l;
                            if (list12 == null || !list12.contains(strValueOf6)) {
                                z = false;
                            }
                            smartUserActivityServiceImpl11.f11323m = z;
                            this.a.f11324t = strValueOf6;
                            break;
                        }
                        break;
                    case 1819117041:
                        if (event.equals("navigation_bar_click")) {
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl12 = this.a;
                            smartUserActivityServiceImpl12.f11323m = false;
                            smartUserActivityServiceImpl12.f11324t = "navigation_bar";
                            break;
                        }
                        break;
                    case 1934435656:
                        if (event.equals("bottom_bar_click")) {
                            SmartUserActivityServiceImpl smartUserActivityServiceImpl13 = this.a;
                            smartUserActivityServiceImpl13.f11323m = false;
                            smartUserActivityServiceImpl13.f11324t = "bottom_bar_page";
                            break;
                        }
                        break;
                }
                SmartUserActivityServiceImpl smartUserActivityServiceImpl14 = this.a;
                if (smartUserActivityServiceImpl14.o && !Intrinsics.areEqual(str, smartUserActivityServiceImpl14.f11324t)) {
                    SmartUserActivityServiceImpl smartUserActivityServiceImpl15 = this.a;
                    smartUserActivityServiceImpl15.v.LIZ(smartUserActivityServiceImpl15.f11324t);
                }
            }
        };
        this.v = new SmartUserActivityServiceImpl$historyFeatureBuildHelper$1(this);
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        if (!C199895133a.LIZIZ) {
            C199895133a.LIZ = (SmartUserActivityConfig) ABManager.getInstance().getValueSafely(true, "smart_user_activity_service", 31744, SmartUserActivityConfig.class, null);
            C199895133a.LIZIZ = true;
        }
        SmartUserActivityConfig smartUserActivityConfig = C199895133a.LIZ;
        if (smartUserActivityConfig == null) {
            return null;
        }
        this.l = smartUserActivityConfig.getFeedSceneList();
        this.n = smartUserActivityConfig.getActivityPathListenMode();
        this.o = smartUserActivityConfig.getEnableBuildPathFeature();
        this.r = smartUserActivityConfig.getThresholdList();
        this.s = smartUserActivityConfig.getBlockSceneList();
        if (this.o) {
            this.p = smartUserActivityConfig.getSessionFeatureRange();
            this.q = smartUserActivityConfig.getDayFeatureRange();
        }
        return smartUserActivityConfig;
    }

    public final ArrayList<JSONObject> LJIJJLI() {
        this.v.LIZIZ();
        ConcurrentLinkedDeque<ConcurrentLinkedDeque<Pair<String, Long>>> concurrentLinkedDeque = this.v.b;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.q, concurrentLinkedDeque.size());
        ArrayList<JSONObject> arrayList = new ArrayList<>();
        Iterator<ConcurrentLinkedDeque<Pair<String, Long>>> it = concurrentLinkedDeque.iterator();
        int i = 0;
        while (it.hasNext()) {
            ConcurrentLinkedDeque<Pair<String, Long>> next = it.next();
            if (i < iCoerceAtMost) {
                JSONObject jSONObject = new JSONObject();
                Intrinsics.checkNotNull(next);
                Iterator<Pair<String, Long>> it2 = next.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Pair<String, Long> next2 = it2.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scene_");
                    sb.append(i);
                    sb.append('_');
                    sb.append(i2);
                    jSONObject.put(StringBuilderCache.release(sb), next2.getFirst());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("timestamp_");
                    sb2.append(i);
                    sb2.append('_');
                    sb2.append(i2);
                    jSONObject.put(StringBuilderCache.release(sb2), next2.getSecond().longValue());
                    i2++;
                }
                arrayList.add(jSONObject);
                i++;
            }
        }
        return arrayList;
    }

    @Override // X.C19968312xq
    public final boolean LJIJ(SmartInputData extInputs) {
        List<String> list;
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
        boolean zLJIJ = super.LJIJ(extInputs);
        if (!zLJIJ && (list = this.s) != null && list.contains(this.f11324t)) {
            return true;
        }
        return zLJIJ;
    }

    public final ArrayList<Object> LJIL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentLinkedDeque<Pair<String, Long>> concurrentLinkedDeque = this.v.a;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.p, concurrentLinkedDeque.size());
        ArrayList<Object> arrayList = new ArrayList<>();
        Iterator<Pair<String, Long>> it = concurrentLinkedDeque.iterator();
        while (it.hasNext()) {
            Pair<String, Long> next = it.next();
            if (arrayList.size() < iCoerceAtMost) {
                if (Intrinsics.areEqual(type, Scene.SCENE_SERVICE)) {
                    arrayList.add(next.getFirst());
                } else if (Intrinsics.areEqual(type, "timestamp")) {
                    arrayList.add(next.getSecond());
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    @Override // X.C19968312xq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.ss.ugc.clientai.core.api.SmartInputData r11) {
        /*
            r10 = this;
            java.lang.String r0 = "extInputs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = r10.f11324t
            int r0 = r0.length()
            r9 = 0
            if (r0 != 0) goto Lbc
            java.util.List<java.lang.String> r2 = r10.l
            java.lang.String r5 = ""
            r1 = 0
            if (r2 == 0) goto L7e
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto L21
            java.lang.String r8 = r0.currentShowTab()
            if (r8 != 0) goto L22
        L21:
            r8 = r5
        L22:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L2e
            java.lang.String r7 = r0.currentShowTab()
            if (r7 != 0) goto L2f
        L2e:
            r7 = r5
        L2f:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            boolean r0 = r0.isHomeActivityTop()
            if (r0 == 0) goto Lc7
            boolean r0 = r2.contains(r8)
            if (r0 == 0) goto Lc7
            boolean r0 = r2.contains(r7)
            if (r0 == 0) goto Lc7
            java.lang.String r6 = "homepage_home"
            r4 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r6, r9, r4, r1)
            if (r0 != 0) goto Lbf
            java.lang.String r3 = "homepage_hot"
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r3, r9, r4, r1)
            if (r0 != 0) goto Lbf
            java.lang.String r2 = "homepage_hot_container"
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r2, r9, r4, r1)
            if (r0 != 0) goto Lbf
            boolean r0 = kotlin.text.StringsKt.contains$default(r8, r6, r9, r4, r1)
            if (r0 != 0) goto L6e
            boolean r0 = kotlin.text.StringsKt.contains$default(r8, r3, r9, r4, r1)
            if (r0 != 0) goto L6e
            boolean r0 = kotlin.text.StringsKt.contains$default(r8, r2, r9, r4, r1)
            if (r0 == 0) goto Lc7
        L6e:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.<init>(r0, r7)
        L75:
            java.lang.Object r0 = r1.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L7e
            r5 = r0
        L7e:
            r10.f11324t = r5
            if (r1 == 0) goto Lbd
            java.lang.Object r0 = r1.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L8c:
            r10.f11323m = r0
            boolean r0 = r10.o
            if (r0 == 0) goto La1
            java.lang.String r0 = r10.f11324t
            int r0 = r0.length()
            if (r0 <= 0) goto La1
            com.ss.android.ugc.aweme.ml.impl.user_activity.SmartUserActivityServiceImpl$historyFeatureBuildHelper$1 r1 = r10.v
            java.lang.String r0 = r10.f11324t
            r1.LIZ(r0)
        La1:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "beforeRunProcess, curScene:"
            r1.append(r0)
            java.lang.String r0 = r10.f11324t
            r1.append(r0)
            java.lang.String r0 = ".inFeedScene:"
            r1.append(r0)
            boolean r0 = r10.f11323m
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        Lbc:
            return
        Lbd:
            r0 = 0
            goto L8c
        Lbf:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.<init>(r0, r8)
            goto L75
        Lc7:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r5)
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.impl.user_activity.SmartUserActivityServiceImpl.LJIILL(com.ss.ugc.clientai.core.api.SmartInputData):void");
    }

    @Override // X.C19968312xq
    public final void LJIIZILJ(SmartSceneConfig sceneConfig, String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        if (this.n == 0) {
            C133Z c133z = this.u;
            c133z.getClass();
            MLCommonService.Companion.getClass();
            IMLCommonService iMLCommonService = C03W1.LIZ;
            iMLCommonService.addCommonEventListener("play_first_frame", c133z);
            iMLCommonService.addCommonEventListener("enter_personal_detail", c133z);
            iMLCommonService.addCommonEventListener("leave_personal_detail", c133z);
            iMLCommonService.addCommonEventListener("livesdk_live_play", c133z);
            iMLCommonService.addCommonEventListener("enter_listen_video", c133z);
            iMLCommonService.addCommonEventListener("enter_video_shoot_page", c133z);
            iMLCommonService.addCommonEventListener("bottom_bar_click", c133z);
            iMLCommonService.addCommonEventListener("bar_stay_time", c133z);
            iMLCommonService.addCommonEventListener("search_open_schema", c133z);
            iMLCommonService.addCommonEventListener("search_back_to_feed", c133z);
            iMLCommonService.addCommonEventListener("enter_homepage_tab", c133z);
            iMLCommonService.addCommonEventListener("navigation_bar_click", c133z);
            iMLCommonService.addCommonEventListener("homepage_navigation_exit", c133z);
        }
        if (this.o) {
            this.v.LIZIZ();
        }
        C131T c131tLIZ = C19951012v3.LIZ(serviceName);
        if (c131tLIZ != null) {
            this.h = c131tLIZ;
            c131tLIZ.LJIIIIZZ(sceneConfig, this);
        }
    }

    @Override // X.C19968312xq
    public final void LJIILJJIL(SmartInputData extInputs, SmartOutputData smartOutputData) {
        BlockTimeConfigItem blockTimeConfigItemLIZLLL;
        Map<String, Float> map;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
        SmartSceneConfig smartSceneConfig = this.f;
        if (smartSceneConfig != null && smartOutputData != null && smartOutputData.success()) {
            List<BlockTimeConfigItem> blockTimeList = smartSceneConfig.getBlockTimeList();
            ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = null;
            if (blockTimeList == null || (blockTimeConfigItemLIZLLL = C19975512z0.LIZLLL(blockTimeList)) == null) {
                blockTimeConfigItemLIZLLL = null;
            }
            C131T c131t = this.h;
            if (c131t != null) {
                concurrentHashMapLIZLLL = c131t.LIZLLL();
            }
            if (blockTimeConfigItemLIZLLL != null) {
                JSONObject jSONObjectExtConfigJson = blockTimeConfigItemLIZLLL.extConfigJson();
                if (jSONObjectExtConfigJson != null) {
                    smartOutputData.LIZLLL(jSONObjectExtConfigJson, "extConfig");
                    if (concurrentHashMapLIZLLL != null) {
                        concurrentHashMapLIZLLL.put("extConfig", jSONObjectExtConfigJson);
                    }
                }
                String label = blockTimeConfigItemLIZLLL.getLabel();
                if (label != null) {
                    smartOutputData.LIZLLL(label, "block_label");
                    if (concurrentHashMapLIZLLL != null) {
                        concurrentHashMapLIZLLL.put("block_label", label);
                    }
                }
            }
            List<Float> list = this.r;
            if (list != null && list.size() >= 3 && (map = smartOutputData.LIZIZ) != null) {
                int size = list.size();
                String strValueOf = "0";
                float f = 0.0f;
                for (int i = 0; i < size; i++) {
                    float fFloatValue2 = list.get(i).floatValue();
                    Float f2 = map.get(String.valueOf(i));
                    if (f2 != null) {
                        fFloatValue = f2.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    if (fFloatValue >= fFloatValue2 && fFloatValue >= f) {
                        strValueOf = String.valueOf(i);
                        f = fFloatValue;
                    }
                }
                smartOutputData.LIZ = strValueOf;
                smartOutputData.LIZJ = Float.valueOf(f);
            }
        }
    }
}
