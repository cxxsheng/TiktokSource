package com.tt.miniapp.event;

import android.app.Application;
import androidx.lifecycle.LifecycleOwner;
import com.byted.mgl.merge.service.api.timeline.IGameTimelineService;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.trace.MemoryTraceFactory;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CommonEventHelper {
    public static final CommonEventHelper INSTANCE = new CommonEventHelper();
    public static final Lazy enableReportMainCpu$delegate = LazyKt__LazyJVMKt.lazy((CommonEventHelper$enableReportMainCpu$2) new Function0<Boolean>() { // from class: com.tt.miniapp.event.CommonEventHelper$enableReportMainCpu$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean;
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cpu_report_main_process");
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("enable");
            } else {
                zOptBoolean = false;
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });

    public final boolean getEnableReportMainCpu() {
        return ((Boolean) enableReportMainCpu$delegate.getValue()).booleanValue();
    }

    @JvmStatic
    public static final void mpAuthAlertShow(BdpAppContext appContext, String authType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(authType, "authType");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_auth_alert_show", appContext, null, null);
        builder.kv("auth_type", authType);
        builder.flush();
    }

    @JvmStatic
    public static final void mpAsyncApply(BdpAppContext bdpAppContext, final String str, final String str2) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_apply", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.CommonEventHelper.mpAsyncApply.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("mp_latest_version", str);
                kv("mp_current_version", str2);
            }
        });
        builder.flush();
    }

    @JvmStatic
    public static final void mpCookieStore(BdpAppContext bdpAppContext, boolean z, String str) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_cookie_store", bdpAppContext, null, null);
        builder.kv("enable", Integer.valueOf(z ? 1 : 0));
        builder.kv("mp_id", str);
        builder.flush();
    }

    @JvmStatic
    public static final void mpAlertMonitor(BdpAppContext bdpAppContext, final int i, final int i2, final String overCountData) {
        Intrinsics.checkNotNullParameter(overCountData, "overCountData");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_alert_monitor", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.CommonEventHelper.mpAlertMonitor.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("total_count", Integer.valueOf(i));
                kv("over_count", Integer.valueOf(i2));
                kv("over_count_data", overCountData);
            }
        });
        builder.flush();
    }

    @JvmStatic
    public static final void mpWebviewLongTaskMonitor(BdpAppContext bdpAppContext, final float f, final float f2, final String pagePath) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_webview_long_task_monitor", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.CommonEventHelper.mpWebviewLongTaskMonitor.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("count_per_unit", Float.valueOf(f));
                kv("avg_duration", Float.valueOf(f2));
                kv("page_path", pagePath);
            }
        });
        builder.flush();
    }

    @JvmStatic
    public static final void mpAuthAlertResult(BdpAppContext appContext, String authType, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(authType, "authType");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_auth_alert_result", appContext, null, null);
        builder.kv("auth_type", authType);
        builder.kv("fail_type", str);
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        builder.kv("result", str2);
        builder.flush();
    }

    @JvmStatic
    public static final void mpHostMemoryTrace(BdpAppContext appContext, String str, JSONObject jSONObject, Map<String, Long> memories) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(memories, "memories");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_host_memory_trace", appContext, null, null);
        for (Map.Entry<String, Long> entry : memories.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculated memory: ");
            sb.append(entry);
            sb.append(".key-");
            sb.append(entry);
            sb.append(".value");
            BdpLogger.i("CommonEventHelper", StringBuilderCache.release(sb));
            builder.kv(entry.getKey(), entry.getValue());
        }
        builder.addKVJsonObject(jSONObject);
        MemoryTraceFactory.instance().clearTrace(str);
        builder.flush();
    }

    @JvmStatic
    public static final void mpAppendHostCookie(BdpAppContext bdpAppContext, String str, String str2, boolean z, boolean z2, boolean z3) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_append_host_cookie", bdpAppContext, null, null);
        builder.kv("url", str);
        builder.kv("method", str2);
        builder.kv("host_domain_cookie", Boolean.valueOf(z));
        builder.kv("host_login_cookie", Boolean.valueOf(z2));
        builder.kv("miniapp_domain_cookie", Boolean.valueOf(z3));
        builder.flush();
    }

    @JvmStatic
    public static final void mpNotifyAuthShow(BdpAppContext bdpAppContext, final String str, final String str2, final String str3, final String str4, final boolean z, final String str5, final boolean z2) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_notify_auth_show", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.CommonEventHelper.mpNotifyAuthShow.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("auth_type", str);
                kv("checkbox_location", str2);
                kv("default_check_content", str3);
                kv("default_check_id", str4);
                if (z) {
                    kv("if_show_feed_recommend_checkbox", ProfileManager.VERSION);
                    kv("feed_recommend_ui", str5);
                } else {
                    kv("if_show_feed_recommend_checkbox", "0");
                }
                if (z2) {
                    kv("if_show_notify_component", ProfileManager.VERSION);
                } else {
                    kv("if_show_notify_component", "0");
                }
            }
        });
        builder.flush();
    }

    @JvmStatic
    public static final void mpCpuMonitor(final BdpAppContext bdpAppContext, final double d, final double d2, final double d3, final int i, final double d4, final double d5, final double d6, final int i2) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_cpu_monitor", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.CommonEventHelper.mpCpuMonitor.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("max_app_cpu_rate", Double.valueOf(d));
                kv("min_app_cpu_rate", Double.valueOf(d2));
                kv("avg_app_cpu_rate", Double.valueOf(d3));
                kv("collect_count", Integer.valueOf(i));
                if (CommonEventHelper.INSTANCE.getEnableReportMainCpu()) {
                    IGameTimelineService iGameTimelineService = (IGameTimelineService) BdpManager.getInst().getService(IGameTimelineService.class);
                    BdpAppContext bdpAppContext2 = bdpAppContext;
                    BdpAppContext bdpAppContext3 = null;
                    if (!(bdpAppContext2 instanceof LifecycleOwner)) {
                        bdpAppContext2 = null;
                    }
                    kv("is_cold_start", Boolean.valueOf(iGameTimelineService.isColdBoot(bdpAppContext2)));
                    IGameTimelineService iGameTimelineService2 = (IGameTimelineService) BdpManager.getInst().getService(IGameTimelineService.class);
                    BdpAppContext bdpAppContext4 = bdpAppContext;
                    if (bdpAppContext4 instanceof LifecycleOwner) {
                        bdpAppContext3 = bdpAppContext4;
                    }
                    kv("host_game_running_time", Long.valueOf(iGameTimelineService2.getGameRunningTime(bdpAppContext3)));
                    kv("host_max_app_cpu_rate", Double.valueOf(d4));
                    kv("host_min_app_cpu_rate", Double.valueOf(d5));
                    kv("host_avg_app_cpu_rate", Double.valueOf(d6));
                    kv("host_collect_count", Integer.valueOf(i2));
                }
            }
        });
        builder.flush();
    }

    @JvmStatic
    public static final void mpFpsMonitor(BdpAppContext bdpAppContext, final String state, final double d, final double d2, final double d3, final int i, final int i2, final double d4, final String type) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(type, "type");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_fps_monitor", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.CommonEventHelper.mpFpsMonitor.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("state", state);
                kv("max_fps", Double.valueOf(d));
                kv("min_fps", Double.valueOf(d2));
                kv("avg_fps", Double.valueOf(d3));
                kv("collect_count", Integer.valueOf(i));
                kv("predicted_fps", Integer.valueOf(i2));
                kv("frame_loss_rate", Double.valueOf(d4));
                kv("type", type);
            }
        });
        builder.flush();
    }

    @JvmStatic
    public static final void mpMemoryMonitor(BdpAppContext bdpAppContext, final double d, final float f, final int i, final long j, final long j2, final long j3, final String data, final long j4) {
        Application applicationContext;
        Intrinsics.checkNotNullParameter(data, "data");
        if (bdpAppContext != null) {
            applicationContext = bdpAppContext.getApplicationContext();
        } else {
            applicationContext = null;
        }
        if (ProcessUtil.isMiniGameProcess(applicationContext)) {
            try {
                IGameTimelineService iGameTimelineService = (IGameTimelineService) BdpManager.getInst().getService(IGameTimelineService.class);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("avg_memory_size", j3);
                    try {
                        jSONObject.put("avg_memory_rate", d);
                        iGameTimelineService.sendPerformanceToIDE(bdpAppContext, jSONObject);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.tt.m.ev.com391", "mpmem2mo", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendPerformanceToIDE error: ");
                        sb.append(e.getMessage());
                        BdpLogger.e("CommonEventHelper", StringBuilderCache.release(sb));
                        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_memory_monitor", bdpAppContext, null, null);
                        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.CommonEventHelper.mpMemoryMonitor.2
                            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                            public void lazyParams() {
                                kv("avg_memory_rate", Double.valueOf(d));
                                kv("max_memory_rate", Float.valueOf(f));
                                kv("collect_count", Integer.valueOf(i));
                                kv("avg_dalvik_pss", Long.valueOf(j));
                                kv("avg_native_pss", Long.valueOf(j2));
                                kv("avg_total_pss", Long.valueOf(j3));
                                long j5 = j4;
                                if (j5 != 0) {
                                    kv("host_avg_total_pss", Long.valueOf(j5));
                                }
                                kv("data", data);
                            }
                        });
                        builder.flush();
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        EcoCoreEvent.Builder builder2 = EcoCoreEvent.Companion.builder("mp_memory_monitor", bdpAppContext, null, null);
        builder2.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.event.CommonEventHelper.mpMemoryMonitor.2
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("avg_memory_rate", Double.valueOf(d));
                kv("max_memory_rate", Float.valueOf(f));
                kv("collect_count", Integer.valueOf(i));
                kv("avg_dalvik_pss", Long.valueOf(j));
                kv("avg_native_pss", Long.valueOf(j2));
                kv("avg_total_pss", Long.valueOf(j3));
                long j5 = j4;
                if (j5 != 0) {
                    kv("host_avg_total_pss", Long.valueOf(j5));
                }
                kv("data", data);
            }
        });
        builder2.flush();
    }
}
