package com.ss.android.ugc.aweme.playable.interactive.module;

import X.AbstractC1544250qBA;
import X.C1509420pGz;
import X.C1545670qDS;
import X.C1654030t2E;
import X.C1654040t2F;
import X.C19I5;
import X.C19I7;
import X.C19IM;
import X.C19IT;
import X.C19IX;
import X.C19IZ;
import X.C21407418jN;
import X.C21408718ja;
import X.C21557419Ib;
import X.C373630Ee6;
import X.C930390aD4;
import X.C951690alQ;
import X.C995603o7;
import X.InterfaceC13300052h;
import X.InterfaceC1509410pGy;
import X.InterfaceC1509460pH3;
import X.InterfaceC1509470pH4;
import X.InterfaceC1509480pH5;
import X.InterfaceC21407218jL;
import X.InterfaceC319340CWz;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideo;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideoInfo;
import com.ss.android.ugc.aweme.feed.model.playable.Step;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView;
import com.ss.android.ugc.aweme.playable.interactive.module.InteractivePlayablePresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class InteractivePlayablePresenter extends QPresenter {
    public int A;
    public final AObjectS181S0100000_44 B;
    public final AObjectS181S0100000_44 C;
    public final AObjectS181S0100000_44 D;
    public final AObjectS181S0100000_44 E;
    public final AObjectS181S0100000_44 F;
    public final AObjectS181S0100000_44 G;
    public final C21557419Ib H;
    public final C1509420pGz I;

    /* renamed from: J, reason: collision with root package name */
    public final ContextProviderFactory f11598J;
    public final C19I7 K;
    public final C1545670qDS L;
    public C19IT a;
    public C1654030t2E b;
    public Aweme c;
    public String d;
    public String e;
    public String f;
    public IRifleContainerViewHandler g;
    public CoroutineScope h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11599m;
    public ViewGroup n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C19IZ f11600t;
    public boolean u;
    public C21408718ja v;
    public InterfaceC21407218jL w;
    public String x;
    public C19IX y;
    public List<Step> z;

    public final ViewGroup T() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup U() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup V() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup W() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup X() {
        Object value = this.f11599m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final void Y() {
        InterfaceC21407218jL interfaceC21407218jL = this.w;
        if (interfaceC21407218jL != null) {
            interfaceC21407218jL.LIZJ(X());
        }
        InterfaceC21407218jL interfaceC21407218jL2 = this.w;
        if (interfaceC21407218jL2 != null) {
            interfaceC21407218jL2.release();
        }
        this.w = null;
        C21408718ja c21408718ja = this.v;
        if (c21408718ja != null) {
            C21407418jN c21407418jN = c21408718ja.LJ;
            if (c21407418jN != null) {
                c21407418jN.release();
            }
            c21408718ja.LJ = null;
        }
        this.v = null;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.19Ib] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0pGz] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.19I7] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0qDS] */
    public InteractivePlayablePresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 895));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 897));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 896));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 898));
        this.f11599m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 899));
        this.o = true;
        this.u = true;
        this.x = "";
        this.B = new AObjectS181S0100000_44(this, 223);
        this.C = new AObjectS181S0100000_44(this, 226);
        this.D = new AObjectS181S0100000_44(this, 225);
        this.E = new AObjectS181S0100000_44(this, 224);
        this.F = new AObjectS181S0100000_44(this, 222);
        this.G = new AObjectS181S0100000_44(this, 221);
        this.H = new ContainerViewStrategy() { // from class: X.19Ib
            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final boolean needAutoReleaseWhenDetached() {
                return false;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup getContainerView() {
                return this.LIZ.V();
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup.LayoutParams getLayoutParams() {
                return new ViewGroup.LayoutParams(-1, -1);
            }
        };
        this.I = new IBridgeMethodProvider() { // from class: X.0pGz
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C1509430pH0(providerFactory));
                arrayList.add(new C1509450pH2(providerFactory));
                arrayList.add(new C1509440pH1(providerFactory));
                arrayList.add(new C1509390pGw(providerFactory));
                arrayList.add(new C1509400pGx(providerFactory));
                return arrayList;
            }
        };
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(InterfaceC1509460pH3.class, new InterfaceC1509460pH3() { // from class: X.19IU
            @Override // X.InterfaceC1509460pH3
            public final void LIZ(String videoId, boolean z) {
                Function1<Aweme, Unit> function1;
                Intrinsics.checkNotNullParameter(videoId, "videoId");
                InteractivePlayablePresenter interactivePlayablePresenter = this.LIZ;
                interactivePlayablePresenter.getClass();
                C19I5 c19i5LIZIZ = C19IM.LIZIZ(interactivePlayablePresenter.c);
                if (c19i5LIZIZ != null && !z) {
                    c19i5LIZIZ.LJII++;
                    if (c19i5LIZIZ.LJIJJLI == 0) {
                        c19i5LIZIZ.LJIJJLI = System.currentTimeMillis();
                    }
                    c19i5LIZIZ.LJIL = System.currentTimeMillis();
                }
                Aweme awemeLJI = C19IM.LJI(interactivePlayablePresenter.c, videoId);
                if (awemeLJI != null) {
                    interactivePlayablePresenter.u = false;
                    interactivePlayablePresenter.d = videoId;
                    C19IM.LIZ(interactivePlayablePresenter.c, videoId, false);
                    C19IT c19it = interactivePlayablePresenter.a;
                    if (c19it != null && (function1 = c19it.f) != null) {
                        function1.invoke(awemeLJI);
                        return;
                    }
                    return;
                }
                interactivePlayablePresenter.Z(3);
            }
        });
        contextProviderFactory.registerHolder(InterfaceC1509470pH4.class, new InterfaceC1509470pH4() { // from class: X.19IS
            @Override // X.InterfaceC1509470pH4
            public final void show() {
                boolean z;
                Function1<Integer, Unit> function1;
                InteractivePlayablePresenter interactivePlayablePresenter = this.LIZ;
                C19IT c19it = interactivePlayablePresenter.a;
                if (c19it != null && (function1 = c19it.e) != null) {
                    function1.invoke(Integer.valueOf(interactivePlayablePresenter.getView().getContext().hashCode()));
                }
                ViewGroup viewGroup = this.LIZ.n;
                if (viewGroup != null && viewGroup.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C19I5 c19i5LIZIZ = C19IM.LIZIZ(this.LIZ.c);
                    if (c19i5LIZIZ != null) {
                        c19i5LIZIZ.LJII("long_press");
                        return;
                    }
                    return;
                }
                C19I5 c19i5LIZIZ2 = C19IM.LIZIZ(this.LIZ.c);
                if (c19i5LIZIZ2 == null) {
                    return;
                }
                c19i5LIZIZ2.LJI("long_press");
            }
        });
        contextProviderFactory.registerHolder(InterfaceC1509480pH5.class, new InterfaceC1509480pH5() { // from class: X.19Ic
            @Override // X.InterfaceC1509480pH5
            public final void show(int i) {
                this.LIZ.Z(i);
            }
        });
        contextProviderFactory.registerHolder(InterfaceC319340CWz.class, new InterfaceC319340CWz() { // from class: X.19I6
            @Override // X.InterfaceC319340CWz
            public final void LIZ(Map<String, ? extends Object> adExtraData) throws JSONException {
                Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
                C19I5 c19i5LIZIZ = C19IM.LIZIZ(this.LIZ.c);
                if (c19i5LIZIZ != null) {
                    JSONObject jSONObjectLIZ = c19i5LIZIZ.LIZ(null);
                    for (Map.Entry<String, ? extends Object> entry : adExtraData.entrySet()) {
                        jSONObjectLIZ.put(entry.getKey(), entry.getValue());
                    }
                    c19i5LIZIZ.LJIIIIZZ("embeded_ad", "playable_track", jSONObjectLIZ);
                }
            }
        });
        contextProviderFactory.registerHolder(InterfaceC1509410pGy.class, new InterfaceC1509410pGy() { // from class: X.19IV
            @Override // X.InterfaceC1509410pGy
            public final void LIZ(String eventName, JSONObject jSONObject) {
                Function2<Integer, Integer, Unit> function2;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (!Intrinsics.areEqual(eventName, "lynxDoubleClick") || jSONObject == null) {
                    return;
                }
                int iDp2px = UnitUtils.dp2px(jSONObject.optInt("x"));
                int iDp2px2 = UnitUtils.dp2px(jSONObject.optInt("y"));
                C19IT c19it = this.LIZ.a;
                if (c19it != null && (function2 = c19it.l) != null) {
                    function2.invoke(Integer.valueOf(iDp2px), Integer.valueOf(iDp2px2));
                }
            }
        });
        this.f11598J = contextProviderFactory;
        this.K = new BaseUriLoadDelegate() { // from class: X.19I7
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                InteractivePlayablePresenter interactivePlayablePresenter = this.a;
                interactivePlayablePresenter.q = false;
                interactivePlayablePresenter.s = false;
                C19I5 c19i5LIZIZ = C19IM.LIZIZ(interactivePlayablePresenter.c);
                if (c19i5LIZIZ != null) {
                    c19i5LIZIZ.LJIIJJI("failed", e.getMessage());
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadStart(uri, iBulletContainer);
                InteractivePlayablePresenter interactivePlayablePresenter = this.a;
                if (interactivePlayablePresenter.s) {
                    return;
                }
                interactivePlayablePresenter.s = true;
                C19I5 c19i5LIZIZ = C19IM.LIZIZ(interactivePlayablePresenter.c);
                if (c19i5LIZIZ != null) {
                    c19i5LIZIZ.LJIIJJI("start", "");
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                InteractivePlayablePresenter interactivePlayablePresenter = this.a;
                interactivePlayablePresenter.q = true;
                interactivePlayablePresenter.s = false;
                C19I5 c19i5LIZIZ = C19IM.LIZIZ(interactivePlayablePresenter.c);
                if (c19i5LIZIZ != null && !c19i5LIZIZ.LJJ) {
                    c19i5LIZIZ.LJJ = true;
                }
                C19I5 c19i5LIZIZ2 = C19IM.LIZIZ(this.a.c);
                if (c19i5LIZIZ2 != null) {
                    c19i5LIZIZ2.LJIIJJI("success", "");
                }
            }
        };
        this.L = new AbstractC1544250qBA() { // from class: X.0qDS
            @Override // X.AbstractC1544250qBA, com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getOfflineRootDir() {
                return "offlineX";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final IResourceLoadStrategy getResourceLoadStrategy() {
                return new GeckoXResourceLoadStrategy();
            }

            @Override // X.AbstractC1544250qBA, com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getGeckoAccessKey() {
                String strLJIILJJIL;
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                if (iAdLandPagePreloadServiceLJIILL != null && (strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("playable")) != null) {
                    return strLJIILJJIL;
                }
                return "";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String strLJ = C19IM.LJ(this.c);
        C19IM.LIZ(this.c, this.d, true);
        C19IM.LJI(this.c, strLJ);
        this.a = null;
        C1654030t2E c1654030t2E = this.b;
        if (c1654030t2E != null) {
            c1654030t2E.d.removeObserver(this.B);
            c1654030t2E.a.removeObserver(this.C);
            c1654030t2E.b.removeObserver(this.D);
            c1654030t2E.c.removeObserver(this.E);
            c1654030t2E.e.removeObserver(this.F);
        }
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        IRifleContainerViewHandler iRifleContainerViewHandler = this.g;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
        this.g = null;
        CoroutineScope coroutineScope = this.h;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.h = null;
        this.o = true;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        C1654030t2E.g = false;
        C995603o7.LIZ(getView());
        Iterator it = ((LinkedHashMap) C19IM.LIZJ).entrySet().iterator();
        while (it.hasNext()) {
            ((MediaPlayer) ((Map.Entry) it.next()).getValue()).release();
        }
        ((LinkedHashMap) C19IM.LIZJ).clear();
        this.f11600t = null;
        this.u = true;
    }

    public final void Z(int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        final boolean z;
        Boolean boolValueOf;
        Function2<String, JSONObject, Unit> function2;
        long jLongValue;
        AwemeRawAd awemeRawAdLIZIZ2;
        InteractiveVideoInfo interactiveVideoInfo;
        Long videoLength;
        Aweme aweme = this.c;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            X().setAlpha(0.0f);
            Y();
            W().setZ(0.0f);
            C19IX c19ix = this.y;
            if (c19ix != null) {
                c19ix.LIZ();
            }
            ViewGroup viewGroup = this.n;
            int i2 = 0;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                return;
            }
            C19I5 c19i5LIZIZ = C19IM.LIZIZ(this.c);
            if (c19i5LIZIZ != null) {
                c19i5LIZIZ.LJIJ = i;
                c19i5LIZIZ.LJIJI = System.currentTimeMillis();
            }
            C1654040t2F.LIZIZ(this.c, true);
            U().setVisibility(8);
            W().setVisibility(8);
            ViewGroup viewGroup2 = this.n;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            ViewGroup viewGroup3 = this.n;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
            }
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            Context context = getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C19IT c19it = this.a;
            JSONObject jSONObject = null;
            if (c19it != null) {
                boolValueOf = Boolean.valueOf(c19it.c);
            } else {
                boolValueOf = null;
            }
            PlayableMaskView playableMaskView = new PlayableMaskView(context, z, boolValueOf, awemeRawAdLIZIZ, "", new InterfaceC13300052h() { // from class: X.19IR
                @Override // X.InterfaceC13300052h
                public final void LIZ() throws JSONException {
                    Function1<Aweme, Unit> function1;
                    int i3;
                    C1654040t2F.LIZIZ(this.LIZ.c, false);
                    ViewGroup viewGroup4 = this.LIZ.n;
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(8);
                    }
                    ViewGroup viewGroup5 = this.LIZ.n;
                    if (viewGroup5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup5);
                    }
                    this.LIZ.U().setVisibility(0);
                    this.LIZ.W().setVisibility(0);
                    InteractivePlayablePresenter interactivePlayablePresenter = this.LIZ;
                    interactivePlayablePresenter.o = !z;
                    interactivePlayablePresenter.u = true;
                    String strLJ = C19IM.LJ(interactivePlayablePresenter.c);
                    IRifleContainerViewHandler iRifleContainerViewHandler = this.LIZ.g;
                    int i4 = 2;
                    if (iRifleContainerViewHandler != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        boolean z2 = z;
                        InteractivePlayablePresenter interactivePlayablePresenter2 = this.LIZ;
                        if (!z2) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        jSONObject2.put("type", i3);
                        jSONObject2.put("current_video", interactivePlayablePresenter2.d);
                        jSONObject2.put("target_video", strLJ);
                        iRifleContainerViewHandler.onEvent("onVideoReplay", jSONObject2);
                    }
                    IRifleContainerViewHandler iRifleContainerViewHandler2 = this.LIZ.g;
                    if (iRifleContainerViewHandler2 != null) {
                        iRifleContainerViewHandler2.onEvent("onPlayableMaskHide", new JSONObject());
                    }
                    Aweme awemeLJI = C19IM.LJI(this.LIZ.c, strLJ);
                    if (awemeLJI != null) {
                        InteractivePlayablePresenter interactivePlayablePresenter3 = this.LIZ;
                        C19I5 c19i5LIZIZ2 = C19IM.LIZIZ(interactivePlayablePresenter3.c);
                        if (c19i5LIZIZ2 != null) {
                            c19i5LIZIZ2.LJII("playable_play_again");
                        }
                        interactivePlayablePresenter3.d = strLJ;
                        C19IM.LIZ(interactivePlayablePresenter3.c, strLJ, false);
                        C19IT c19it2 = interactivePlayablePresenter3.a;
                        if (c19it2 != null && (function1 = c19it2.f) != null) {
                            function1.invoke(awemeLJI);
                        }
                        C19I5 c19i5LIZIZ3 = C19IM.LIZIZ(interactivePlayablePresenter3.c);
                        if (c19i5LIZIZ3 != null) {
                            c19i5LIZIZ3.LJI++;
                        }
                    }
                    C19I5 c19i5LIZIZ4 = C19IM.LIZIZ(this.LIZ.c);
                    if (c19i5LIZIZ4 != null) {
                        if (!z) {
                            i4 = 3;
                        }
                        c19i5LIZIZ4.LJIIIIZZ = i4;
                    }
                }
            });
            ViewGroup viewGroup4 = this.n;
            if (viewGroup4 != null) {
                viewGroup4.addView(playableMaskView);
            }
            IRifleContainerViewHandler iRifleContainerViewHandler = this.g;
            if (iRifleContainerViewHandler != null) {
                iRifleContainerViewHandler.onEvent("onPlayableMaskShow", new JSONObject());
            }
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            playableMaskView.startAnimation(alphaAnimation);
            C19I5 c19i5LIZIZ2 = C19IM.LIZIZ(this.c);
            if (c19i5LIZIZ2 != null) {
                c19i5LIZIZ2.LJII("othershow");
            }
            if (z) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("play_over", awemeRawAdLIZIZ.getPlayOverTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                C19IT c19it2 = this.a;
                if (c19it2 != null && (function2 = c19it2.j) != null) {
                    C19I5 c19i5LIZIZ3 = C19IM.LIZIZ(this.c);
                    if (c19i5LIZIZ3 != null) {
                        Aweme aweme2 = this.c;
                        long jLJ = c19i5LIZIZ3.LJ();
                        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (interactiveVideoInfo = awemeRawAdLIZIZ2.getInteractiveVideoInfo()) != null && (videoLength = interactiveVideoInfo.getVideoLength()) != null) {
                            jLongValue = videoLength.longValue();
                            if (jLongValue > 0 && jLJ > 0) {
                                i2 = 100;
                                int i3 = (int) ((100 * jLJ) / jLongValue);
                                if (i3 <= 100) {
                                    i2 = i3;
                                }
                            }
                        } else {
                            jLongValue = 0;
                        }
                        JSONObject jSONObjectLIZLLL = c19i5LIZIZ3.LIZLLL(aweme2);
                        if (jSONObjectLIZLLL != null) {
                            jSONObjectLIZLLL.put("duration", jLJ);
                            jSONObjectLIZLLL.put("video_length", jLongValue);
                            jSONObjectLIZLLL.put("percent", i2);
                            jSONObject = jSONObjectLIZLLL;
                        }
                    }
                    function2.invoke("over", jSONObject);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C19IT c19it;
        Aweme aweme;
        ViewGroup viewGroup;
        Aweme aweme2;
        String videoId;
        String playableSceneUrl;
        Fragment fragment;
        C1654030t2E c1654030t2E;
        IRifleContainerViewHandler iRifleContainerViewHandler;
        AwemeRawAd awemeRawAdLIZIZ;
        InteractiveVideoInfo interactiveVideoInfo;
        Map<String, List<String>> itemVideoMap;
        AwemeRawAd awemeRawAdLIZIZ2;
        InteractiveVideoInfo interactiveVideoInfo2;
        AwemeRawAd awemeRawAdLIZIZ3;
        InteractiveVideoInfo interactiveVideoInfo3;
        InteractiveVideo originalVideoInfo;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ4;
        InteractiveVideoInfo interactiveVideoInfo4;
        String videoId2;
        AwemeRawAd awemeRawAdLIZIZ5 = null;
        if (qModel instanceof C19IT) {
            c19it = (C19IT) qModel;
        } else {
            c19it = null;
        }
        this.a = c19it;
        if (c19it != null) {
            aweme = c19it.b;
        } else {
            aweme = null;
        }
        if (aweme != null && (aid = aweme.getAid()) != null && !C19IM.LIZIZ.containsKey(aid) && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (interactiveVideoInfo4 = awemeRawAdLIZIZ4.getInteractiveVideoInfo()) != null) {
            interactiveVideoInfo4.setAid(aid);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InteractiveVideo originalVideoInfo2 = interactiveVideoInfo4.getOriginalVideoInfo();
            if (originalVideoInfo2 != null && (videoId2 = originalVideoInfo2.getVideoId()) != null) {
                originalVideoInfo2.setVideo(aweme.getVideo());
                originalVideoInfo2.setOriginalVideo(true);
                linkedHashMap.put(videoId2, originalVideoInfo2);
            }
            List<InteractiveVideo> videoList = interactiveVideoInfo4.getVideoList();
            if (videoList != null && !videoList.isEmpty()) {
                for (InteractiveVideo interactiveVideo : videoList) {
                    String videoId3 = interactiveVideo.getVideoId();
                    if (videoId3 != null) {
                        linkedHashMap.put(videoId3, interactiveVideo);
                    }
                }
            }
            if (!linkedHashMap.isEmpty()) {
                C19IM.LIZIZ.put(aid, linkedHashMap);
            }
        }
        C19IT c19it2 = this.a;
        if (c19it2 != null) {
            viewGroup = c19it2.k;
        } else {
            viewGroup = null;
        }
        this.n = viewGroup;
        if (c19it2 != null) {
            aweme2 = c19it2.b;
        } else {
            aweme2 = null;
        }
        this.c = aweme2;
        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (interactiveVideoInfo3 = awemeRawAdLIZIZ3.getInteractiveVideoInfo()) != null && (originalVideoInfo = interactiveVideoInfo3.getOriginalVideoInfo()) != null) {
            videoId = originalVideoInfo.getVideoId();
        } else {
            videoId = null;
        }
        this.d = videoId;
        Aweme aweme3 = this.c;
        if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (interactiveVideoInfo2 = awemeRawAdLIZIZ2.getInteractiveVideoInfo()) != null) {
            playableSceneUrl = interactiveVideoInfo2.getPlayableSceneUrl();
        } else {
            playableSceneUrl = null;
        }
        this.f = playableSceneUrl;
        this.h = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C373630Ee6(CoroutineExceptionHandler.Key)));
        C19I5 c19i5LIZIZ = C19IM.LIZIZ(this.c);
        if (c19i5LIZIZ != null) {
            c19i5LIZIZ.LJIIIIZZ = 1;
        }
        C995603o7.LIZ(getView());
        String str = this.f;
        if (str != null) {
            V().setVisibility(0);
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str, this.H);
            rifleLoaderBuilderWith.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
            rifleLoaderBuilderWith.bridgeMethodProvider(this.I);
            ContextProviderFactory contextProviderFactory = this.f11598J;
            if (contextProviderFactory == null) {
                rifleLoaderBuilderWith.getClass();
            } else {
                rifleLoaderBuilderWith.LJ = contextProviderFactory;
            }
            rifleLoaderBuilderWith.uriLoadDelegate(this.K);
            rifleLoaderBuilderWith.resourceLoaderDepend(this.L);
            Aweme aweme4 = this.c;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (interactiveVideoInfo = awemeRawAdLIZIZ.getInteractiveVideoInfo()) != null && (itemVideoMap = interactiveVideoInfo.getItemVideoMap()) != null && (true ^ itemVideoMap.isEmpty())) {
                linkedHashMap2.put("item_video_map", itemVideoMap);
            }
            C19I5 c19i5LIZIZ2 = C19IM.LIZIZ(aweme4);
            if (c19i5LIZIZ2 != null) {
                linkedHashMap2.put("has_lynx_rendered_before", Boolean.valueOf(c19i5LIZIZ2.LJJ));
                linkedHashMap2.put("first_interaction_timestamp", Long.valueOf(c19i5LIZIZ2.LJIJJLI));
                linkedHashMap2.put("last_interaction_timestamp", Long.valueOf(c19i5LIZIZ2.LJIL));
                linkedHashMap2.put("last_hide_timestamp", Long.valueOf(c19i5LIZIZ2.LJJI));
            }
            rifleLoaderBuilderWith.lynxGlobalPropsMap(linkedHashMap2);
            rifleLoaderBuilderWith.LJJIJL = false;
            IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            } else {
                iRifleContainerViewHandler = null;
            }
            this.g = iRifleContainerViewHandler;
        }
        C19IT c19it3 = this.a;
        if (c19it3 != null && (fragment = c19it3.a) != null) {
            LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null && (c1654030t2E = (C1654030t2E) viewModelProviderLIZ.get(C1654030t2E.class)) != null) {
                c1654030t2E.d.observe(lifecycleOwner, this.B);
                c1654030t2E.a.observe(lifecycleOwner, this.C);
                c1654030t2E.b.observe(lifecycleOwner, this.D);
                c1654030t2E.c.observe(lifecycleOwner, this.E);
                c1654030t2E.e.observe(lifecycleOwner, this.F);
                c1654030t2E.f.observe(lifecycleOwner, this.G);
            } else {
                c1654030t2E = null;
            }
            this.b = c1654030t2E;
            C1654030t2E.g = false;
        }
        Aweme aweme5 = this.c;
        if (aweme5 != null) {
            awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme5);
        }
        this.f11600t = new C19IZ(awemeRawAdLIZIZ5);
    }
}
