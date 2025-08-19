package com.bytedance.lynx.service.monitor;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.bytedance.lynx.service.monitor.LynxMonitorService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.image.ImageErrorCodeUtils;
import com.lynx.tasm.service.ILynxMonitorService;
import com.lynx.tasm.service.ILynxResourceService;
import com.lynx.tasm.service.LynxImageInfo;
import com.lynx.tasm.service.LynxServiceCenter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxMonitorService implements ILynxMonitorService {
    public static volatile boolean SDK_VERSION_REPORTED;
    public static LynxServiceConfig lynxServiceConfig;
    public static final LynxMonitorService INSTANCE = new LynxMonitorService();
    public static final AtomicBoolean initLock = new AtomicBoolean(false);
    public static final Lazy lynxSdkVersion$delegate = LazyKt__LazyJVMKt.lazy((LynxMonitorService$lynxSdkVersion$2) new Function0<String>() { // from class: com.bytedance.lynx.service.monitor.LynxMonitorService$lynxSdkVersion$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return LynxEnv.inst().getLynxVersion();
        }
    });

    @Override // com.lynx.tasm.service.ILynxMonitorService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxMonitorService.CC.$default$getServiceClass(this);
    }

    private final String getLynxSdkVersion() {
        Object value = lynxSdkVersion$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-lynxSdkVersion>(...)");
        return (String) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:5:0x000b, B:7:0x0015, B:35:0x0081, B:9:0x0022, B:11:0x0026, B:13:0x002a, B:15:0x003b, B:16:0x003d, B:18:0x0044, B:19:0x0046, B:21:0x004d, B:22:0x004f, B:24:0x0056, B:25:0x0058, B:27:0x005f, B:28:0x0061, B:30:0x0068, B:31:0x006a, B:33:0x0071, B:34:0x0073), top: B:48:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void ensureInitialize() {
        /*
            r5 = this;
            java.util.concurrent.atomic.AtomicBoolean r1 = com.bytedance.lynx.service.monitor.LynxMonitorService.initLock
            r0 = 0
            r2 = 1
            boolean r0 = r1.compareAndSet(r0, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Class<com.bytedance.android.monitorV2.HybridMultiMonitor> r1 = com.bytedance.android.monitorV2.HybridMultiMonitor.class
            java.lang.String r0 = "LIZIZ"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L93
            if (r1 == 0) goto L22
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L93
            com.bytedance.android.monitorV2.HybridMultiMonitor r0 = com.bytedance.android.monitorV2.HybridMultiMonitor.getInstance()     // Catch: java.lang.Throwable -> L93
            boolean r0 = r1.getBoolean(r0)     // Catch: java.lang.Throwable -> L93
            if (r0 != 0) goto L81
        L22:
            com.bytedance.lynx.service.model.LynxServiceConfig r0 = com.bytedance.lynx.service.monitor.LynxMonitorService.lynxServiceConfig     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L81
            android.app.Application r1 = r0.LIZ     // Catch: java.lang.Throwable -> L93
            if (r1 == 0) goto L81
            com.bytedance.android.monitorV2.HybridMultiMonitor r0 = com.bytedance.android.monitorV2.HybridMultiMonitor.getInstance()     // Catch: java.lang.Throwable -> L93
            r0.init(r1)     // Catch: java.lang.Throwable -> L93
            com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig$Builder r2 = new com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig$Builder     // Catch: java.lang.Throwable -> L93
            r2.<init>()     // Catch: java.lang.Throwable -> L93
            com.bytedance.lynx.service.model.LynxServiceConfig r0 = com.bytedance.lynx.service.monitor.LynxMonitorService.lynxServiceConfig     // Catch: java.lang.Throwable -> L93
            r1 = 0
            if (r0 == 0) goto L91
            java.lang.String r0 = r0.LJIIIZ     // Catch: java.lang.Throwable -> L93
        L3d:
            r2.setHost(r0)     // Catch: java.lang.Throwable -> L93
            com.bytedance.lynx.service.model.LynxServiceConfig r0 = com.bytedance.lynx.service.monitor.LynxMonitorService.lynxServiceConfig     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.LJIIIIZZ     // Catch: java.lang.Throwable -> L93
        L46:
            r2.setChannel(r0)     // Catch: java.lang.Throwable -> L93
            com.bytedance.lynx.service.model.LynxServiceConfig r0 = com.bytedance.lynx.service.monitor.LynxMonitorService.lynxServiceConfig     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L8d
            java.lang.String r0 = r0.LIZLLL     // Catch: java.lang.Throwable -> L93
        L4f:
            r2.setAid(r0)     // Catch: java.lang.Throwable -> L93
            com.bytedance.lynx.service.model.LynxServiceConfig r0 = com.bytedance.lynx.service.monitor.LynxMonitorService.lynxServiceConfig     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L8b
            java.lang.String r0 = r0.LJI     // Catch: java.lang.Throwable -> L93
        L58:
            r2.setDeviceId(r0)     // Catch: java.lang.Throwable -> L93
            com.bytedance.lynx.service.model.LynxServiceConfig r0 = com.bytedance.lynx.service.monitor.LynxMonitorService.lynxServiceConfig     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L89
            java.lang.String r0 = r0.LJ     // Catch: java.lang.Throwable -> L93
        L61:
            r2.setVersionCode(r0)     // Catch: java.lang.Throwable -> L93
            com.bytedance.lynx.service.model.LynxServiceConfig r0 = com.bytedance.lynx.service.monitor.LynxMonitorService.lynxServiceConfig     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L87
            java.lang.String r0 = r0.LJFF     // Catch: java.lang.Throwable -> L93
        L6a:
            r2.setUpdateVersionCode(r0)     // Catch: java.lang.Throwable -> L93
            com.bytedance.lynx.service.model.LynxServiceConfig r0 = com.bytedance.lynx.service.monitor.LynxMonitorService.lynxServiceConfig     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L73
            java.lang.String r1 = r0.LJII     // Catch: java.lang.Throwable -> L93
        L73:
            r2.setRegion(r1)     // Catch: java.lang.Throwable -> L93
            com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig r1 = r2.build()     // Catch: java.lang.Throwable -> L93
            com.bytedance.android.monitorV2.HybridMultiMonitor r0 = com.bytedance.android.monitorV2.HybridMultiMonitor.getInstance()     // Catch: java.lang.Throwable -> L93
            r0.setConfig(r1)     // Catch: java.lang.Throwable -> L93
        L81:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L93
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L93
            goto La6
        L87:
            r0 = r1
            goto L6a
        L89:
            r0 = r1
            goto L61
        L8b:
            r0 = r1
            goto L58
        L8d:
            r0 = r1
            goto L4f
        L8f:
            r0 = r1
            goto L46
        L91:
            r0 = r1
            goto L3d
        L93:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ly.se.mon.lyn15"
            java.lang.String r0 = "ensini"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        La6:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Lbb
            java.lang.String r1 = "LynxMonitorService ensureInitialize:"
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "LynxMonitorService"
            com.lynx.tasm.base.LLog.e(r0, r1)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.service.monitor.LynxMonitorService.ensureInitialize():void");
    }

    public final void initialize(LynxServiceConfig lynxConfig) {
        Intrinsics.checkNotNullParameter(lynxConfig, "lynxConfig");
        lynxServiceConfig = lynxConfig;
    }

    @Override // com.lynx.tasm.service.ILynxMonitorService
    public void reportImageInfo(LynxImageInfo imageInfo) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
        TraceEvent.beginSection("LynxMonitorServiceProxy.reportImageInfo");
        try {
            JSONObject jSONObjectPut = new JSONObject().put("res_load_start", imageInfo.getStartTimeStamp()).put("res_load_finish", imageInfo.getFinishTimeStamp());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …mageInfo.finishTimeStamp)");
            if (imageInfo.getIsSuccess()) {
                str = "success";
            } else {
                str = "failed";
            }
            String str2 = "missing";
            ILynxResourceService iLynxResourceService = (ILynxResourceService) LynxServiceCenter.inst().getService(ILynxResourceService.class);
            if (iLynxResourceService != null) {
                int iIsLocalResource = iLynxResourceService.isLocalResource(imageInfo.getUrl());
                if (iIsLocalResource != 0) {
                    if (iIsLocalResource == 1) {
                        str2 = "gecko";
                    }
                } else {
                    str2 = "cdn";
                }
            }
            JSONObject jSONObjectPut2 = new JSONObject().put("res_src", imageInfo.getUrl()).put("res_state", str).put("res_scene", "lynx_image").put("res_from", str2).put("res_size", Float.valueOf(imageInfo.getMemoryCost())).put("is_memory", imageInfo.getHitMemoryCache());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject()\n           …imageInfo.hitMemoryCache)");
            JSONObject data = new JSONObject().put("res_load_perf", jSONObjectPut).put("res_info", jSONObjectPut2).put("res_loader_info", new JSONObject().put("res_loader_name", "Lynx").put("res_loader_version", LynxEnv.inst().getLynxVersion()));
            if (imageInfo.getErrorCode() != 0 && !imageInfo.getIsSuccess()) {
                JSONObject jSONObjectPut3 = new JSONObject().put("net_library_error_code", imageInfo.getErrorCode()).put("res_loader_error_code", ImageErrorCodeUtils.checkImageExceptionCategory(imageInfo.getErrorCode()));
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "JSONObject()\n           …e\", categorizedErrorCode)");
                data.put("res_load_error", jSONObjectPut3);
            }
            LynxView lynxView = imageInfo.getLynxView();
            Intrinsics.checkNotNullExpressionValue(lynxView, "imageInfo.lynxView");
            Intrinsics.checkNotNullExpressionValue(data, "data");
            reportResourceStatus(lynxView, "res_loader_perf", data, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.mon.lyn15", "rimi", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TraceEvent.endSection("LynxMonitorServiceProxy.reportImageInfo");
    }

    @Override // com.lynx.tasm.service.ILynxMonitorService
    public void reportImageStatus(String eventName, JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        TraceEvent.beginSection("LynxMonitorServiceProxy.reportImageStatus");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("timeMetrics");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectOptJSONObject.get(next));
            }
        }
        jSONObject.put("image_load_success_rate", data.optInt("successRate", -1));
        jSONObject.put("memory_cost", data.optLong("memoryCost", -1L));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("image_url", data.optString("image_url", ""));
        formatEventReporter(null, eventName, data, jSONObject, jSONObject2);
        TraceEvent.endSection("LynxMonitorServiceProxy.reportImageStatus");
    }

    @Override // com.lynx.tasm.service.ILynxMonitorService
    public void reportCrashGlobalContextTag(final String tagName, final String tagValue) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(tagValue, "tagValue");
        TraceEvent.beginSection("LynxMonitorServiceProxy.reportCrashGlobalContextTag");
        try {
            if (!SDK_VERSION_REPORTED) {
                Npth.registerSdk(2951, getLynxSdkVersion());
                Npth.addTag("lynx_sdk_version", getLynxSdkVersion());
                SDK_VERSION_REPORTED = true;
            }
            Npth.addTag("lynx_sdk_version", getLynxSdkVersion());
            Npth.addTag(tagName, tagValue);
            Npth.addAttachUserData(new AttachUserData() { // from class: X.0qPf
                @Override // com.bytedance.crash.AttachUserData
                public final Map getUserData(CrashType crashType) {
                    return LynxMonitorService.m599reportCrashGlobalContextTag$lambda22(tagName, tagValue, crashType);
                }
            }, CrashType.ALL);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.mon.lyn15", "rcraglcon5tag", "java/lang/ClassCastException", ProfileManager.VERSION);
            LLog.e("LynxMonitorService", O.C("LynxMonitorService reportCrashGlobalContextTag:", e.getMessage()));
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.se.mon.lyn15", "rcraglcon5tag", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            LLog.e("LynxMonitorService", O.C("LynxMonitorService reportCrashGlobalContextTag:", e2.getMessage()));
        } catch (NullPointerException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ly.se.mon.lyn15", "rcraglcon5tag", "java/lang/NullPointerException", ProfileManager.VERSION);
            LLog.e("LynxMonitorService", O.C("LynxMonitorService reportCrashGlobalContextTag:", e3.getMessage()));
        } catch (UnsupportedOperationException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ly.se.mon.lyn15", "rcraglcon5tag", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
            LLog.e("LynxMonitorService", O.C("LynxMonitorService reportCrashGlobalContextTag:", e4.getMessage()));
        }
        TraceEvent.endSection("LynxMonitorServiceProxy.reportCrashGlobalContextTag");
    }

    @Override // com.lynx.tasm.service.ILynxMonitorService
    public void reportTrailEvent(String eventName, JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        TraceEvent.beginSection("LynxMonitorServiceProxy.reportImageStatus");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("page_config");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectOptJSONObject.get(next));
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectOptJSONObject2 = data.optJSONObject("metric");
        if (jSONObjectOptJSONObject2 != null) {
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("metrics");
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "it.keys()");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject2.put(next2, jSONObjectOptJSONObject3.get(next2));
                }
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("setup_timing");
            if (jSONObjectOptJSONObject4 != null) {
                Iterator<String> itKeys3 = jSONObjectOptJSONObject4.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys3, "it.keys()");
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    jSONObject2.put(next3, jSONObjectOptJSONObject4.get(next3));
                }
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("extra_timing");
            if (jSONObjectOptJSONObject5 != null) {
                Iterator<String> itKeys4 = jSONObjectOptJSONObject5.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys4, "it.keys()");
                while (itKeys4.hasNext()) {
                    String next4 = itKeys4.next();
                    jSONObject2.put(next4, jSONObjectOptJSONObject5.get(next4));
                }
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject2.optJSONObject("update_timings");
            if (jSONObjectOptJSONObject6 != null) {
                Iterator<String> itKeys5 = jSONObjectOptJSONObject6.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys5, "it.keys()");
                while (itKeys5.hasNext()) {
                    String next5 = itKeys5.next();
                    jSONObject2.put(next5, jSONObjectOptJSONObject6.get(next5));
                }
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject2.optJSONObject("memory");
            if (jSONObjectOptJSONObject7 != null) {
                Iterator<String> itKeys6 = jSONObjectOptJSONObject7.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys6, "it.keys()");
                while (itKeys6.hasNext()) {
                    String next6 = itKeys6.next();
                    jSONObject2.put(next6, jSONObjectOptJSONObject7.get(next6));
                }
            }
        }
        formatEventReporter(null, eventName, data, jSONObject2, jSONObject);
        TraceEvent.endSection("LynxMonitorServiceProxy.reportImageStatus");
    }

    /* renamed from: reportCrashGlobalContextTag$lambda-22, reason: not valid java name */
    public static final Map m599reportCrashGlobalContextTag$lambda22(String tagName, String tagValue, CrashType crashType) {
        Intrinsics.checkNotNullParameter(tagName, "$tagName");
        Intrinsics.checkNotNullParameter(tagValue, "$tagValue");
        HashMap map = new HashMap();
        map.put("lynx_sdk_version", INSTANCE.getLynxSdkVersion());
        map.put(tagName, tagValue);
        return map;
    }

    @Override // com.lynx.tasm.service.ILynxMonitorService
    public void reportResourceStatus(LynxView view, String eventName, JSONObject data, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        TraceEvent.beginSection("LynxMonitorServiceProxy.reportResourceStatus");
        LynxViewMonitor.Companion.getINSTANCE().getClass();
        LynxViewMonitor.LIZJ(view, eventName, data);
        TraceEvent.endSection("LynxMonitorServiceProxy.reportResourceStatus");
    }

    @Override // com.lynx.tasm.service.ILynxMonitorService
    public void formatEventReporter(LynxView lynxView, String eventName, JSONObject data, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        TraceEvent.beginSection("LynxMonitorServiceProxy.formatEventReporter");
        ensureInitialize();
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("metric");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("url", jSONObjectOptJSONObject.optString("url", ""));
        jSONObject3.put("bid", "LynxInspector");
        jSONObject3.put("pid", "Lynx");
        if (jSONObject2 != null) {
            jSONObject2.put("type", "Lynx");
            jSONObject2.put("trigger", eventName);
            LynxServiceConfig lynxServiceConfig2 = lynxServiceConfig;
            if (lynxServiceConfig2 == null || (str2 = lynxServiceConfig2.LJIIIIZZ) == null) {
                str2 = "";
            }
            jSONObject2.put("channel", data.optString("channel", str2));
            jSONObject2.put("url", jSONObjectOptJSONObject.optString("url", ""));
        }
        JSONObject jSONObjectOptJSONObject2 = data.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        CustomInfo.Builder builder = new CustomInfo.Builder(eventName);
        builder.setBid("LynxInspector");
        builder.setCategory(jSONObject2);
        builder.setMetric(jSONObject);
        builder.setCommon(jSONObject3);
        builder.setExtra(jSONObjectOptJSONObject2);
        builder.setSample(0);
        LynxServiceConfig lynxServiceConfig3 = lynxServiceConfig;
        if (lynxServiceConfig3 != null) {
            str = lynxServiceConfig3.LIZLLL;
        } else {
            str = null;
        }
        builder.setVirtualAID(str);
        CustomInfo customInfo = builder.build();
        if (lynxView != null) {
            LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
            Intrinsics.checkNotNullExpressionValue(customInfo, "customInfo");
            instance.getClass();
            LynxViewMonitor.LIZLLL(lynxView, customInfo);
        } else {
            HybridMultiMonitor.getInstance().customReport(customInfo);
        }
        TraceEvent.endSection("LynxMonitorServiceProxy.formatEventReporter");
    }
}
