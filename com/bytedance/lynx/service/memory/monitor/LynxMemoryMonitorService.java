package com.bytedance.lynx.service.memory.monitor;

import X.InterfaceC1893640zGh;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.lynx.service.memory.monitor.LynxMemoryMonitorService;
import com.lynx.devtoolwrapper.MemoryListener;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.service.ILynxMemoryMonitorService;
import com.lynx.tasm.service.LynxMemoryInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class LynxMemoryMonitorService implements ILynxMemoryMonitorService {
    public static final LynxMemoryMonitorService INSTANCE = new LynxMemoryMonitorService();
    public static final List<InterfaceC1893640zGh> reportTargetHandlers = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1893640zGh[]{new InterfaceC1893640zGh() { // from class: X.0zGe
        @Override // X.InterfaceC1893640zGh
        public final boolean LIZIZ() {
            return MemoryListener.getInstance().hasAvailableReporter();
        }

        @Override // X.InterfaceC1893640zGh
        public final JSONObject LIZJ(LynxMemoryInfo data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return LynxMemoryMonitorService.INSTANCE.formatDataForDevtool(data);
        }

        @Override // X.InterfaceC1893640zGh
        public final void LIZ(JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Iterator<MemoryListener.MemoryReporter> it = MemoryListener.getInstance().LIZ.iterator();
            while (it.hasNext()) {
                it.next().uploadImageInfo(data);
            }
        }
    }, new InterfaceC1893640zGh() { // from class: X.0zGg
        @Override // X.InterfaceC1893640zGh
        public final boolean LIZIZ() {
            return LynxEnv.inst().enableImageMemoryReport();
        }

        @Override // X.InterfaceC1893640zGh
        public final JSONObject LIZJ(LynxMemoryInfo data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return LynxMemoryMonitorService.INSTANCE.formatDataForAppLog(data);
        }

        @Override // X.InterfaceC1893640zGh
        public final void LIZ(JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("lynx_allocate_memory", data, "com.bytedance.lynx.service.memory.monitor.LynxMemoryMonitorService", "com.bytedance.lynx.service.memory.monitor.LynxMemoryMonitorService$reportTargetHandlers$2", "reportData", "(Lorg/json/JSONObject;)V", "0");
        }
    }});

    @Override // com.lynx.tasm.service.ILynxMemoryMonitorService
    public void dumpMemoryAllocationReport(boolean z, JSONObject jSONObject) {
    }

    @Override // com.lynx.tasm.service.ILynxMemoryMonitorService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxMemoryMonitorService.CC.$default$getServiceClass(this);
    }

    @Override // com.lynx.tasm.service.ILynxMemoryMonitorService
    public void startTrackMemoryAllocation(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
    }

    public final JSONObject formatDataForAppLog(LynxMemoryInfo lynxMemoryInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        innerFormatData(lynxMemoryInfo, jSONObject, jSONObject2, new JSONObject(), new JSONObject());
        jSONObject.put("image_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        jSONObject.put("res_url", lynxMemoryInfo.getResourceURL());
        jSONObject.put("memory_cost", Float.valueOf(lynxMemoryInfo.getMemoryCost()));
        return jSONObject;
    }

    @Override // com.lynx.tasm.service.ILynxMemoryMonitorService
    public void reportMemoryUsage(LynxMemoryInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        for (InterfaceC1893640zGh interfaceC1893640zGh : reportTargetHandlers) {
            if (interfaceC1893640zGh.LIZIZ()) {
                interfaceC1893640zGh.LIZ(interfaceC1893640zGh.LIZJ(data));
            }
        }
    }

    public final JSONObject formatDataForDevtool(LynxMemoryInfo lynxMemoryInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        innerFormatData(lynxMemoryInfo, jSONObject, jSONObject2, jSONObject3, jSONObject4);
        jSONObject.put("image_info", jSONObject2);
        jSONObject.put("metric", jSONObject3);
        jSONObject.put("timeMetrics", jSONObject4);
        jSONObject.put("res_url", lynxMemoryInfo.getResourceURL());
        jSONObject.put("image_url", lynxMemoryInfo.getResourceURL());
        jSONObject.put("memoryCost", Float.valueOf(lynxMemoryInfo.getMemoryCost()));
        jSONObject.put("is_memory", false);
        return jSONObject;
    }

    private final void innerFormatData(LynxMemoryInfo lynxMemoryInfo, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) throws JSONException {
        jSONObject.put("type", lynxMemoryInfo.getType());
        if (lynxMemoryInfo.getSessionId() != null) {
            jSONObject.put("session_id", lynxMemoryInfo.getSessionId());
        }
        jSONObject.put("timestamp", String.valueOf(lynxMemoryInfo.getFinishTimeStamp()));
        if (lynxMemoryInfo.getPhase() != null) {
            jSONObject.put("phase", lynxMemoryInfo.getPhase());
        }
        if (lynxMemoryInfo.getTemplateURL() != null) {
            jSONObject.put("template_url", lynxMemoryInfo.getTemplateURL());
            jSONObject3.put("url", lynxMemoryInfo.getTemplateURL());
        }
        jSONObject2.put("image_url", lynxMemoryInfo.getResourceURL());
        jSONObject2.put("memoryCost", lynxMemoryInfo.getMemoryCost());
        long viewWidth = lynxMemoryInfo.getViewWidth();
        long j = -1;
        if (viewWidth <= 0) {
            viewWidth = -1;
        }
        jSONObject3.put("viewWidth", viewWidth);
        long viewHeight = lynxMemoryInfo.getViewHeight();
        if (viewHeight <= 0) {
            viewHeight = -1;
        }
        jSONObject3.put("viewHeight", viewHeight);
        long width = lynxMemoryInfo.getWidth();
        if (width <= 0) {
            width = -1;
        }
        jSONObject3.put("width", width);
        long height = lynxMemoryInfo.getHeight();
        if (height > 0) {
            j = height;
        }
        jSONObject3.put("height", j);
        String config = lynxMemoryInfo.getConfig();
        if (config != null) {
            jSONObject3.put("config", config);
        }
        jSONObject3.put("flattenAnim", lynxMemoryInfo.getIsFlattenAnim());
        jSONObject2.put("metric", jSONObject3);
        jSONObject2.put("successRate", lynxMemoryInfo.getIsSuccess());
        jSONObject4.put("fetchTime", lynxMemoryInfo.getFetchDuration() / 1000.0d);
        jSONObject4.put("completeTime", lynxMemoryInfo.getCompleteDuration() / 1000.0d);
        jSONObject4.put("fetchTimeStamp", lynxMemoryInfo.getStartTimeStamp() / 1000.0d);
        jSONObject4.put("finishTimeStamp", lynxMemoryInfo.getFinishTimeStamp() / 1000.0d);
        jSONObject2.put("timeMetrics", jSONObject4);
    }
}
