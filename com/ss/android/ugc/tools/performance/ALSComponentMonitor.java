package com.ss.android.ugc.tools.performance;

import X.C0RK8;
import X.C1882840yzH;
import X.C1G59;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "废弃")
/* loaded from: classes32.dex */
public final class ALSComponentMonitor {
    public static String LIZ = "";
    public static final PublishSubject<C1882840yzH> LIZIZ;
    public static final Lazy LIZJ;

    static {
        PublishSubject<C1882840yzH> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(412));
    }

    public static void LIZ(String rootScene) {
        Intrinsics.checkNotNullParameter(rootScene, "rootScene");
        LIZ = rootScene;
        ((ConcurrentHashMap) LIZJ.getValue()).put(LIZ, new HashMap());
    }

    public static void LIZIZ(String rootScene) {
        int size;
        Object objCreateFailure;
        long j;
        Intrinsics.checkNotNullParameter(rootScene, "rootScene");
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Scene.SCENE_SERVICE, rootScene);
            Lazy lazy = LIZJ;
            HashMap map = (HashMap) ((ConcurrentHashMap) lazy.getValue()).get(rootScene);
            if (map != null) {
                size = map.size();
            } else {
                size = 0;
            }
            jSONObject2.put("count", size);
            HashMap map2 = (HashMap) ((ConcurrentHashMap) lazy.getValue()).get(rootScene);
            if (map2 != null) {
                long j2 = 0;
                for (Map.Entry entry : map2.entrySet()) {
                    if (((C1882840yzH) entry.getValue()).LIZIZ >= 0) {
                        j = ((C1882840yzH) entry.getValue()).LIZIZ + 0;
                    } else {
                        j = 0;
                    }
                    if (((C1882840yzH) entry.getValue()).LIZJ >= 0) {
                        j += ((C1882840yzH) entry.getValue()).LIZJ;
                    }
                    if (((C1882840yzH) entry.getValue()).LIZLLL >= 0) {
                        j += ((C1882840yzH) entry.getValue()).LIZLLL;
                    }
                    if (((C1882840yzH) entry.getValue()).LJ >= 0) {
                        j += ((C1882840yzH) entry.getValue()).LJ;
                    }
                    if (j > 0) {
                        j2 += j;
                        jSONObject.put((String) entry.getKey(), j);
                    }
                }
                if (j2 > 0) {
                    jSONObject2.put("total", j2);
                    String str = "als_component_monitor_time_" + rootScene;
                    if (str != null) {
                        try {
                            TerminalMonitor.monitorDuration(str, new JSONObject().put("duration", 0), new JSONObject());
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.t.pe.als1", "osto", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                    C1G59.LJIILJJIL(C0RK8.LIZIZ, "ALSComponentMonitor", "category:" + jSONObject2 + ", metric:" + jSONObject);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.pe.als1", "osto", "java/lang/Exception", ProfileManager.VERSION);
        }
        ((ConcurrentHashMap) LIZJ.getValue()).remove(rootScene);
    }
}
