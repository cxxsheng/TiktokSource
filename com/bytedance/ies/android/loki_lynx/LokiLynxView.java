package com.bytedance.ies.android.loki_lynx;

import X.C1516610pSa;
import X.C1517800pUV;
import X.C1519150pWg;
import X.C1519210pWm;
import X.C1519230pWo;
import X.C1519400pX5;
import X.C1519420pX7;
import X.C1553790qQY;
import X.C1561200qcV;
import X.C1561230qcY;
import X.C1573920qx1;
import X.C1573930qx2;
import X.C1574080qxH;
import X.C1574650qyC;
import X.C1574670qyE;
import X.C1574870qyY;
import X.C1575210qz6;
import X.C1575250qzA;
import X.C1575260qzB;
import X.InterfaceC1519220pWn;
import X.InterfaceC1573960qx5;
import X.InterfaceC1574630qyA;
import X.InterfaceC1574900qyb;
import X.InterfaceC21510018zv;
import Y.ACallableS128S0200000_35;
import Y.ACallableS64S0300000_35;
import android.content.Context;
import android.view.View;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.android.monitorV2.lynx_helper.LynxViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.component.ComponentSource;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_TYPE;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_lynx.utils.LokiMonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.TimingHandler;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiLynxView implements InterfaceC1573960qx5 {
    public static int LJIILL;
    public final Lazy LIZ;
    public LynxView LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public byte[] LJ;
    public TemplateBundle LJFF;
    public C1575250qzA LJI;
    public final Map<String, Object> LJII;
    public final LynxViewProvider LJIIIIZZ;
    public final TimingHandler.ExtraTimingInfo LJIIIZ;
    public volatile boolean LJIIJ;
    public volatile boolean LJIIJJI;
    public final C1574650qyC LJIIL;
    public final Context LJIILIIL;
    public final C1573920qx1 LJIILJJIL;

    @Override // X.InterfaceC1573960qx5
    public final void destroy() {
        LynxView lynxView = this.LIZIZ;
        if (lynxView != null) {
            lynxView.destroy();
        }
        this.LJIIJJI = false;
    }

    public final void LJFF() {
        InterfaceC21510018zv interfaceC21510018zv;
        C1574870qyY c1574870qyY;
        C1553790qQY c1553790qQYLIZLLL = this.LJIILJJIL.LJIIJ.LJ.LIZLLL();
        if (c1553790qQYLIZLLL != null && (c1574870qyY = c1553790qQYLIZLLL.LIZ) != null) {
            c1574870qyY.LIZLLL++;
        }
        LokiComponentMonitorSession componentMonitorSession = this.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.loadTemplateFinish();
        }
        LokiComponentContextHolder lokiComponentContextHolder = this.LJIILJJIL.LJIIJ;
        C1519400pX5 c1519400pX5 = lokiComponentContextHolder.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            lokiComponentContextHolder.LJ.LJIIIIZZ().onLoadTemplateFinish(interfaceC21510018zv);
        }
    }

    @Override // X.InterfaceC1573960qx5
    public final View realView() {
        LynxView lynxView;
        C1574650qyC c1574650qyC = this.LJIIL;
        if (c1574650qyC != null && (lynxView = (LynxView) c1574650qyC.LIZIZ()) != null) {
            C1575250qzA c1575250qzA = new C1575250qzA((InterfaceC1574630qyA) this.LIZ.getValue(), this.LJIILJJIL);
            this.LJI = c1575250qzA;
            lynxView.addLynxViewClient(c1575250qzA);
            this.LIZIZ = lynxView;
            this.LJIIJ = true;
            LIZLLL("确认完成异步初始化LynxView", null);
        }
        if (!this.LJIIJ) {
            LIZIZ();
        }
        LynxView lynxView2 = this.LIZIZ;
        if (lynxView2 == null) {
            return new View(this.LJIILIIL);
        }
        return lynxView2;
    }

    public final void LJI() {
        LIZLLL("LoadWithTemplateBundle", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZJ)), TuplesKt.to("is_loaded", Boolean.valueOf(this.LJIIJJI))));
        LokiComponentMonitorSession componentMonitorSession = this.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            boolean z = this.LJIIJJI;
            C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "render_with_bundle", componentMonitorSession.LJJII);
            c1519420pX7LIZ.LIZ(Boolean.valueOf(z), "is_loaded");
            c1519420pX7LIZ.LIZJ();
        }
    }

    public final void LIZIZ() {
        int iHashCode;
        List<String> listSplit$default;
        C1574670qyE c1574670qyE;
        String str;
        String str2;
        InterfaceC21510018zv interfaceC21510018zv;
        C1574080qxH componentConfig;
        if (!this.LJIIJ) {
            LokiComponentMonitorSession componentMonitorSession = this.LJIILJJIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession != null) {
                componentMonitorSession.LJIIJ();
            }
            Context context = this.LJIILIIL;
            C1573920qx1 c1573920qx1 = this.LJIILJJIL;
            LynxViewBuilder lynxViewBuilder = new LynxViewBuilder();
            C1573930qx2.LIZ(lynxViewBuilder, c1573920qx1, this.LJIIIIZZ, (InterfaceC1574630qyA) this.LIZ.getValue());
            LynxView lynxViewBuild = lynxViewBuilder.build(context);
            C1575250qzA c1575250qzA = new C1575250qzA((InterfaceC1574630qyA) this.LIZ.getValue(), c1573920qx1);
            this.LJI = c1575250qzA;
            lynxViewBuild.addLynxViewClient(c1575250qzA);
            this.LIZIZ = lynxViewBuild;
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init real lynxView, 当前hashcode = ");
            sb.append(hashCode());
            sb.append(", ");
            sb.append("real lynxView hashcode = ");
            LynxView lynxView = this.LIZIZ;
            if (lynxView != null) {
                iHashCode = lynxView.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            LokiLogger.LIZ("LokiLynxView", StringBuilderCache.release(sb));
            Map<String, Object> map = this.LJIILJJIL.LJII;
            if (!map.containsKey("containerID")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LYNX_");
                int i = LJIILL;
                LJIILL = i + 1;
                sb2.append(i);
                map.put("containerID", StringBuilderCache.release(sb2));
            }
            LynxView lynxView2 = this.LIZIZ;
            if (lynxView2 != null) {
                this.LJIIIIZZ.setView(lynxView2);
                C1519400pX5 c1519400pX5 = this.LJIILJJIL.LJIIJ.LIZ;
                if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null && (componentConfig = interfaceC21510018zv.getComponentConfig()) != null) {
                    c1574670qyE = componentConfig.LIZLLL;
                } else {
                    c1574670qyE = null;
                }
                String str3 = "";
                if (c1574670qyE == null || (str = c1574670qyE.LIZLLL) == null) {
                    str = "";
                }
                LynxViewMonitorConfig lynxViewMonitorConfig = new LynxViewMonitorConfig(str);
                if (c1574670qyE != null && (str2 = c1574670qyE.LIZJ) != null) {
                    str3 = str2;
                }
                lynxViewMonitorConfig.setVirtualAID(str3);
                lynxViewMonitorConfig.LJ = "Loki";
                LynxViewMonitorHelper.registerLynxMonitor(lynxView2, lynxViewMonitorConfig);
            }
            InterfaceC1519220pWn interfaceC1519220pWn = this.LJIILJJIL.LJIIJ.LIZLLL;
            if (interfaceC1519220pWn != null) {
                interfaceC1519220pWn.LIZLLL();
            }
            LynxView lynxView3 = this.LIZIZ;
            if (lynxView3 != null) {
                lynxView3.setGlobalProps(this.LJIILJJIL.LJII);
            }
            updateGlobalProps(this.LJII);
            ((LinkedHashMap) this.LJII).clear();
            String str4 = this.LJIILJJIL.LJIILJJIL;
            if (str4 != null && str4.length() != 0 && str4 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                for (String str5 : listSplit$default) {
                    if (!TypefaceCache.containsTypeface(str5)) {
                        TypefaceCache.cacheFullStyleTypefacesFromAssets(this.LJIILIIL.getAssets(), str5, "font/");
                    }
                }
            }
            this.LJIIJ = true;
            LokiComponentMonitorSession componentMonitorSession2 = this.LJIILJJIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession2 != null) {
                componentMonitorSession2.LIZ();
            }
            LIZLLL("确认完成初始化LynxView", null);
        }
    }

    @Override // X.InterfaceC1573960qx5
    public final void updateFontScale(float f) {
        LynxView lynxView = this.LIZIZ;
        if (lynxView != null) {
            lynxView.updateFontScacle(f);
        }
    }

    @Override // X.InterfaceC1573960qx5
    public final View LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LynxView lynxView = this.LIZIZ;
        if (lynxView != null) {
            return lynxView.findViewByName(name);
        }
        return null;
    }

    @Override // X.InterfaceC1573960qx5
    public final View findLynxViewByIdSelector(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LynxView lynxView = this.LIZIZ;
        if (lynxView != null) {
            return lynxView.findViewByIdSelector(id);
        }
        return null;
    }

    @Override // X.InterfaceC1573960qx5
    public final void updateGlobalProps(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        if (this.LIZIZ == null) {
            this.LJII.putAll(props);
            return;
        }
        InterfaceC1519220pWn interfaceC1519220pWn = this.LJIILJJIL.LJIIJ.LIZLLL;
        if (interfaceC1519220pWn != null) {
            interfaceC1519220pWn.LIZLLL();
        }
        LynxView lynxView = this.LIZIZ;
        if (lynxView == null) {
            return;
        }
        lynxView.updateGlobalProps(props);
    }

    public final void LJ(C1561200qcV c1561200qcV) {
        String absolutePath;
        try {
            this.LJIILJJIL.LJIIJ.LIZ(c1561200qcV.LIZLLL.transform());
            InputStream inputStreamLIZIZ = c1561200qcV.LIZIZ();
            if (inputStreamLIZIZ != null) {
                Throwable th = null;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ByteStreamsKt.copyTo$default(inputStreamLIZIZ, byteArrayOutputStream, 0, 2, null);
                        byte[] bytes = byteArrayOutputStream.toByteArray();
                        File file = c1561200qcV.LIZ;
                        if (file == null || (absolutePath = file.getAbsolutePath()) == null) {
                            absolutePath = c1561200qcV.LIZJ;
                        }
                        LJFF();
                        Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
                        LIZJ(bytes, absolutePath);
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(inputStreamLIZIZ, null);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_lynx.LokiLynxView", "readResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                th = th3;
                                CloseableKt.closeFinally(byteArrayOutputStream, th);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th = null;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        CatcherTrace.reportThrowable(th5, "c.b.ie.a.loki_lynx.LokiLynxView", "readResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    try {
                        throw th5;
                    } catch (Throwable th7) {
                        th = th7;
                        th = th5;
                        CloseableKt.closeFinally(inputStreamLIZIZ, th);
                        throw th;
                    }
                }
            } else {
                C1575250qzA c1575250qzA = this.LJI;
                if (c1575250qzA != null) {
                    c1575250qzA.onReceivedError(new LynxError("ResourceLoader stream empty", -100));
                }
            }
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.b.ie.a.loki_lynx.LokiLynxView", "readResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
            C1575250qzA c1575250qzA2 = this.LJI;
            if (c1575250qzA2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ResourceLoader stream write error, ");
                sb.append(th8.getMessage());
                c1575250qzA2.onReceivedError(new LynxError(StringBuilderCache.release(sb), -100));
            }
        }
    }

    @Override // X.InterfaceC1573960qx5
    public final void load(String url) {
        C1575210qz6 c1575210qz6LJIIIZ;
        byte[] bArr;
        InterfaceC21510018zv interfaceC21510018zv;
        C1574870qyY c1574870qyY;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZJ = url;
        if (!this.LJIIJ) {
            LIZIZ();
        }
        C1553790qQY c1553790qQYLIZLLL = this.LJIILJJIL.LJIIJ.LJ.LIZLLL();
        if (c1553790qQYLIZLLL != null && (c1574870qyY = c1553790qQYLIZLLL.LIZ) != null) {
            c1574870qyY.LIZJ++;
        }
        LIZLLL("尝试load", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", url), TuplesKt.to("is_loaded", Boolean.valueOf(this.LJIIJJI))));
        if (this.LJIIJJI && ((Boolean) LokiMonitorManager.LIZLLL.getValue()).booleanValue()) {
            LIZLLL("尝试reload", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", url)));
            LokiComponentMonitorSession componentMonitorSession = this.LJIILJJIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession != null) {
                componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "try_reload", componentMonitorSession.LJJII).LIZJ();
            }
            Map<String, Object> data = this.LJIILJJIL.LJII;
            Intrinsics.checkNotNullParameter(data, "data");
            LynxView lynxView = this.LIZIZ;
            if (lynxView != null) {
                lynxView.updateData(TemplateData.fromMap(data));
            }
            byte[] bArr2 = this.LJ;
            if (bArr2 != null) {
                LIZLLL("reload成功", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZJ))));
                LokiComponentMonitorSession componentMonitorSession2 = this.LJIILJJIL.LJIIJ.getComponentMonitorSession();
                if (componentMonitorSession2 != null) {
                    componentMonitorSession2.LJJIIJ.LIZ(componentMonitorSession2.LJJIII, componentMonitorSession2.LJJIFFI, "reload_success", componentMonitorSession2.LJJII).LIZJ();
                }
                if (C1561230qcY.LIZ(new ACallableS128S0200000_35(bArr2, this, 3)) != null) {
                    return;
                }
            }
            this.LJIIJJI = false;
            LIZLLL("reload失败", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZJ))));
            LokiComponentMonitorSession componentMonitorSession3 = this.LJIILJJIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession3 != null) {
                componentMonitorSession3.LJJIIJ.LIZ(componentMonitorSession3.LJJIII, componentMonitorSession3.LJJIFFI, "reload_fail", componentMonitorSession3.LJJII).LIZJ();
            }
            String str = this.LIZJ;
            if (str != null) {
                load(str);
                return;
            } else {
                LIZLLL("开始加载lynx模板", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LJIILJJIL.LJIIJ.LJFF.getTemplateUrl())), TuplesKt.to("error_msg", "reload url is empty")));
                return;
            }
        }
        if (this.LIZIZ != null) {
            LIZLLL("开始加载lynx模板", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZJ))));
            LokiComponentMonitorSession componentMonitorSession4 = this.LJIILJJIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession4 != null) {
                componentMonitorSession4.loadTemplateStart();
            }
            LokiComponentContextHolder lokiComponentContextHolder = this.LJIILJJIL.LJIIJ;
            C1519400pX5 c1519400pX5 = lokiComponentContextHolder.LIZ;
            if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
                lokiComponentContextHolder.LJ.LJIIIIZZ().onStartLoadTemplate(interfaceC21510018zv);
            }
            InterfaceC1574900qyb interfaceC1574900qyb = (InterfaceC1574900qyb) C1519210pWm.LIZ(InterfaceC1574900qyb.class);
            if (interfaceC1574900qyb != null && (c1575210qz6LJIIIZ = interfaceC1574900qyb.LJIIIZ(url)) != null && (bArr = c1575210qz6LJIIIZ.LIZIZ) != null) {
                LIZLLL("lynx模板命中PreloadCache", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZJ))));
                LokiComponentMonitorSession componentMonitorSession5 = this.LJIILJJIL.LJIIJ.getComponentMonitorSession();
                if (componentMonitorSession5 != null) {
                    componentMonitorSession5.LJJIIJ.LIZ(componentMonitorSession5.LJJIII, componentMonitorSession5.LJJIFFI, "load_template_from_cache", componentMonitorSession5.LJJII).LIZJ();
                    componentMonitorSession5.LJIIL.add("load_template_from_cache");
                    componentMonitorSession5.LJJI = "cache";
                }
                this.LJIILJJIL.LJIIJ.LIZ(ComponentSource.Cache);
                LJFF();
                if (C1561230qcY.LIZ(new ACallableS64S0300000_35(bArr, c1575210qz6LJIIIZ, this, 1)) != null) {
                    return;
                }
            }
            LIZLLL("lynx模板未命中PreloadCache", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", url)));
            ((InterfaceC1574630qyA) this.LIZ.getValue()).LIZJ(new C1575260qzB(this), url);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        LIZLLL("开始加载lynx模板", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", url), TuplesKt.to("error", "lynx view is NULL")));
    }

    public final void LIZLLL(String str, Map<String, Object> map) {
        C1519230pWo.LIZ(16, "lynx_view_process", str, this.LJIILJJIL.LJIIJ.LJ.LJI(), null, map);
    }

    public LokiLynxView(Context context, C1573920qx1 initParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LJIILIIL = context;
        this.LJIILJJIL = initParams;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 184));
        this.LIZ = lazy;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJII = linkedHashMap;
        LynxViewProvider lynxViewProvider = new LynxViewProvider(0);
        this.LJIIIIZZ = lynxViewProvider;
        TimingHandler.ExtraTimingInfo extraTimingInfo = new TimingHandler.ExtraTimingInfo();
        this.LJIIIZ = extraTimingInfo;
        extraTimingInfo.mOpenTime = System.currentTimeMillis();
        if (((Boolean) LokiMonitorManager.LJ.getValue()).booleanValue()) {
            C1574650qyC c1574650qyC = new C1574650qyC(context, initParams, lynxViewProvider, (InterfaceC1574630qyA) lazy.getValue(), linkedHashMap);
            this.LJIIL = c1574650qyC;
            C1517800pUV.LIZ(new ALambdaS884S0100000_53(c1574650qyC, 31));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(byte[] r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.loki_lynx.LokiLynxView.LIZJ(byte[], java.lang.String):void");
    }

    @Override // X.InterfaceC1573960qx5
    public final void sendEvent(String eventName, Object obj) throws JSONException {
        int iHashCode;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Lazy lazy = LokiLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LokiLynxView#sendEvent , 当前hashcode = ");
        sb.append(hashCode());
        sb.append(", ");
        sb.append("real lynxView hashcode = ");
        LynxView lynxView = this.LIZIZ;
        if (lynxView != null) {
            iHashCode = lynxView.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(", eventName = ");
        sb.append(eventName);
        LokiLogger.LIZ("LOKI_DISPATCH_EVENT", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        LynxView lynxView2 = this.LIZIZ;
        if (lynxView2 != null) {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            JSONObject jSONObject2 = new JSONObject();
            if (obj != null) {
                if (!(obj instanceof CharSequence) && !(obj instanceof JSONObject) && !(obj instanceof JSONArray)) {
                    if (obj instanceof ReadableMap) {
                        C1516610pSa.LIZ.getClass();
                        jSONObject2.put("data", C1516610pSa.LIZLLL((ReadableMap) obj));
                    } else if (obj instanceof ReadableArray) {
                        C1516610pSa.LIZ.getClass();
                        jSONObject2.put("data", C1516610pSa.LIZJ((ReadableArray) obj));
                    } else {
                        jSONObject2.put("data", new JSONObject());
                    }
                } else {
                    jSONObject2.put("data", obj);
                }
            }
            jSONObject2.put("containerId", this.LJIILJJIL.LJIIJ.LJFF.getComponentId());
            jSONObject2.put("protocolVersion", "unspecified");
            C1516610pSa.LIZ.getClass();
            javaOnlyArray.pushMap(C1516610pSa.LIZIZ(jSONObject2));
            lynxView2.sendGlobalEvent(eventName, javaOnlyArray);
        }
        try {
            InterfaceC1519220pWn interfaceC1519220pWn = this.LJIILJJIL.LJIIJ.LIZLLL;
            Unit unit = null;
            if (interfaceC1519220pWn != null) {
                METHOD_TYPE method_type = METHOD_TYPE.EVENT;
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                String name = threadCurrentThread.getName();
                Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                if (obj instanceof JSONObject) {
                    jSONObject = (JSONObject) obj;
                } else {
                    jSONObject = null;
                }
                new C1519150pWg(method_type, jCurrentTimeMillis, name, eventName, jSONObject, null, METHOD_STATUS.SUCCESS, System.currentTimeMillis() - jCurrentTimeMillis);
                interfaceC1519220pWn.LIZ();
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_lynx.LokiLynxView", "sene", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
