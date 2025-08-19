package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        BaseBundle baseBundle;
        String string;
        String string2;
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Object obj = LJI().A.get("dito_argument");
        if (obj instanceof Bundle) {
            baseBundle = (BaseBundle) obj;
        } else {
            baseBundle = null;
        }
        DitoViewModel ditoViewModelLJI = LJI();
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
            CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.con.plu.bu.poi73", "grepfmet1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            obj2 = objCreateFailure;
        }
        String str = (String) obj2;
        try {
            Map linkedHashMap = (Map) ditoViewModelLJI.f7976m.fromJson(string, Map.class);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            Map linkedHashMap2 = (Map) ditoViewModelLJI.f7976m.fromJson(str, Map.class);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
            }
            ditoViewModelLJI.A.put("request_params", MapsKt__MapsKt.plus(linkedHashMap, linkedHashMap2));
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.p.poi.con.plu.bu.poi73", "pap", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl != null) {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl);
        }
    }
}
