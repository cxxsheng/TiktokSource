package com.ss.android.ugc.aweme.poidetail.container.plugin.business;

import X.C1906430zbK;
import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PoiBusinessDitoParamsPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        BaseBundle baseBundle;
        String string;
        String string2;
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Object obj = LJ().z.get("dito_argument");
        if (obj instanceof Bundle) {
            baseBundle = (BaseBundle) obj;
        } else {
            baseBundle = null;
        }
        DitoViewModel ditoViewModelLJ = LJ();
        Object obj2 = "";
        if (baseBundle == null || (string = baseBundle.getString("request_params")) == null) {
            string = "";
        }
        if (baseBundle == null || (string2 = baseBundle.getString("meta_params")) == null) {
            string2 = "{}";
        }
        try {
            objCreateFailure = new JSONObject(string2).optString("request_params", "{}");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.poi.con.plu.bu.poi73", "grepfmet1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            obj2 = objCreateFailure;
        }
        String str = (String) obj2;
        try {
            Map linkedHashMap = (Map) ditoViewModelLJ.n.fromJson(string, Map.class);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            Map linkedHashMap2 = (Map) ditoViewModelLJ.n.fromJson(str, Map.class);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
            }
            ditoViewModelLJ.z.put("request_params", MapsKt__MapsKt.plus(linkedHashMap, linkedHashMap2));
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.poi.con.plu.bu.poi73", "pap", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
        }
    }
}
