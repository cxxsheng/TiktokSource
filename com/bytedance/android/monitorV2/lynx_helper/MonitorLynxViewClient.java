package com.bytedance.android.monitorV2.lynx_helper;

import X.C1901340zT7;
import X.C1GVV;
import X.C1GXK;
import X.C2337721GVz;
import X.C2338151GXq;
import X.C2338221GXx;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.impl.LynxProxy;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxConfigInfo;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class MonitorLynxViewClient extends LynxViewClient {
    public final LynxViewDataManager a;

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDestroy() {
        this.a.onDestroy();
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstScreen() throws NumberFormatException {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        LynxViewDataManager lynxViewDataManager = this.a;
        if (lynxViewDataManager.LIZLLL() && (lynxViewNavigationDataManager = lynxViewDataManager.d) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFirstScreen: ");
            sb.append(lynxViewNavigationDataManager.j);
            sb.append(", view: ");
            sb.append(lynxViewNavigationDataManager.LIZJ());
            MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
            lynxViewNavigationDataManager.C = true;
            lynxViewNavigationDataManager.h.LJ = System.currentTimeMillis();
            lynxViewNavigationDataManager.LJIIL();
            lynxViewNavigationDataManager.LJIIJJI();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadSuccess() {
        String pageVersion;
        LynxViewDataManager lynxViewDataManager = this.a;
        if (lynxViewDataManager.LIZLLL()) {
            Lazy lazy = LynxProxy.LIZ;
            LynxProxy.LIZ(lynxViewDataManager.LIZJ());
            C2338221GXx c2338221GXxLIZIZ = lynxViewDataManager.LIZIZ();
            LynxView lynxViewLIZJ = lynxViewDataManager.LIZJ();
            if (lynxViewLIZJ == null || (pageVersion = lynxViewLIZJ.getPageVersion()) == null) {
                pageVersion = "";
            }
            c2338221GXxLIZIZ.getClass();
            c2338221GXxLIZIZ.LIZIZ = pageVersion;
            LynxViewNavigationDataManager lynxViewNavigationDataManager = lynxViewDataManager.d;
            if (lynxViewNavigationDataManager != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadSuccess: ");
                sb.append(lynxViewNavigationDataManager.j);
                sb.append(", view: ");
                sb.append(lynxViewNavigationDataManager.LIZJ());
                MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
                lynxViewNavigationDataManager.h.LIZIZ = System.currentTimeMillis();
                lynxViewNavigationDataManager.q.LIZ(3);
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onRuntimeReady() throws NumberFormatException {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        LynxViewDataManager lynxViewDataManager = this.a;
        if (lynxViewDataManager.LIZLLL() && (lynxViewNavigationDataManager = lynxViewDataManager.d) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRuntimeReady: ");
            sb.append(lynxViewNavigationDataManager.j);
            sb.append(", view: ");
            sb.append(lynxViewNavigationDataManager.LIZJ());
            MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
            lynxViewNavigationDataManager.B = true;
            lynxViewNavigationDataManager.h.LJFF = System.currentTimeMillis();
            lynxViewNavigationDataManager.LJIIL();
            lynxViewNavigationDataManager.LJIIJJI();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReportComponentInfo(Set<String> set) {
        this.a.getClass();
    }

    public MonitorLynxViewClient(WeakReference<LynxView> lynxViewRef) {
        Intrinsics.checkNotNullParameter(lynxViewRef, "lynxViewRef");
        this.a = LynxViewDataManager.j.LIZ(lynxViewRef.get(), null);
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onReceivedError(LynxError lynxError) {
        if (lynxError != null) {
            LynxViewDataManager lynxViewDataManager = this.a;
            C2337721GVz c2337721GVz = new C2337721GVz();
            c2337721GVz.LIZ = "lynx_error";
            c2337721GVz.LIZIZ = lynxError.getErrorCode();
            c2337721GVz.LIZJ = lynxError.getMsg();
            lynxViewDataManager.LJ(c2337721GVz);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onCallJSBFinished(Map<String, ? extends Object> map) {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        LynxViewDataManager lynxViewDataManager = this.a;
        if (lynxViewDataManager.LIZLLL() && (lynxViewNavigationDataManager = lynxViewDataManager.d) != null) {
            CommonEvent commonEvent = new CommonEvent("jsbPerfV2");
            commonEvent.LIZIZ();
            if (map == null) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
                return;
            }
            commonEvent.LJIILL = new C1GVV("jsbPerfV2", new JSONObject(map));
            boolean zNot = Switches.lynxJsb.not();
            commonEvent.LJIIIIZZ(zNot, HybridEvent.TerminateType.SWITCH_OFF);
            if (zNot) {
                return;
            }
            lynxViewNavigationDataManager.onEventPost(commonEvent);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onJSBInvoked(Map<String, ? extends Object> map) {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        LynxViewDataManager lynxViewDataManager = this.a;
        if (lynxViewDataManager.LIZLLL() && (lynxViewNavigationDataManager = lynxViewDataManager.d) != null) {
            CommonEvent commonEvent = new CommonEvent("jsbPv");
            commonEvent.LIZIZ();
            if (map == null) {
                commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
                return;
            }
            commonEvent.LJIILL = new C1GVV("jsbPv", new JSONObject(map));
            boolean zNot = Switches.lynxJsb.not();
            commonEvent.LJIIIIZZ(zNot, HybridEvent.TerminateType.SWITCH_OFF);
            if (zNot) {
                return;
            }
            lynxViewNavigationDataManager.onEventPost(commonEvent);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    @Deprecated(message = "Deprecated in Java")
    public final void onReportLynxConfigInfo(LynxConfigInfo lynxConfigInfo) {
        LynxViewDataManager lynxViewDataManager = this.a;
        if (lynxViewDataManager.LIZLLL() && lynxConfigInfo != null) {
            JSONObject json = lynxConfigInfo.toJson();
            CustomInfo.Builder builder = new CustomInfo.Builder("hybrid_lynx_config_info");
            builder.setCategory(json);
            CustomInfo customInfo = builder.build();
            LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
            LynxView lynxViewLIZJ = lynxViewDataManager.LIZJ();
            Intrinsics.checkNotNullExpressionValue(customInfo, "customInfo");
            instance.getClass();
            LynxViewMonitor.LIZLLL(lynxViewLIZJ, customInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onTimingSetup(Map<String, Object> map) throws NumberFormatException {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        if (Switches.lynxMonitor.isEnabled()) {
            HybridMonitorExecutor.INSTANCE.post(new ALambdaS576S0200000_51(this, (MonitorLynxViewClient) map, (Map<String, Object>) 36));
        }
        LynxViewDataManager lynxViewDataManager = this.a;
        if (lynxViewDataManager.LIZLLL() && (lynxViewNavigationDataManager = lynxViewDataManager.d) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTimingSetup: ");
            sb.append(lynxViewNavigationDataManager.j);
            sb.append(", view: ");
            sb.append(lynxViewNavigationDataManager.LIZJ());
            MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
            lynxViewNavigationDataManager.E = true;
            Lazy lazy = LynxProxy.LIZ;
            LynxProxy.LIZ(lynxViewNavigationDataManager.a.get());
            C1GXK c1gxk = lynxViewNavigationDataManager.i;
            c1gxk.LJIILJJIL = map;
            C2338151GXq c2338151GXq = c1gxk.LJIIJ;
            if (c2338151GXq != null) {
                c2338151GXq.LJI = 3;
            }
            c1gxk.LIZ(0);
            lynxViewNavigationDataManager.z = true;
            lynxViewNavigationDataManager.LJIIL();
            lynxViewNavigationDataManager.LJIIJJI();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) throws NumberFormatException {
        if (lynxPerfMetric != null) {
            LynxViewDataManager lynxViewDataManager = this.a;
            C1GXK c1gxk = new C1GXK();
            c1gxk.LIZ = lynxPerfMetric.getFirsPageLayout();
            c1gxk.LIZIZ = lynxPerfMetric.getFirsPageLayout();
            c1gxk.LIZJ = lynxPerfMetric.getTti();
            c1gxk.LIZLLL = lynxPerfMetric.getLayout();
            c1gxk.LJ = lynxPerfMetric.getDiffRootCreate();
            c1gxk.LJFF = lynxPerfMetric.getDiffSameRoot();
            c1gxk.LJI = lynxPerfMetric.getTasmEndDecodeFinishLoadTemplate();
            c1gxk.LJII = lynxPerfMetric.getTasmBinaryDecode();
            c1gxk.LJIIIIZZ = lynxPerfMetric.getTasmFinishLoadTemplate();
            c1gxk.LJIIIZ = lynxPerfMetric.getRenderPage();
            c1gxk.LJIIJJI = lynxPerfMetric.toJSONObject();
            lynxViewDataManager.getClass();
            if (lynxViewDataManager.LIZLLL()) {
                Lazy lazy = LynxProxy.LIZ;
                LynxProxy.LIZ(lynxViewDataManager.LIZJ());
                JSONObject jSONObject = c1gxk.LJIIJJI;
                if (jSONObject != null) {
                    try {
                        lynxViewDataManager.LIZIZ().containerInitTs = JSONObjectProtectorUtils.getLong(JSONObjectProtectorUtils.getJSONObject(jSONObject, "timing"), "init_end");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.im.lyn53", "ofirloper2rea2", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException(th);
                    }
                }
                LynxViewNavigationDataManager lynxViewNavigationDataManager = lynxViewDataManager.d;
                if (lynxViewNavigationDataManager != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFirstLoadPerfReady: ");
                    sb.append(lynxViewNavigationDataManager.j);
                    sb.append(", view: ");
                    sb.append(lynxViewNavigationDataManager.LIZJ());
                    MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
                    lynxViewNavigationDataManager.D = true;
                    C1GXK c1gxk2 = lynxViewNavigationDataManager.i;
                    C2338151GXq c2338151GXq = lynxViewNavigationDataManager.h;
                    c1gxk2.LJIIJ = c2338151GXq;
                    if (c2338151GXq != null) {
                        c2338151GXq.LJI = 3;
                    }
                    c1gxk.LIZ(0);
                    lynxViewNavigationDataManager.LJIIL();
                    Map<String, Object> map = lynxViewNavigationDataManager.i.LJIILJJIL;
                    lynxViewNavigationDataManager.i = c1gxk;
                    c1gxk.LJIILJJIL = map;
                    lynxViewNavigationDataManager.LJIIJJI();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    @Override // com.lynx.tasm.LynxViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageStart(java.lang.String r7) {
        /*
            r6 = this;
            com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager r4 = r6.a
            boolean r0 = r4.LIZLLL()
            if (r0 == 0) goto L94
            if (r7 == 0) goto L94
            X.1GXx r1 = r4.LIZIZ()
            X.1GXx r0 = r4.LIZIZ()
            java.lang.String r0 = r0.url
            r3 = 1
            r5 = 0
            if (r0 == 0) goto L95
            r0 = 1
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.containerReuse = r0
            X.1GXx r0 = r4.LIZIZ()
            r0.url = r7
            X.1GXx r2 = r4.LIZIZ()
            long r0 = com.bytedance.android.monitorV2.util.TouchUtil.getLastTouchTime()
            r2.clickStart = r0
            boolean r0 = r4.e
            if (r0 == 0) goto L44
            X.1GXx r0 = r4.LIZIZ()
            java.lang.Boolean r1 = r0.containerReuse
            java.lang.String r0 = "commonProps.containerReuse"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L67
        L44:
            com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager r0 = r4.d
            if (r0 == 0) goto L4b
            r0.onDestroy()
        L4b:
            com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager r2 = new com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager
            r2.<init>(r4)
            r4.d = r2
            com.lynx.tasm.LynxView r1 = r2.LIZJ()
            if (r1 == 0) goto L5d
            com.bytedance.android.monitorV2.standard.ContainerDataCache r0 = com.bytedance.android.monitorV2.standard.ContainerDataCache.INSTANCE
            r0.getAttachedMonitorIdAsync(r1, r2)
        L5d:
            X.1GXx r1 = r4.LIZIZ()
            java.lang.String r0 = X.C0AR9.LIZ()
            r1.navigationId = r0
        L67:
            r4.e = r5
            com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager r0 = r4.d
            if (r0 == 0) goto L70
            r0.LJI(r7)
        L70:
            com.lynx.tasm.LynxView r2 = r4.LIZJ()
            if (r2 == 0) goto L94
            boolean r0 = r2.isAttachedToWindow()
            r4.f = r0
            int r0 = r2.getVisibility()
            if (r0 == 0) goto L83
            r3 = 0
        L83:
            r4.g = r3
            com.bytedance.android.monitorV2.lynx.impl.LynxProxy.LIZ(r2)
            kotlin.Lazy r0 = com.bytedance.android.monitorV2.executor.HybridMonitorSingleExecutor.LIZ
            kotlin.jvm.internal.ALambdaS868S0100000_37 r1 = new kotlin.jvm.internal.ALambdaS868S0100000_37
            r0 = 41
            r1.<init>(r2, r0)
            com.bytedance.android.monitorV2.executor.HybridMonitorSingleExecutor.LIZ(r1)
        L94:
            return
        L95:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.lynx_helper.MonitorLynxViewClient.onPageStart(java.lang.String):void");
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) throws JSONException {
        if (lynxPerfMetric != null) {
            LynxViewDataManager lynxViewDataManager = this.a;
            lynxViewDataManager.getClass();
            if (lynxViewDataManager.LIZLLL()) {
                Lazy lazy = LynxProxy.LIZ;
                LynxProxy.LIZ(lynxViewDataManager.LIZJ());
                Lazy lazy2 = LynxProxy.LIZIZ;
                if (((C1901340zT7) lazy2.getValue()).LIZ() != null) {
                    C1901340zT7 c1901340zT7 = (C1901340zT7) lazy2.getValue();
                    c1901340zT7.getClass();
                    c1901340zT7.LJ = new WeakReference<>(lynxPerfMetric);
                    Object objLIZIZ = c1901340zT7.LIZIZ(new Object[0]);
                    if (objLIZIZ != null && ((Boolean) objLIZIZ).booleanValue()) {
                        JSONObject jSONObject = new JSONObject();
                        JsonUtils.safePut(jSONObject, "actualFMPDuration", Double.valueOf(lynxPerfMetric.getActualFMPDuration()));
                        JsonUtils.safePut(jSONObject, "actualFirstScreenEndTimeStamp", Double.valueOf(lynxPerfMetric.getActualFirstScreenEndTimeStamp()));
                        CustomInfo.Builder builder = new CustomInfo.Builder("lynx_actual_fmp");
                        builder.setMetric(jSONObject);
                        CustomInfo customInfo = builder.build();
                        LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                        LynxView lynxViewLIZJ = lynxViewDataManager.LIZJ();
                        Intrinsics.checkNotNullExpressionValue(customInfo, "customInfo");
                        instance.getClass();
                        LynxViewMonitor.LIZLLL(lynxViewLIZJ, customInfo);
                    }
                }
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) throws NumberFormatException {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        Map map3;
        if (Switches.lynxMonitor.isEnabled()) {
            HybridMonitorExecutor.INSTANCE.post(new ALambdaS576S0200000_51(this, (MonitorLynxViewClient) map2, (Map<String, Object>) 37));
        }
        LynxViewDataManager lynxViewDataManager = this.a;
        if (lynxViewDataManager.LIZLLL() && (lynxViewNavigationDataManager = lynxViewDataManager.d) != null) {
            lynxViewNavigationDataManager.i.LJIILJJIL = map;
            lynxViewNavigationDataManager.LJIIL();
            if (map != null) {
                Object obj = map.get("update_timings");
                if ((obj instanceof Map) && (map3 = (Map) obj) != null && map3.containsKey("__lynx_timing_actual_fmp")) {
                    if (Intrinsics.areEqual(lynxViewNavigationDataManager.b.b.LIZLLL, "perf_ready")) {
                        lynxViewNavigationDataManager.LJIIJ();
                        lynxViewNavigationDataManager.k.LIZIZ();
                    }
                    lynxViewNavigationDataManager.q.LIZ(4);
                }
            }
            lynxViewNavigationDataManager.LJ(true);
        }
    }
}
