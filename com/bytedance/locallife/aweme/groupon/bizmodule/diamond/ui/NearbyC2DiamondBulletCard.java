package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.ui;

import X.AbstractC995680buN;
import X.C547560LSt;
import X.C975920bOV;
import X.C980180bVN;
import X.C989990blC;
import X.C992030boU;
import X.C995570buC;
import X.InterfaceC973870bLC;
import X.InterfaceC987800bhf;
import X.InterfaceC995530bu8;
import X.InterfaceC995690buO;
import X.InterfaceC996750bw6;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.ui.NearbyC2DiamondBulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2DiamondLynxLoadAsyncExp;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS49S0210000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2DiamondBulletCard extends AbstractC995680buN<IKitViewService> implements InterfaceC987800bhf, InterfaceC973870bLC {
    public C989990blC<IKitViewService> b;
    public ContextProviderFactory c;
    public boolean d;
    public final BlockingQueue<IEvent> e;
    public String f;

    @Override // X.InterfaceC987800bhf
    public final void onHide() {
    }

    @Override // X.InterfaceC987800bhf
    public final void onShow() {
    }

    @Override // X.InterfaceC973870bLC
    public final void LJIILLIIL() {
        release();
    }

    @Override // X.InterfaceC987800bhf
    public final View getContainerView() {
        InterfaceC995530bu8<T> interfaceC995530bu8 = this.a;
        if (interfaceC995530bu8 != 0) {
            return interfaceC995530bu8.getRealContainerView();
        }
        return null;
    }

    @Override // X.InterfaceC973870bLC, X.InterfaceC995530bu8
    public final boolean isPreloadSuccess() {
        InterfaceC995530bu8<T> interfaceC995530bu8 = this.a;
        if (interfaceC995530bu8 != 0) {
            return interfaceC995530bu8.isPreloadSuccess();
        }
        return false;
    }

    @Override // X.InterfaceC987800bhf
    public final void release() {
        InterfaceC995530bu8<T> interfaceC995530bu8 = this.a;
        if (interfaceC995530bu8 != 0) {
            interfaceC995530bu8.LJIIJJI();
        }
        this.a = null;
    }

    public final void LJIIIIZZ() {
        if (!this.e.isEmpty()) {
            while (!this.e.isEmpty()) {
                IEvent iEvent = (IEvent) ((ArrayBlockingQueue) this.e).poll();
                if (iEvent != null) {
                    LJII(iEvent);
                }
            }
        }
    }

    public NearbyC2DiamondBulletCard(C989990blC<IKitViewService> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        this.e = new ArrayBlockingQueue(CameraPositionSearchWaitTime.DEFAULT);
        this.f = "";
    }

    public final void LIZLLL(final C980180bVN c980180bVN) {
        Runnable runnable = new Runnable(this) { // from class: X.0bu9
            public CallbackRunnable _d_p;
            public final /* synthetic */ NearbyC2DiamondBulletCard b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View realContainerView;
                ViewGroup viewGroup = c980180bVN.LIZIZ;
                if (viewGroup != null) {
                    InterfaceC995530bu8<T> interfaceC995530bu8 = this.b.a;
                    if (interfaceC995530bu8 != 0 && (realContainerView = interfaceC995530bu8.getRealContainerView()) != null) {
                        if (C995620buH.LJ()) {
                            ViewExtensionsKt.LJIIIZ(realContainerView);
                            viewGroup.addView(realContainerView, 0);
                        } else {
                            ViewExtensionsKt.LJIIJ(realContainerView, viewGroup);
                        }
                    }
                    if (NearbyC2DiamondLynxLoadAsyncExp.LIZ()) {
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        layoutParams.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    }
                }
            }
        };
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NearbyC2DiamondBulletCard_addBulletContainerView");
            AsyncStackHandler.postAtFrontOfQueue(transmitHandler, runnable);
            return;
        }
        runnable.run();
    }

    public final void LJFF(C980180bVN c980180bVN) {
        View realContainerView;
        InterfaceC995530bu8<T> interfaceC995530bu8 = this.a;
        if (interfaceC995530bu8 != 0 && (realContainerView = interfaceC995530bu8.getRealContainerView()) != null) {
            ViewGroup.LayoutParams layoutParams = realContainerView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
            Float fValueOf = Float.valueOf(c980180bVN.LJIIIZ);
            nearbyExtensionUtils.getClass();
            layoutParams.height = NearbyExtensionUtils.LJFF(fValueOf);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realContainerView, layoutParams);
        }
    }

    @Override // X.InterfaceC987800bhf
    public final void LIZ(C980180bVN params) {
        InterfaceC996750bw6 interfaceC996750bw6;
        Intrinsics.checkNotNullParameter(params, "params");
        if (NearbyC2DiamondLynxLoadAsyncExp.LIZ()) {
            ViewParent viewParent = params.LIZIZ;
            ViewGroup.LayoutParams layoutParams = null;
            if (!(viewParent instanceof InterfaceC996750bw6) || (interfaceC996750bw6 = (InterfaceC996750bw6) viewParent) == null || !interfaceC996750bw6.LJI()) {
                NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
                Float fValueOf = Float.valueOf(params.LJIIIZ);
                nearbyExtensionUtils.getClass();
                int iLJFF = NearbyExtensionUtils.LJFF(fValueOf);
                ViewGroup viewGroup = params.LIZIZ;
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = iLJFF;
                        layoutParams = layoutParams2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                }
            }
        }
        InterfaceC995530bu8<T> interfaceC995530bu8 = this.a;
        if (interfaceC995530bu8 != 0 && interfaceC995530bu8.isPreloadSuccess()) {
            InterfaceC995530bu8<T> interfaceC995530bu82 = this.a;
            if (interfaceC995530bu82 != 0) {
                interfaceC995530bu82.LJIILL(IPreloadDelegate.State.NORMAL_LOAD);
            }
            LJFF(params);
            LIZLLL(params);
            C992030boU c992030boU = new C992030boU();
            c992030boU.LIZJ = params.LIZLLL;
            c992030boU.LIZ = C547560LSt.LIZLLL(params.LJ, false);
            c992030boU.LJFF = params.LJIIJJI;
            c992030boU.LJII = params.LJIIIIZZ;
            c992030boU.LJI = params.LIZIZ;
            LIZIZ(new C995570buC(c992030boU));
            if (!Intrinsics.areEqual(params.LIZLLL, this.f)) {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("预渲染与实际数据不一致，卡片url:");
                sb.append(params.LIZJ);
                NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        LJI(params, false, new ALambdaS496S0200000_23(this, params, 5), AFLambdaS321S0000000_23.get$arr$(54));
    }

    public final void LJII(IEvent iEvent) {
        if (!this.d) {
            ((ArrayBlockingQueue) this.e).add(iEvent);
            return;
        }
        try {
            if (iEvent.getParams() instanceof JSONObject) {
                Object params = iEvent.getParams();
                Intrinsics.checkNotNull(params, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) params;
                List<InterfaceC995690buO> list = this.b.LIZ;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    iEvent.getName();
                    if (((InterfaceC995690buO) next).LIZ(3)) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    for (Map.Entry<String, ? extends Object> entry : ((InterfaceC995690buO) it2.next()).LIZIZ(3, iEvent.getName()).entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.ui.nea86", "senerea1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        InterfaceC995530bu8<T> interfaceC995530bu8 = this.a;
        if (interfaceC995530bu8 != 0) {
            interfaceC995530bu8.LJIIZILJ(iEvent);
        }
        CrashlyticsWrapper.log("NearbyC2DiamondBullet", " sendEvent name: " + iEvent.getName() + " params: " + iEvent.getParams());
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
    @Override // X.InterfaceC987800bhf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C995570buC r11) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.ui.NearbyC2DiamondBulletCard.LIZIZ(X.0buC):void");
    }

    @Override // X.InterfaceC987800bhf
    public final void sendEvent(final String eventName, final Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LJII(new IEvent(eventName, obj) { // from class: X.0buS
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
                this.LIZ = eventName;
                this.LIZIZ = obj;
            }
        });
    }

    @Override // X.InterfaceC987800bhf
    public final boolean LIZJ(C980180bVN params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        return LJI(params, true, new ALambdaS49S0210000_23(this, params, z, 0), AFLambdaS321S0000000_23.get$arr$(55));
    }

    public final void LJ(boolean z, NearbyPageType nearbyPageType, Function2<? super String, Object, Unit> function2) {
        if (nearbyPageType == null) {
            return;
        }
        if (z) {
            function2.invoke("page_style", Integer.valueOf(C975920bOV.LIZJ(nearbyPageType)));
        } else {
            function2.invoke("__lynx_timing_flag", "update_server_data_timing_flag");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(final X.C980180bVN r11, boolean r12, kotlin.jvm.functions.Function1<? super android.net.Uri, kotlin.Unit> r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.ui.NearbyC2DiamondBulletCard.LJI(X.0bVN, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):boolean");
    }
}
