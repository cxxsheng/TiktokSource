package com.bytedance.timon.disclosure_detection.lifecycle;

import X.AnonymousClass0390;
import X.C1243460iM1;
import X.C1243510iM6;
import X.C833450Wg0;
import X.C8378038z;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class DisclosureDetectionLifecycle implements ITMLifecycleService {
    public static volatile DisclosureDetectionLifecycle LIZ;

    public static DisclosureDetectionLifecycle LIZIZ() {
        if (LIZ == null) {
            synchronized (DisclosureDetectionLifecycle.class) {
                if (LIZ == null) {
                    LIZ = new DisclosureDetectionLifecycle();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "disclosure_detection";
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
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("disclosure_detection");
        if (jsonObjectLIZ != null) {
            JsonElement jsonElement = jsonObjectLIZ.get("enable");
            if (jsonElement != null && !jsonElement.getAsBoolean()) {
                return;
            }
            try {
                AnonymousClass0390 anonymousClass0390 = (AnonymousClass0390) TMInjection.LIZ().fromJson((JsonElement) jsonObjectLIZ, AnonymousClass0390.class);
                if (anonymousClass0390 != null) {
                    C8378038z.LIZ(anonymousClass0390);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.disclosure_detection.lif.DisclosureDetectionLifecycle", "in", "java/lang/Throwable", ProfileManager.VERSION);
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
