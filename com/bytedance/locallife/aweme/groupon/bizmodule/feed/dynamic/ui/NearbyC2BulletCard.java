package com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui;

import X.C013Z;
import X.C1000980c2v;
import X.C1001310c3S;
import X.C1007640cDf;
import X.C1IKA;
import X.C547560LSt;
import X.C5798027t;
import X.C782380Ufp;
import X.C787940Uon;
import X.C831750WdG;
import X.C972830bJW;
import X.C978530bSi;
import X.C979750bUg;
import X.C980180bVN;
import X.C985710beI;
import X.C986290bfE;
import X.C989920bl5;
import X.C989930bl6;
import X.C992020boT;
import X.C993140bqH;
import X.C995520bu7;
import X.C995570buC;
import X.C995610buG;
import X.C995650buK;
import X.C996690bw0;
import X.C997300bwz;
import X.InterfaceC973870bLC;
import X.InterfaceC992120bod;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.model.DecodeInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.FeedDataCacheParamSetting;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.FeedLynxHandlerThreadVM;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxLoadMeta;
import com.lynx.tasm.LynxLoadMode;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.DualStrategyConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.EnableLynxReadyJudgeOptSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedCardModeExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxImageOptExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxImageOptManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxLoadAsynctExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyLynxImageMemoryPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.SchemaQueryValue;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS101S0400000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2BulletCard implements InterfaceC973870bLC {
    public static Choreographer p;
    public final NearbyPageType a;
    public String b;
    public C1007640cDf c;
    public String d;
    public String e;
    public BulletContainerView f;
    public InterfaceC992120bod g;
    public C996690bw0 h;
    public boolean i;
    public boolean j;
    public LifecycleOwner k;
    public final Lazy<LinkedList<C995650buK>> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7931m;
    public boolean n;
    public ContextProviderFactory o;

    @Override // X.InterfaceC973870bLC, X.InterfaceC995530bu8
    public final boolean isPreloadSuccess() {
        return this.n;
    }

    @Override // X.InterfaceC973870bLC
    public final void LJIILLIIL() {
        C996690bw0 c996690bw0 = this.h;
        if (c996690bw0 != null) {
            c996690bw0.release();
        }
        this.h = null;
    }

    static {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            p = Choreographer.getInstance();
            return;
        }
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AFLambdaS321S0000000_23 aFLambdaS321S0000000_23 = AFLambdaS321S0000000_23.get$arr$(57);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aFLambdaS321S0000000_23);
    }

    public final void LJII() {
        boolean z;
        if (EnableLynxReadyJudgeOptSetting.LIZ()) {
            z = this.j;
        } else {
            z = this.i;
        }
        if (z && this.l.isInitialized() && (!this.l.getValue().isEmpty())) {
            Iterator<C995650buK> it = this.l.getValue().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C995650buK next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C995650buK c995650buK = next;
                LJI(c995650buK.LIZ, c995650buK.LIZIZ);
            }
            this.l.getValue().clear();
        }
    }

    public NearbyC2BulletCard(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.a = pageType;
        this.b = "";
        this.d = "";
        this.e = "";
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(59));
        this.f7931m = true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0buD, java.lang.Runnable] */
    public final void LIZ(final ViewGroup viewGroup) {
        final ?? r2 = new Runnable() { // from class: X.0buD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup2 = viewGroup;
                if (viewGroup2 != null) {
                    NearbyC2BulletCard nearbyC2BulletCard = this;
                    BulletContainerView bulletContainerView = nearbyC2BulletCard.f;
                    if (bulletContainerView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, bulletContainerView);
                        bulletContainerView.release();
                        nearbyC2BulletCard.f = null;
                    }
                    C996690bw0 c996690bw0 = nearbyC2BulletCard.h;
                    if (c996690bw0 != null) {
                        if (C995620buH.LJI()) {
                            ViewExtensionsKt.LJIIIZ(c996690bw0);
                            viewGroup2.addView(c996690bw0, 0);
                        } else {
                            ViewExtensionsKt.LJIIJ(c996690bw0, viewGroup2);
                        }
                    }
                }
            }
        };
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            r2.run();
            return;
        }
        Choreographer choreographer = p;
        if (choreographer != null) {
            choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0buQ
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    r2.run();
                }
            });
        } else {
            if (viewGroup == null) {
                return;
            }
            TimonTransmit.android_view_View_post(viewGroup, r2);
        }
    }

    public final boolean LIZLLL(C980180bVN params, final boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.LIZLLL;
        if (str == null) {
            str = "";
        }
        this.b = str;
        return LJ(params, true, false, new Function4<Uri, ContextProviderFactory, IBulletLifeCycle, Boolean, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard$preload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Uri uri, ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle, Boolean bool) {
                LynxLoadMode lynxLoadMode;
                C1007640cDf c1007640cDf;
                C1IKA c1ika;
                Uri uri2 = uri;
                ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                IBulletLifeCycle iBulletLifeCycle2 = iBulletLifeCycle;
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Intrinsics.checkNotNullParameter(iBulletLifeCycle2, "iBulletLifeCycle");
                if ((iBulletLifeCycle2 instanceof C1007640cDf) && (c1007640cDf = (C1007640cDf) iBulletLifeCycle2) != null) {
                    IPreloadDelegate.State state = IPreloadDelegate.State.PRE_LOAD;
                    Intrinsics.checkNotNullParameter(state, "state");
                    C1001310c3S.LIZ(c1007640cDf, state);
                    ILynxClientDelegate lynxClient = c1007640cDf.a.getLynxClient();
                    if ((lynxClient instanceof C1IKA) && (c1ika = (C1IKA) lynxClient) != null) {
                        C1001310c3S.LIZ(c1ika, state);
                    }
                }
                if (contextProviderFactory2 != null) {
                    contextProviderFactory2.registerHolder(ILynxClientDelegate.class, new C995520bu7(this.this$0));
                    LynxLoadMeta.Builder builder = new LynxLoadMeta.Builder();
                    boolean z2 = z;
                    builder.setUrl(uri2.toString());
                    if (z2) {
                        lynxLoadMode = LynxLoadMode.PRE_PAINTING_DRAW;
                    } else {
                        lynxLoadMode = LynxLoadMode.PRE_PAINTING;
                    }
                    builder.setLoadMode(lynxLoadMode);
                    contextProviderFactory2.registerHolder(LynxLoadMeta.Builder.class, builder);
                }
                C996690bw0 c996690bw0 = this.this$0.h;
                if (c996690bw0 != null) {
                    c996690bw0.loadUri(uri2, null, contextProviderFactory2, iBulletLifeCycle2);
                }
                this.this$0.getClass();
                return Unit.INSTANCE;
            }
        }, AFLambdaS321S0000000_23.get$arr$(60));
    }

    public final void LJFF(String eventName, C992020boT params) {
        boolean z;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (EnableLynxReadyJudgeOptSetting.LIZ()) {
            z = this.j;
        } else {
            z = this.i;
        }
        if (!z) {
            this.l.getValue().add(new C995650buK(eventName, params));
        } else {
            LJII();
            LJI(eventName, params);
        }
    }

    public final void LJI(final String str, final C992020boT c992020boT) {
        Context context;
        FragmentActivity fragmentActivity;
        Object context2;
        Handler handler;
        Runnable runnable = new Runnable() { // from class: X.0boV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2BulletCard nearbyC2BulletCard = this;
                C996690bw0 c996690bw0 = nearbyC2BulletCard.h;
                if (c996690bw0 != null) {
                    c996690bw0.onEvent(new IEvent(c992020boT, nearbyC2BulletCard, str) { // from class: X.0boK
                        public final String LIZ;
                        public final JSONObject LIZIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZIZ;
                        }

                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                        /* JADX WARN: Removed duplicated region for block: B:4:0x0039  */
                        /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
                        {
                            /*
                                Method dump skipped, instructions count: 668
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C991930boK.<init>(X.0boT, com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard, java.lang.String):void");
                        }
                    });
                }
            }
        };
        if (NearbyC2FeedSlowMethodExp.LIZ()) {
            C996690bw0 c996690bw0 = this.h;
            FragmentActivity fragmentActivity2 = null;
            if (c996690bw0 != null) {
                context = c996690bw0.getContext();
            } else {
                context = null;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            if (C782380Ufp.LIZ(fragmentActivity) != null) {
                C996690bw0 c996690bw02 = this.h;
                if (c996690bw02 != null) {
                    context2 = c996690bw02.getContext();
                } else {
                    context2 = null;
                }
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) context2;
                }
                FeedLynxHandlerThreadVM feedLynxHandlerThreadVMLIZ = C782380Ufp.LIZ(fragmentActivity2);
                if (feedLynxHandlerThreadVMLIZ != null && (handler = (Handler) feedLynxHandlerThreadVMLIZ.b.getValue()) != null) {
                    handler.post(runnable);
                    return;
                }
                return;
            }
        }
        runnable.run();
    }

    public final void LJIIIIZZ(C995570buC params, Integer num, NearbyC2FmpManager nearbyC2FmpManager) {
        Intrinsics.checkNotNullParameter(params, "params");
        new ALambdaS101S0400000_23(this, params, num, nearbyC2FmpManager, 0).invoke(Boolean.valueOf(NearbyC2FeedLynxLoadAsynctExp.LIZ()));
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C995570buC r19, java.lang.Integer r20, com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager r21) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard.LJIIIZ(X.0buC, java.lang.Integer, com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final X.C980180bVN r18, boolean r19, final java.lang.Integer r20, final com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard.LIZIZ(X.0bVN, boolean, java.lang.Integer, com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0buE] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public final boolean LJ(C980180bVN c980180bVN, final boolean z, boolean z2, Function4<? super Uri, ? super ContextProviderFactory, ? super IBulletLifeCycle.Base, ? super Boolean, Unit> function4, Function0<Unit> function0) throws JSONException {
        Uri uriOldToNew;
        DualStrategyConfig dualStrategyConfigLIZ;
        SchemaQueryValue[] appendQuerys;
        String queryKey;
        String queryValue;
        Object objCreateFailure;
        ?? EmptyMap;
        Map<String, String> map;
        int iMakeMeasureSpec;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        C993140bqH[] c993140bqHArrLIZ;
        Integer optStrategy;
        String str = c980180bVN.LIZJ;
        this.d = str;
        this.e = str;
        this.n = false;
        this.f = this.h;
        this.h = new C996690bw0(c980180bVN.LIZ);
        if (TextUtils.isEmpty(c980180bVN.LIZLLL)) {
            function0.invoke();
            return false;
        }
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        this.o = contextProviderFactory;
        contextProviderFactory.registerProvider(IBulletLifeCycleV2.class, new ALambdaS854S0100000_23(this, 43));
        String str2 = c980180bVN.LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        LynxInitDataWrapper lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString(C995610buG.LIZ(str2, this.d, z2));
        lynxInitDataWrapperFromString.put("life_homepage_fresh_type", C997300bwz.LIZIZ(this.a));
        lynxInitDataWrapperFromString.put("tab_city", NearbyC2CardMobUtils.LJII(this.a));
        lynxInitDataWrapperFromString.put("enter_from", C979750bUg.LJIIJ(this.a));
        if (((Boolean) FeedDataCacheParamSetting.LIZ.getValue()).booleanValue()) {
            lynxInitDataWrapperFromString.put("is_cache", Boolean.valueOf(C547560LSt.LIZLLL(c980180bVN.LJ, false)));
        }
        lynxInitDataWrapperFromString.put("isPreload", Boolean.valueOf(c980180bVN.LJFF));
        lynxInitDataWrapperFromString.put("isDislike", Boolean.valueOf(c980180bVN.LJI));
        JSONObject jSONObject = c980180bVN.LJII;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        lynxInitDataWrapperFromString.put("click_recommend_param", jSONObject);
        lynxInitDataWrapperFromString.put("column", c980180bVN.LJIIJJI);
        ContextProviderFactory contextProviderFactory2 = this.o;
        if (contextProviderFactory2 != null) {
            contextProviderFactory2.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
        }
        C787940Uon.LIZ.getClass();
        Boolean boolLIZIZ = C787940Uon.LIZIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZIZ, bool)) {
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
            DecodeInfo decodeInfoLJFF = Cube.LJFF(c980180bVN.LIZJ);
            if (decodeInfoLJFF != null) {
                ContextProviderFactory contextProviderFactory3 = this.o;
                if (contextProviderFactory3 != null) {
                    contextProviderFactory3.registerHolder(TemplateBundle.class, decodeInfoLJFF.getBundle());
                }
                String.valueOf(decodeInfoLJFF.getVersion());
            }
        }
        this.i = false;
        this.j = false;
        this.c = new C1007640cDf(new IBulletLifeCycle.Base() { // from class: X.0buE
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onRuntimeReady(uri, iKitViewService);
                this.a.j = true;
                if (EnableLynxReadyJudgeOptSetting.LIZ()) {
                    this.a.LJII();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                NearbyC2BulletCard nearbyC2BulletCard = this.a;
                nearbyC2BulletCard.i = true;
                InterfaceC992120bod interfaceC992120bod = nearbyC2BulletCard.g;
                if (interfaceC992120bod != null) {
                    interfaceC992120bod.LIZIZ(uri, e);
                }
                if (!EnableLynxReadyJudgeOptSetting.LIZ()) {
                    this.a.LJII();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                InterfaceC992120bod interfaceC992120bod;
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                NearbyC2BulletCard nearbyC2BulletCard = this.a;
                nearbyC2BulletCard.i = true;
                if (!z && (interfaceC992120bod = nearbyC2BulletCard.g) != null) {
                    interfaceC992120bod.LIZ(uri);
                }
                if (!EnableLynxReadyJudgeOptSetting.LIZ()) {
                    this.a.LJII();
                }
            }
        });
        C1000980c2v c1000980c2v = C1000980c2v.LIZ;
        String str3 = c980180bVN.LIZJ;
        NearbyPageType nearbyPageType = this.a;
        c1000980c2v.getClass();
        String strLIZ = C1000980c2v.LIZ(nearbyPageType, str3);
        if (!TextUtils.equals(strLIZ, c980180bVN.LIZJ)) {
            this.f7931m = false;
        }
        DualStrategyConfig dualStrategyConfigLIZ2 = C787940Uon.LIZ();
        if (dualStrategyConfigLIZ2 != null && (optStrategy = dualStrategyConfigLIZ2.getOptStrategy()) != null && optStrategy.intValue() == 3) {
            uriOldToNew = Uri.parse(strLIZ);
        } else {
            uriOldToNew = BulletUriBuilder.oldToNew(strLIZ);
        }
        Uri.Builder builderBuildUpon = uriOldToNew.buildUpon();
        Object obj = null;
        if ((Intrinsics.areEqual(C787940Uon.LIZJ(), bool) || Intrinsics.areEqual(C787940Uon.LIZIZ(), bool)) && (dualStrategyConfigLIZ = C787940Uon.LIZ()) != null && (appendQuerys = dualStrategyConfigLIZ.getAppendQuerys()) != null) {
            for (SchemaQueryValue schemaQueryValue : appendQuerys) {
                if (schemaQueryValue != null) {
                    queryKey = schemaQueryValue.getQueryKey();
                    queryValue = schemaQueryValue.getQueryValue();
                } else {
                    queryKey = null;
                    queryValue = null;
                }
                builderBuildUpon.appendQueryParameter(queryKey, queryValue);
            }
        }
        C989920bl5 c989920bl5 = C989930bl6.LIZ;
        if (c989920bl5 != null && ((((numLIZIZ = c989920bl5.LIZIZ()) != null && numLIZIZ.intValue() == 1) || ((numLIZIZ2 = c989920bl5.LIZIZ()) != null && numLIZIZ2.intValue() == 3)) && (c993140bqHArrLIZ = c989920bl5.LIZ()) != null)) {
            for (C993140bqH c993140bqH : c993140bqHArrLIZ) {
                if (c993140bqH != null) {
                    String strLIZ2 = c993140bqH.LIZ();
                    String strLIZIZ = c993140bqH.LIZIZ();
                    if (strLIZ2 != null && strLIZIZ != null) {
                        builderBuildUpon.appendQueryParameter(strLIZ2, strLIZIZ);
                    }
                }
            }
        }
        NearbyLynxImageMemoryPreloadExp.LIZ.getClass();
        if (NearbyLynxImageMemoryPreloadExp.LIZ()) {
            try {
                objCreateFailure = GsonProvider.CC.get().getGson().toJson(NearbyLynxImageMemoryPreloadExp.LIZIZ());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.ex.nea82", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            String str4 = (String) obj;
            if (str4 != null) {
                builderBuildUpon.appendQueryParameter("image_memory_preload_config", str4);
            }
        }
        C013Z.LIZ.getClass();
        Map<String, String> map2 = C013Z.LIZJ;
        if (map2 != null) {
            Intrinsics.checkNotNull(map2);
            map = map2;
        } else {
            Map<String, Object> map3 = C013Z.LIZIZ;
            if (map3 != null) {
                EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map3.size()));
                Iterator it = map3.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    EmptyMap.put(entry.getKey(), entry.getValue().toString());
                }
            } else {
                EmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C013Z.LIZJ = EmptyMap;
            map = EmptyMap;
        }
        for (Map.Entry<String, String> entry2 : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry2.getKey(), entry2.getValue());
        }
        if (NearbyC2FeedLynxLoadAsynctExp.LIZ() || z) {
            builderBuildUpon.appendQueryParameter("lynx_preset_width", String.valueOf(c980180bVN.LJIIJ));
            int i = c980180bVN.LJIIJ;
            if (i > 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            builderBuildUpon.appendQueryParameter("lynx_preset_width_spec", String.valueOf(iMakeMeasureSpec));
        }
        C972830bJW<NearbyC2FeedLynxImageOptManager> c972830bJW = NearbyC2FeedLynxImageOptManager.LIZIZ;
        if (C985710beI.LIZ(this.a) != null && (((Boolean) NearbyC2FeedLynxImageOptExp.LIZ.getValue()).booleanValue() || ((Boolean) NearbyC2FeedLynxImageOptExp.LIZIZ.getValue()).booleanValue())) {
            Intrinsics.checkNotNull(uriOldToNew);
            String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uriOldToNew, "bid");
            if (queryParameterSafely == null || queryParameterSafely.length() == 0) {
                builderBuildUpon.appendQueryParameter("bid", "life_service");
                C996690bw0 c996690bw0 = this.h;
                if (c996690bw0 != null) {
                    c996690bw0.bind("life_service");
                }
            }
            NearbyC2FeedLynxImageOptManager nearbyC2FeedLynxImageOptManagerLIZ = C985710beI.LIZ(this.a);
            if (nearbyC2FeedLynxImageOptManagerLIZ != null && (((Boolean) NearbyC2FeedLynxImageOptExp.LIZ.getValue()).booleanValue() || (nearbyC2FeedLynxImageOptManagerLIZ.LIZ && ((Boolean) NearbyC2FeedLynxImageOptExp.LIZIZ.getValue()).booleanValue()))) {
                builderBuildUpon.appendQueryParameter("enable_image_load_opt", ProfileManager.VERSION);
            }
        }
        if (NearbyC2FeedCardModeExp.LIZ()) {
            Intrinsics.checkNotNull(uriOldToNew);
            String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uriOldToNew, "use_card_mode");
            if (queryParameterSafely2 == null || queryParameterSafely2.length() == 0) {
                builderBuildUpon.appendQueryParameter("use_card_mode", ProfileManager.VERSION);
            }
        }
        Uri element = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(element, "element");
        String queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(element, "thread_strategy");
        if (queryParameterSafely3 == null || queryParameterSafely3.length() == 0 || Intrinsics.areEqual(queryParameterSafely3, "0")) {
            Lazy lazy = NearbyC2FeedPreRenderExp.LIZ;
            String queryParameterSafely4 = RouterServiceKt.getQueryParameterSafely(element, "channel");
            String queryParameterSafely5 = RouterServiceKt.getQueryParameterSafely(element, "bundle");
            if (queryParameterSafely4 != null && queryParameterSafely4.length() != 0 && queryParameterSafely5 != null && queryParameterSafely5.length() != 0) {
                List<C986290bfE> list = NearbyC2FeedPreRenderExp.LJIIIIZZ;
                if (list != null) {
                    list.remove(new C986290bfE(queryParameterSafely4, queryParameterSafely5));
                }
                List<C986290bfE> list2 = NearbyC2FeedPreRenderExp.LJIIIIZZ;
                if (list2 == null || list2.isEmpty()) {
                    NearbyC2FeedPreRenderExp.LJIIIZ = false;
                }
            } else {
                NearbyC2FeedPreRenderExp.LJIIIZ = false;
            }
            if (z) {
                function0.invoke();
                return false;
            }
        }
        if (NearbyLargeFontModeCompat.LIZ()) {
            element = C5798027t.LIZ(SchemaUtilsKt.removeQueryParameterSafely(element, "font_scale"), MapsKt__MapsKt.mapOf(TuplesKt.to("font_scale", String.valueOf(C831750WdG.LIZ())), TuplesKt.to("enable_font_scale", ProfileManager.VERSION)));
        }
        String string = element.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.d = string;
        ContextProviderFactory contextProviderFactory4 = this.o;
        C1007640cDf c1007640cDf = this.c;
        Intrinsics.checkNotNull(c1007640cDf);
        function4.invoke(element, contextProviderFactory4, c1007640cDf, Boolean.valueOf(z2));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r5, X.C980760bWJ r6, int r7, int r8, boolean r9, boolean r10) {
        /*
            r4 = this;
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "mob("
            r2.append(r0)
            r2.append(r7)
            java.lang.String r0 = ") card("
            r2.append(r0)
            r1 = 0
            if (r5 == 0) goto L73
            java.lang.String r0 = r5.getAid()
        L18:
            r2.append(r0)
            java.lang.String r0 = ") is on Show("
            r2.append(r0)
            r2.append(r7)
            java.lang.String r0 = ", "
            r2.append(r0)
            r2.append(r8)
            r0 = 41
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.0boT r3 = new X.0boT
            java.lang.String r2 = "onCardShowEvent"
            r3.<init>(r2)
            if (r5 == 0) goto L42
            java.lang.String r0 = r5.getAid()
            if (r0 != 0) goto L44
        L42:
            java.lang.String r0 = ""
        L44:
            r3.LIZJ = r0
            r3.LJ = r7
            r3.LJFF = r8
            if (r6 == 0) goto L71
            java.lang.String r0 = r6.b
        L4e:
            r3.LJIIIIZZ = r0
            if (r6 == 0) goto L6f
            java.lang.String r0 = r6.c
        L54:
            r3.LJII = r0
            if (r6 == 0) goto L5a
            java.lang.String r1 = r6.a
        L5a:
            r3.LJIIIZ = r1
            if (r5 == 0) goto L6d
            boolean r1 = r5.nearbyIsRight
            r0 = 1
            if (r1 != r0) goto L6d
        L63:
            r3.LJI = r0
            r3.LJIIL = r9
            r3.LJIILIIL = r10
            r4.LJFF(r2, r3)
            return
        L6d:
            r0 = 0
            goto L63
        L6f:
            r0 = r1
            goto L54
        L71:
            r0 = r1
            goto L4e
        L73:
            r0 = r1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0bWJ, int, int, boolean, boolean):void");
    }
}
