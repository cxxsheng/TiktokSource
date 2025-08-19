package com.bytedance.ies.popviewmanager;

import X.AbstractC19822712aM;
import X.C112J;
import X.C19820912a4;
import X.C502490JgS;
import X.C548940LYb;
import X.InterfaceC1271790j5i;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.MobHelper;
import com.bytedance.ies.popviewmanager.persistence.PopViewMobRepoHelper;
import com.bytedance.ies.popviewmanager.triggerbarrier.PopViewShowingManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes35.dex */
public final class MobHelper {
    public static final MobHelper LIZ = new MobHelper();
    public static final ConcurrentHashMap<String, Long> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final boolean LJ;
    public static final Lazy LJFF;
    public static final ConcurrentHashMap<String, Boolean> LJI;
    public static final ConcurrentHashMap<String, C502490JgS> LJII;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(244));
        LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS337S0000000_39.get$arr$(267));
        PopViewManager.LIZ.getClass();
        LJ = PopViewManager.LIZIZ().LJIJI;
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(243));
        LJI = new ConcurrentHashMap<>();
        LJII = new ConcurrentHashMap<>();
    }

    public static void LJIIIIZZ(final Set mobHistory, final C19820912a4 me2) {
        Intrinsics.checkNotNullParameter(mobHistory, "mobHistory");
        Intrinsics.checkNotNullParameter(me2, "me");
        PopViewManager.LIZ.getClass();
        Handler handler = PopViewManager.LIZIZ().LJI;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.12Zz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!mobHistory.contains(me2.LIZIZ)) {
                        MobHelper mobHelper = MobHelper.LIZ;
                        C19820912a4 c19820912a4 = me2;
                        mobHelper.getClass();
                        MobHelper.LJII(c19820912a4, 3);
                        mobHistory.add(me2.LIZIZ);
                    }
                }
            });
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) mobHistory;
        if (copyOnWriteArraySet.contains(me2.LIZIZ)) {
            return;
        }
        LIZ.getClass();
        LJII(me2, 3);
        copyOnWriteArraySet.add(me2.LIZIZ);
    }

    public static void LJIIIZ(final Set mobHistory, final C19820912a4 me2) {
        Intrinsics.checkNotNullParameter(mobHistory, "mobHistory");
        Intrinsics.checkNotNullParameter(me2, "me");
        PopViewManager.LIZ.getClass();
        Handler handler = PopViewManager.LIZIZ().LJI;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.12a0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!mobHistory.contains(me2.LIZIZ)) {
                        MobHelper mobHelper = MobHelper.LIZ;
                        C19820912a4 c19820912a4 = me2;
                        mobHelper.getClass();
                        MobHelper.LJII(c19820912a4, 1);
                        mobHistory.add(me2.LIZIZ);
                    }
                }
            });
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) mobHistory;
        if (copyOnWriteArraySet.contains(me2.LIZIZ)) {
            return;
        }
        LIZ.getClass();
        LJII(me2, 1);
        copyOnWriteArraySet.add(me2.LIZIZ);
    }

    public static void LJ(String triggerId, String popId) {
        Function2<String, HashMap<String, String>, Unit> function2;
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(popId, "popId");
        PopViewManager.LIZ.getClass();
        if (PopViewManager.LIZIZ().LJIILJJIL && (function2 = PopViewManager.LIZIZ().LJIILIIL) != null) {
            LIZIZ.put(popId, Long.valueOf(System.currentTimeMillis()));
            HashMap<String, String> map = new HashMap<>();
            map.put("pop_id", popId);
            map.put("trigger_id", triggerId);
            map.put("track_type", "begin");
            List listLIZ = PopViewShowingManager.LIZ(popId);
            map.put("other_show_pop_num", String.valueOf(((ArrayList) listLIZ).size()));
            if (!r4.isEmpty()) {
                map.put("other_show_pop_list", CollectionsKt___CollectionsKt.joinToString$default(listLIZ, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(19), 31, null));
            }
            function2.invoke("popview_force_task_show", map);
        }
    }

    public static void LJII(C19820912a4 c19820912a4, int i) {
        Function2<String, HashMap<String, String>, Unit> function2;
        PopViewManager.LIZ.getClass();
        HashSet<Trigger> hashSet = PopViewManager.LIZIZ().LJIILL;
        if ((hashSet != null && hashSet.contains(c19820912a4.LIZLLL)) || new SecureRandom().nextInt(20) != 1 || (function2 = PopViewManager.LIZIZ().LJIILIIL) == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("id", c19820912a4.LIZIZ);
        map.put("trigger", c19820912a4.LIZLLL.getTag());
        map.put("priority", String.valueOf(c19820912a4.LIZJ));
        map.put("denyType", String.valueOf(i));
        PopViewManagerDelegate.LIZ.getClass();
        if (c19820912a4.LJII) {
            map.put("dynamic", c19820912a4.LJIIIIZZ);
        }
        function2.invoke("popview_deny", map);
    }

    public static void LJFF(int i, String taskId, String triggerId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        PopViewManager.LIZ.getClass();
        Function2<String, HashMap<String, String>, Unit> function2 = PopViewManager.LIZIZ().LJIILIIL;
        if (function2 != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("task_id", taskId);
            map.put("trigger_id", triggerId);
            map.put("priority", String.valueOf(i));
            function2.invoke("popview_view_null", map);
        }
    }

    public static void LIZJ(C19820912a4 c19820912a4, C112J c112j, HashMap map) {
        PopViewManager.LIZ.getClass();
        List<InterfaceC1271790j5i> list = PopViewManager.LIZIZ().LJIJJ;
        if (list != null && !list.isEmpty()) {
            for (int size = list.size() - 1; -1 < size; size--) {
                Map<String, String> mapLIZIZ = list.get(size).LIZIZ(c112j, c19820912a4.LIZIZ, c19820912a4.LIZJ, c19820912a4.LIZLLL, c19820912a4.LJ);
                if (mapLIZIZ != null) {
                    for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                        if (map.containsKey(entry.getKey())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pop_");
                            sb.append(entry.getKey());
                            map.put(StringBuilderCache.release(sb), entry.getValue());
                        } else {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
        }
    }

    public static void LIZLLL(String triggerId, String popId, String type) {
        Function2<String, HashMap<String, String>, Unit> function2;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(popId, "popId");
        Intrinsics.checkNotNullParameter(type, "type");
        PopViewManager.LIZ.getClass();
        if (PopViewManager.LIZIZ().LJIILJJIL && (function2 = PopViewManager.LIZIZ().LJIILIIL) != null) {
            Long lRemove = LIZIZ.remove(popId);
            if (lRemove != null) {
                jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
            } else {
                jCurrentTimeMillis = -1;
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("pop_id", popId);
            map.put("trigger_id", triggerId);
            map.put("track_type", type);
            map.put("duration", String.valueOf(jCurrentTimeMillis));
            function2.invoke("popview_force_task_show", map);
        }
    }

    public static void LIZIZ(C19820912a4 c19820912a4, HashMap map, boolean z, ShowMobType showMobType) {
        String str;
        map.put("id", c19820912a4.LIZIZ);
        map.put("trigger", c19820912a4.LIZLLL.getTag());
        map.put("priority", String.valueOf(c19820912a4.LIZJ));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_custom", str);
        map.put("type", showMobType.getValue());
        PopViewManagerDelegate.LIZ.getClass();
        if (c19820912a4.LJII) {
            map.put("dynamic", c19820912a4.LJIIIIZZ);
        }
    }

    public static void LJIIJ(long j, Trigger trigger, AbstractC19822712aM endReason, C548940LYb c548940LYb, long j2) {
        Function2<String, HashMap<String, String>, Unit> function2;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        PopViewManager.LIZ.getClass();
        if (!PopViewManager.LIZIZ().LJIJ || (function2 = PopViewManager.LIZIZ().LJIILIIL) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MobHelper$mobTriggerEnd$1$1(trigger.getTag(), endReason, System.currentTimeMillis() - j, j2, c548940LYb, function2, null), 2, null);
    }

    public static void LJI(long j, long j2, long j3, int i, int i2, int i3, int i4, C19820912a4 popViewRegistryWrapper, C112J context) {
        Intrinsics.checkNotNullParameter(popViewRegistryWrapper, "popViewRegistryWrapper");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = popViewRegistryWrapper.LIZIZ;
        if (str.length() == 0) {
            return;
        }
        PopViewManager.LIZ.getClass();
        Function2<String, HashMap<String, String>, Unit> function2 = PopViewManager.LIZIZ().LJIILIIL;
        if (function2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LIZIZ.put(str, Long.valueOf(jCurrentTimeMillis));
            LJI.put(str, Boolean.TRUE);
            HashMap<String, String> map = new HashMap<>();
            MobHelper mobHelper = LIZ;
            ShowMobType showMobType = ShowMobType.BEGIN;
            mobHelper.getClass();
            LIZIZ(popViewRegistryWrapper, map, false, showMobType);
            LIZ(jCurrentTimeMillis, j, j2, j3, i, i2, i3, i4, popViewRegistryWrapper, map);
            LIZJ(popViewRegistryWrapper, context, map);
            function2.invoke("popview_show", map);
            PopViewMobRepoHelper.LIZ.getClass();
            PopViewMobRepoHelper.LIZ(str, map);
        }
    }

    public static void LIZ(long j, long j2, long j3, long j4, int i, int i2, int i3, int i4, C19820912a4 c19820912a4, HashMap map) {
        Lazy lazy = PopViewShowingManager.LIZ;
        List listLIZ = PopViewShowingManager.LIZ(c19820912a4.LIZIZ);
        ArrayList arrayList = (ArrayList) listLIZ;
        if (!arrayList.isEmpty()) {
            map.put("other_showing_pop_nums", String.valueOf(arrayList.size()));
            map.put("other_showing_pop", CollectionsKt___CollectionsKt.joinToString$default(listLIZ, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(18), 31, null));
        }
        PopViewManager.LIZ.getClass();
        map.put("cold_launch_to_show_duration", String.valueOf(j - PopViewManager.LIZIZ().LJJIIJ));
        map.put("event_to_show_duration", String.valueOf(j - j2));
        map.put("show_excute_duration", String.valueOf(j - j3));
        if (j4 > 0) {
            map.put("since_last_pop_duration", String.valueOf(j - j4));
        } else {
            map.put("since_last_pop_duration", "0");
        }
        map.put("event_index", String.valueOf(i));
        map.put("show_index_event", String.valueOf(i2));
        map.put("show_index", String.valueOf(i3));
        map.put("execute_count", String.valueOf(i4));
    }
}
