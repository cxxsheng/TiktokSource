package com.ss.android.ugc.aweme.activitytab;

import X.C1BPH;
import X.C1BTA;
import X.C1BTG;
import X.C1FL6;
import X.C1FLI;
import X.C1FLL;
import X.C2023207pT;
import X.C2309371FKy;
import X.C409901bq;
import Y.AConsumerS137S0100000_50;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBarConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBubbleUiRes;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabLabelUiRes;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import com.ss.android.ugc.aweme.activitytab.data.ExtraInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ActivityTopicTabServiceImpl implements IActivityTopicTabService {
    public static volatile ActivityTopicTabServiceImpl LIZLLL;
    public volatile ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C1FL6> LIZIZ;
    public final HashMap<String, String> LIZJ;

    public static ActivityTopicTabServiceImpl LJJIIJ() {
        if (LIZLLL == null) {
            synchronized (ActivityTopicTabServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ActivityTopicTabServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    public static boolean LJJII() {
        if (!ComplianceServiceProvider.businessService().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return false;
        }
        return true;
    }

    public static IActivityTopicTabService LJJIII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IActivityTopicTabService.class, false);
        if (serviceFromMap != null) {
            return (IActivityTopicTabService) serviceFromMap;
        }
        return LJJIIJ();
    }

    public ActivityTopicTabServiceImpl() {
        AppMonitor.INSTANCE.getAppQuitOb().subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS932S0100000_48(this, 43), 26));
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final void LJIIJJI() {
        Set<Map.Entry<String, C1FL6>> setEntrySet = this.LIZIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            C1FL6 c1fl6 = (C1FL6) ((Map.Entry) it.next()).getValue();
            if (c1fl6 != null) {
                c1fl6.LJII();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final void LJIJ() {
        Set<Map.Entry<String, C1FL6>> setEntrySet = this.LIZIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            C1FL6 c1fl6 = (C1FL6) ((Map.Entry) it.next()).getValue();
            if (c1fl6 != null) {
                c1fl6.LJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final void LJIJJ() {
        String activityId;
        C1BTG.LIZIZ.LIZLLL("ActivityTab", "[ActivityTopicTabService]offlineActivities");
        if (!C2023207pT.LIZ()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<String, C1FL6>> setEntrySet = this.LIZIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            C1FL6 c1fl6 = (C1FL6) entry.getValue();
            if (c1fl6 != null) {
                Pair<Boolean, Long> pairLIZLLL = c1fl6.LIZLLL();
                boolean zBooleanValue = pairLIZLLL.getFirst().booleanValue();
                long jLongValue = pairLIZLLL.getSecond().longValue();
                long ddlTime = 0;
                if (jLongValue > 0 && zBooleanValue) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    arrayList.add(key);
                    Object key2 = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                    String activityTabId = (String) key2;
                    ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ();
                    if (activityTopicTabConfigLJIIIIZZ == null || (activityId = activityTopicTabConfigLJIIIIZZ.getActivityId()) == null) {
                        activityId = "";
                    }
                    ActivityTopicTabInfo activityInfo = c1fl6.getActivityInfo();
                    if (activityInfo != null) {
                        ddlTime = activityInfo.getDdlTime();
                    }
                    Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("tab_id", activityTabId);
                    eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
                    eventMapBuilderNewBuilder.appendParam("end_time", ddlTime);
                    eventMapBuilderNewBuilder.appendParam("time", jLongValue);
                    LuckyActivityStageManager.INSTANCE.getClass();
                    eventMapBuilderNewBuilder.appendParam(PrefetchConfigKt.toStringMap(LuckyActivityStageManager.LJ()));
                    C409901bq.LIZ("homepage_activity_tab_offline", eventMapBuilderNewBuilder.builder());
                }
            }
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ActivityTopicTabService]degradeActivities, array: ");
        sb.append(arrayList.size());
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        if (arrayList.size() > 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                this.LIZ.remove(next);
                C1FL6 c1fl62 = this.LIZIZ.get(next);
                if (c1fl62 != null) {
                    c1fl62.LJ();
                }
                this.LIZIZ.remove(next);
            }
            C1BPH c1bph = C1BPH.LIZJ;
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            c1bph.LIZ((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final String LJIL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZJ.get(tabId);
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final String LJJIFFI(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII()) {
            return "";
        }
        return tabId;
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final C1FLI LIZIZ(String tabId) {
        C1FL6 c1fl6;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII() || (c1fl6 = this.LIZIZ.get(tabId)) == null) {
            return null;
        }
        return c1fl6.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final C1FLL LIZJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII()) {
            return null;
        }
        C1FL6 c1fl6 = this.LIZIZ.get(tabId);
        if (!(c1fl6 instanceof C1FLL)) {
            return null;
        }
        return (C1FLL) c1fl6;
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final boolean LIZLLL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII()) {
            return false;
        }
        C1BTA c1bta = C1BTA.LIZIZ;
        if (!c1bta.LJIIJ(tabId, "homepage_home") || !c1bta.LJIILLIIL(tabId)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final void LJIJI(String tabId) {
        C1FL6 c1fl6;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (!LJJII() && (c1fl6 = this.LIZIZ.get(tabId)) != null) {
            c1fl6.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final boolean LJJI(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1FL6 c1fl6 = this.LIZIZ.get(tabId);
        if (c1fl6 != null) {
            return c1fl6.LJFF();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final ActivityTabBarConfig LJII(String tabId) {
        C1FL6 c1fl6;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII() || (c1fl6 = this.LIZIZ.get(tabId)) == null || (activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ()) == null) {
            return null;
        }
        return activityTopicTabConfigLJIIIIZZ.getTabBarUiConfig();
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final String LJIIIIZZ(String tabId) {
        C1FL6 c1fl6;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ;
        String activityId;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII() || (c1fl6 = this.LIZIZ.get(tabId)) == null || (activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ()) == null || (activityId = activityTopicTabConfigLJIIIIZZ.getActivityId()) == null) {
            return "";
        }
        return activityId;
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final List<ActivityTabBubbleUiRes> LJIIIZ(String tabId) {
        C1FL6 c1fl6;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII() || (c1fl6 = this.LIZIZ.get(tabId)) == null || (activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ()) == null) {
            return null;
        }
        return activityTopicTabConfigLJIIIIZZ.getBubbleConfig();
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final int LJIIJ(String tabId) {
        C1FL6 c1fl6;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII() || (c1fl6 = this.LIZIZ.get(tabId)) == null || (activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ()) == null) {
            return 0;
        }
        return activityTopicTabConfigLJIIIIZZ.getTopTabTheme();
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final String LJIILL(String tabId) {
        C1FL6 c1fl6;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ;
        ActivityTabBarConfig tabBarUiConfig;
        String title;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII() || (c1fl6 = this.LIZIZ.get(tabId)) == null || (activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ()) == null || (tabBarUiConfig = activityTopicTabConfigLJIIIIZZ.getTabBarUiConfig()) == null || (title = tabBarUiConfig.getTitle()) == null) {
            return "";
        }
        return title;
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final List<ActivityTabLabelUiRes> LJIILLIIL(String tabId) {
        C1FL6 c1fl6;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII() || (c1fl6 = this.LIZIZ.get(tabId)) == null || (activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ()) == null) {
            return null;
        }
        return activityTopicTabConfigLJIIIIZZ.getLabelUiConfig();
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final int LJIJJLI(String tabId) {
        C1FL6 c1fl6;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII() || (c1fl6 = this.LIZIZ.get(tabId)) == null || (activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ()) == null) {
            return 0;
        }
        return activityTopicTabConfigLJIIIIZZ.getBottomTabTheme();
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final String LIZ(String tabId) {
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LJJII()) {
            return "";
        }
        C1FL6 c1fl6 = this.LIZIZ.get(tabId);
        ExtraInfo extraInfo = null;
        if (c1fl6 == null || (activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ()) == null || activityTopicTabConfigLJIIIIZZ.getExtraInfo() == null) {
            return "";
        }
        Gson gson = GsonProvider.CC.get().getGson();
        C1FL6 c1fl62 = this.LIZIZ.get(tabId);
        if (c1fl62 != null && (activityTopicTabConfigLJIIIIZZ2 = c1fl62.LJIIIIZZ()) != null) {
            extraInfo = activityTopicTabConfigLJIIIIZZ2.getExtraInfo();
        }
        String json = GsonProtectorUtils.toJson(gson, extraInfo);
        json.toString();
        return json;
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final void LJIILIIL(List<String> list) {
        boolean z;
        C1FL6 c1fl6;
        String activityId;
        ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ActivityTopicTabService]degradeActivities, tabIds:");
        sb.append(list);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Set<Map.Entry<String, C1FL6>> setEntrySet = this.LIZIZ.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                C1FL6 c1fl62 = (C1FL6) entry.getValue();
                if (c1fl62 != null && c1fl62.LJFF() && (c1fl6 = (C1FL6) entry.getValue()) != null && c1fl6.s2()) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    arrayList.add(key);
                    Object key2 = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                    String str = (String) key2;
                    C1FL6 c1fl63 = (C1FL6) entry.getValue();
                    if (c1fl63 == null || (activityTopicTabConfigLJIIIIZZ = c1fl63.LJIIIIZZ()) == null || (activityId = activityTopicTabConfigLJIIIIZZ.getActivityId()) == null) {
                        activityId = "";
                    }
                    C2309371FKy.LJ(0, str, activityId);
                }
            }
        } else {
            if (list != null) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    C2309371FKy.LJ(1, (String) it2.next(), "");
                }
            }
            arrayList.addAll(list);
        }
        C1BTG c1btg2 = C1BTG.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[ActivityTopicTabService]degradeActivities, array: ");
        sb2.append(arrayList.size());
        c1btg2.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
        if (arrayList.size() > 0) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                this.LIZ.remove(next);
                C1FL6 c1fl64 = this.LIZIZ.get(next);
                if (c1fl64 != null) {
                    c1fl64.LJ();
                }
                this.LIZIZ.remove(next);
            }
            C1BPH c1bph = C1BPH.LIZJ;
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            c1bph.LIZ((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final void LJ(String tabId, String str) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZJ.put(tabId, str);
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final boolean LJFF(String activityId, String cid) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (LJJII()) {
            return false;
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityTopicTabServicebubbleHasShown: ");
        sb.append(activityId);
        sb.append(", ");
        sb.append(cid);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        Lazy lazy = ActivityTopicTabDataManager.LIZ;
        Keva keva = (Keva) ActivityTopicTabDataManager.LIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bubble_");
        sb2.append(activityId);
        sb2.append('_');
        sb2.append(cid);
        return keva.getBoolean(StringBuilderCache.release(sb2), false);
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final void LJIILJJIL(String activityId, String cid) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(cid, "cid");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ActivityTopicTabService]setBubbleHasShown: ");
        sb.append(activityId);
        sb.append(", ");
        sb.append(cid);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        Lazy lazy = ActivityTopicTabDataManager.LIZ;
        Keva keva = (Keva) ActivityTopicTabDataManager.LIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bubble_");
        sb2.append(activityId);
        sb2.append('_');
        sb2.append(cid);
        keva.storeBoolean(StringBuilderCache.release(sb2), true);
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final boolean LJIIZILJ(long j, String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        if (LJJII()) {
            return false;
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityTopicTabServicelabelHasShown: ");
        sb.append(activityId);
        sb.append(", ");
        sb.append(j);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        Lazy lazy = ActivityTopicTabDataManager.LIZ;
        Keva keva = (Keva) ActivityTopicTabDataManager.LIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("label_");
        sb2.append(activityId);
        sb2.append('_');
        sb2.append(j);
        return keva.getBoolean(StringBuilderCache.release(sb2), false);
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final void LJJ(long j, String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ActivityTopicTabService]setLabelHasShown: ");
        sb.append(activityId);
        sb.append(", ");
        sb.append(j);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        Lazy lazy = ActivityTopicTabDataManager.LIZ;
        Keva keva = (Keva) ActivityTopicTabDataManager.LIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("label_");
        sb2.append(activityId);
        sb2.append('_');
        sb2.append(j);
        keva.storeBoolean(StringBuilderCache.release(sb2), true);
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final boolean LJI(String tabId, String tabType, ActivityTopicTabInfo activityTopicTabInfo) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return ((Boolean) LJJIIJZLJL(tabId, tabType, activityTopicTabInfo).getFirst()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService
    public final boolean LJIIL(String tabId, String tabType, ActivityTopicTabInfo activityTopicTabInfo) {
        String activityId;
        ActivityTabBarConfig tabBarUiConfig;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ActivityTopicTabService]canCreateActivityTopicTabInMultiTab, tabId: ");
        sb.append(tabId);
        sb.append(", forceUpdate: ");
        sb.append(true);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        Pair pairLJJIIJZLJL = LJJIIJZLJL(tabId, tabType, activityTopicTabInfo);
        C1FL6 c1fl6 = (C1FL6) pairLJJIIJZLJL.getSecond();
        if (((Boolean) pairLJJIIJZLJL.getFirst()).booleanValue() && c1fl6 != null) {
            String tabId2 = c1fl6.getTabId();
            C1FL6 c1fl62 = this.LIZIZ.get(tabId2);
            if (c1fl62 != null) {
                c1fl62.LJ();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ActivityTopicTabService]initTabInfo, getFromTabConfig ");
            ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ = c1fl6.LJIIIIZZ();
            String title = null;
            if (activityTopicTabConfigLJIIIIZZ != null) {
                activityId = activityTopicTabConfigLJIIIIZZ.getActivityId();
            } else {
                activityId = null;
            }
            sb2.append(activityId);
            sb2.append(' ');
            ActivityTopicTabConfig activityTopicTabConfigLJIIIIZZ2 = c1fl6.LJIIIIZZ();
            if (activityTopicTabConfigLJIIIIZZ2 != null && (tabBarUiConfig = activityTopicTabConfigLJIIIIZZ2.getTabBarUiConfig()) != null) {
                title = tabBarUiConfig.getTitle();
            }
            sb2.append(title);
            c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
            this.LIZIZ.put(tabId2, c1fl6);
            this.LIZ.put(tabId2, Boolean.TRUE);
        }
        return ((Boolean) pairLJJIIJZLJL.getFirst()).booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJJIIJZLJL(java.lang.String r9, java.lang.String r10, com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo r11) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl.LJJIIJZLJL(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo):kotlin.Pair");
    }
}
