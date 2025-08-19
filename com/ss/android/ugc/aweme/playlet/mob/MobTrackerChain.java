package com.ss.android.ugc.aweme.playlet.mob;

import X.C03O2;
import X.C1695130u6W;
import X.C1695220u6f;
import X.C1697130u9k;
import X.C1697140u9l;
import X.C1697180u9p;
import X.C1697210u9s;
import X.C1697220u9t;
import X.InterfaceC1697110u9i;
import X.InterfaceC1697150u9m;
import X.InterfaceC1697310uA2;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobExecuteInterceptor;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.exp.PlayletPerfDegradeExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.payment.service.IAAMobFilterInterceptor;
import com.ss.android.ugc.aweme.playlet.mob.interceptor.NetworkAwemeInterceptor;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS84S1000000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class MobTrackerChain {
    public static boolean LJIILIIL;
    public final String LIZ;
    public final C1697180u9p LIZIZ;
    public final InterfaceC1697150u9m LIZJ;
    public final Aweme LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Map<String, String> LJI;
    public final Map<String, String> LJII;
    public final List<C03O2> LJIIIIZZ;
    public final List<String> LJIIIZ;
    public final Object LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;

    static {
        new Companion();
    }

    /* loaded from: classes32.dex */
    public static final class MobLegoTask implements LegoTask {
        public final MobTrackerChain a;
        public final JSONObject b;
        public final Map<String, String> c;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Condition getCondition() {
            return LegoTask.CC.$default$getCondition(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ int getPriority() {
            return LegoTask.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ScheduleType getScheduleType() {
            return LegoTask.CC.$default$getScheduleType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ int getState() {
            return LegoTask.CC.$default$getState(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Worker getWorker() {
            LegoComponent.CC.$default$getWorker(this);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ String key() {
            return getClass().getSimpleName();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ ProcessType process() {
            return ProcessType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ boolean serialExecute() {
            return LegoTask.CC.$default$serialExecute(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final int targetProcess() {
            return 1;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            if (PlayletPerfDegradeExp.LIZ().LJFF()) {
                return WorkType.BACKGROUND;
            }
            return WorkType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) throws JSONException {
            String strRelease;
            JSONObject jSONObject = this.b;
            if (jSONObject != null) {
                MobTrackerChain mobTrackerChain = this.a;
                String str = mobTrackerChain.LJFF;
                for (Map.Entry entry : ((HashMap) C1697130u9k.LIZ(mobTrackerChain, false, this.c, 3)).entrySet()) {
                    if (entry.getValue() != null && entry.getKey() != null) {
                        this.b.put((String) entry.getKey(), entry.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain", "com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain$MobLegoTask", "run", "(Landroid/content/Context;)V", "0");
                return;
            }
            Map result = C1697130u9k.LIZ(this.a, false, this.c, 3);
            C1697220u9t c1697220u9t = C1697210u9s.LIZ;
            MobTrackerChain mobTrackerChain2 = this.a;
            C1697180u9p mobConfig = mobTrackerChain2.LIZIZ;
            c1697220u9t.getClass();
            Intrinsics.checkNotNullParameter(mobConfig, "mobConfig");
            Intrinsics.checkNotNullParameter(result, "result");
            List<String> list = mobConfig.LIZ;
            String strRelease2 = "";
            if (list == null) {
                strRelease = "";
            } else {
                strRelease = "";
                for (String str2 : list) {
                    if (TextUtils.isEmpty((CharSequence) ((HashMap) result).get(str2))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(str2);
                        sb.append(", ");
                        strRelease = StringBuilderCache.release(sb);
                    }
                }
            }
            if (!TextUtils.isEmpty(strRelease)) {
                C1697220u9t.LIZLLL(C1697210u9s.LIZ, mobTrackerChain2, 5, MapsKt__MapsKt.hashMapOf(TuplesKt.to("value is null", strRelease)));
            }
            C1697220u9t c1697220u9t2 = C1697210u9s.LIZ;
            MobTrackerChain mobTrackerChain3 = this.a;
            C1697180u9p mobConfig2 = mobTrackerChain3.LIZIZ;
            c1697220u9t2.getClass();
            Intrinsics.checkNotNullParameter(mobConfig2, "mobConfig");
            if (Intrinsics.areEqual(mobTrackerChain3.LIZ, "playlet")) {
                HashMap map = (HashMap) result;
                if (Intrinsics.areEqual(map.get("previous_page"), "homepage_hot")) {
                    List<String> list2 = mobConfig2.LJ;
                    if (list2 != null) {
                        for (String str3 : list2) {
                            if (TextUtils.isEmpty((CharSequence) map.get(str3))) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strRelease2);
                                sb2.append(str3);
                                sb2.append(", ");
                                strRelease2 = StringBuilderCache.release(sb2);
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strRelease2)) {
                        C1697220u9t.LIZLLL(C1697210u9s.LIZ, mobTrackerChain3, -1, MapsKt__MapsKt.hashMapOf(TuplesKt.to("force_toast", strRelease2)));
                    }
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(this.a.LJFF, (Map<String, String>) result, "com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain", "com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain$MobLegoTask", "run", "(Landroid/content/Context;)V", "0");
        }

        public MobLegoTask(MobTrackerChain chain, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            this.a = chain;
            this.b = jSONObject;
            this.c = MapsKt__MapsKt.emptyMap();
        }
    }

    public static final class Companion {
        @JvmStatic
        public static void LIZLLL(String str) {
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
            ALambdaS84S1000000_33 aLambdaS84S1000000_33 = new ALambdaS84S1000000_33(str, 4);
            InterfaceC1697110u9i interfaceC1697110u9iLJ = C1697140u9l.LJ();
            if (interfaceC1697110u9iLJ != null) {
                ConcurrentHashMap<InterfaceC1697110u9i, ConcurrentLinkedDeque<InterfaceC1697310uA2>> concurrentHashMap2 = C1697140u9l.LIZJ;
                ConcurrentLinkedDeque<InterfaceC1697310uA2> concurrentLinkedDeque = concurrentHashMap2.get(interfaceC1697110u9iLJ);
                if (concurrentLinkedDeque == null) {
                    concurrentLinkedDeque = new ConcurrentLinkedDeque<>();
                }
                if (concurrentLinkedDeque.size() > 0) {
                    concurrentLinkedDeque.peek().onUnBind();
                }
                concurrentHashMap2.put(interfaceC1697110u9iLJ, concurrentLinkedDeque);
                InterfaceC1697150u9m interfaceC1697150u9m = (InterfaceC1697150u9m) aLambdaS84S1000000_33.invoke(interfaceC1697110u9iLJ);
                if (interfaceC1697150u9m != null) {
                    interfaceC1697110u9iLJ.LJIJJ(interfaceC1697150u9m);
                    concurrentLinkedDeque.push(interfaceC1697150u9m);
                    interfaceC1697150u9m.onBind();
                    C1697220u9t c1697220u9t = C1697210u9s.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addThirdMobContext ");
                    sb.append(interfaceC1697150u9m.key());
                    String strRelease = StringBuilderCache.release(sb);
                    c1697220u9t.getClass();
                    C1697220u9t.LIZJ("MobStackTracker", strRelease);
                }
            }
        }

        @JvmStatic
        public static void LJIIIZ(String str) {
            ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque = C1697140u9l.LIZLLL;
            if (!concurrentLinkedDeque.isEmpty()) {
                InterfaceC1697150u9m interfaceC1697150u9mPeek = concurrentLinkedDeque.peek();
                InterfaceC1697150u9m interfaceC1697150u9m = null;
                if (interfaceC1697150u9mPeek != null) {
                    ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
                    if (concurrentHashMap.get(interfaceC1697150u9mPeek) != null) {
                        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque2 = concurrentHashMap.get(interfaceC1697150u9mPeek);
                        if (concurrentLinkedDeque2 != null) {
                            Iterator<InterfaceC1697150u9m> it = concurrentLinkedDeque2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                InterfaceC1697150u9m next = it.next();
                                if (Intrinsics.areEqual(next.key(), str)) {
                                    interfaceC1697150u9m = next;
                                    break;
                                }
                            }
                            InterfaceC1697150u9m interfaceC1697150u9m2 = interfaceC1697150u9m;
                            if (interfaceC1697150u9m2 != null) {
                                concurrentLinkedDeque2.remove(interfaceC1697150u9m2);
                                C1697220u9t c1697220u9t = C1697210u9s.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("removeMobContext page: ");
                                sb.append(interfaceC1697150u9m2.key());
                                String strRelease = StringBuilderCache.release(sb);
                                c1697220u9t.getClass();
                                C1697220u9t.LIZJ("MobStackTracker", strRelease);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                Iterator<InterfaceC1697150u9m> it2 = concurrentLinkedDeque.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    InterfaceC1697150u9m next2 = it2.next();
                    if (Intrinsics.areEqual(next2.key(), str)) {
                        interfaceC1697150u9m = next2;
                        break;
                    }
                }
                InterfaceC1697150u9m interfaceC1697150u9m3 = interfaceC1697150u9m;
                if (interfaceC1697150u9m3 == null) {
                    return;
                }
                C1697140u9l.LIZLLL.remove(interfaceC1697150u9m3);
                C1697220u9t c1697220u9t2 = C1697210u9s.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("removeMobContext root: ");
                sb2.append(interfaceC1697150u9m3.key());
                String strRelease2 = StringBuilderCache.release(sb2);
                c1697220u9t2.getClass();
                C1697220u9t.LIZJ("MobStackTracker", strRelease2);
            }
        }

        @JvmStatic
        public static void LJIIJ(String context) {
            InterfaceC1697150u9m interfaceC1697150u9m;
            InterfaceC1697150u9m next;
            Intrinsics.checkNotNullParameter(context, "context");
            Iterator<InterfaceC1697150u9m> it = C1697140u9l.LIZLLL.iterator();
            while (true) {
                interfaceC1697150u9m = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.key(), context)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC1697150u9m interfaceC1697150u9m2 = next;
            if (interfaceC1697150u9m2 != null) {
                ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque = C1697140u9l.LIZLLL;
                if (!concurrentLinkedDeque.isEmpty()) {
                    if (interfaceC1697150u9m2.LJIILLIIL()) {
                        Iterator<InterfaceC1697150u9m> it2 = concurrentLinkedDeque.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            InterfaceC1697150u9m next2 = it2.next();
                            if (Intrinsics.areEqual(next2, interfaceC1697150u9m2)) {
                                interfaceC1697150u9m = next2;
                                break;
                            }
                        }
                        C1697140u9l.LIZLLL.remove(interfaceC1697150u9m);
                        C1697140u9l.LIZ.remove(interfaceC1697150u9m2);
                        C1697220u9t c1697220u9t = C1697210u9s.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("removeMobContext root: ");
                        sb.append(interfaceC1697150u9m2.key());
                        String strRelease = StringBuilderCache.release(sb);
                        c1697220u9t.getClass();
                        C1697220u9t.LIZJ("MobStackTracker", strRelease);
                    } else {
                        ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
                        if (concurrentHashMap.get(interfaceC1697150u9m2) != null) {
                            ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque2 = concurrentHashMap.get(interfaceC1697150u9m2);
                            if (concurrentLinkedDeque2 != null) {
                                Iterator<InterfaceC1697150u9m> it3 = concurrentLinkedDeque2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    InterfaceC1697150u9m next3 = it3.next();
                                    if (Intrinsics.areEqual(next3, interfaceC1697150u9m2)) {
                                        if (next3 != null) {
                                            concurrentLinkedDeque2.remove(next3);
                                        }
                                    }
                                }
                            }
                        } else {
                            Iterator<InterfaceC1697150u9m> it4 = concurrentLinkedDeque.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    break;
                                }
                                InterfaceC1697150u9m next4 = it4.next();
                                if (Intrinsics.areEqual(next4, interfaceC1697150u9m2)) {
                                    if (next4 != null) {
                                        C1697140u9l.LIZLLL.remove(next4);
                                    }
                                }
                            }
                        }
                        C1697220u9t c1697220u9t2 = C1697210u9s.LIZ;
                        String str = "removeMobContext page: " + interfaceC1697150u9m2.key();
                        c1697220u9t2.getClass();
                        C1697220u9t.LIZJ("MobStackTracker", str);
                    }
                }
                interfaceC1697150u9m2.onUnBind();
                C1697220u9t c1697220u9t3 = C1697210u9s.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("removeRootContext ");
                sb2.append(context);
                String strRelease2 = StringBuilderCache.release(sb2);
                c1697220u9t3.getClass();
                C1697220u9t.LIZJ("MobStackTracker", strRelease2);
            }
        }

        @JvmStatic
        public static String LJI(String str, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
            if (interfaceC1697150u9mLJIIIIZZ != null) {
                return interfaceC1697150u9mLJIIIIZZ.getParams(key);
            }
            return null;
        }

        @JvmStatic
        public static void LJIIIIZZ(String str, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
            if (interfaceC1697150u9mLJIIIIZZ != null) {
                interfaceC1697150u9mLJIIIIZZ.LJIJJLI(key);
            }
        }

        @JvmStatic
        public static void LIZJ(String str, String str2) {
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ;
            InterfaceC1697110u9i interfaceC1697110u9iPeek;
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
            ALambdaS84S1000000_33 aLambdaS84S1000000_33 = new ALambdaS84S1000000_33(str, 3);
            if (str2.length() == 0) {
                interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LIZLLL();
            } else {
                interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str2);
            }
            if (interfaceC1697150u9mLJIIIIZZ != null) {
                ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697110u9i>> concurrentHashMap2 = C1697140u9l.LIZIZ;
                ConcurrentLinkedDeque<InterfaceC1697110u9i> concurrentLinkedDeque = concurrentHashMap2.get(interfaceC1697150u9mLJIIIIZZ);
                if (concurrentLinkedDeque == null) {
                    concurrentLinkedDeque = new ConcurrentLinkedDeque<>();
                }
                if (concurrentLinkedDeque.size() > 0 && (interfaceC1697110u9iPeek = concurrentLinkedDeque.peek()) != null) {
                    interfaceC1697110u9iPeek.onUnBind();
                }
                InterfaceC1697150u9m interfaceC1697150u9m = (InterfaceC1697150u9m) aLambdaS84S1000000_33.invoke(interfaceC1697150u9mLJIIIIZZ);
                if (interfaceC1697150u9m != null) {
                    interfaceC1697150u9mLJIIIIZZ.LJIIIIZZ();
                    concurrentHashMap2.put(interfaceC1697150u9mLJIIIIZZ, concurrentLinkedDeque);
                    concurrentLinkedDeque.push(interfaceC1697150u9m);
                    C1697220u9t c1697220u9t = C1697210u9s.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parent ");
                    sb.append(interfaceC1697150u9mLJIIIIZZ.key());
                    sb.append(" isRoot:");
                    sb.append(Boolean.valueOf(interfaceC1697150u9mLJIIIIZZ.LJIILLIIL()));
                    sb.append(" bind child ");
                    sb.append(interfaceC1697150u9m.key());
                    String strRelease = StringBuilderCache.release(sb);
                    c1697220u9t.getClass();
                    C1697220u9t.LIZJ("MobStackTracker", strRelease);
                    interfaceC1697150u9mLJIIIIZZ.LJIJJ(interfaceC1697150u9m);
                    interfaceC1697150u9m.onBind();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addSubMobContext ");
                    sb2.append(interfaceC1697150u9m.key());
                    C1697220u9t.LIZJ("MobStackTracker", StringBuilderCache.release(sb2));
                }
            }
        }

        @JvmStatic
        public static Map LJ(Aweme aweme, String str) {
            IMobInterceptor iMobInterceptorLJ;
            String aid;
            C1695220u6f c1695220u6f = new C1695220u6f(str, "net_content_map");
            c1695220u6f.LIZLLL(aweme);
            MobTrackerChain mobTrackerChainLIZIZ = c1695220u6f.LIZIZ(false, false);
            Intrinsics.checkNotNullParameter(mobTrackerChainLIZIZ, "<this>");
            Map mutableMap = MapsKt__MapsKt.toMutableMap(new C1695130u6W(mobTrackerChainLIZIZ.LIZLLL).LIZ().LIZ());
            ServiceManager.get();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMobInterceptor.class, "__network", false);
            if (serviceFromMap != null) {
                iMobInterceptorLJ = (IMobInterceptor) serviceFromMap;
            } else {
                iMobInterceptorLJ = NetworkAwemeInterceptor.LJ();
            }
            if (iMobInterceptorLJ != null && mobTrackerChainLIZIZ.LIZJ != null) {
                if (mobTrackerChainLIZIZ.LIZLLL == null && mobTrackerChainLIZIZ.LJIIJ == null) {
                    C1697220u9t c1697220u9t = C1697210u9s.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(mobTrackerChainLIZIZ.LJFF);
                    sb.append(" aweme or paymentData is null, please check");
                    String strRelease = StringBuilderCache.release(sb);
                    c1697220u9t.getClass();
                    C1697220u9t.LIZJ("MobErrorReport", strRelease);
                }
                Map<String, Object> mapLIZ = iMobInterceptorLJ.LIZ(mobTrackerChainLIZIZ.LIZJ, "", "", mobTrackerChainLIZIZ.LIZLLL, MapsKt__MapsKt.emptyMap());
                if (mapLIZ != null && !mapLIZ.isEmpty()) {
                    for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                        if (entry.getValue() != null && mutableMap != null) {
                            mutableMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                } else {
                    C1697220u9t c1697220u9t2 = C1697210u9s.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    Aweme aweme2 = mobTrackerChainLIZIZ.LIZLLL;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    sb2.append(aid);
                    sb2.append(' ');
                    sb2.append(mobTrackerChainLIZIZ.LJFF);
                    sb2.append(" net data is empty");
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c1697220u9t2.getClass();
                    C1697220u9t.LIZJ("MobErrorReport", strRelease2);
                }
            }
            return mutableMap;
        }

        @JvmStatic
        public static void LIZ(String str, String key, String str2) {
            Intrinsics.checkNotNullParameter(key, "key");
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
            if (interfaceC1697150u9mLJIIIIZZ != null) {
                interfaceC1697150u9mLJIIIIZZ.LJJ(key, str2);
            }
        }

        @JvmStatic
        public static void LIZIZ(String str, String key, String str2) {
            Intrinsics.checkNotNullParameter(key, "key");
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
            if (interfaceC1697150u9mLJIIIIZZ != null) {
                interfaceC1697150u9mLJIIIIZZ.LJIJI(key, str2);
            }
        }

        @JvmStatic
        public static void LJII(String str, EnterData enterData, Function2 createFirstAction) {
            Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
            InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
            InterfaceC1697150u9m interfaceC1697150u9m = (InterfaceC1697150u9m) createFirstAction.invoke(str, enterData);
            if (interfaceC1697150u9mLIZLLL == null) {
                C1697140u9l.LIZ(interfaceC1697150u9m);
            } else {
                interfaceC1697150u9mLIZLLL.LJFF(interfaceC1697150u9m);
                C1697140u9l.LIZ(interfaceC1697150u9m);
            }
        }

        public static Map LJFF(String str, String str2, Aweme aweme, boolean z, int i) {
            if ((i & 4) != 0) {
                aweme = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            if (str2 == null) {
                str2 = "";
            }
            C1695220u6f c1695220u6f = new C1695220u6f(str, str2);
            c1695220u6f.LIZLLL(aweme);
            return C1697130u9k.LIZ(c1695220u6f.LIZIZ(false, false), z, null, 6);
        }
    }

    public final void LIZ(JSONObject jSONObject) {
        IMobExecuteInterceptor iMobExecuteInterceptorLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMobExecuteInterceptor.class, false);
        if (serviceFromMap != null) {
            iMobExecuteInterceptorLIZLLL = (IMobExecuteInterceptor) serviceFromMap;
        } else {
            iMobExecuteInterceptorLIZLLL = IAAMobFilterInterceptor.LIZLLL();
        }
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(this.LIZ)) {
            map.put("error", "上报时没有设置场景值");
        }
        if (TextUtils.isEmpty(this.LJFF)) {
            map.put("error", "上报时没有设置上报参数名");
        }
        if (map.size() > 0) {
            C1697220u9t.LIZLLL(C1697210u9s.LIZ, this, 1, map);
        }
        MobLegoTask mobLegoTask = new MobLegoTask(this, jSONObject);
        if (this.LJIIJJI) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) mobLegoTask);
            transaction.commit();
        } else {
            if (iMobExecuteInterceptorLIZLLL != null && iMobExecuteInterceptorLIZLLL.LIZIZ(this.LIZJ, this.LJFF, mobLegoTask, this.LIZLLL)) {
                return;
            }
            Lego.Transaction transaction2 = Lego.INSTANCE.transaction();
            transaction2.add((LegoTask) mobLegoTask);
            transaction2.commit();
        }
    }

    public MobTrackerChain(String str, C1697180u9p c1697180u9p, InterfaceC1697150u9m interfaceC1697150u9m, Aweme aweme, String str2, String str3, Map map, Map map2, List list, List list2, Object obj, boolean z, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = c1697180u9p;
        this.LIZJ = interfaceC1697150u9m;
        this.LIZLLL = aweme;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = map;
        this.LJII = map2;
        this.LJIIIIZZ = list;
        this.LJIIIZ = list2;
        this.LJIIJ = obj;
        this.LJIIJJI = z;
        this.LJIIL = z2;
    }
}
