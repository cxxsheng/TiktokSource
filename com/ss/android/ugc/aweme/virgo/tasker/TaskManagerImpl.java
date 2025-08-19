package com.ss.android.ugc.aweme.virgo.tasker;

import X.C0JXZ;
import X.C20300514Oq;
import X.C2336741GSf;
import X.C500120Jcd;
import X.InterfaceC2336721GSd;
import X.RunnableC2336781GSj;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.poi.virgo.TaskStatusAction;
import com.ss.android.ugc.aweme.virgo.tasker.config.Stage;
import com.ss.android.ugc.aweme.virgo.tasker.utils.TaskerTrackManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TaskManagerImpl {
    public static final TaskManagerImpl LIZ = new TaskManagerImpl();
    public static final ConcurrentHashMap<String, Stage> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Stage> LIZJ = new ConcurrentHashMap<>();
    public static final List<C0JXZ> LIZLLL = new ArrayList();
    public static final C500120Jcd LJ = new C500120Jcd();
    public static C20300514Oq LJFF;
    public static boolean LJI;

    public final boolean LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C500120Jcd c500120Jcd = LJ;
        c500120Jcd.getClass();
        if (c500120Jcd.LIZ.remove(key) != null) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(InterfaceC2336721GSd task) {
        Intrinsics.checkNotNullParameter(task, "task");
        boolean zLIZJ = LIZJ(LIZIZ, task.LIZIZ().LIZ, task);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commit ");
        sb.append(task);
        sb.append(" --> commited ");
        sb.append(zLIZJ);
        TaskerTrackManager.LIZ("tasker_module", StringBuilderCache.release(sb), null);
        if (!zLIZJ) {
            return false;
        }
        ConcurrentHashMap<String, Stage> concurrentHashMap = LIZJ;
        LIZJ(concurrentHashMap, task.LJFF().LIZ, task);
        LIZJ(concurrentHashMap, task.LIZLLL().LIZ, task);
        TaskerTrackManager.LIZIZ(task, AFLambdaS349S0000000_51.get$arr$(230));
        task.LJ(TaskStatusAction.COMMIT, null);
        if ((Intrinsics.areEqual(task.LIZIZ(), LJFF) && task.sticky()) || Intrinsics.areEqual(task.LIZIZ(), C2336741GSf.LIZ)) {
            ThreadUtils.LIZJ(task.LIZ(), new RunnableC2336781GSj(task));
            return true;
        }
        return true;
    }

    public static void LIZLLL(String id) {
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<Map.Entry<String, Stage>> it = LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            Stage value = it.next().getValue();
            value.getClass();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(value.LIZ);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC2336721GSd interfaceC2336721GSd = (InterfaceC2336721GSd) it2.next();
                if (Intrinsics.areEqual(interfaceC2336721GSd.key(), id)) {
                    Stage stage = LIZIZ.get(interfaceC2336721GSd.LIZIZ().LIZ);
                    if (stage != null) {
                        zLIZIZ = stage.LIZIZ(interfaceC2336721GSd);
                    } else {
                        zLIZIZ = false;
                    }
                    ConcurrentHashMap<String, Stage> concurrentHashMap = LIZJ;
                    Stage stage2 = concurrentHashMap.get(interfaceC2336721GSd.LJFF().LIZ);
                    if (stage2 != null) {
                        stage2.LIZIZ(interfaceC2336721GSd);
                    }
                    Stage stage3 = concurrentHashMap.get(interfaceC2336721GSd.LIZLLL().LIZ);
                    if (stage3 != null) {
                        stage3.LIZIZ(interfaceC2336721GSd);
                    }
                    if (zLIZIZ) {
                        interfaceC2336721GSd.LJ(TaskStatusAction.DISCARD, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("discard_tag", "discard_by_remove_api")));
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void LIZ(String key, Function1<? super Map<String, ? extends Object>, Unit> unitCode) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(unitCode, "unitCode");
        C500120Jcd c500120Jcd = LJ;
        c500120Jcd.getClass();
        c500120Jcd.LIZ.put(key, unitCode);
    }

    public static boolean LIZJ(Map map, String str, InterfaceC2336721GSd task) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        Object stage = concurrentHashMap.get(str);
        if (stage == null) {
            stage = new Stage();
            concurrentHashMap.put(str, stage);
        }
        Stage stage2 = (Stage) stage;
        Intrinsics.checkNotNullParameter(task, "task");
        Iterator<InterfaceC2336721GSd> it = stage2.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC2336721GSd next = it.next();
            if (Intrinsics.areEqual(next.key(), task.key())) {
                if (next != null) {
                    return false;
                }
            }
        }
        return stage2.LIZ.add(task);
    }
}
