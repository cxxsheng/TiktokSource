package com.ss.android.ugc.aweme.ad.base.component;

import X.C08OV;
import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21401518iQ;
import X.C929260aBF;
import X.C951690alQ;
import X.C951780alZ;
import X.C951790ala;
import X.C951810alc;
import X.InterfaceC944310aZW;
import Y.AObjectS160S0100000_22;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.exp.AdComponentViewLeakFixV1;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.spi.IAdBaseQuickService;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class BaseAdFeedLifecycleDispatcher {
    public final C146D a;
    public C1673740tY1 b;
    public AdFeedUIControlVM c;
    public AdFeedPlayerVM d;
    public final Lazy e;
    public boolean f;
    public boolean g;
    public boolean h;
    public String i;
    public boolean j;
    public boolean k;
    public final AObjectS160S0100000_22 l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8457m;
    public final AObjectS160S0100000_22 n;
    public final AObjectS160S0100000_22 o;
    public final AObjectS160S0100000_22 p;
    public final AObjectS160S0100000_22 q;
    public final AObjectS160S0100000_22 r;
    public final AObjectS160S0100000_22 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS160S0100000_22 f8458t;
    public final AObjectS160S0100000_22 u;
    public final AObjectS160S0100000_22 v;
    public final AObjectS160S0100000_22 w;

    public Function2<ComponentTraceHelper.CommonProcess, Long, Unit> LJJIJIIJIL() {
        return null;
    }

    public void LJJIJIL() {
    }

    public void LJJIJLIJ() {
    }

    public void LJJIZ(int i) {
    }

    public void LJJJ(String str) {
    }

    public void LJJJI(C951810alc params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void LJJJIL(String str) {
    }

    public void LJJJJI(String str) {
    }

    public void LJJJJIZL(int i) {
    }

    public void LJJJJJ(String str) {
    }

    public void LJJJJJL() {
    }

    public void LJJJJL() {
    }

    public void LJJJJLI() {
    }

    public final String LJJIJL() {
        return (String) this.e.getValue();
    }

    public void LJJJJ() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.i) != null) {
            c1673830tYA.removeObserver(this.p);
        }
        this.b = null;
    }

    public final boolean LJJJJZI() {
        C951780alZ c951780alZ = (C951780alZ) AdBindDelay2SelectedAB.LIZIZ.getValue();
        if (this.j) {
            return false;
        }
        Aweme aweme = this.a.getAweme();
        if ((aweme != null && aweme.isMultiImage()) || !c951780alZ.LIZ()) {
            return false;
        }
        if (!c951780alZ.LIZIZ() && !c951780alZ.LIZJ().contains(LJJIJL())) {
            return false;
        }
        return true;
    }

    public final boolean LJJJLL() {
        C951790ala c951790ala = (C951790ala) AdSelectDelay2FirstFrameNew.LIZIZ.getValue();
        if (!c951790ala.LIZ()) {
            return false;
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null && aweme.isMultiImage()) {
            return false;
        }
        if (!c951790ala.LIZIZ() && !c951790ala.LIZJ().contains(LJJIJL())) {
            return false;
        }
        return true;
    }

    public final void LJJIIZ() {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            this.b = C08OV.LIZ(fragment, 6);
            AdFeedPlayerVM adFeedPlayerVM = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class);
            }
            this.d = adFeedPlayerVM;
            C1673740tY1 c1673740tY12 = this.b;
            if (c1673740tY12 != null && (c1673830tYA4 = c1673740tY12.b) != null) {
                c1673830tYA4.observe(fragment, this.l, false);
            }
            C1673740tY1 c1673740tY13 = this.b;
            if (c1673740tY13 != null && (c1673830tYA3 = c1673740tY13.d) != null) {
                c1673830tYA3.observe(fragment, this.n, false);
            }
            AdFeedPlayerVM adFeedPlayerVM2 = this.d;
            if (adFeedPlayerVM2 != null && (c1673830tYA2 = adFeedPlayerVM2.d) != null) {
                c1673830tYA2.observe(fragment, this.r, false);
            }
            if (AdComponentViewLeakFixV1.LIZ() && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.i) != null) {
                c1673830tYA.observe(fragment, this.p, false);
            }
        }
        this.k = false;
        if (!LJJJJZI()) {
            LJJJJLL();
        }
    }

    public void LJJIJ() {
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<String> c1673830tYA3;
        C1673830tYA<C951810alc> c1673830tYA4;
        C1673830tYA<String> c1673830tYA5;
        C1673830tYA<C21401518iQ> c1673830tYA6;
        C1673830tYA<Boolean> c1673830tYA7;
        C1673830tYA<C929260aBF> c1673830tYA8;
        C1673830tYA<Boolean> c1673830tYA9;
        C1673830tYA<Boolean> c1673830tYA10;
        this.j = false;
        this.k = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJJIJIL();
        LJJJJL();
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA10 = c1673740tY1.b) != null) {
            c1673830tYA10.removeObserver(this.l);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA9 = c1673740tY12.d) != null) {
            c1673830tYA9.removeObserver(this.n);
        }
        C1673740tY1 c1673740tY13 = this.b;
        if (c1673740tY13 != null && (c1673830tYA8 = c1673740tY13.g) != null) {
            c1673830tYA8.removeObserver(this.q);
        }
        C1673740tY1 c1673740tY14 = this.b;
        if (c1673740tY14 != null && (c1673830tYA7 = c1673740tY14.h) != null) {
            c1673830tYA7.removeObserver(this.o);
        }
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA6 = adFeedUIControlVM.f) != null) {
            c1673830tYA6.removeObserver(this.w);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA5 = adFeedPlayerVM.d) != null) {
            c1673830tYA5.removeObserver(this.r);
        }
        AdFeedPlayerVM adFeedPlayerVM2 = this.d;
        if (adFeedPlayerVM2 != null && (c1673830tYA4 = adFeedPlayerVM2.i) != null) {
            c1673830tYA4.removeObserver(this.s);
        }
        AdFeedPlayerVM adFeedPlayerVM3 = this.d;
        if (adFeedPlayerVM3 != null && (c1673830tYA3 = adFeedPlayerVM3.j) != null) {
            c1673830tYA3.removeObserver(this.f8458t);
        }
        AdFeedPlayerVM adFeedPlayerVM4 = this.d;
        if (adFeedPlayerVM4 != null && (c1673830tYA2 = adFeedPlayerVM4.f) != null) {
            c1673830tYA2.removeObserver(this.u);
        }
        AdFeedPlayerVM adFeedPlayerVM5 = this.d;
        if (adFeedPlayerVM5 != null && (c1673830tYA = adFeedPlayerVM5.g) != null) {
            c1673830tYA.removeObserver(this.v);
        }
        this.d = null;
        if (!AdComponentViewLeakFixV1.LIZ()) {
            this.b = null;
        }
        Function2<ComponentTraceHelper.CommonProcess, Long, Unit> function2LJJIJIIJIL = LJJIJIIJIL();
        if (function2LJJIJIIJIL != null) {
            function2LJJIJIIJIL.invoke(ComponentTraceHelper.CommonProcess.UN_BIND, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public final void LJJJJLL() {
        boolean z;
        C1673830tYA<C929260aBF> c1673830tYA;
        C929260aBF value;
        C1673830tYA<C929260aBF> c1673830tYA2;
        C21401518iQ value2;
        C1673830tYA<C21401518iQ> c1673830tYA3;
        C1673830tYA<C21401518iQ> c1673830tYA4;
        C21401518iQ value3;
        C1673830tYA<String> c1673830tYA5;
        C1673830tYA<String> c1673830tYA6;
        C1673830tYA<String> c1673830tYA7;
        C1673830tYA<C951810alc> c1673830tYA8;
        C1673830tYA<C21401518iQ> c1673830tYA9;
        C1673830tYA<Boolean> c1673830tYA10;
        C1673830tYA<C929260aBF> c1673830tYA11;
        this.j = true;
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            this.c = AdFeedUIControlVM.Companion.LIZ(fragment);
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA11 = c1673740tY1.g) != null) {
                c1673830tYA11.observe(fragment, this.q, false);
            }
            C1673740tY1 c1673740tY12 = this.b;
            if (c1673740tY12 != null && (c1673830tYA10 = c1673740tY12.h) != null) {
                c1673830tYA10.observe(fragment, this.o, false);
            }
            AdFeedUIControlVM adFeedUIControlVM = this.c;
            if (adFeedUIControlVM != null && (c1673830tYA9 = adFeedUIControlVM.f) != null) {
                c1673830tYA9.observe(fragment, this.w, false);
            }
            AdFeedPlayerVM adFeedPlayerVM = this.d;
            if (adFeedPlayerVM != null && (c1673830tYA8 = adFeedPlayerVM.i) != null) {
                c1673830tYA8.observe(fragment, this.s, false);
            }
            AdFeedPlayerVM adFeedPlayerVM2 = this.d;
            if (adFeedPlayerVM2 != null && (c1673830tYA7 = adFeedPlayerVM2.j) != null) {
                c1673830tYA7.observe(fragment, this.f8458t, false);
            }
            AdFeedPlayerVM adFeedPlayerVM3 = this.d;
            if (adFeedPlayerVM3 != null && (c1673830tYA6 = adFeedPlayerVM3.f) != null) {
                c1673830tYA6.observe(fragment, this.u, false);
            }
            AdFeedPlayerVM adFeedPlayerVM4 = this.d;
            if (adFeedPlayerVM4 != null && (c1673830tYA5 = adFeedPlayerVM4.g) != null) {
                c1673830tYA5.observe(fragment, this.v, false);
            }
            if (LJJJLIIL()) {
                AdFeedUIControlVM adFeedUIControlVM2 = this.c;
                if (adFeedUIControlVM2 != null && (c1673830tYA4 = adFeedUIControlVM2.f) != null && (value3 = c1673830tYA4.getValue()) != null && value3.LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                C929260aBF value4 = null;
                if (z) {
                    AObjectS160S0100000_22 aObjectS160S0100000_22 = this.w;
                    AdFeedUIControlVM adFeedUIControlVM3 = this.c;
                    if (adFeedUIControlVM3 != null && (c1673830tYA3 = adFeedUIControlVM3.f) != null) {
                        value2 = c1673830tYA3.getValue();
                    } else {
                        value2 = null;
                    }
                    Intrinsics.checkNotNull(value2);
                    aObjectS160S0100000_22.onChanged(value2);
                }
                C1673740tY1 c1673740tY13 = this.b;
                if (c1673740tY13 != null && (c1673830tYA = c1673740tY13.g) != null && (value = c1673830tYA.getValue()) != null && !value.LIZ) {
                    AObjectS160S0100000_22 aObjectS160S0100000_222 = this.q;
                    C1673740tY1 c1673740tY14 = this.b;
                    if (c1673740tY14 != null && (c1673830tYA2 = c1673740tY14.g) != null) {
                        value4 = c1673830tYA2.getValue();
                    }
                    Intrinsics.checkNotNull(value4);
                    aObjectS160S0100000_222.onChanged(value4);
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJJIJIL();
        LJJIJLIJ();
        Function2<ComponentTraceHelper.CommonProcess, Long, Unit> function2LJJIJIIJIL = LJJIJIIJIL();
        if (function2LJJIJIIJIL != null) {
            function2LJJIJIIJIL.invoke(ComponentTraceHelper.CommonProcess.BIND, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public final boolean LJJJLIIL() {
        String awesomeSplashId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        IAdBaseQuickService iAdBaseQuickService = (IAdBaseQuickService) this.f8457m.getValue();
        if (iAdBaseQuickService == null || !iAdBaseQuickService.LIZ(this.a, true, true)) {
            Aweme aweme = this.a.getAweme();
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
                awesomeSplashId = splashInfo.getAwesomeSplashId();
            } else {
                awesomeSplashId = null;
            }
            if (TextUtils.isEmpty(awesomeSplashId)) {
                Aweme aweme2 = this.a.getAweme();
                if ((aweme2 == null || !aweme2.isMultiImage()) && this.a.LJIIIZ().LIZ * 1000 >= AdFirstFrameDelayAB.LIZ().LIZ() && AdFirstFrameDelayAB.LIZ().LIZJ()) {
                    if (AdFirstFrameDelayAB.LIZ().LIZLLL() || AdFirstFrameDelayAB.LIZ().LJ().contains(LJJIJL())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.h = command.LIZ;
        this.i = command.LIZIZ;
    }

    public void LJJIJIIJI(C929260aBF p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (p.LIZ) {
            LJJJJIZL(p.LIZIZ);
        } else {
            LJJIZ(p.LIZIZ);
        }
    }

    public void LJJIIZI(boolean z) {
        boolean zLIZ;
        BaseAdFeedComponent baseAdFeedComponent;
        this.g = z;
        IAdBaseQuickService iAdBaseQuickService = (IAdBaseQuickService) this.f8457m.getValue();
        if (iAdBaseQuickService != null) {
            zLIZ = iAdBaseQuickService.LIZ(this.a, true, true);
        } else {
            zLIZ = false;
        }
        if (LJJJLL() && !zLIZ) {
            if (!z && this.f) {
                LJJJJZ(false);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            InterfaceC944310aZW interfaceC944310aZWLJJL = null;
            if ((this instanceof BaseAdFeedComponent) && (baseAdFeedComponent = (BaseAdFeedComponent) this) != null) {
                interfaceC944310aZWLJJL = baseAdFeedComponent.LJJL();
            }
            sb.append(interfaceC944310aZWLJJL);
            sb.append("] realSelect ");
            sb.append(z);
            sb.append(" 已拦截");
            AdALogHelper.LJIIIIZZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
            this.f = false;
            return;
        }
        LJJJJZ(z);
    }

    public final void LJJJJZ(boolean z) {
        if (z && LJJJJZI()) {
            LJJJJLL();
        }
        this.h = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            this.f = true;
            LJJIJIL();
            LJJJJJL();
            Function2<ComponentTraceHelper.CommonProcess, Long, Unit> function2LJJIJIIJIL = LJJIJIIJIL();
            if (function2LJJIJIIJIL != null) {
                function2LJJIJIIJIL.invoke(ComponentTraceHelper.CommonProcess.SELECTED, Long.valueOf(jCurrentTimeMillis));
                return;
            }
            return;
        }
        this.f = false;
        LJJIJIL();
        LJJJJLI();
        Function2<ComponentTraceHelper.CommonProcess, Long, Unit> function2LJJIJIIJIL2 = LJJIJIIJIL();
        if (function2LJJIJIIJIL2 == null) {
            return;
        }
        function2LJJIJIIJIL2.invoke(ComponentTraceHelper.CommonProcess.UN_SELECTED, Long.valueOf(jCurrentTimeMillis));
    }

    public BaseAdFeedLifecycleDispatcher(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 616));
        this.i = "";
        this.l = new AObjectS160S0100000_22(this, 196);
        this.f8457m = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(690));
        this.n = new AObjectS160S0100000_22(this, 205);
        this.o = new AObjectS160S0100000_22(this, 197);
        this.p = new AObjectS160S0100000_22(this, 203);
        this.q = new AObjectS160S0100000_22(this, 206);
        this.r = new AObjectS160S0100000_22(this, 201);
        this.s = new AObjectS160S0100000_22(this, 199);
        this.f8458t = new AObjectS160S0100000_22(this, CameraPositionSearchWaitTime.DEFAULT);
        this.u = new AObjectS160S0100000_22(this, 204);
        this.v = new AObjectS160S0100000_22(this, 202);
        this.w = new AObjectS160S0100000_22(this, 198);
    }
}
