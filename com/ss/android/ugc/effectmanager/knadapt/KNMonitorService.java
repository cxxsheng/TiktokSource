package com.ss.android.ugc.effectmanager.knadapt;

import X.InterfaceC965670b7y;
import com.ss.android.ugc.effectmanager.common.listener.IMonitorService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class KNMonitorService implements InterfaceC965670b7y {
    public final IMonitorService iMonitorService;

    public KNMonitorService(IMonitorService iMonitorService) {
        Intrinsics.checkNotNullParameter(iMonitorService, "iMonitorService");
        this.iMonitorService = iMonitorService;
    }

    @Override // X.InterfaceC965670b7y
    public void monitorStatusRate(String serviceName, int i, Map<String, ? extends Object> logExtraMap) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(logExtraMap, "logExtraMap");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ? extends Object> entry : logExtraMap.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        this.iMonitorService.monitorStatusRate(serviceName, i, jSONObject);
    }
}
