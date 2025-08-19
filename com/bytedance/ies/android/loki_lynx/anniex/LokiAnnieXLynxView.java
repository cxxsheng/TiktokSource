package com.bytedance.ies.android.loki_lynx.anniex;

import X.C1516610pSa;
import X.C1517800pUV;
import X.C1519150pWg;
import X.C1519210pWm;
import X.C1519230pWo;
import X.C1519320pWx;
import X.C1519400pX5;
import X.C1519420pX7;
import X.C1553790qQY;
import X.C1561230qcY;
import X.C1573920qx1;
import X.C1574080qxH;
import X.C1574640qyB;
import X.C1574670qyE;
import X.C1574870qyY;
import X.C1575210qz6;
import X.C1575250qzA;
import X.InterfaceC1519220pWn;
import X.InterfaceC1573960qx5;
import X.InterfaceC1574900qyb;
import X.InterfaceC21510018zv;
import Y.ACallableS128S0200000_35;
import Y.ACallableS64S0300000_35;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.android.monitorV2.lynx_helper.LynxViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.android.loki_api.component.ComponentSource;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_TYPE;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_component.resource.ResourceLoader;
import com.bytedance.ies.android.loki_lynx.anniex.util.AnnieXCreateExtKt;
import com.bytedance.ies.android.loki_lynx.utils.LokiMonitorManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.TimingHandler;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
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
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiAnnieXLynxView implements InterfaceC1573960qx5 {
    public static int LJIIZILJ;
    public AnnieXLynxView LIZ;
    public String LIZIZ;
    public String LIZJ;
    public byte[] LIZLLL;
    public TemplateBundle LJ;
    public C1575250qzA LJFF;
    public final Map<String, Object> LJI;
    public final LynxViewProvider LJII;
    public final TimingHandler.ExtraTimingInfo LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public volatile boolean LJIIJ;
    public final C1574640qyB LJIIJJI;
    public final ContextProviderFactory LJIIL;
    public final Lazy LJIILIIL;
    public AnnieXLynxModel LJIILJJIL;
    public final Context LJIILL;
    public final C1573920qx1 LJIILLIIL;

    @Override // X.InterfaceC1573960qx5
    public final void destroy() {
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        this.LJIIJ = false;
    }

    public final void LJI() {
        InterfaceC21510018zv interfaceC21510018zv;
        C1574870qyY c1574870qyY;
        C1553790qQY c1553790qQYLIZLLL = this.LJIILLIIL.LJIIJ.LJ.LIZLLL();
        if (c1553790qQYLIZLLL != null && (c1574870qyY = c1553790qQYLIZLLL.LIZ) != null) {
            c1574870qyY.LIZLLL++;
        }
        LokiComponentMonitorSession componentMonitorSession = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.loadTemplateFinish();
        }
        LokiComponentContextHolder lokiComponentContextHolder = this.LJIILLIIL.LJIIJ;
        C1519400pX5 c1519400pX5 = lokiComponentContextHolder.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            lokiComponentContextHolder.LJ.LJIIIIZZ().onLoadTemplateFinish(interfaceC21510018zv);
        }
    }

    public final void LJII() {
        LJ("LoadWithTemplateBundle", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZIZ)), TuplesKt.to("is_loaded", Boolean.valueOf(this.LJIIJ))));
        LokiComponentMonitorSession componentMonitorSession = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            boolean z = this.LJIIJ;
            C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "render_with_bundle", componentMonitorSession.LJJII);
            c1519420pX7LIZ.LIZ(Boolean.valueOf(z), "is_loaded");
            c1519420pX7LIZ.LIZJ();
        }
    }

    @Override // X.InterfaceC1573960qx5
    public final View realView() {
        AnnieXLynxView annieXLynxView;
        C1574640qyB c1574640qyB = this.LJIIJJI;
        if (c1574640qyB != null && (annieXLynxView = (AnnieXLynxView) c1574640qyB.LIZIZ()) != null) {
            C1575250qzA c1575250qzA = new C1575250qzA((ResourceLoader) this.LJIILIIL.getValue(), this.LJIILLIIL);
            this.LJFF = c1575250qzA;
            annieXLynxView.addLynxViewClient(c1575250qzA);
            annieXLynxView.addCustomMethodFinder(new C1519320pWx(this.LJIIL), 0);
            this.LIZ = annieXLynxView;
            this.LJIIIZ = true;
            LJ("确认完成异步初始化LynxView", null);
        }
        if (!this.LJIIIZ) {
            LIZIZ();
        }
        AnnieXLynxView annieXLynxView2 = this.LIZ;
        if (annieXLynxView2 == null) {
            return new View(this.LJIILL);
        }
        return annieXLynxView2;
    }

    public final void LIZIZ() {
        int iHashCode;
        List<String> listSplit$default;
        C1574670qyE c1574670qyE;
        String str;
        String str2;
        InterfaceC21510018zv interfaceC21510018zv;
        C1574080qxH componentConfig;
        if (!this.LJIIIZ) {
            LokiComponentMonitorSession componentMonitorSession = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession != null) {
                componentMonitorSession.LJIIJ();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Context context = this.LJIILL;
            C1573920qx1 c1573920qx1 = this.LJIILLIIL;
            this.LJIILJJIL = AnnieXCreateExtKt.LIZ(c1573920qx1, this.LJII, (ResourceLoader) this.LJIILIIL.getValue());
            AnnieX annieX = AnnieX.INSTANCE;
            AnnieXLynxModel annieXLynxModel = this.LJIILJJIL;
            Intrinsics.checkNotNull(annieXLynxModel);
            AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(annieX, context, annieXLynxModel);
            C1575250qzA c1575250qzA = new C1575250qzA((ResourceLoader) this.LJIILIIL.getValue(), c1573920qx1);
            this.LJFF = c1575250qzA;
            annieXLynxViewCreateLynxView.addLynxViewClient(c1575250qzA);
            annieXLynxViewCreateLynxView.addCustomMethodFinder(new C1519320pWx(this.LJIIL), 0);
            this.LIZ = annieXLynxViewCreateLynxView;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init real lynxView, 当前hashcode = ");
            sb.append(hashCode());
            sb.append(", ");
            sb.append("real lynxView hashcode = ");
            AnnieXLynxView annieXLynxView = this.LIZ;
            if (annieXLynxView != null) {
                iHashCode = annieXLynxView.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            LokiLogger.LIZ("LokiAnnieXLynxView", StringBuilderCache.release(sb));
            Map<String, Object> map = this.LJIILLIIL.LJII;
            if (!map.containsKey("containerID")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LYNX_");
                int i = LJIIZILJ;
                LJIIZILJ = i + 1;
                sb2.append(i);
                map.put("containerID", StringBuilderCache.release(sb2));
            }
            AnnieXLynxView annieXLynxView2 = this.LIZ;
            if (annieXLynxView2 != null) {
                this.LJII.setView(annieXLynxView2);
                C1519400pX5 c1519400pX5 = this.LJIILLIIL.LJIIJ.LIZ;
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
                lynxViewMonitorConfig.LJ = "AnnieX";
                LynxViewMonitorHelper.registerLynxMonitor(annieXLynxView2, lynxViewMonitorConfig);
            }
            InterfaceC1519220pWn interfaceC1519220pWn = this.LJIILLIIL.LJIIJ.LIZLLL;
            if (interfaceC1519220pWn != null) {
                interfaceC1519220pWn.LIZLLL();
            }
            InterfaceC1519220pWn interfaceC1519220pWn2 = this.LJIILLIIL.LJIIJ.LIZLLL;
            if (interfaceC1519220pWn2 != null) {
                interfaceC1519220pWn2.LIZLLL();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("opt_loki_destroy", Boolean.TRUE);
            linkedHashMap.putAll(this.LJIILLIIL.LJII);
            linkedHashMap.putAll(this.LJI);
            AnnieXLynxView annieXLynxView3 = this.LIZ;
            if (annieXLynxView3 != null) {
                annieXLynxView3.setGlobalProps(linkedHashMap);
            }
            ((LinkedHashMap) this.LJI).clear();
            String str4 = this.LJIILLIIL.LJIILJJIL;
            if (str4 != null && str4.length() != 0 && str4 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                for (String str5 : listSplit$default) {
                    if (!TypefaceCache.containsTypeface(str5)) {
                        TypefaceCache.cacheFullStyleTypefacesFromAssets(this.LJIILL.getAssets(), str5, "font/");
                    }
                }
            }
            this.LJIIIZ = true;
            LokiComponentMonitorSession componentMonitorSession2 = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession2 != null) {
                componentMonitorSession2.LIZ();
            }
            LokiComponentMonitorSession componentMonitorSession3 = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession3 != null) {
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                C1519420pX7 c1519420pX7LIZ = componentMonitorSession3.LJJIIJ.LIZ(componentMonitorSession3.LJJIII, componentMonitorSession3.LJJIFFI, "create_lynx_view", componentMonitorSession3.LJJII);
                c1519420pX7LIZ.LIZ(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), "create_lynx_view_duration");
                c1519420pX7LIZ.LIZ(Long.valueOf(jCurrentTimeMillis3), "create_lynx_view_other_duration");
                c1519420pX7LIZ.LIZJ();
                componentMonitorSession3.LJIIL.add("create_lynx_view");
            }
            LJ("确认完成初始化LynxView", null);
        }
    }

    @Override // X.InterfaceC1573960qx5
    public final void updateFontScale(float f) {
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            annieXLynxView.updateFontScacle(f);
        }
    }

    @Override // X.InterfaceC1573960qx5
    public final View LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            return annieXLynxView.findViewByName(name);
        }
        return null;
    }

    @Override // X.InterfaceC1573960qx5
    public final View findLynxViewByIdSelector(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            return annieXLynxView.findViewByIdSelector(id);
        }
        return null;
    }

    @Override // X.InterfaceC1573960qx5
    public final void updateGlobalProps(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        if (this.LIZ == null) {
            this.LJI.putAll(props);
            return;
        }
        InterfaceC1519220pWn interfaceC1519220pWn = this.LJIILLIIL.LJIIJ.LIZLLL;
        if (interfaceC1519220pWn != null) {
            interfaceC1519220pWn.LIZLLL();
        }
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView == null) {
            return;
        }
        annieXLynxView.updateGlobalProps(props);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037 A[Catch: all -> 0x008d, TryCatch #4 {all -> 0x008d, blocks: (B:3:0x0008, B:5:0x0013, B:12:0x0026, B:20:0x0039, B:29:0x0066, B:47:0x0080, B:48:0x0083, B:49:0x0084, B:13:0x0029, B:14:0x002c, B:15:0x002f, B:16:0x0032, B:19:0x0037, B:23:0x0043, B:28:0x0063, B:38:0x0073, B:39:0x0076, B:24:0x0049, B:26:0x0056, B:27:0x0058), top: B:61:0x0008, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.forest.model.Response r11) {
        /*
            r10 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "readResourceInfo"
            java.lang.String r4 = "c.b.ie.a.loki_lynx.ann1.LokiAnnieXLynxView"
            X.0qx1 r0 = r10.LJIILLIIL     // Catch: java.lang.Throwable -> L8d
            com.bytedance.ies.android.loki_base.LokiComponentContextHolder r3 = r0.LJIIJ     // Catch: java.lang.Throwable -> L8d
            com.bytedance.forest.model.ResourceFrom r0 = r11.getFrom()     // Catch: java.lang.Throwable -> L8d
            r2 = 2
            if (r0 == 0) goto L37
            int[] r1 = X.C1528350plW.LIZ     // Catch: java.lang.Throwable -> L8d
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> L8d
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L8d
            r0 = 1
            if (r1 == r0) goto L32
            if (r1 == r2) goto L2f
            r0 = 3
            if (r1 == r0) goto L2c
            r0 = 4
            if (r1 == r0) goto L29
            com.bytedance.ies.android.loki_api.component.ComponentSource r0 = com.bytedance.ies.android.loki_api.component.ComponentSource.Unknown     // Catch: java.lang.Throwable -> L8d
            goto L34
        L29:
            com.bytedance.ies.android.loki_api.component.ComponentSource r0 = com.bytedance.ies.android.loki_api.component.ComponentSource.Unknown     // Catch: java.lang.Throwable -> L8d
            goto L34
        L2c:
            com.bytedance.ies.android.loki_api.component.ComponentSource r0 = com.bytedance.ies.android.loki_api.component.ComponentSource.Cache     // Catch: java.lang.Throwable -> L8d
            goto L34
        L2f:
            com.bytedance.ies.android.loki_api.component.ComponentSource r0 = com.bytedance.ies.android.loki_api.component.ComponentSource.CDN     // Catch: java.lang.Throwable -> L8d
            goto L34
        L32:
            com.bytedance.ies.android.loki_api.component.ComponentSource r0 = com.bytedance.ies.android.loki_api.component.ComponentSource.Gecko     // Catch: java.lang.Throwable -> L8d
        L34:
            if (r0 == 0) goto L37
            goto L39
        L37:
            com.bytedance.ies.android.loki_api.component.ComponentSource r0 = com.bytedance.ies.android.loki_api.component.ComponentSource.Unknown     // Catch: java.lang.Throwable -> L8d
        L39:
            r3.LIZ(r0)     // Catch: java.lang.Throwable -> L8d
            java.io.InputStream r9 = r11.provideInputStream()     // Catch: java.lang.Throwable -> L8d
            if (r9 == 0) goto L84
            r8 = 0
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L77
            r3.<init>()     // Catch: java.lang.Throwable -> L77
            r0 = 0
            kotlin.io.ByteStreamsKt.copyTo$default(r9, r3, r0, r2, r8)     // Catch: java.lang.Throwable -> L6a
            byte[] r2 = r3.toByteArray()     // Catch: java.lang.Throwable -> L6a
            java.lang.String r1 = r11.getFilePath()     // Catch: java.lang.Throwable -> L6a
            if (r1 != 0) goto L58
            java.lang.String r1 = r10.LIZIZ     // Catch: java.lang.Throwable -> L6a
        L58:
            r10.LJI()     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> L6a
            r10.LIZJ(r2, r1)     // Catch: java.lang.Throwable -> L6a
            kotlin.io.CloseableKt.closeFinally(r3, r8)     // Catch: java.lang.Throwable -> L77
            kotlin.io.CloseableKt.closeFinally(r9, r8)     // Catch: java.lang.Throwable -> L8d
            return
        L6a:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L71
            throw r1     // Catch: java.lang.Throwable -> L6f
        L6f:
            r0 = move-exception
            goto L73
        L71:
            r0 = move-exception
            r1 = r8
        L73:
            kotlin.io.CloseableKt.closeFinally(r3, r1)     // Catch: java.lang.Throwable -> L77
            throw r0     // Catch: java.lang.Throwable -> L77
        L77:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L7e
            throw r1     // Catch: java.lang.Throwable -> L7c
        L7c:
            r0 = move-exception
            goto L80
        L7e:
            r0 = move-exception
            r1 = r8
        L80:
            kotlin.io.CloseableKt.closeFinally(r9, r1)     // Catch: java.lang.Throwable -> L8d
            throw r0     // Catch: java.lang.Throwable -> L8d
        L84:
            X.0wKg r0 = new X.0wKg     // Catch: java.lang.Throwable -> L8d
            r0.<init>()     // Catch: java.lang.Throwable -> L8d
            com.lynx.tasm.utils.UIThreadUtils.runOnUiThread(r0)     // Catch: java.lang.Throwable -> L8d
            return
        L8d:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r6, r7)
            X.0wKf r0 = new X.0wKf
            r0.<init>()
            com.lynx.tasm.utils.UIThreadUtils.runOnUiThread(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.loki_lynx.anniex.LokiAnnieXLynxView.LJFF(com.bytedance.forest.model.Response):void");
    }

    public final void LIZLLL(String str) throws Throwable {
        C1575210qz6 c1575210qz6LJIIIZ;
        byte[] bArr;
        InterfaceC21510018zv interfaceC21510018zv;
        if (this.LIZ != null) {
            LJ("开始加载lynx模板", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZIZ))));
            LokiComponentMonitorSession componentMonitorSession = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession != null) {
                componentMonitorSession.loadTemplateStart();
            }
            LokiComponentContextHolder lokiComponentContextHolder = this.LJIILLIIL.LJIIJ;
            C1519400pX5 c1519400pX5 = lokiComponentContextHolder.LIZ;
            if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
                lokiComponentContextHolder.LJ.LJIIIIZZ().onStartLoadTemplate(interfaceC21510018zv);
            }
            InterfaceC1574900qyb interfaceC1574900qyb = (InterfaceC1574900qyb) C1519210pWm.LIZ(InterfaceC1574900qyb.class);
            String sessionId = null;
            if (interfaceC1574900qyb != null && (c1575210qz6LJIIIZ = interfaceC1574900qyb.LJIIIZ(str)) != null && (bArr = c1575210qz6LJIIIZ.LIZIZ) != null) {
                LJ("lynx模板命中PreloadCache", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZIZ))));
                LokiComponentMonitorSession componentMonitorSession2 = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
                if (componentMonitorSession2 != null) {
                    componentMonitorSession2.LJJIIJ.LIZ(componentMonitorSession2.LJJIII, componentMonitorSession2.LJJIFFI, "load_template_from_cache", componentMonitorSession2.LJJII).LIZJ();
                    componentMonitorSession2.LJIIL.add("load_template_from_cache");
                    componentMonitorSession2.LJJI = "cache";
                }
                this.LJIILLIIL.LJIIJ.LIZ(ComponentSource.Cache);
                LJI();
                if (C1561230qcY.LIZ(new ACallableS64S0300000_35(bArr, c1575210qz6LJIIIZ, this, 0)) != null) {
                    return;
                }
            }
            LJ("lynx模板未命中PreloadCache", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", str)));
            ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(this, 66);
            ForestLoader forestLoader = ForestLoader.INSTANCE;
            Forest forest = (Forest) ((ResourceLoader) this.LJIILIIL.getValue()).LIZIZ.getValue();
            AnnieXLynxModel annieXLynxModel = this.LJIILJJIL;
            if (annieXLynxModel != null) {
                sessionId = annieXLynxModel.getSessionId();
            }
            Scene scene = Scene.LYNX_TEMPLATE;
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
            ForestLoader.loadAsync$default(forestLoader, forest, str, "ttnet", scene, sessionId, null, Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper), ThreadMethodProxy.currentThread()), null, aLambdaS915S0100000_31, BalanceExecutionNormalLow.ID, null);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        LJ("开始加载lynx模板", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", str), TuplesKt.to("error", "lynx view is NULL")));
    }

    @Override // X.InterfaceC1573960qx5
    public final void load(final String url) throws Throwable {
        C1574670qyE c1574670qyE;
        C1574870qyY c1574870qyY;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZIZ = url;
        if (!this.LJIIIZ) {
            LIZIZ();
        }
        C1553790qQY c1553790qQYLIZLLL = this.LJIILLIIL.LJIIJ.LJ.LIZLLL();
        if (c1553790qQYLIZLLL != null && (c1574870qyY = c1553790qQYLIZLLL.LIZ) != null) {
            c1574870qyY.LIZJ++;
        }
        LJ("尝试load", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", url), TuplesKt.to("is_loaded", Boolean.valueOf(this.LJIIJ))));
        if (this.LJIIJ && ((Boolean) LokiMonitorManager.LIZLLL.getValue()).booleanValue()) {
            LJ("尝试reload", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", url)));
            LokiComponentMonitorSession componentMonitorSession = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession != null) {
                componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "try_reload", componentMonitorSession.LJJII).LIZJ();
            }
            Map<String, Object> data = this.LJIILLIIL.LJII;
            Intrinsics.checkNotNullParameter(data, "data");
            AnnieXLynxView annieXLynxView = this.LIZ;
            if (annieXLynxView != null) {
                annieXLynxView.updateData(TemplateData.fromMap(data));
            }
            byte[] bArr = this.LIZLLL;
            if (bArr != null) {
                LJ("reload成功", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZIZ))));
                LokiComponentMonitorSession componentMonitorSession2 = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
                if (componentMonitorSession2 != null) {
                    componentMonitorSession2.LJJIIJ.LIZ(componentMonitorSession2.LJJIII, componentMonitorSession2.LJJIFFI, "reload_success", componentMonitorSession2.LJJII).LIZJ();
                }
                if (C1561230qcY.LIZ(new ACallableS128S0200000_35(bArr, this, 1)) != null) {
                    return;
                }
            }
            this.LJIIJ = false;
            LJ("reload失败", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LIZIZ))));
            LokiComponentMonitorSession componentMonitorSession3 = this.LJIILLIIL.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession3 != null) {
                componentMonitorSession3.LJJIIJ.LIZ(componentMonitorSession3.LJJIII, componentMonitorSession3.LJJIFFI, "reload_fail", componentMonitorSession3.LJJII).LIZJ();
            }
            String str = this.LIZIZ;
            if (str != null) {
                load(str);
                return;
            } else {
                LJ("开始加载lynx模板", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(this.LJIILLIIL.LJIIJ.LJFF.getTemplateUrl())), TuplesKt.to("error_msg", "reload url is empty")));
                return;
            }
        }
        C1574080qxH c1574080qxHLJIIJJI = this.LJIILLIIL.LJIIJ.LJ.LJIIJJI();
        if (c1574080qxHLJIIJJI != null && (c1574670qyE = c1574080qxHLJIIJJI.LIZLLL) != null && c1574670qyE.LIZ) {
            LIZLLL(url);
        } else {
            LokiMonitorManager.LIZ.post(new Runnable() { // from class: X.0wKh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.a.LIZLLL(url);
                }
            });
        }
    }

    public final void LJ(String str, Map<String, Object> map) {
        C1519230pWo.LIZ(16, "lynx_view_process", str, this.LJIILLIIL.LJIIJ.LJ.LJI(), null, map);
    }

    public LokiAnnieXLynxView(Context context, C1573920qx1 initParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LJIILL = context;
        this.LJIILLIIL = initParams;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJI = linkedHashMap;
        LynxViewProvider lynxViewProvider = new LynxViewProvider(0);
        this.LJII = lynxViewProvider;
        TimingHandler.ExtraTimingInfo extraTimingInfo = new TimingHandler.ExtraTimingInfo();
        this.LJIIIIZZ = extraTimingInfo;
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(LokiComponentContextHolder.class, initParams.LJIIJ);
        this.LJIIL = contextProviderFactory;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 185));
        this.LJIILIIL = lazy;
        extraTimingInfo.mOpenTime = System.currentTimeMillis();
        if (((Boolean) LokiMonitorManager.LJ.getValue()).booleanValue()) {
            C1574640qyB c1574640qyB = new C1574640qyB(context, initParams, lynxViewProvider, (ResourceLoader) lazy.getValue(), linkedHashMap);
            this.LJIIJJI = c1574640qyB;
            C1517800pUV.LIZ(new ALambdaS884S0100000_53(c1574640qyB, 32));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(byte[] r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.loki_lynx.anniex.LokiAnnieXLynxView.LIZJ(byte[], java.lang.String):void");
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
        AnnieXLynxView annieXLynxView = this.LIZ;
        if (annieXLynxView != null) {
            iHashCode = annieXLynxView.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(", eventName = ");
        sb.append(eventName);
        LokiLogger.LIZ("LOKI_DISPATCH_EVENT", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        AnnieXLynxView annieXLynxView2 = this.LIZ;
        if (annieXLynxView2 != null) {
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
            jSONObject2.put("containerId", this.LJIILLIIL.LJIIJ.LJFF.getComponentId());
            jSONObject2.put("protocolVersion", "unspecified");
            C1516610pSa.LIZ.getClass();
            javaOnlyArray.pushMap(C1516610pSa.LIZIZ(jSONObject2));
            annieXLynxView2.sendGlobalEvent(eventName, javaOnlyArray);
        }
        try {
            InterfaceC1519220pWn interfaceC1519220pWn = this.LJIILLIIL.LJIIJ.LIZLLL;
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
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_lynx.ann1.LokiAnnieXLynxView", "sene", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
