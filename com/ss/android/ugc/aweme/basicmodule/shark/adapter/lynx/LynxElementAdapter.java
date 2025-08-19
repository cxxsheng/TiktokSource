package com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx;

import X.AbstractC992620bpR;
import X.C01AO;
import X.C1000950c2s;
import X.C989920bl5;
import X.C989930bl6;
import X.C990370blo;
import X.C992540bpJ;
import X.C992550bpK;
import X.C992570bpM;
import X.C992610bpQ;
import X.C992650bpU;
import X.C993090bqC;
import X.C993140bqH;
import X.C993150bqI;
import X.C993730brE;
import X.C996690bw0;
import X.InterfaceC978770bT6;
import X.InterfaceC989000bjb;
import X.InterfaceC992670bpW;
import X.InterfaceC992690bpY;
import X.InterfaceC992860bpp;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.tasm.LynxLoadMeta;
import com.lynx.tasm.LynxLoadMode;
import com.ss.android.ugc.aweme.basic.experiment.NearbyDiamondRenderOpt;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFmpOptimizeExp;
import com.ss.android.ugc.aweme.basic.experiment.NearbyMainThreadBusyOpt;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedCardModeExp;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class LynxElementAdapter implements InterfaceC989000bjb<C993090bqC, C996690bw0> {
    public boolean LIZ;
    public boolean LIZIZ;

    public IBulletLifeCycle LJ(C993090bqC element, BulletContainerView lynxView) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        return null;
    }

    public ILynxClientDelegate LJFF(C993090bqC element, BulletContainerView lynxView) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        return null;
    }

    public void LJI(C993090bqC element, C996690bw0 c996690bw0) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    public boolean LJIIIZ(String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        return false;
    }

    public String LJIIJ(String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        return lynxSchema;
    }

    @Override // X.InterfaceC989000bjb
    public final void LIZIZ(AbsElement<?> it) {
        BulletCardView bulletCardView;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof C993090bqC) && (bulletCardView = (BulletCardView) it.LJIILLIIL()) != null) {
            bulletCardView.onEnterBackground();
        }
    }

    @Override // X.InterfaceC989000bjb
    public final void LIZJ(AbsElement<?> it) {
        BulletCardView bulletCardView;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof C993090bqC) && (bulletCardView = (BulletCardView) it.LJIILLIIL()) != null) {
            bulletCardView.onEnterForeground();
        }
    }

    @Override // X.InterfaceC989000bjb
    public final void LIZ(AbsElement<?> element, final InterfaceC978770bT6 event) {
        BulletCardView bulletCardView;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(event, "event");
        if ((element instanceof C993090bqC) && (bulletCardView = (BulletCardView) element.LJIILLIIL()) != null) {
            bulletCardView.onEvent(new IEvent(event) { // from class: X.0bkL
                public final String LIZ;
                public final Object LIZIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZIZ;
                }

                {
                    this.LIZ = event.getName();
                    this.LIZIZ = event.getParams();
                }
            });
        }
    }

    public static String LIZLLL(C993090bqC element, C992540bpJ c992540bpJ) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(element, "element");
        try {
            String strLJJIJ = element.LJJIJ();
            if (strLJJIJ == null) {
                strLJJIJ = "{}";
            }
            objCreateFailure = new JSONObject(strLJJIJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas2.sha1.ada.ly.lyn100", "cud", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jSONObject;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
        LJIIIIZZ(element, c992540bpJ, new ALambdaS885S0100000_1(jSONObject2, 60));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static void LJIIIIZZ(C993090bqC c993090bqC, C992540bpJ c992540bpJ, Function1 function1) {
        InterfaceC992690bpY interfaceC992690bpY;
        if (c992540bpJ != null && (interfaceC992690bpY = c992540bpJ.LJIIIIZZ) != null && interfaceC992690bpY.LIZ(c993090bqC)) {
            Iterator<Map.Entry<String, ? extends Object>> it = interfaceC992690bpY.LIZIZ(c993090bqC).entrySet().iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
        }
        Iterator<Map.Entry<String, ? extends Object>> it2 = C992550bpK.LIZ.LIZIZ(c993090bqC).entrySet().iterator();
        while (it2.hasNext()) {
            function1.invoke(it2.next());
        }
    }

    public void LJII(AbstractC992620bpR abstractC992620bpR, final C993090bqC element, final C996690bw0 view) {
        boolean z;
        C992540bpJ c992540bpJ;
        View view2;
        C992610bpQ c992610bpQ;
        Uri uriOldToNew;
        String queryParameter;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        C993140bqH[] c993140bqHArrLIZ;
        HashMap<String, String> map;
        View view3;
        C992540bpJ c992540bpJ2;
        InterfaceC992670bpW interfaceC992670bpW;
        C992610bpQ c992610bpQ2;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getCanReload() && LJIIIZ(element.LJJIJIIJI())) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (abstractC992620bpR != null && (c992610bpQ2 = abstractC992620bpR.LJII) != null) {
                String strLIZ = C992610bpQ.LIZ(element);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("读取缓存 id=");
                sb.append(strLIZ);
                StringBuilderCache.release(sb);
                WeakReference<View> weakReference = c992610bpQ2.LIZJ.get(strLIZ);
                if (weakReference != null) {
                    view3 = weakReference.get();
                } else {
                    view3 = null;
                }
                if (!(view3 instanceof C996690bw0)) {
                    view3 = null;
                }
            } else {
                view3 = null;
            }
            if (Intrinsics.areEqual(view3, view)) {
                if (view.c) {
                    final AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(116);
                    final IBulletLifeCycle iBulletLifeCycleLJ = LJ(element, view);
                    IBulletLifeCycle.Base base = new IBulletLifeCycle.Base() { // from class: X.0bqV
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                        public final void onBulletViewCreate() {
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onBulletViewCreate();
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                        public final void onBulletViewRelease() {
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onBulletViewRelease();
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                        public final void onClose() {
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onClose();
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                        public final void onOpen() {
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onOpen();
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onKitViewCreate(uri, iKitViewService);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onLoadStart(uri, iBulletContainer);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onRuntimeReady(uri, iKitViewService);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onFallback(Uri uri, Throwable e) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onFallback(uri, e);
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onFallback(uri, e);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                            C992540bpJ c992540bpJ3;
                            InterfaceC992670bpW interfaceC992670bpW2;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            super.onLoadUriSuccess(uri, iKitViewService);
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onLoadUriSuccess(uri, iKitViewService);
                            }
                            aFLambdaS381S0000000_23.invoke(view);
                            C992650bpU c992650bpU = element.LJIILIIL;
                            if (c992650bpU != null) {
                                c992650bpU.LJFF = SystemClock.elapsedRealtime();
                            }
                            C992570bpM c992570bpM = new C992570bpM(1, element.LJJIJIIJI(), 0);
                            String strLJFF = element.LJFF();
                            Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
                            c992570bpM.LJ = strLJFF;
                            String strLJIILL = element.LJIILL();
                            Intrinsics.checkNotNullParameter(strLJIILL, "<set-?>");
                            c992570bpM.LIZLLL = strLJIILL;
                            C993090bqC c993090bqC = element;
                            AbstractC992620bpR abstractC992620bpR2 = c993090bqC.LJIIIZ;
                            if (abstractC992620bpR2 != null && (c992540bpJ3 = abstractC992620bpR2.LJIIIZ) != null && (interfaceC992670bpW2 = c992540bpJ3.LJ) != null) {
                                interfaceC992670bpW2.LIZ(c993090bqC, c992570bpM, c993090bqC.LJIILIIL);
                            }
                            InterfaceC992670bpW interfaceC992670bpW3 = (InterfaceC992670bpW) SharkMobHelper.LIZ.getValue();
                            C993090bqC c993090bqC2 = element;
                            interfaceC992670bpW3.LIZ(c993090bqC2, c992570bpM, c993090bqC2.LJIILIIL);
                            BulletContainerView view4 = view;
                            element.LJI();
                            Intrinsics.checkNotNullParameter(view4, "view");
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e) {
                            C992540bpJ c992540bpJ3;
                            InterfaceC992670bpW interfaceC992670bpW2;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("sdk_version", "0.0.3");
                            pairArr[1] = TuplesKt.to("cardType", String.valueOf(element.LJI()));
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            pairArr[2] = TuplesKt.to("error", message);
                            SharkMobHelper.LIZJ("create_view_failed", "", "load lynx failed", MapsKt__MapsKt.mapOf(pairArr));
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onLoadFail(uri, e);
                            }
                            C992650bpU c992650bpU = element.LJIILIIL;
                            if (c992650bpU != null) {
                                c992650bpU.LJFF = SystemClock.elapsedRealtime();
                            }
                            C992570bpM c992570bpM = new C992570bpM(0, element.LJJIJIIJI(), 0);
                            String strLJFF = element.LJFF();
                            Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
                            c992570bpM.LJ = strLJFF;
                            String strLJIILL = element.LJIILL();
                            Intrinsics.checkNotNullParameter(strLJIILL, "<set-?>");
                            c992570bpM.LIZLLL = strLJIILL;
                            String strLIZ2 = SharkMobHelper.LIZ(element.LJFF(), TrackLoadSettingsAtom.TYPE, e.getMessage());
                            Intrinsics.checkNotNullParameter(strLIZ2, "<set-?>");
                            c992570bpM.LJI = strLIZ2;
                            c992570bpM.LJFF = -201;
                            C993090bqC c993090bqC = element;
                            AbstractC992620bpR abstractC992620bpR2 = c993090bqC.LJIIIZ;
                            if (abstractC992620bpR2 != null && (c992540bpJ3 = abstractC992620bpR2.LJIIIZ) != null && (interfaceC992670bpW2 = c992540bpJ3.LJ) != null) {
                                interfaceC992670bpW2.LIZ(c993090bqC, c992570bpM, c993090bqC.LJIILIIL);
                            }
                            InterfaceC992670bpW interfaceC992670bpW3 = (InterfaceC992670bpW) SharkMobHelper.LIZ.getValue();
                            C993090bqC c993090bqC2 = element;
                            interfaceC992670bpW3.LIZ(c993090bqC2, c992570bpM, c993090bqC2.LJIILIIL);
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onKitViewDestroy(uri, iKitViewService, th);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                            IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ;
                            if (iBulletLifeCycle != null) {
                                iBulletLifeCycle.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                            }
                        }
                    };
                    base.setLynxClient(new ILynxClientDelegate.Base(this, element, view) { // from class: X.0bqd
                        public final ILynxClientDelegate a;
                        public final /* synthetic */ C993090bqC b;

                        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onTimingSetup(Map<String, Object> map2) {
                            ILynxClientDelegate iLynxClientDelegate = this.a;
                            if (iLynxClientDelegate != null) {
                                iLynxClientDelegate.onTimingSetup(map2);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onFirstScreen(IKitViewService iKitViewService) {
                            this.b.LJJIJIIJIL();
                            ILynxClientDelegate iLynxClientDelegate = this.a;
                            if (iLynxClientDelegate != null) {
                                iLynxClientDelegate.onFirstScreen(iKitViewService);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onRuntimeReady(IKitViewService iKitViewService) {
                            super.onRuntimeReady(iKitViewService);
                            ILynxClientDelegate iLynxClientDelegate = this.a;
                            if (iLynxClientDelegate != null) {
                                iLynxClientDelegate.onRuntimeReady(iKitViewService);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                            ILynxClientDelegate iLynxClientDelegate = this.a;
                            if (iLynxClientDelegate != null) {
                                iLynxClientDelegate.onLoadFailed(iKitViewService, str);
                            }
                        }

                        {
                            this.b = element;
                            this.a = this.LJFF(element, view);
                        }
                    });
                    view.removeLifeCycleListener(view.e);
                    view.addLifeCycleListener(base);
                    view.c = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lynx ");
                    sb2.append(element.LJI());
                    sb2.append(" 复用预加载缓存");
                    StringBuilderCache.release(sb2);
                }
                if (abstractC992620bpR != null) {
                    c992540bpJ2 = abstractC992620bpR.LJIIIZ;
                } else {
                    c992540bpJ2 = null;
                }
                String strLIZLLL = LIZLLL(element, c992540bpJ2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("lynx ");
                sb3.append(element.LJI());
                sb3.append(" 复用使用缓存");
                StringBuilderCache.release(sb3);
                view.onEvent(new UpdateDataEvent(strLIZLLL));
                C992650bpU c992650bpU = element.LJIILIIL;
                if (c992650bpU != null) {
                    c992650bpU.LJFF = SystemClock.elapsedRealtime();
                }
                InterfaceC992860bpp interfaceC992860bppLIZ = abstractC992620bpR.LIZ();
                if (interfaceC992860bppLIZ != null) {
                    interfaceC992860bppLIZ.LIZIZ(element);
                }
                C992570bpM c992570bpM = new C992570bpM(1, element.LJJIJIIJI(), 1);
                String strLJFF = element.LJFF();
                Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
                c992570bpM.LJ = strLJFF;
                String strLJIILL = element.LJIILL();
                Intrinsics.checkNotNullParameter(strLJIILL, "<set-?>");
                c992570bpM.LIZLLL = strLJIILL;
                C992540bpJ c992540bpJ3 = abstractC992620bpR.LJIIIZ;
                if (c992540bpJ3 != null && (interfaceC992670bpW = c992540bpJ3.LJ) != null) {
                    interfaceC992670bpW.LIZ(element, c992570bpM, element.LJIILIIL);
                }
                ((InterfaceC992670bpW) SharkMobHelper.LIZ.getValue()).LIZ(element, c992570bpM, element.LJIILIIL);
                return;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("lynx ");
        sb4.append(element.LJI());
        sb4.append(" 冷启动");
        StringBuilderCache.release(sb4);
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        if (abstractC992620bpR != null) {
            c992540bpJ = abstractC992620bpR.LJIIIZ;
        } else {
            c992540bpJ = null;
        }
        LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
        String strLJJIJ = element.LJJIJ();
        if (strLJJIJ == null) {
            strLJJIJ = "{}";
        }
        LynxInitDataWrapper lynxInitDataWrapperFromString = companion.fromString(strLJJIJ);
        LJIIIIZZ(element, c992540bpJ, new ALambdaS903S0100000_19(lynxInitDataWrapperFromString, 404));
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
        contextProviderFactory.registerHolder(ILynxClientDelegate.class, new ILynxClientDelegate.Base(this, element, view) { // from class: X.0bqe
            public final ILynxClientDelegate a;
            public final /* synthetic */ C993090bqC b;
            public final /* synthetic */ C996690bw0 c;
            public final /* synthetic */ boolean d = false;

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingSetup(Map<String, Object> map2) {
                ILynxClientDelegate iLynxClientDelegate = this.a;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onTimingSetup(map2);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                this.b.LJJIJIIJIL();
                ILynxClientDelegate iLynxClientDelegate = this.a;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onFirstScreen(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onRuntimeReady(IKitViewService iKitViewService) {
                super.onRuntimeReady(iKitViewService);
                ILynxClientDelegate iLynxClientDelegate = this.a;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onRuntimeReady(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                ILynxClientDelegate iLynxClientDelegate = this.a;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onLoadFailed(iKitViewService, str);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                super.onPageStart(iKitViewService, str);
                if (this.d) {
                    this.c.setPreloadSuccess(true);
                }
            }

            {
                this.b = element;
                this.c = view;
                this.a = this.LJFF(element, view);
            }
        });
        LynxLoadMeta.Builder builder = new LynxLoadMeta.Builder();
        builder.setUrl(element.LJJIJIIJI());
        builder.setLoadMode(LynxLoadMode.NORMAL);
        contextProviderFactory.registerHolder(LynxLoadMeta.Builder.class, builder);
        final AFLambdaS381S0000000_23 aFLambdaS381S0000000_232 = AFLambdaS381S0000000_23.get$arr$(115);
        final IBulletLifeCycle iBulletLifeCycleLJ2 = LJ(element, view);
        IBulletLifeCycle.Base base2 = new IBulletLifeCycle.Base() { // from class: X.0bqV
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewCreate() {
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onBulletViewCreate();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewRelease() {
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onBulletViewRelease();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onClose() {
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onClose();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onOpen() {
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onOpen();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onKitViewCreate(uri, iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onLoadStart(uri, iBulletContainer);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onRuntimeReady(uri, iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onFallback(uri, e);
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onFallback(uri, e);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                C992540bpJ c992540bpJ32;
                InterfaceC992670bpW interfaceC992670bpW2;
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onLoadUriSuccess(uri, iKitViewService);
                }
                aFLambdaS381S0000000_232.invoke(view);
                C992650bpU c992650bpU2 = element.LJIILIIL;
                if (c992650bpU2 != null) {
                    c992650bpU2.LJFF = SystemClock.elapsedRealtime();
                }
                C992570bpM c992570bpM2 = new C992570bpM(1, element.LJJIJIIJI(), 0);
                String strLJFF2 = element.LJFF();
                Intrinsics.checkNotNullParameter(strLJFF2, "<set-?>");
                c992570bpM2.LJ = strLJFF2;
                String strLJIILL2 = element.LJIILL();
                Intrinsics.checkNotNullParameter(strLJIILL2, "<set-?>");
                c992570bpM2.LIZLLL = strLJIILL2;
                C993090bqC c993090bqC = element;
                AbstractC992620bpR abstractC992620bpR2 = c993090bqC.LJIIIZ;
                if (abstractC992620bpR2 != null && (c992540bpJ32 = abstractC992620bpR2.LJIIIZ) != null && (interfaceC992670bpW2 = c992540bpJ32.LJ) != null) {
                    interfaceC992670bpW2.LIZ(c993090bqC, c992570bpM2, c993090bqC.LJIILIIL);
                }
                InterfaceC992670bpW interfaceC992670bpW3 = (InterfaceC992670bpW) SharkMobHelper.LIZ.getValue();
                C993090bqC c993090bqC2 = element;
                interfaceC992670bpW3.LIZ(c993090bqC2, c992570bpM2, c993090bqC2.LJIILIIL);
                BulletContainerView view4 = view;
                element.LJI();
                Intrinsics.checkNotNullParameter(view4, "view");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                C992540bpJ c992540bpJ32;
                InterfaceC992670bpW interfaceC992670bpW2;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("sdk_version", "0.0.3");
                pairArr[1] = TuplesKt.to("cardType", String.valueOf(element.LJI()));
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                pairArr[2] = TuplesKt.to("error", message);
                SharkMobHelper.LIZJ("create_view_failed", "", "load lynx failed", MapsKt__MapsKt.mapOf(pairArr));
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onLoadFail(uri, e);
                }
                C992650bpU c992650bpU2 = element.LJIILIIL;
                if (c992650bpU2 != null) {
                    c992650bpU2.LJFF = SystemClock.elapsedRealtime();
                }
                C992570bpM c992570bpM2 = new C992570bpM(0, element.LJJIJIIJI(), 0);
                String strLJFF2 = element.LJFF();
                Intrinsics.checkNotNullParameter(strLJFF2, "<set-?>");
                c992570bpM2.LJ = strLJFF2;
                String strLJIILL2 = element.LJIILL();
                Intrinsics.checkNotNullParameter(strLJIILL2, "<set-?>");
                c992570bpM2.LIZLLL = strLJIILL2;
                String strLIZ2 = SharkMobHelper.LIZ(element.LJFF(), TrackLoadSettingsAtom.TYPE, e.getMessage());
                Intrinsics.checkNotNullParameter(strLIZ2, "<set-?>");
                c992570bpM2.LJI = strLIZ2;
                c992570bpM2.LJFF = -201;
                C993090bqC c993090bqC = element;
                AbstractC992620bpR abstractC992620bpR2 = c993090bqC.LJIIIZ;
                if (abstractC992620bpR2 != null && (c992540bpJ32 = abstractC992620bpR2.LJIIIZ) != null && (interfaceC992670bpW2 = c992540bpJ32.LJ) != null) {
                    interfaceC992670bpW2.LIZ(c993090bqC, c992570bpM2, c993090bqC.LJIILIIL);
                }
                InterfaceC992670bpW interfaceC992670bpW3 = (InterfaceC992670bpW) SharkMobHelper.LIZ.getValue();
                C993090bqC c993090bqC2 = element;
                interfaceC992670bpW3.LIZ(c993090bqC2, c992570bpM2, c993090bqC2.LJIILIIL);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onKitViewDestroy(uri, iKitViewService, th);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                IBulletLifeCycle iBulletLifeCycle = iBulletLifeCycleLJ2;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                }
            }
        };
        String strLJIIJ = LJIIJ(element.LJJIJIIJI());
        if (!TextUtils.equals(element.LJJIJIIJI(), strLJIIJ) || z) {
            view.setCanReload(false);
            if (abstractC992620bpR != null && (c992610bpQ = abstractC992620bpR.LJII) != null) {
                String strLIZ2 = C992610bpQ.LIZ(element);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("读取缓存 id=");
                sb5.append(strLIZ2);
                StringBuilderCache.release(sb5);
                WeakReference<View> weakReference2 = c992610bpQ.LIZJ.get(strLIZ2);
                if (weakReference2 != null) {
                    view2 = weakReference2.get();
                } else {
                    view2 = null;
                }
                if (!(view2 instanceof C996690bw0)) {
                    view2 = null;
                }
            } else {
                view2 = null;
            }
            if (Intrinsics.areEqual(view2, view)) {
                C1000950c2s.LIZLLL(C1000950c2s.LIZ, element.LJJIJIIJI());
            }
        }
        Lazy lazy = NearbyFmpOptimizeExp.LIZIZ;
        Boolean boolLIZ = ((C993150bqI) lazy.getValue()).LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && Intrinsics.areEqual(((C993150bqI) lazy.getValue()).LIZIZ(), bool)) {
            uriOldToNew = Uri.parse(strLJIIJ);
        } else {
            uriOldToNew = BulletUriBuilder.oldToNew(strLJIIJ);
        }
        Uri.Builder builderBuildUpon = uriOldToNew.buildUpon();
        if (abstractC992620bpR != null && (map = abstractC992620bpR.LIZLLL) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        if (C01AO.LIZ) {
            builderBuildUpon.appendQueryParameter("enable_fluency_collection", ProfileManager.VERSION);
        }
        C989920bl5 c989920bl5 = C989930bl6.LIZ;
        if (c989920bl5 != null && ((((numLIZIZ = c989920bl5.LIZIZ()) != null && numLIZIZ.intValue() == 1) || ((numLIZIZ2 = c989920bl5.LIZIZ()) != null && numLIZIZ2.intValue() == 2)) && (c993140bqHArrLIZ = c989920bl5.LIZ()) != null)) {
            for (C993140bqH c993140bqH : c993140bqHArrLIZ) {
                if (c993140bqH != null) {
                    String strLIZ3 = c993140bqH.LIZ();
                    String strLIZIZ = c993140bqH.LIZIZ();
                    if (strLIZ3 != null && strLIZIZ != null && builderBuildUpon != null) {
                        builderBuildUpon.appendQueryParameter(strLIZ3, strLIZIZ);
                    }
                }
            }
        }
        if (NearbyDiamondRenderOpt.LIZ()) {
            if (uriOldToNew.getQueryParameter("bid") == null) {
                builderBuildUpon.appendQueryParameter("bid", "life_service");
                view.bind("life_service");
            }
            builderBuildUpon.appendQueryParameter("enable_image_load_opt", ProfileManager.VERSION);
        }
        if (NearbyDiamondRenderOpt.LIZIZ()) {
            builderBuildUpon.appendQueryParameter("lynx_image_opt_config", NearbyDiamondRenderOpt.LIZJ());
        }
        NearbyMainThreadBusyOpt.LIZ.getClass();
        if (Intrinsics.areEqual(((C993730brE) NearbyMainThreadBusyOpt.LIZJ.getValue()).LIZ(), Boolean.TRUE)) {
            builderBuildUpon.appendQueryParameter("main_thread_busy_opt_config", NearbyMainThreadBusyOpt.LIZIZ());
        }
        if (NearbyC2FeedCardModeExp.LIZ() && ((queryParameter = uriOldToNew.getQueryParameter("use_card_mode")) == null || queryParameter.length() == 0)) {
            builderBuildUpon.appendQueryParameter("use_card_mode", ProfileManager.VERSION);
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNull(uriBuild);
        view.loadUri(C990370blo.LIZ(uriBuild), null, contextProviderFactory, base2);
    }
}
