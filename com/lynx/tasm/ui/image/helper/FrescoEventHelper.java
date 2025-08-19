package com.lynx.tasm.ui.image.helper;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.devtoolwrapper.MemoryListener;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.service.ILynxMemoryMonitorService;
import com.lynx.tasm.service.ILynxMonitorService;
import com.lynx.tasm.service.LynxImageInfo;
import com.lynx.tasm.service.LynxMemoryInfo;
import com.lynx.tasm.service.LynxServiceCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class FrescoEventHelper {
    public static void reportImageInfo(final LynxContext lynxContext, final String str, final boolean z, final boolean z2, final long j, final long j2, final int i, final int i2) {
        LynxThreadPool.getBriefIOExecutor().execute(new Runnable() { // from class: com.lynx.tasm.ui.image.helper.FrescoEventHelper.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxView lynxView;
                ILynxMonitorService iLynxMonitorService;
                LynxContext lynxContext2 = lynxContext;
                if (lynxContext2 == null || (lynxView = lynxContext2.getLynxView()) == null || (iLynxMonitorService = (ILynxMonitorService) LynxServiceCenter.inst().getService(ILynxMonitorService.class)) == null) {
                    return;
                }
                LynxImageInfo.Builder builder = new LynxImageInfo.Builder();
                builder.startTimeStamp(j);
                builder.finishTimeStamp(j2);
                builder.isSuccess(z);
                builder.url(str);
                builder.memoryCost(i);
                builder.errorCode(i2);
                builder.lynxView(lynxView);
                builder.hitMemoryCache(z2);
                iLynxMonitorService.reportImageInfo(builder.build());
            }
        });
    }

    public static void monitorReporter(final LynxContext lynxContext, final String str, final boolean z, final boolean z2, final long j, long j2, final int i, final JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && j > 0 && j2 > 0) {
            final long j3 = j2 - j;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final long j4 = jCurrentTimeMillis - j;
            LynxThreadPool.getBriefIOExecutor().execute(new Runnable() { // from class: com.lynx.tasm.ui.image.helper.FrescoEventHelper.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    JSONObject reportData = FrescoEventHelper.getReportData(lynxContext, str, z, z2, j, j3, j4, jCurrentTimeMillis, i, jSONObject);
                    if (reportData != null) {
                        Iterator<MemoryListener.MemoryReporter> it = MemoryListener.getInstance().LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().uploadImageInfo(reportData);
                        }
                        ILynxMonitorService iLynxMonitorService = (ILynxMonitorService) LynxServiceCenter.inst().getService(ILynxMonitorService.class);
                        if (iLynxMonitorService != null) {
                            iLynxMonitorService.reportImageStatus("lynx_image_status", reportData);
                        }
                    }
                }
            });
        }
    }

    public static void monitorReporterV2(final LynxContext lynxContext, int i, final String str, final boolean z, boolean z2, final long j, long j2, final int i2, final JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && j > 0 && j2 > 0) {
            final long j3 = j2 - j;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final long j4 = jCurrentTimeMillis - j;
            LynxEventReporter.runOnReportThread(new Runnable() { // from class: com.lynx.tasm.ui.image.helper.FrescoEventHelper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ILynxMemoryMonitorService iLynxMemoryMonitorService;
                    LynxContext lynxContext2 = lynxContext;
                    if (lynxContext2 == null || lynxContext2.getLynxView() == null || (iLynxMemoryMonitorService = (ILynxMemoryMonitorService) LynxServiceCenter.inst().getService(ILynxMemoryMonitorService.class)) == null) {
                        return;
                    }
                    LynxMemoryInfo.Builder builder = new LynxMemoryInfo.Builder();
                    builder.type("image");
                    builder.resourceURL(str);
                    builder.memoryCost(i2);
                    builder.finishTimeStamp(jCurrentTimeMillis);
                    builder.fetchDuration(j3);
                    builder.completeDuration(j4);
                    builder.startTimeStamp(j);
                    builder.isSuccess(z ? 1 : 0);
                    LynxContext lynxContext3 = lynxContext;
                    if (lynxContext3 != null && lynxContext3.getLynxView() != null) {
                        builder.sessionId(lynxContext.getLynxSessionID());
                        builder.phase(lynxContext.getLynxView().getRenderPhase());
                        builder.templateURL(lynxContext.getTemplateUrl());
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        long jOptLong = jSONObject2.optLong("viewWidth");
                        long jOptLong2 = jSONObject.optLong("viewHeight");
                        long jOptLong3 = jSONObject.optLong("width");
                        long jOptLong4 = jSONObject.optLong("height");
                        String strOptString = jSONObject.optString("config");
                        int iOptInt = jSONObject.optInt("isFlattenAnim");
                        builder.viewHeight(jOptLong2);
                        builder.viewWidth(jOptLong);
                        builder.width(jOptLong3);
                        builder.height(jOptLong4);
                        builder.config(strOptString);
                        builder.isFlattenAnim(iOptInt);
                    }
                    iLynxMemoryMonitorService.reportMemoryUsage(builder.build());
                }
            });
        }
    }

    public static JSONObject getReportData(LynxContext lynxContext, String str, boolean z, boolean z2, long j, long j2, long j3, long j4, int i, JSONObject jSONObject) {
        int i2;
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("fetchTime", j2 / 1000.0d);
            jSONObject3.put("completeTime", j3 / 1000.0d);
            jSONObject3.put("fetchTimeStamp", j);
            jSONObject3.put("finishTimeStamp", j4);
            jSONObject2.put("timeMetrics", jSONObject3);
            if (lynxContext != null && lynxContext.getLynxView() != null) {
                String templateUrl = lynxContext.getLynxView().getTemplateUrl();
                if (TextUtils.isEmpty(templateUrl)) {
                    templateUrl = "";
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", templateUrl);
                if (jSONObject != null) {
                    long jOptLong = jSONObject.optLong("viewWidth");
                    long jOptLong2 = jSONObject.optLong("viewHeight");
                    long jOptLong3 = jSONObject.optLong("width");
                    long jOptLong4 = jSONObject.optLong("height");
                    int iOptInt = jSONObject.optInt("isFlattenAnim");
                    String strOptString = jSONObject.optString("config");
                    if (jOptLong <= 0) {
                        jOptLong = -1;
                    }
                    jSONObject4.put("viewWidth", jOptLong);
                    if (jOptLong2 <= 0) {
                        jOptLong2 = -1;
                    }
                    jSONObject4.put("viewHeight", jOptLong2);
                    if (jOptLong3 <= 0) {
                        jOptLong3 = -1;
                    }
                    jSONObject4.put("width", jOptLong3);
                    if (jOptLong4 <= 0) {
                        jOptLong4 = -1;
                    }
                    jSONObject4.put("height", jOptLong4);
                    jSONObject4.put("flattenAnim", iOptInt);
                    jSONObject4.put("config", strOptString);
                }
                jSONObject2.put("metric", jSONObject4);
            }
            jSONObject2.put("image_url", str);
            int i3 = 1;
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject2.put("successRate", i2);
            jSONObject2.put("memoryCost", i);
            if (!z2) {
                i3 = 0;
            }
            jSONObject2.put("resourceFromMemoryCache", i3);
            return jSONObject2;
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void reportImageEvent(LynxContext lynxContext, String str, int i, boolean z, int i2, long j, long j2, boolean z2, int i3, int i4, Map<String, String> map) {
        if (lynxContext == null) {
            return;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("load_start", Long.valueOf(j));
            map2.put("load_finish", Long.valueOf(j2));
            map2.put("cost", Long.valueOf(j2 - j));
            map2.put("src", str);
            map2.put("memory", Boolean.valueOf(z));
            map2.put("origin", Integer.valueOf(i2));
            map2.put("error_code", Integer.valueOf(i));
            map2.put("flatten", Boolean.valueOf(z2));
            map2.put("width", Integer.valueOf(i3));
            map2.put("height", Integer.valueOf(i4));
            if (map != null) {
                map2.putAll(map);
            }
            LynxEventReporter.onEvent("lynxsdk_image_event", map2, lynxContext.getInstanceId());
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportImageEvent got exception:");
            sb.append(e);
            LLog.e("FrescoEventHelper", StringBuilderCache.release(sb));
        }
    }
}
