package com.bytedance.timon.douyin.reasonable_permission.lifecycleservice;

import X.C1243460iM1;
import X.C1243510iM6;
import X.C1249100iV7;
import X.C833450Wg0;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.reasonable_permission.manager.ReasonablePermissionManager;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ReasonablePermissionLifecycle implements ITMLifecycleService {
    public static volatile ReasonablePermissionLifecycle LIZ;

    public static ReasonablePermissionLifecycle LIZIZ() {
        if (LIZ == null) {
            synchronized (ReasonablePermissionLifecycle.class) {
                if (LIZ == null) {
                    LIZ = new ReasonablePermissionLifecycle();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "reasonable_permission";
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
        return C833450Wg0.LIZ(this);
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) throws JSONException {
        Object objCreateFailure;
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("reasonable_permission");
        if (jsonObjectLIZ != null) {
            JsonElement jsonElement = jsonObjectLIZ.get("enable");
            if (jsonElement != null && !jsonElement.getAsBoolean()) {
                return;
            }
            try {
                boolean z = ReasonablePermissionManager.LIZ;
                ReasonablePermissionManager.LIZIZ = (C1249100iV7) TMInjection.LIZ().fromJson((JsonElement) jsonObjectLIZ, C1249100iV7.class);
                ReasonablePermissionManager.LIZ(application);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.dou.reasonable_permission.lifecycleservice.ReasonablePermissionLifecycle", "in", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg", thM1869exceptionOrNullimpl.getMessage());
            jSONObject.put("json_config", jsonObjectLIZ);
            TMDataCollector.INSTANCE.reportMonitorEvent("timon_reasonable_permission_event", null, null, jSONObject, 0, false);
        }
    }
}
