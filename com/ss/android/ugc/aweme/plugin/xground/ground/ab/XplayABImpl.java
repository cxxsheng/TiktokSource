package com.ss.android.ugc.aweme.plugin.xground.ground.ab;

import X.AnonymousClass1278;
import X.C197410125l;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.xground.player.api.ab.XplayABService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class XplayABImpl implements XplayABService {
    public static volatile XplayABImpl LIZJ;
    public final C197410125l LIZ = new C197410125l();
    public final C197410125l LIZIZ = new C197410125l();

    public static XplayABImpl LIZJ() {
        if (LIZJ == null) {
            synchronized (XplayABImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new XplayABImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.ab.XplayABService
    public final void LIZ(String core, String sdkType, String roomId) {
        Intrinsics.checkNotNullParameter(core, "core");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ.LIZIZ(core, sdkType, roomId);
        this.LIZIZ.LIZIZ(core, sdkType, roomId);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.ab.XplayABService
    public final Map<String, Object> LIZIZ(XplayABService.ConfigType type, List<String> abList, Map<String, String> env) throws JSONException {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(abList, "abList");
        Intrinsics.checkNotNullParameter(env, "env");
        int i = AnonymousClass1278.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.LIZIZ.LIZ.clear();
                JSONArray jSONArray = new JSONArray();
                for (String str : abList) {
                    try {
                        objCreateFailure2 = new JSONObject((String) ExperimentManager.getExperimentValue(str, String.class, "", false, false));
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.xg.gro4.ab.XplayABImpl", "getMiddlewareExperimentConfig", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    JSONObject jSONObject = (JSONObject) objCreateFailure2;
                    if (jSONObject != null && this.LIZIZ.LIZ(str, env, jSONObject)) {
                        String strOptString = jSONObject.optString("middleware_module");
                        if (strOptString != null && strOptString.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("middleware_module", strOptString);
                            if (jSONObject.has("supplier_list")) {
                                jSONObject2.put("supplier_list", jSONObject.opt("supplier_list"));
                            }
                            if (jSONObject.has("supplier_sdk_type_list")) {
                                jSONObject2.put("supplier_sdk_type_list", jSONObject.opt("supplier_sdk_type_list"));
                            }
                            if (jSONObject.has("middleware_extra")) {
                                jSONObject2.put("middleware_extra", jSONObject.opt("middleware_extra"));
                            }
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
                if (jSONArray.length() > 0) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("middleware_configs", jSONArray));
                }
                return MapsKt__MapsKt.emptyMap();
            }
            throw new NoWhenBranchMatchedException();
        }
        this.LIZ.LIZ.clear();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : abList) {
            String str3 = (String) ExperimentManager.getExperimentValue(str2, String.class, "", false, false);
            try {
                objCreateFailure = new JSONObject(str3);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.plu.xg.gro4.ab.XplayABImpl", "getRtcExperimentConfig", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject3 = (JSONObject) objCreateFailure;
            if (jSONObject3 != null && this.LIZ.LIZ(str2, env, jSONObject3)) {
                linkedHashMap.put(str2, str3);
            }
        }
        return linkedHashMap;
    }
}
