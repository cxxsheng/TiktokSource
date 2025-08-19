package com.bytedance.timon.permission_keeper;

import X.C0WGJ;
import X.C1243460iM1;
import X.C1243490iM4;
import X.C1243510iM6;
import X.C832800Wex;
import X.C832920Wf9;
import X.C832930WfA;
import X.C833450Wg0;
import X.InterfaceC538370KxE;
import X.InterfaceC832770Weu;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.bytedance.timon.calendar.api.ICalendarLogger;
import com.bytedance.timon.calendar.impl.TimonCalendarImpl;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.manager.TimonMediaManager;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;
import com.bytedance.timon.result.timon.TimonResultManager;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class PermissionKeeperLifecycle implements ITMLifecycleService {
    public static volatile PermissionKeeperLifecycle LIZ;

    public static PermissionKeeperLifecycle LIZIZ() {
        if (LIZ == null) {
            synchronized (PermissionKeeperLifecycle.class) {
                if (LIZ == null) {
                    LIZ = new PermissionKeeperLifecycle();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "permission_keeper";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.HIGH;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        boolean z = PermissionKeeperManager.LIZ;
        if (PermissionKeeperManager.LIZ && C833450Wg0.LIZ(this)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) throws JSONException {
        Object objCreateFailure;
        boolean zLJIIIIZZ;
        boolean zLIZLLL;
        JsonObject asJsonObject;
        Set<String> setKeySet;
        int iCheckSelfPermission;
        boolean z;
        int i2;
        JsonElement jsonElement;
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("permission_keeper");
        if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("enable")) != null && !jsonElement.getAsBoolean()) {
            return;
        }
        try {
            boolean z2 = PermissionKeeperManager.LIZ;
            PermissionKeeperManager.LJIIJ = (C832930WfA) TMInjection.LIZ().fromJson((JsonElement) jsonObjectLIZ, C832930WfA.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.permission_keeper.PermissionKeeperLifecycle", "in", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg", thM1869exceptionOrNullimpl.getMessage());
            jSONObject.put("json_config", jsonObjectLIZ);
            TMDataCollector.INSTANCE.reportMonitorEvent("timon_permission_issue", null, null, jSONObject, 0, false);
        }
        C832930WfA c832930WfA = PermissionKeeperManager.LJIIJ;
        boolean zLIZ = true;
        boolean zLJFF = false;
        if (c832930WfA != null && c832930WfA.LJIIIIZZ()) {
            Lazy lazy = SceneStore.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = c832930WfA.LJIIIZ().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                Lazy lazy2 = SceneStore.LIZ;
                if (!zHasNext) {
                    break;
                }
                C832920Wf9 c832920Wf9 = (C832920Wf9) it.next();
                Iterator<Map.Entry<String, String>> it2 = c832920Wf9.LIZ().entrySet().iterator();
                while (it2.hasNext()) {
                    String key = it2.next().getKey();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c832920Wf9.LIZIZ());
                    sb.append('+');
                    sb.append(key);
                    String strRelease = StringBuilderCache.release(sb);
                    arrayList.add(strRelease);
                    if (!SceneStore.LIZIZ().contains(strRelease)) {
                        Integer num = (Integer) linkedHashMap.get(key);
                        if (num != null) {
                            iCheckSelfPermission = num.intValue();
                        } else {
                            String str2 = C0WGJ.LIZ;
                            Application application2 = TMEnv.LJ;
                            if (application2 == null) {
                                Intrinsics.throwNpe();
                            }
                            iCheckSelfPermission = application2.checkSelfPermission(key);
                        }
                        linkedHashMap.put(key, Integer.valueOf(iCheckSelfPermission));
                        if (iCheckSelfPermission == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        InterfaceC832770Weu interfaceC832770WeuLIZIZ = SceneStore.LIZIZ();
                        if (z) {
                            i2 = 0;
                        } else {
                            i2 = -1;
                        }
                        interfaceC832770WeuLIZIZ.putInt(strRelease, i2);
                    }
                }
            }
            Map<String, ?> all = SceneStore.LIZIZ().getAll();
            if (all != null && (setKeySet = all.keySet()) != null) {
                for (String str3 : setKeySet) {
                    if (!arrayList.contains(str3)) {
                        SceneStore.LIZIZ().remove(str3);
                    }
                }
            }
        }
        C832930WfA c832930WfA2 = PermissionKeeperManager.LJIIJ;
        if (c832930WfA2 != null) {
            zLJIIIIZZ = c832930WfA2.LJIIIIZZ();
        } else {
            zLJIIIIZZ = false;
        }
        C832930WfA c832930WfA3 = PermissionKeeperManager.LJIIJ;
        if (c832930WfA3 != null) {
            zLIZLLL = c832930WfA3.LIZLLL();
        } else {
            zLIZLLL = false;
        }
        PermissionKeeperManager.LIZ(application, zLJIIIIZZ, zLIZLLL);
        C832930WfA c832930WfA4 = PermissionKeeperManager.LJIIJ;
        if (c832930WfA4 != null) {
            zLJFF = c832930WfA4.LJFF();
        }
        PermissionKeeperManager.LIZIZ = zLJFF;
        C832930WfA c832930WfA5 = PermissionKeeperManager.LJIIJ;
        if (c832930WfA5 != null) {
            zLIZ = c832930WfA5.LIZ();
        }
        PermissionKeeperManager.LIZJ = zLIZ;
        TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
        C832800Wex c832800Wex = C832800Wex.LIZIZ;
        timonCalendarManager.getClass();
        c832800Wex.LJ(application);
        TimonCalendarImpl.LIZ = c832800Wex;
        timonCalendarManager.registerCalendarLogger(new ICalendarLogger() { // from class: X.0WfB
            @Override // com.bytedance.timon.calendar.api.ICalendarLogger
            public final void log(String str4, JSONObject jSONObject2, Throwable th2) {
                TMDataCollector.INSTANCE.reportAppLog(str4, jSONObject2, false, null);
            }
        });
        JsonObject jsonObject = TimonMediaManager.LIZ;
        if (jsonObjectLIZ != null) {
            asJsonObject = jsonObjectLIZ.getAsJsonObject("timon_media");
        } else {
            asJsonObject = null;
        }
        TimonMediaManager.LIZ = asJsonObject;
        TimonMediaManager.LIZJ = new InterfaceC538370KxE() { // from class: X.0WfC
            @Override // X.InterfaceC538370KxE
            public final void LIZIZ(boolean z3, TimonMedia.ExtraInfo extraInfo) {
                C538340KxB.LIZ(this, z3, extraInfo);
            }

            @Override // X.InterfaceC538370KxE
            public final void LIZ(int i3, String str4, Map map) {
                C1243490iM4.LJFF.LIZ(i3, str4, map);
            }
        };
        TimonMediaManager.LIZLLL = new PermissionKeeperLifecycle$init$4(C1243490iM4.LIZIZ());
        TimonResultManager.LIZ = AFLambdaS433S0000000_20.get$arr$(4);
    }
}
