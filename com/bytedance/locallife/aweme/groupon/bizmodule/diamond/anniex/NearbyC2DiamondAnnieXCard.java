package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.anniex;

import X.AbstractC995680buN;
import X.C404360FmZ;
import X.C547560LSt;
import X.C974340bLx;
import X.C980180bVN;
import X.C987470bh8;
import X.C989990blC;
import X.C990340bll;
import X.C992030boU;
import X.C995570buC;
import X.InterfaceC973870bLC;
import X.InterfaceC987800bhf;
import X.InterfaceC995530bu8;
import X.InterfaceC995690buO;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.anniex.NearbyC2DiamondAnnieXCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxLoadMode;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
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
import kotlin.jvm.internal.ALambdaS599S0200000_23;
import kotlin.jvm.internal.ALambdaS64S0010000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2DiamondAnnieXCard extends AbstractC995680buN<AnnieXLynxView> implements InterfaceC987800bhf, InterfaceC973870bLC {
    public static final /* synthetic */ int g = 0;
    public C989990blC<AnnieXLynxView> b;
    public String c;
    public ContextProviderFactory d;
    public boolean e;
    public final BlockingQueue<IEvent> f;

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

    public final void LJII() {
        if (!this.f.isEmpty()) {
            while (!this.f.isEmpty()) {
                IEvent iEvent = (IEvent) ((ArrayBlockingQueue) this.f).poll();
                if (iEvent != null) {
                    LJI(iEvent);
                }
            }
        }
    }

    public NearbyC2DiamondAnnieXCard(C989990blC<AnnieXLynxView> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        this.c = "";
        this.f = new ArrayBlockingQueue(100);
    }

    public final void LIZLLL(final C980180bVN c980180bVN) {
        Runnable runnable = new Runnable(this) { // from class: X.0bu6
            public CallbackRunnable _d_p;
            public final /* synthetic */ NearbyC2DiamondAnnieXCard b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View realContainerView;
                C980180bVN c980180bVN2 = c980180bVN;
                ViewGroup viewGroup = c980180bVN2.LIZIZ;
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
                    RefactorConfig refactorConfig = C990340bll.LIZ;
                    NearbyPageType nearbyPageType = c980180bVN2.LJIIIIZZ;
                    NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
                    if (nearbyPageType == null) {
                        nearbyPageType = nearbyPageType2;
                    }
                    if (C990340bll.LIZ(nearbyPageType)) {
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        layoutParams.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    }
                }
            }
        };
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NearbyC2DiamondAnnieXCard_addLynxContainerView");
            AsyncStackHandler.postAtFrontOfQueue(transmitHandler, runnable);
            return;
        }
        runnable.run();
    }

    public final void LJ(C980180bVN c980180bVN) {
        View realContainerView;
        InterfaceC995530bu8<T> interfaceC995530bu8 = this.a;
        if (interfaceC995530bu8 != 0 && (realContainerView = interfaceC995530bu8.getRealContainerView()) != null) {
            ViewGroup.LayoutParams layoutParams = realContainerView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
            Float fValueOf = Float.valueOf(c980180bVN.LJIIIZ);
            nearbyExtensionUtils.getClass();
            layoutParams.height = NearbyExtensionUtils.LJFF(fValueOf);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realContainerView, layoutParams);
        }
    }

    public final void LJI(IEvent iEvent) {
        if (!this.e) {
            ((ArrayBlockingQueue) this.f).add(iEvent);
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
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.ann1.nea121", "senerea1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        InterfaceC995530bu8<T> interfaceC995530bu8 = this.a;
        if (interfaceC995530bu8 != 0) {
            interfaceC995530bu8.LJIIZILJ(iEvent);
        }
        CrashlyticsWrapper.log("DiamondAnnieXCard", " sendEvent name: " + iEvent.getName() + " params: " + iEvent.getParams());
    }

    @Override // X.InterfaceC987800bhf
    public final void LIZ(C980180bVN params) {
        View realContainerView;
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        RefactorConfig refactorConfig = C990340bll.LIZ;
        NearbyPageType nearbyPageType = params.LJIIIIZZ;
        if (nearbyPageType == null) {
            nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        }
        Object objCreateFailure = null;
        if (C990340bll.LIZ(nearbyPageType)) {
            NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
            Float fValueOf = Float.valueOf(params.LJIIIZ);
            nearbyExtensionUtils.getClass();
            int iLJFF = NearbyExtensionUtils.LJFF(fValueOf);
            ViewGroup viewGroup = params.LIZIZ;
            if (viewGroup != null) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = iLJFF;
                } else {
                    layoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
        }
        C974340bLx c974340bLx = C974340bLx.LIZ;
        C974340bLx.LJI(params.LJIIIIZZ, params.LIZJ);
        InterfaceC995530bu8<T> interfaceC995530bu8 = this.a;
        if (interfaceC995530bu8 != 0 && interfaceC995530bu8.isPreloadSuccess()) {
            InterfaceC995530bu8<T> interfaceC995530bu82 = this.a;
            if (interfaceC995530bu82 != 0) {
                interfaceC995530bu82.LJIILL(IPreloadDelegate.State.NORMAL_LOAD);
            }
            LJ(params);
            LIZLLL(params);
            C992030boU c992030boU = new C992030boU();
            c992030boU.LIZJ = params.LIZLLL;
            c992030boU.LIZ = C547560LSt.LIZLLL(params.LJ, false);
            c992030boU.LJFF = params.LJIIJJI;
            c992030boU.LJII = params.LJIIIIZZ;
            c992030boU.LJI = params.LIZIZ;
            LIZIZ(new C995570buC(c992030boU));
            if (!Intrinsics.areEqual(params.LIZLLL, this.c)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("预渲染与实际数据不一致，卡片url:");
                sb.append(params.LIZJ);
                UtilsKt.LJFF(StringBuilderCache.release(sb));
            }
        } else {
            LJFF(params, false, new ALambdaS599S0200000_23(this, params, 1), AFLambdaS321S0000000_23.get$arr$(51));
        }
        try {
            InterfaceC995530bu8<T> interfaceC995530bu83 = this.a;
            if (interfaceC995530bu83 != 0 && (realContainerView = interfaceC995530bu83.getRealContainerView()) != null) {
                Uri uri = Uri.parse(params.LIZJ);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String queryParameter = uri.getQueryParameter("channel");
                String queryParameter2 = uri.getQueryParameter("bundle");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(queryParameter);
                sb2.append('_');
                sb2.append(queryParameter2);
                C987470bh8.LIZ(realContainerView, new C404360FmZ(StringBuilderCache.release(sb2), null, jCurrentTimeMillis, 2));
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.ann1.nea121", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0109  */
    @Override // X.InterfaceC987800bhf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C995570buC r11) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.anniex.NearbyC2DiamondAnnieXCard.LIZIZ(X.0buC):void");
    }

    @Override // X.InterfaceC987800bhf
    public final void sendEvent(final String eventName, final Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LJI(new IEvent(eventName, obj) { // from class: X.0buR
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
    public final boolean LIZJ(final C980180bVN params, final boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        return LJFF(params, true, new Function2<Uri, TemplateData, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.anniex.NearbyC2DiamondAnnieXCard$preload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Uri uri, TemplateData templateData) {
                Uri uri2 = uri;
                TemplateData templateData2 = templateData;
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Intrinsics.checkNotNullParameter(templateData2, "templateData");
                ContextProviderFactory contextProviderFactory = this.this$0.d;
                if (contextProviderFactory != null) {
                    contextProviderFactory.registerProvider(LynxLoadMode.class, new ALambdaS64S0010000_23(z, 0));
                }
                NearbyC2DiamondAnnieXCard nearbyC2DiamondAnnieXCard = this.this$0;
                InterfaceC995530bu8<T> interfaceC995530bu8 = nearbyC2DiamondAnnieXCard.a;
                if (interfaceC995530bu8 != 0) {
                    interfaceC995530bu8.LJFF(params.LIZJ, uri2, nearbyC2DiamondAnnieXCard.d, null, templateData2);
                }
                return Unit.INSTANCE;
            }
        }, AFLambdaS321S0000000_23.get$arr$(52));
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(final X.C980180bVN r12, boolean r13, kotlin.jvm.functions.Function2<? super android.net.Uri, ? super com.lynx.tasm.TemplateData, kotlin.Unit> r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.anniex.NearbyC2DiamondAnnieXCard.LJFF(X.0bVN, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0):boolean");
    }
}
