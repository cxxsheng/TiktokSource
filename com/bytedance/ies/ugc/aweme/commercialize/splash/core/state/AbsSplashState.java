package com.bytedance.ies.ugc.aweme.commercialize.splash.core.state;

import X.AbstractC21288118Cm;
import X.C1279030jHO;
import X.C1783030wOI;
import X.C18NE;
import X.C18UI;
import X.C18UK;
import X.C18UM;
import X.C18V1;
import X.C18V8;
import X.C18V9;
import X.C18VA;
import X.C18VE;
import X.C18VI;
import X.C18VP;
import X.C21335318Uq;
import X.C21336018Ux;
import X.C21336118Uy;
import X.C21337118Vi;
import X.RunnableC21337018Vh;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.DependProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class AbsSplashState<B extends C18UI> implements C18VP {
    public static final C18UM LJIIIIZZ = new C18UI() { // from class: X.18UM
    };
    public final C18VE LIZ;
    public long LIZIZ;
    public final C21335318Uq LIZJ;
    public final C1279030jHO LIZLLL;
    public final C21336118Uy LJ;
    public boolean LJFF;
    public final C18VA LJI;
    public final Lazy LJII;

    public boolean LJIIIZ() {
        return !(this instanceof C21336018Ux);
    }

    public abstract B LJIIL();

    public abstract String LJIILIIL();

    public abstract void LJIILL(B b);

    public abstract void LJIILLIIL(SplashStateMachine.SplashState splashState, long j);

    public void LJIIZILJ() {
    }

    public final DependProvider LJIIJJI() {
        return this.LIZ.LIZJ();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.18VA] */
    public AbsSplashState(C18VE provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZJ = provider.LIZLLL();
        this.LIZLLL = provider.LIZIZ();
        this.LJ = provider.LIZ();
        this.LJI = new Runnable(this) { // from class: X.18VA
            public CallbackRunnable _d_p;
            public final /* synthetic */ AbsSplashState<B> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timeoutRunnable: ");
                sb.append(this.a.LJII());
                splashAdLogger.e("SSM:AbsSplashState", StringBuilderCache.release(sb));
                this.a.LJII().name();
                this.a.LJIIZILJ();
            }
        };
        this.LJII = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS875S0100000_44(this, 20));
    }

    public final void LJIILJJIL(SplashStateMachine.SplashState toStateName) {
        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leave: ");
        sb.append(LJII());
        splashAdLogger.i("SSM:AbsSplashState", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        ((C1783030wOI) this.LJII.getValue()).LJ = jCurrentTimeMillis;
        if (LJIIIZ()) {
            ThreadUtils.LIZ(this.LJI);
            if (jCurrentTimeMillis > 8000) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("leave timeout: ");
                sb2.append(LJII());
                splashAdLogger.e("SSM:AbsSplashState", StringBuilderCache.release(sb2));
            }
        }
        LJIILLIIL(toStateName, jCurrentTimeMillis);
        this.LJFF = false;
    }

    public final void LJIIJ(C18UI bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C18NE.LIZ((AbstractC21288118Cm) this.LJII.getValue());
        this.LJFF = true;
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter: ");
        sb.append(LJII());
        splashAdLogger.i("SSM:AbsSplashState", StringBuilderCache.release(sb));
        this.LIZIZ = System.currentTimeMillis();
        if (LJIIIZ()) {
            ThreadUtils.LIZJ(9000L, this.LJI);
        }
        SplashStateMachine.SplashState stateName = LJII();
        C18UK splashParams = this.LIZJ.LIZIZ;
        Intrinsics.checkNotNullParameter(stateName, "stateName");
        Intrinsics.checkNotNullParameter(splashParams, "splashParams");
        switch (C18V9.LIZ[stateName.ordinal()]) {
            case 1:
                C21337118Vi.LJ("Pending", null, null, 14);
                break;
            case 2:
                C21337118Vi.LJ("Picking", null, null, 14);
                break;
            case 3:
                C21337118Vi.LJ("Insert", splashParams.LJIILJJIL, Boolean.valueOf(true ^ splashParams.LJFF), 8);
                break;
            case 4:
                C21337118Vi.LJ("Showing", splashParams.LJI, Boolean.valueOf(true ^ splashParams.LJFF), 8);
                break;
            case 5:
                String str = ((C18V8) bundle).LIZ;
                if (!Intrinsics.areEqual(str, "error") && !Intrinsics.areEqual(str, "fast_transit")) {
                    C21337118Vi.LJ("FadingOut", splashParams.LJI, Boolean.valueOf(true ^ splashParams.LJFF), 8);
                    break;
                }
                break;
            case 6:
                ThreadUtils.LIZIZ(new RunnableC21337018Vh("Gone", splashParams.LJI, Boolean.valueOf(true ^ splashParams.LJFF), new C18VI(((C18V1) bundle).LIZ)));
                break;
        }
        LJIILL(bundle);
    }
}
