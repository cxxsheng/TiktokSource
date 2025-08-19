package com.bytedance.android.monitor.lynx_helper;

import X.C1GXU;
import X.C2338231GXy;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import com.bytedance.android.monitor.lynx_helper.LynxMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.PerformerBox;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LynxMonitorHelper {
    public static final LynxMonitorHelper INSTANCE = new LynxMonitorHelper();

    @JvmStatic
    public static final C2338231GXy lynxErrorToMonitorErrorData$lynx_helper_release(LynxError lynxError) {
        C2338231GXy c2338231GXy = new C2338231GXy();
        lynxErrorToMonitorErrorData$lynx_helper_release(lynxError, c2338231GXy);
        return c2338231GXy;
    }

    @JvmStatic
    public static final C1GXU perfMetricToMonitorPerfData$lynx_helper_release(LynxPerfMetric lynxPerfMetric) {
        C1GXU c1gxu = new C1GXU();
        perfMetricToMonitorPerfData$lynx_helper_release(lynxPerfMetric, c1gxu);
        return c1gxu;
    }

    @JvmStatic
    public static final void lynxErrorToMonitorErrorData$lynx_helper_release(LynxError lynxError, C2338231GXy c2338231GXy) {
        c2338231GXy.LIZIZ = "lynx_error";
        c2338231GXy.LIZJ = lynxError.getErrorCode();
        c2338231GXy.LIZLLL = lynxError.getMsg();
    }

    @JvmStatic
    public static final void registerLynxMonitor(final LynxView lynxView, LynxMonitorConfig lynxMonitorConfig) {
        if (lynxMonitorConfig.getEnableMonitor()) {
            LynxMonitor lynxMonitor = LynxMonitor.LJIIIIZZ;
            ((WeakHashMap) LynxMonitor.LJIIIIZZ.LIZ.LIZ).put(lynxView, lynxMonitorConfig);
            lynxView.addLynxViewClient(new LynxViewClient(lynxView) { // from class: X.1GXW
                public final C1GXX a = new C1GXX();
                public final LynxView b;

                @Override // com.lynx.tasm.LynxViewClient
                public final void onPageUpdate() {
                    super.onPageUpdate();
                    C1GXX c1gxx = this.a;
                    LynxView lynxView2 = this.b;
                    c1gxx.getClass();
                    C1GXX.LIZJ(lynxView2);
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onFirstScreen() {
                    super.onFirstScreen();
                    C1GXX c1gxx = this.a;
                    LynxView lynxView2 = this.b;
                    c1gxx.getClass();
                    if (C1GXX.LIZJ(lynxView2)) {
                        C2338201GXv c2338201GXvLIZ = LynxMonitor.LJIIIIZZ.LIZJ.LIZ(lynxView2);
                        if (c2338201GXvLIZ != null) {
                            c2338201GXvLIZ.LIZJ = System.currentTimeMillis();
                        }
                        c1gxx.LIZ(lynxView2);
                    }
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onRuntimeReady() {
                    super.onRuntimeReady();
                    C1GXX c1gxx = this.a;
                    LynxView lynxView2 = this.b;
                    c1gxx.getClass();
                    if (C1GXX.LIZJ(lynxView2)) {
                        C2338201GXv c2338201GXvLIZ = LynxMonitor.LJIIIIZZ.LIZJ.LIZ(lynxView2);
                        if (c2338201GXvLIZ != null) {
                            c2338201GXvLIZ.LIZLLL = System.currentTimeMillis();
                        }
                        c1gxx.LIZ(lynxView2);
                    }
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onDestroy() {
                    String str;
                    C1GXX c1gxx = this.a;
                    LynxView lynxView2 = this.b;
                    c1gxx.getClass();
                    LynxMonitor lynxMonitor2 = LynxMonitor.LJIIIIZZ;
                    C2338201GXv c2338201GXvLIZ = lynxMonitor2.LIZJ.LIZ(lynxView2);
                    if (C1GXX.LIZJ(lynxView2)) {
                        C2338211GXw c2338211GXwLIZJ = lynxMonitor2.LIZIZ.LIZJ(lynxView2);
                        if (c2338211GXwLIZJ != null) {
                            str = c2338211GXwLIZJ.LIZIZ;
                        } else {
                            str = null;
                        }
                        if (!lynxMonitor2.LIZ(str, PerformerBox.TYPE)) {
                            C1GXU c1gxu = new C1GXU();
                            if (c2338201GXvLIZ != null && c2338201GXvLIZ.LJ && c2338201GXvLIZ.LJFF) {
                                c1gxu.LJIILIIL = 2;
                                C1553440qPz.LIZJ("LynxState");
                            } else {
                                c1gxu.LJIILIIL = 3;
                                C1553440qPz.LIZJ("LynxState");
                            }
                            lynxMonitor2.LJIIJJI(c1gxu, lynxView2);
                        }
                    }
                    super.onDestroy();
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onLoadSuccess() {
                    super.onLoadSuccess();
                    C1GXX c1gxx = this.a;
                    LynxView lynxView2 = this.b;
                    c1gxx.getClass();
                    LynxMonitor lynxMonitor2 = LynxMonitor.LJIIIIZZ;
                    C2338211GXw c2338211GXwLIZJ = lynxMonitor2.LIZIZ.LIZJ(lynxView2);
                    if (c2338211GXwLIZJ == null) {
                        c2338211GXwLIZJ = lynxMonitor2.LIZIZ.LIZIZ(lynxView2);
                    }
                    String pageVersion = lynxView2.getPageVersion();
                    Intrinsics.checkExpressionValueIsNotNull(pageVersion, "view.pageVersion");
                    c2338211GXwLIZJ.LJIIJ = pageVersion;
                    String str = c2338211GXwLIZJ.LIZIZ;
                    if (C1GXX.LIZJ(lynxView2)) {
                        C2338201GXv c2338201GXvLIZ = lynxMonitor2.LIZJ.LIZ(lynxView2);
                        if (c2338201GXvLIZ != null) {
                            c2338201GXvLIZ.LIZIZ = System.currentTimeMillis();
                        }
                        LynxMonitorConfig lynxMonitorConfigLIZ = lynxMonitor2.LIZ.LIZ(lynxView2);
                        if (lynxMonitorConfigLIZ != null && lynxMonitorConfigLIZ.getEnableBlankReport()) {
                            C1GXX.LIZIZ().getClass();
                            if (!(!Intrinsics.areEqual(lynxMonitorConfigLIZ.getBlankDetectType(), "detect_when_load_success")) && !lynxMonitor2.LIZ(str, "blank")) {
                                C2338041GXf c2338041GXf = new C2338041GXf(lynxView2, lynxMonitorConfigLIZ.getBlankDetectCallback());
                                c2338041GXf.b = true;
                                new PthreadTimer("LynxViewLifeCycleDelegate").schedule(c2338041GXf, 2000L);
                            }
                        }
                    }
                }

                {
                    this.b = lynxView;
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onPageStart(String str) {
                    super.onPageStart(str);
                    this.a.LIZLLL(this.b, str);
                }

                @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
                public final void onReceivedError(LynxError lynxError) {
                    C2338231GXy c2338231GXyLynxErrorToMonitorErrorData$lynx_helper_release;
                    super.onReceivedError(lynxError);
                    if (lynxError != null && (c2338231GXyLynxErrorToMonitorErrorData$lynx_helper_release = LynxMonitorHelper.lynxErrorToMonitorErrorData$lynx_helper_release(lynxError)) != null) {
                        C1GXX c1gxx = this.a;
                        LynxView lynxView2 = this.b;
                        c1gxx.getClass();
                        if (C1GXX.LIZJ(lynxView2)) {
                            LynxMonitor lynxMonitor2 = LynxMonitor.LJIIIIZZ;
                            lynxMonitor2.LJIIIZ(c2338231GXyLynxErrorToMonitorErrorData$lynx_helper_release, lynxView2);
                            int i = c2338231GXyLynxErrorToMonitorErrorData$lynx_helper_release.LIZJ;
                            if (i == 100 || i == 103) {
                                C1GXU c1gxu = new C1GXU();
                                c1gxu.LJIILIIL = 1;
                                C1553440qPz.LIZJ("LynxState");
                                lynxMonitor2.LJIIJJI(c1gxu, lynxView2);
                            }
                        }
                    }
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) throws JSONException {
                    C1GXU c1gxuPerfMetricToMonitorPerfData$lynx_helper_release;
                    C2338211GXw c2338211GXwLIZJ;
                    super.onFirstLoadPerfReady(lynxPerfMetric);
                    if (lynxPerfMetric != null && (c1gxuPerfMetricToMonitorPerfData$lynx_helper_release = LynxMonitorHelper.perfMetricToMonitorPerfData$lynx_helper_release(lynxPerfMetric)) != null) {
                        C1GXX c1gxx = this.a;
                        LynxView lynxView2 = this.b;
                        c1gxx.getClass();
                        LynxMonitor lynxMonitor2 = LynxMonitor.LJIIIIZZ;
                        C2338211GXw c2338211GXwLIZJ2 = lynxMonitor2.LIZIZ.LIZJ(lynxView2);
                        if (c2338211GXwLIZJ2 == null) {
                            c2338211GXwLIZJ2 = lynxMonitor2.LIZIZ.LIZIZ(lynxView2);
                        }
                        JSONObject jSONObject = c1gxuPerfMetricToMonitorPerfData$lynx_helper_release.LJIIL;
                        if (jSONObject != null) {
                            try {
                                c2338211GXwLIZJ2.LJII = JSONObjectProtectorUtils.getLong(JSONObjectProtectorUtils.getJSONObject(jSONObject, "timing"), "init_end");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.mon.ly.LynxViewLifeCycleDelegate", "ofirloper2rea2", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (C1GXX.LIZJ(lynxView2)) {
                            c1gxuPerfMetricToMonitorPerfData$lynx_helper_release.LJIILIIL = 0;
                            C1553440qPz.LIZJ("LynxState");
                            c1gxx.LIZIZ = c1gxuPerfMetricToMonitorPerfData$lynx_helper_release;
                            c1gxx.LIZ(lynxView2);
                            LynxMonitor lynxMonitor3 = LynxMonitor.LJIIIIZZ;
                            LynxMonitorConfig lynxMonitorConfigLIZ = lynxMonitor3.LIZ.LIZ(lynxView2);
                            if (lynxMonitorConfigLIZ != null && lynxMonitorConfigLIZ.getEnableAB() && (c2338211GXwLIZJ = lynxMonitor3.LIZIZ.LIZJ(lynxView2)) != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                C1GVX.LJIIIIZZ(jSONObject2, "prefEnable", String.valueOf(lynxMonitorConfigLIZ.getEnablePerfReport()));
                                C1GVX.LJIIIIZZ(jSONObject2, "url", c2338211GXwLIZJ.LIZ);
                                C1GVX.LJIIIIZZ(jSONObject2, "container_type", "lynx");
                                JSONObject jSONObject3 = new JSONObject();
                                C1GVX.LJII(jSONObject3, "tti", Double.valueOf(c1gxuPerfMetricToMonitorPerfData$lynx_helper_release.LIZLLL));
                                if (lynxMonitorConfigLIZ.getMonitor() != null) {
                                    lynxMonitor3.LJIIIIZZ(lynxView2, "performance_test", lynxView2.getTemplateUrl(), jSONObject2, jSONObject3, null, null, null, true);
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    @JvmStatic
    public static final void perfMetricToMonitorPerfData$lynx_helper_release(LynxPerfMetric lynxPerfMetric, C1GXU c1gxu) {
        c1gxu.LIZIZ = lynxPerfMetric.getFirsPageLayout();
        c1gxu.LIZJ = lynxPerfMetric.getFirsPageLayout();
        c1gxu.LIZLLL = lynxPerfMetric.getTti();
        c1gxu.LJ = lynxPerfMetric.getLayout();
        c1gxu.LJFF = lynxPerfMetric.getDiffRootCreate();
        c1gxu.LJI = lynxPerfMetric.getDiffSameRoot();
        c1gxu.LJII = lynxPerfMetric.getTasmEndDecodeFinishLoadTemplate();
        c1gxu.LJIIIIZZ = lynxPerfMetric.getTasmBinaryDecode();
        c1gxu.LJIIIZ = lynxPerfMetric.getTasmFinishLoadTemplate();
        c1gxu.LJIIJ = lynxPerfMetric.getRenderPage();
        c1gxu.LJIIL = lynxPerfMetric.toJSONObject();
    }
}
