package com.bytedance.ies.android.loki_core;

import X.C1519210pWm;
import X.C1519230pWo;
import X.C1519400pX5;
import X.C1525440pgp;
import X.C1553790qQY;
import X.C1565490qjQ;
import X.C1574080qxH;
import X.C1574470qxu;
import X.C1574750qyM;
import X.C1574800qyR;
import X.C1574830qyU;
import X.C1574840qyV;
import X.C1574850qyW;
import X.C1574930qye;
import X.C1574940qyf;
import X.C1575140qyz;
import X.C1575190qz4;
import X.C191Z;
import X.InterfaceC1519450pXA;
import X.InterfaceC1553760qQV;
import X.InterfaceC1553780qQX;
import X.InterfaceC1564370qhc;
import X.InterfaceC1574020qxB;
import X.InterfaceC1574110qxK;
import X.InterfaceC1574150qxO;
import X.InterfaceC1574810qyS;
import X.InterfaceC1574900qyb;
import X.InterfaceC1575010qym;
import X.InterfaceC1575040qyp;
import X.InterfaceC1575050qyq;
import X.InterfaceC21510018zv;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.lifecycle.ComponentLifecycleWrapper;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_base.utils.GsonUtils;
import com.bytedance.ies.android.loki_component.LokiComponent;
import com.bytedance.ies.android.loki_component.component.AbsComponentView;
import com.bytedance.ies.android.loki_component.locator.LokiLayoutLocator;
import com.bytedance.ies.android.loki_lynx.LokiLynxView;
import com.bytedance.ies.android.loki_lynx.LynxComponentView;
import com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiCore implements InterfaceC1574810qyS {
    public InterfaceC1564370qhc initializer;
    public final CopyOnWriteArrayList<WeakReference<C191Z>> mqHandlers = new CopyOnWriteArrayList<>();
    public final int KEEP_HANDLER_MAXIMUM_SIZE = 10;

    @Override // X.InterfaceC1574810qyS
    public ILokiBus createLokiBus() {
        return new C1574850qyW(new C1574750qyM());
    }

    private final void initAnnieXServiceIfNeed() {
        InterfaceC1519450pXA interfaceC1519450pXA;
        InterfaceC1574110qxK interfaceC1574110qxKLJIIL;
        if (C1519210pWm.LIZ(InterfaceC1574110qxK.class) == null && (interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class)) != null && (interfaceC1574110qxKLJIIL = interfaceC1519450pXA.LJIIL(null)) != null) {
            C1519210pWm.LIZIZ(InterfaceC1574110qxK.class, interfaceC1574110qxKLJIIL);
        }
    }

    private final void initDebugServiceIfNeed() {
        InterfaceC1519450pXA interfaceC1519450pXA;
        InterfaceC1553780qQX interfaceC1553780qQXLJFF;
        if (C1519210pWm.LIZ(InterfaceC1553780qQX.class) == null && (interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class)) != null && (interfaceC1553780qQXLJFF = interfaceC1519450pXA.LJFF()) != null) {
            C1519210pWm.LIZIZ(InterfaceC1553780qQX.class, interfaceC1553780qQXLJFF);
        }
    }

    private final void initServiceCenter() {
        C1519210pWm.LIZIZ(InterfaceC1575010qym.class, new InterfaceC1575010qym() { // from class: X.0qyh
            @Override // X.InterfaceC1575010qym
            public final LokiLayoutLocator LJI(C1574770qyO provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return new LokiLayoutLocator(provider);
            }
        });
        C1519210pWm.LIZIZ(InterfaceC1574020qxB.class, new InterfaceC1574020qxB() { // from class: X.0qxL
            @Override // com.bytedance.ies.android.loki_base.service.ITypedComponentService
            public final IComponentView createComponentView(Context context, LokiComponentContextHolder contextHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
                return new LynxComponentView(context, contextHolder, contextHolder.LJFF);
            }

            @Override // X.InterfaceC1574020qxB
            public final InterfaceC1573960qx5 createLynxView(Context context, C1573920qx1 params) {
                InterfaceC1573960qx5 interfaceC1573960qx5CreateLynxView;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
                if (c1574880qyZLIZ != null && c1574880qyZLIZ.LJ()) {
                    InterfaceC1574110qxK interfaceC1574110qxK = (InterfaceC1574110qxK) C1519210pWm.LIZ(InterfaceC1574110qxK.class);
                    if (interfaceC1574110qxK != null && (interfaceC1573960qx5CreateLynxView = interfaceC1574110qxK.createLynxView(context, params)) != null) {
                        return interfaceC1573960qx5CreateLynxView;
                    }
                    return new LokiLynxView(context, params);
                }
                return new LokiLynxView(context, params);
            }
        });
        C1519210pWm.LIZIZ(InterfaceC1519450pXA.class, new InterfaceC1519450pXA() { // from class: X.0pX8
            public static final Map<String, Class<? extends InterfaceC1519340pWz>> LIZ = new LinkedHashMap();
            public static final List<Object> LIZIZ = new ArrayList();

            @Override // X.InterfaceC1519450pXA
            public final List<Object> LIZ() {
                return LIZIZ;
            }

            @Override // X.InterfaceC1519450pXA
            public final Map<String, Class<? extends InterfaceC1519340pWz>> LJIIJJI() {
                return LIZ;
            }

            @Override // X.InterfaceC1519450pXA
            public final InterfaceC1519470pXC LJ() {
                Object objCreateFailure;
                Object objNewInstance;
                synchronized (C1519440pX9.LIZLLL) {
                    if (C1519440pX9.LIZ != null) {
                        return C1519440pX9.LIZ;
                    }
                    Object obj = null;
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.android.loki_sheo.LokiSheoService");
                        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                            objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                        } else {
                            objNewInstance = null;
                        }
                        if (!(objNewInstance instanceof InterfaceC1519470pXC)) {
                            objNewInstance = null;
                        }
                        objCreateFailure = (InterfaceC1519470pXC) objNewInstance;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.lok.abi.LokiReflectImplProvider", "getSheoServiceImpl", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    C1519440pX9.LIZ = (InterfaceC1519470pXC) obj;
                    return C1519440pX9.LIZ;
                }
            }

            @Override // X.InterfaceC1519450pXA
            public final InterfaceC1553780qQX LJFF() {
                Object objCreateFailure;
                Object objNewInstance;
                synchronized (C1519440pX9.LIZLLL) {
                    if (C1519440pX9.LIZIZ != null) {
                        return C1519440pX9.LIZIZ;
                    }
                    Object obj = null;
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.android.loki_dev.LokiDevService");
                        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                            objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                        } else {
                            objNewInstance = null;
                        }
                        if (!(objNewInstance instanceof InterfaceC1553780qQX)) {
                            objNewInstance = null;
                        }
                        objCreateFailure = (InterfaceC1553780qQX) objNewInstance;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.lok.abi.LokiReflectImplProvider", "getDevToolServiceImpl", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    C1519440pX9.LIZIZ = (InterfaceC1553780qQX) obj;
                    return C1519440pX9.LIZIZ;
                }
            }

            @Override // X.InterfaceC1519450pXA
            public final void LJII(List<Object> list) {
                if (list != null) {
                    ((ArrayList) LIZIZ).addAll(list);
                }
            }

            @Override // X.InterfaceC1519450pXA
            public final void LJIIJ(Map<String, Class<? extends InterfaceC1519340pWz>> map) {
                Intrinsics.checkNotNullParameter(map, "map");
                LIZ.putAll(map);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0020, code lost:
            
                if (r0 != null) goto L17;
             */
            @Override // X.InterfaceC1519450pXA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC1574110qxK LJIIL(java.lang.ClassLoader r8) {
                /*
                    r7 = this;
                    X.0pX9 r6 = X.C1519440pX9.LIZLLL
                    monitor-enter(r6)
                    X.0qxK r0 = X.C1519440pX9.LIZJ     // Catch: java.lang.Throwable -> L53
                    if (r0 == 0) goto Lb
                    X.0qxK r0 = X.C1519440pX9.LIZJ     // Catch: java.lang.Throwable -> L53
                    monitor-exit(r6)
                    return r0
                Lb:
                    r5 = 0
                    if (r8 == 0) goto Lf
                    goto L19
                Lf:
                    java.lang.String r0 = "com.bytedance.ies.android.loki_lynx.anniex.AnnieXLynxService"
                    java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L31
                    if (r0 != 0) goto L22
                    r1 = r5
                    goto L26
                L19:
                    java.lang.String r1 = "com.bytedance.ies.android.loki_lynx.anniex.AnnieXLynxService"
                    r0 = 1
                    java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r1, r0, r8)     // Catch: java.lang.Throwable -> L31
                    if (r0 == 0) goto Lf
                L22:
                    java.lang.Object r1 = r0.newInstance()     // Catch: java.lang.Throwable -> L31
                L26:
                    boolean r0 = r1 instanceof X.InterfaceC1574110qxK     // Catch: java.lang.Throwable -> L31
                    if (r0 != 0) goto L2b
                    r1 = r5
                L2b:
                    X.0qxK r1 = (X.InterfaceC1574110qxK) r1     // Catch: java.lang.Throwable -> L31
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L31
                    goto L44
                L31:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.ie.a.lok.abi.LokiReflectImplProvider"
                    java.lang.String r2 = "getAnnieXServiceImpl"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L53
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> L53
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L53
                L44:
                    boolean r0 = kotlin.Result.m1872isFailureimpl(r1)     // Catch: java.lang.Throwable -> L53
                    if (r0 != 0) goto L4b
                    r5 = r1
                L4b:
                    X.0qxK r5 = (X.InterfaceC1574110qxK) r5     // Catch: java.lang.Throwable -> L53
                    X.C1519440pX9.LIZJ = r5     // Catch: java.lang.Throwable -> L53
                    X.0qxK r0 = X.C1519440pX9.LIZJ     // Catch: java.lang.Throwable -> L53
                    monitor-exit(r6)
                    return r0
                L53:
                    r0 = move-exception
                    monitor-exit(r6)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1519430pX8.LJIIL(java.lang.ClassLoader):X.0qxK");
            }

            @Override // X.InterfaceC1519450pXA
            public final void LIZJ(final String name, final JSONObject params, final LokiComponentContextHolder contextHolder, final InterfaceC1565530qjU callback, final Function1<? super Throwable, Unit> reject) {
                final InterfaceC21510018zv interfaceC21510018zv;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(reject, "reject");
                if (contextHolder.LJ.LIZJ()) {
                    reject.invoke(new Exception("View has been cleared"));
                    return;
                }
                C1519400pX5 c1519400pX5 = contextHolder.LIZ;
                if (c1519400pX5 == null || (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) == null) {
                    return;
                }
                C1517800pUV.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.ies.android.loki.ability.LokiBridge$handle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        /*
                            r5 = this;
                            java.lang.String r2 = r2
                            java.util.Map<java.lang.String, X.0pWu> r1 = X.C1095660eVd.LIZ
                            r0 = r1
                            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                            java.lang.Object r3 = r0.get(r2)
                            X.0pWu r3 = (X.InterfaceC1519290pWu) r3
                            if (r3 != 0) goto L2d
                            kotlin.Lazy r0 = com.bytedance.ies.android.loki.ability.DefaultBridgeRegistry.LIZ
                            java.lang.Object r0 = r0.getValue()
                            java.util.Map r0 = (java.util.Map) r0
                            java.lang.Object r0 = r0.get(r2)
                            java.lang.Class r0 = (java.lang.Class) r0
                            if (r0 == 0) goto L3d
                            java.lang.Object r3 = r0.newInstance()
                            X.0pWu r3 = (X.InterfaceC1519290pWu) r3
                            java.lang.String r0 = "newInstance"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                            r1.put(r2, r3)
                        L2d:
                            com.bytedance.ies.android.loki_base.LokiComponentContextHolder r2 = r3
                            org.json.JSONObject r1 = r4
                            X.0qjU r0 = r5
                            r3.LIZ(r2, r1, r0)
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        L38:
                            if (r0 == 0) goto La5
                        L3a:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L3d:
                            java.lang.String r4 = r2
                            com.bytedance.ies.android.loki_base.LokiComponentContextHolder r3 = r3
                            com.bytedance.ies.android.loki_base.ILokiContextHolder r0 = r3.LJ
                            java.util.Map r0 = r0.LIZ()
                            java.lang.Object r1 = r0.get(r4)
                            X.0pWz r1 = (X.InterfaceC1519340pWz) r1
                            if (r1 != 0) goto L77
                            com.bytedance.ies.android.loki_base.ILokiContextHolder r0 = r3.LJ
                            X.0pgp r2 = r0.LJIIIZ()
                            if (r2 == 0) goto La5
                            java.util.Map<java.lang.String, java.lang.Class<? extends X.0pWz>> r0 = r2.LIZ
                            java.lang.Object r0 = r0.get(r4)
                            java.lang.Class r0 = (java.lang.Class) r0
                            if (r0 == 0) goto L88
                            java.lang.Object r1 = r0.newInstance()
                            X.0pWz r1 = (X.InterfaceC1519340pWz) r1
                            if (r1 == 0) goto L88
                        L69:
                            com.bytedance.ies.android.loki_base.ILokiContextHolder r0 = r3.LJ
                            java.util.Map r0 = r0.LIZ()
                            r0.put(r4, r1)
                            java.lang.Object r0 = r2.LIZIZ
                            r1.LIZ(r0)
                        L77:
                            X.18zv r4 = r6
                            org.json.JSONObject r3 = r4
                            X.0qjT r2 = new X.0qjT
                            X.0qjU r0 = r5
                            r2.<init>(r0)
                            r1.LIZIZ(r4, r3, r2)
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            goto L38
                        L88:
                            X.0pWy r0 = r2.LIZJ
                            if (r0 == 0) goto L9a
                            java.util.Map r0 = r0.LIZIZ()
                            if (r0 == 0) goto L9a
                            java.lang.Object r1 = r0.get(r4)
                            X.0pWz r1 = (X.InterfaceC1519340pWz) r1
                            if (r1 != 0) goto L69
                        L9a:
                            X.0pWy r0 = r2.LIZJ
                            if (r0 == 0) goto La5
                            X.0pWz r1 = r0.LIZ(r4)
                            if (r1 == 0) goto La5
                            goto L69
                        La5:
                            kotlin.jvm.functions.Function1 r2 = r7
                            java.lang.Exception r1 = new java.lang.Exception
                            java.lang.String r0 = "cannot_find"
                            r1.<init>(r0)
                            r2.invoke(r1)
                            goto L3a
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.loki.ability.LokiBridge$handle$1.invoke():java.lang.Object");
                    }
                });
            }
        });
        C1519210pWm.LIZIZ(InterfaceC1553760qQV.class, new InterfaceC1553760qQV() { // from class: X.0qQO
            @Override // com.bytedance.ies.android.loki_base.service.ITypedComponentService
            public final IComponentView createComponentView(Context context, LokiComponentContextHolder contextHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
                String templateUrl = contextHolder.LJFF.getTemplateUrl();
                if (templateUrl != null && templateUrl.length() != 0) {
                    return new AbsComponentView(context, contextHolder, contextHolder.LJFF) { // from class: X.0qQJ
                        public final C1553630qQI j;
                        public HashMap k;

                        @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
                        public final void _$_clearFindViewByIdCache() {
                            HashMap map = this.k;
                            if (map != null) {
                                map.clear();
                            }
                        }

                        @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
                        public final View _$_findCachedViewById(int i) {
                            if (this.k == null) {
                                this.k = new HashMap();
                            }
                            View view = (View) this.k.get(Integer.valueOf(i));
                            if (view != null) {
                                return view;
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                            this.k.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        }

                        @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
                        public final String provideDevTag() {
                            return "Loki-Web";
                        }

                        @Override // com.bytedance.ies.android.loki_api.component.IComponentView
                        public final View renderView() {
                            return this.j.LIZ;
                        }

                        @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
                        public final void LIZLLL() {
                            InterfaceC21510018zv interfaceC21510018zv;
                            C0WAY c0way;
                            AbsComponentView.mark$default(this, "加载WebUrl", null, 2, null);
                            C1519400pX5 c1519400pX5 = getContextHolder().LIZ;
                            if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
                                getContextHolder().LJ.LJIIIIZZ().onStartLoad(interfaceC21510018zv);
                                LokiComponentMonitorSession componentMonitorSession = getContextHolder().getComponentMonitorSession();
                                if (componentMonitorSession != null) {
                                    componentMonitorSession.componentLoadStart();
                                }
                                C1553630qQI c1553630qQI = this.j;
                                String templateUrl2 = getData().getTemplateUrl();
                                c1553630qQI.getClass();
                                if (TextUtils.isEmpty(templateUrl2)) {
                                    Lazy lazy = LokiLogger.LIZ;
                                    LokiLogger.LIZIZ("LokiWebViewDelegate", "error! web url is empty", null);
                                    return;
                                }
                                c1553630qQI.LJI = templateUrl2;
                                c1553630qQI.LIZ();
                                if (templateUrl2 == null || !(!TextUtils.isEmpty(templateUrl2)) || (c0way = c1553630qQI.LIZ) == null) {
                                    return;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(c0way, templateUrl2);
                            }
                        }

                        @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
                        public final void destroyComponentView() {
                            ViewParent viewParent = null;
                            AbsComponentView.mark$default(this, "销毁WebView", null, 2, null);
                            C1553630qQI c1553630qQI = this.j;
                            C0WAY c0way = c1553630qQI.LIZ;
                            if (c0way != null) {
                                c0way.release();
                            }
                            C1553670qQM c1553670qQM = c1553630qQI.LIZJ;
                            if (c1553670qQM != null) {
                                Iterator<WebBridgeProtocol> it = c1553670qQM.LIZ.iterator();
                                while (it.hasNext()) {
                                    it.next().LIZLLL = true;
                                }
                                c1553670qQM.LIZ.clear();
                            }
                            c1553630qQI.LJ.LIZ.clear();
                            c1553630qQI.LIZLLL.LIZIZ.clear();
                            ViewParent parent = getParent();
                            if (parent instanceof ViewGroup) {
                                viewParent = parent;
                            }
                            ViewGroup viewGroup = (ViewGroup) viewParent;
                            if (viewGroup != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
                            }
                        }

                        @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView, android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.WebComponentView", "com_bytedance_ies_android_loki_web_WebComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
                        public final void mark(String process, Map<String, Object> map) {
                            Intrinsics.checkNotNullParameter(process, "process");
                            C1519230pWo.LIZ(16, "web_component_process", process, getContextHolder().LJ.LJI(), null, map);
                        }

                        @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView, com.bytedance.ies.android.loki_api.component.IComponentView
                        public final void sendEvent(String eventName, Object obj) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            if (obj instanceof JSONObject) {
                                mark("向WebView发送消息", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", eventName), TuplesKt.to("params", obj.toString())));
                                C1553670qQM c1553670qQM = this.j.LIZJ;
                                if (c1553670qQM != null) {
                                    JSONObject jSONObject = (JSONObject) obj;
                                    Iterator<WebBridgeProtocol> it = c1553670qQM.LIZ.iterator();
                                    while (it.hasNext()) {
                                        it.next().LJIILIIL(eventName, jSONObject);
                                    }
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            Object objCreateFailure;
                            C1553700qQP c1553700qQP;
                            super(context, contextHolder, data);
                            Intrinsics.checkNotNullParameter(context, "ctx");
                            Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
                            Intrinsics.checkNotNullParameter(data, "data");
                            AbsComponentView.mark$default(this, "初始化WebView参数", null, 2, null);
                            LokiComponentContextHolder contextHolder2 = getContextHolder();
                            C1553660qQL c1553660qQL = new C1553660qQL();
                            try {
                                Uri uri = Uri.parse(getData().getTemplateUrl());
                                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                                Boolean bool = Boolean.FALSE;
                                c1553660qQL.LIZ = C1553660qQL.LIZ(uri, "ignore_cache_policy", bool);
                                c1553660qQL.LIZIZ = C1553660qQL.LIZ(uri, "no_hw", bool);
                                c1553660qQL.LIZJ = C1553660qQL.LIZ(uri, "disable_all_locations", bool);
                                c1553660qQL.LIZLLL = C1553660qQL.LIZ(uri, "js_enable", Boolean.TRUE);
                                c1553660qQL.LJ = C1553660qQL.LIZ(uri, "support_zoom", bool);
                                c1553660qQL.LJFF = C1553660qQL.LIZ(uri, "allow_file_access", bool);
                                c1553660qQL.LJI = C1553660qQL.LIZ(uri, "block_net_img", bool);
                                c1553660qQL.LJII = C1553660qQL.LIZ(uri, "use_system_ua", bool);
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_web_api.LokiWebSettings", "inwsc", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                Lazy lazy = LokiLogger.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("init webview settings failed, msg = ");
                                sb.append(thM1869exceptionOrNullimpl.getMessage());
                                LokiLogger.LIZIZ("LokiWebSettings", StringBuilderCache.release(sb), thM1869exceptionOrNullimpl);
                            }
                            C1553680qQN c1553680qQN = new C1553680qQN(contextHolder2, c1553660qQL);
                            C1574080qxH c1574080qxHLJIIJJI = c1553680qQN.LIZIZ.LJ.LJIIJJI();
                            if (c1574080qxHLJIIJJI != null) {
                                c1553700qQP = c1574080qxHLJIIJJI.LJ;
                            } else {
                                c1553700qQP = null;
                            }
                            c1553680qQN.LIZ = c1553700qQP;
                            C1553630qQI c1553630qQI = new C1553630qQI(c1553680qQN);
                            this.j = c1553630qQI;
                            mark("创建WebView", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "create success")));
                            C0WAY c0way = new C0WAY(context);
                            c1553630qQI.LIZ = c0way;
                            AbsComponentView.mark$default(this, "初始化WebView环境", null, 2, null);
                            c1553630qQI.LIZ();
                            addView(c0way, new FrameLayout.LayoutParams(-1, -1));
                        }
                    };
                }
                return null;
            }
        });
        initAnnieXServiceIfNeed();
        initDebugServiceIfNeed();
    }

    @Override // X.InterfaceC1574810qyS
    public InterfaceC1575050qyq getLocator(InterfaceC1575040qyp layoutViewProvider) {
        Intrinsics.checkNotNullParameter(layoutViewProvider, "layoutViewProvider");
        return new LokiLayoutLocator(layoutViewProvider);
    }

    @Override // X.InterfaceC1574810qyS
    public void init(Function1<? super InterfaceC1564370qhc, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1519230pWo.LIZ(28, "main_process", "初始化Loki", null, null, null);
        InterfaceC1564370qhc interfaceC1564370qhc = this.initializer;
        if (interfaceC1564370qhc != null) {
            block.invoke(interfaceC1564370qhc);
            return;
        }
        initServiceCenter();
        InterfaceC1564370qhc interfaceC1564370qhc2 = new InterfaceC1564370qhc() { // from class: X.0pXB
            @Override // X.InterfaceC1564370qhc
            public final void LIZJ() {
                InterfaceC1519470pXC interfaceC1519470pXCLJ = (InterfaceC1519470pXC) C1519210pWm.LIZ(InterfaceC1519470pXC.class);
                if (interfaceC1519470pXCLJ == null) {
                    InterfaceC1519450pXA interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class);
                    if (interfaceC1519450pXA != null && (interfaceC1519470pXCLJ = interfaceC1519450pXA.LJ()) != null) {
                        C1519210pWm.LIZIZ(InterfaceC1519470pXC.class, interfaceC1519470pXCLJ);
                    } else {
                        return;
                    }
                }
                interfaceC1519470pXCLJ.initSheo();
            }

            @Override // X.InterfaceC1564370qhc
            public final void LIZ(List<Object> list) {
                InterfaceC1519450pXA interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class);
                if (interfaceC1519450pXA != null) {
                    interfaceC1519450pXA.LJII(list);
                }
            }

            @Override // X.InterfaceC1564370qhc
            public final void LIZIZ(Map<String, Class<? extends InterfaceC1519340pWz>> defaultMethods) {
                Intrinsics.checkNotNullParameter(defaultMethods, "defaultMethods");
                InterfaceC1519450pXA interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class);
                if (interfaceC1519450pXA != null) {
                    interfaceC1519450pXA.LJIIJ(defaultMethods);
                }
            }

            @Override // X.InterfaceC1564370qhc
            public final void LIZLLL(String accessKey, GeckoClient geckoClient) {
                Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                Intrinsics.checkNotNullParameter(geckoClient, "geckoClient");
                HashMap<String, GeckoClient> map = C1489320okZ.LIZ;
                synchronized (map) {
                    if (map.containsKey(accessKey)) {
                        Lazy lazy = LokiLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(accessKey);
                        sb.append(" has registered GeckoXClient");
                        LokiLogger.LIZ("GeckoXClientManager", StringBuilderCache.release(sb));
                        return;
                    }
                    map.put(accessKey, geckoClient);
                }
            }
        };
        block.invoke(interfaceC1564370qhc2);
        this.initializer = interfaceC1564370qhc2;
    }

    @Override // X.InterfaceC1574810qyS
    public C191Z instance(C1574840qyV lokiResourcePackage) {
        Intrinsics.checkNotNullParameter(lokiResourcePackage, "lokiResourcePackage");
        C1519230pWo.LIZ(24, "main_process", "创建Loki实例", lokiResourcePackage.LJIIL, null, null);
        LokiHandler lokiHandler = new LokiHandler(lokiResourcePackage);
        if (this.mqHandlers.size() >= this.KEEP_HANDLER_MAXIMUM_SIZE) {
            this.mqHandlers.remove(0);
        }
        this.mqHandlers.add(new WeakReference<>(lokiHandler));
        return lokiHandler;
    }

    @Override // X.InterfaceC1574810qyS
    public InterfaceC21510018zv createComponent(C1574800qyR componentPackage) {
        C1574750qyM c1574750qyM;
        Intrinsics.checkNotNullParameter(componentPackage, "componentPackage");
        C1519400pX5 c1519400pX5 = new C1519400pX5();
        C1574470qxu c1574470qxu = componentPackage.LJII;
        InterfaceC1574150qxO interfaceC1574150qxO = componentPackage.LJIIIIZZ;
        ILokiBus iLokiBus = componentPackage.LJ;
        String str = null;
        if (!(iLokiBus instanceof C1574850qyW)) {
            iLokiBus = null;
        }
        C1574850qyW c1574850qyW = (C1574850qyW) iLokiBus;
        if (c1574850qyW != null) {
            c1574750qyM = c1574850qyW.LIZIZ;
        } else {
            c1574750qyM = null;
        }
        C1574830qyU c1574830qyU = new C1574830qyU(c1519400pX5, c1574470qxu, interfaceC1574150qxO, c1574750qyM, componentPackage.LJIIL, componentPackage.LJIIIZ, new C1553790qQY(componentPackage.LIZLLL, componentPackage.LJIIJJI), new C1574940qyf(null, componentPackage.LJI));
        c1574830qyU.LIZ = componentPackage.LIZLLL;
        ComponentLifecycleWrapper componentLifecycleWrapper = c1574830qyU.LIZIZ;
        ILokiComponentLifeCycle iLokiComponentLifeCycle = componentPackage.LJIIJ;
        if (iLokiComponentLifeCycle != null) {
            componentLifecycleWrapper.LIZ.add(iLokiComponentLifeCycle);
        } else {
            componentLifecycleWrapper.getClass();
        }
        c1574830qyU.LIZLLL = componentPackage.LIZ;
        c1574830qyU.LJFF = componentPackage.LJIILIIL;
        c1574830qyU.LJI = componentPackage.LIZIZ;
        List<? extends Object> list = componentPackage.LJIILJJIL;
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        c1574830qyU.LJII = list;
        c1574830qyU.LJIIIIZZ = componentPackage.LIZJ;
        C1565490qjQ c1565490qjQ = componentPackage.LJI;
        if (c1565490qjQ != null) {
            str = c1565490qjQ.LIZ;
        }
        C1519230pWo.LIZ(28, "inject-accesskey:", String.valueOf(str), null, null, null);
        return new LokiComponent(c1574830qyU, componentPackage.LJFF);
    }

    @Override // X.InterfaceC1574810qyS
    public void dispatchEvent(String event, JSONObject jSONObject) {
        ILokiBus iLokiBusLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<WeakReference<C191Z>> it = this.mqHandlers.iterator();
        while (it.hasNext()) {
            C191Z c191z = it.next().get();
            if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                iLokiBusLIZ.LJ(event, jSONObject);
            }
        }
    }

    @Override // X.InterfaceC1574810qyS
    public boolean preloadTemplateResource(List<String> list, IHostResourceLoadDepend iHostResourceLoadDepend, C1575190qz4 preloadConfig) {
        Intrinsics.checkNotNullParameter(preloadConfig, "preloadConfig");
        InterfaceC1574900qyb interfaceC1574900qyb = (InterfaceC1574900qyb) C1519210pWm.LIZ(InterfaceC1574900qyb.class);
        if (interfaceC1574900qyb == null) {
            interfaceC1574900qyb = C1575140qyz.LIZIZ;
            C1519210pWm.LIZIZ(InterfaceC1574900qyb.class, interfaceC1574900qyb);
            C1519230pWo.LIZ(20, "preload_process", "外部调用preload", null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "loki preload has initialed")));
        }
        C1519230pWo.LIZ(20, "preload_process", "外部调用preload", null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "preload service call success")));
        return interfaceC1574900qyb.preloadTemplateResource(list, iHostResourceLoadDepend, preloadConfig);
    }

    @Override // X.InterfaceC1574810qyS
    public C191Z instanceSimply(Context context, String lynxUrl, C1525440pgp c1525440pgp, String str, boolean z, C1565490qjQ c1565490qjQ, Map<String, Object> map, List<? extends Object> lynxBehaviors, ILokiComponentLifeCycle iLokiComponentLifeCycle, C1574080qxH c1574080qxH) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(lynxBehaviors, "lynxBehaviors");
        C1519230pWo.LIZ(24, "main_process", "创建Loki简单实例", lynxUrl, null, null);
        LokiComponentData lokiComponentData = new LokiComponentData();
        lokiComponentData.setTemplateUrl(lynxUrl);
        lokiComponentData.setLayout(new LokiLayoutParams("", null, null, Boolean.valueOf(z), null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, "", null, null));
        lokiComponentData.setBusinessData(str);
        C1574840qyV c1574840qyV = new C1574840qyV(context, new C1574930qye(CollectionsKt__CollectionsKt.mutableListOf(GsonProtectorUtils.toJson((Gson) GsonUtils.LIZ.getValue(), lokiComponentData)), c1565490qjQ), new C1574470qxu((Map) null, 3), lynxUrl);
        c1574840qyV.LIZIZ = c1525440pgp;
        c1574840qyV.LIZLLL = map;
        c1574840qyV.LJ = iLokiComponentLifeCycle;
        c1574840qyV.LJFF = lynxBehaviors;
        if (c1574080qxH != null) {
            c1574840qyV.LJII = c1574080qxH;
        }
        LokiHandler lokiHandler = new LokiHandler(c1574840qyV);
        this.mqHandlers.add(new WeakReference<>(lokiHandler));
        return lokiHandler;
    }
}
