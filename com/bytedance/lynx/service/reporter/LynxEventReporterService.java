package com.bytedance.lynx.service.reporter;

import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.service.ILynxEventReporterService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class LynxEventReporterService implements ILynxEventReporterService {
    public static final LynxEventReporterService INSTANCE = new LynxEventReporterService();
    public static LynxServiceConfig lynxServiceConfig;

    @Override // com.lynx.tasm.service.ILynxEventReporterService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxEventReporterService.CC.$default$getServiceClass(this);
    }

    public final void initialize(LynxServiceConfig lynxConfig) {
        Intrinsics.checkNotNullParameter(lynxConfig, "lynxConfig");
        lynxServiceConfig = lynxConfig;
    }

    private final JSONObject convertBooleanToInt(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof Boolean) {
                jSONObject2.put(next, ((Boolean) obj).booleanValue() ? 1 : 0);
            } else {
                jSONObject2.put(next, obj);
            }
        }
        return jSONObject2;
    }

    @Override // com.lynx.tasm.eventreport.ILynxEventReportObserver
    public void onReportEvent(String eventName, int i, Map<String, ? extends Object> props, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(props, "props");
        TraceEvent.beginSection("LynxEventReporterServiceProxy.onReportEvent");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.putAll(props);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, convertBooleanToInt(new JSONObject(linkedHashMap)), "com.bytedance.lynx.service.reporter.LynxEventReporterService", "com.bytedance.lynx.service.reporter.LynxEventReporterService", "onReportEvent", "(Ljava/lang/String;ILjava/util/Map;Ljava/util/Map;)V", "0");
        TraceEvent.endSection("LynxEventReporterServiceProxy.onReportEvent");
    }
}
