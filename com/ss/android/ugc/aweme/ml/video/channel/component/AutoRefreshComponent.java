package com.ss.android.ugc.aweme.ml.video.channel.component;

import X.C14OL;
import X.C1688550tvu;
import X.C1688650tw4;
import X.C1690660tzJ;
import X.C18NZ;
import X.C1B52;
import X.C1B5B;
import X.C1B6Z;
import X.C2203161B4l;
import X.C2203401B5j;
import X.C2203511B5u;
import X.C2203531B5w;
import X.C2203541B5x;
import X.C2384211IEu;
import X.C788130Up6;
import X.InterfaceC2203371B5g;
import X.InterfaceC2203521B5v;
import Y.AConsumerS133S0100000_46;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.AutoRefreshSetting;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelLifecycleOwner;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AutoRefreshComponent extends C1B6Z implements InterfaceC2203371B5g {
    public long b;
    public boolean c;
    public boolean d;
    public final C14OL e;
    public final C2203161B4l f;
    public final AutoRefreshComponent$personalRecommendStatusListener$1 g;
    public boolean h;
    public final Lazy i;
    public final Lazy j;

    @Override // X.C1B6Z
    public final void onPause() {
        PageMonitor.LJFF(2);
        C1B52 c1b52LJIIIIZZ = LJIIIIZZ();
        c1b52LJIIIIZZ.getClass();
        c1b52LJIIIIZZ.Ej0(C1688650tw4.LIZ, false);
    }

    @Override // X.C1B6Z
    public final void onResume() {
        long jLongValue = 0;
        if (this.b != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
            Long lLJIJI = this.f.LJIJI();
            if (lLJIJI != null) {
                jLongValue = lLJIJI.longValue();
            }
            if (jCurrentTimeMillis > jLongValue) {
                MLVideoChannelCacheManager.LIZ.getClass();
                MLVideoChannelCacheManager.LJFF();
            }
        }
    }

    @Override // X.C1B6Z
    public final void onDestroy() {
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.g);
        if (C2384211IEu.LIZIZ.LJIIIZ()) {
            try {
                C1688550tvu.LIZ(LJIIIIZZ().bl1().getValue()).LIZ.clear();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.com3.AutoRefreshComponent", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        AccountService.LIZLLL().removeLoginOrLogoutListener((C2203541B5x) this.i.getValue());
        ComplianceServiceProvider.teenModeService().removeTeenModeStatusListener((C2203531B5w) this.j.getValue());
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    @Override // X.C1B6Z
    public final void onCreate() {
        FragmentActivity fragmentActivityLIZIZ = LIZIZ();
        if (fragmentActivityLIZIZ != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC2203371B5g.class, this, fragmentActivityLIZIZ);
        }
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 575), 103));
        ((MLVideoChannelLifecycleOwner) LJI()).b.addObserver(new C2203511B5u(this));
        this.c = ComplianceServiceProvider.businessService().isPersonalRecommendOn();
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.g);
        AccountService.LIZLLL().addLoginOrLogoutListener((C2203541B5x) this.i.getValue());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), (C2203531B5w) this.j.getValue(), false, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.ml.video.channel.component.AutoRefreshComponent$personalRecommendStatusListener$1] */
    public AutoRefreshComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.e = (C14OL) AutoRefreshSetting.LIZ.getValue();
        this.f = MLChannelCacheCategoryOpt.LIZ();
        this.g = new C18NZ() { // from class: com.ss.android.ugc.aweme.ml.video.channel.component.AutoRefreshComponent$personalRecommendStatusListener$1
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                AutoRefreshComponent autoRefreshComponent = this.a;
                if (autoRefreshComponent.c != z) {
                    LifecycleKt.getCoroutineScope(((MLVideoChannelLifecycleOwner) autoRefreshComponent.LJI()).b).launchWhenStarted(new AutoRefreshComponent$personalRecommendStatusListener$1$onStatusChanged$1(this.a, null));
                    AutoRefreshComponent autoRefreshComponent2 = this.a;
                    C1B5B.LIZIZ(autoRefreshComponent2.LJIIIIZZ(), new ALambdaS518S0200000_46(autoRefreshComponent2, PullType.PERSONAL_RECOMMEND_CHANGE, 125));
                }
                this.a.c = z;
            }
        };
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 886));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(419));
    }

    @Override // X.InterfaceC2203371B5g
    public final boolean Bz(boolean z) {
        if ((!LJ().isResumed() && !z) || !Intrinsics.areEqual(this.e.LIZ(), Boolean.TRUE)) {
            return false;
        }
        long jLongValue = 0;
        if (this.b == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        Long lLIZIZ = this.e.LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        }
        if (jCurrentTimeMillis <= jLongValue) {
            return false;
        }
        return true;
    }

    @Override // X.C1B6Z
    public final void LJIIIZ(C1690660tzJ c1690660tzJ) {
        this.b = System.currentTimeMillis();
        PageMonitor.LJFF(2);
        try {
            C1B52 c1b52LJIIIIZZ = LJIIIIZZ();
            c1b52LJIIIIZZ.getClass();
            c1b52LJIIIIZZ.Ej0(C1688650tw4.LIZ, false);
            Unit unit = null;
            if (c1690660tzJ != null) {
                Integer numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
                if (numValueOf.intValue() != 6) {
                    numValueOf.intValue();
                    C1688550tvu.LIZ(LJIIIIZZ().bl1().getValue()).LIZ.clear();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.com3.AutoRefreshComponent", "handlePauseP", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1B6Z
    public final void LJIIJ(C1690660tzJ c1690660tzJ) {
        long jLongValue = 0;
        if (this.b != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
            Long lLJIJI = this.f.LJIJI();
            if (lLJIJI != null) {
                jLongValue = lLJIJI.longValue();
            }
            if (jCurrentTimeMillis > jLongValue) {
                MLVideoChannelCacheManager.LIZ.getClass();
                MLVideoChannelCacheManager.LJFF();
            }
        }
        if (this.d) {
            C1B5B.LIZIZ(LJIIIIZZ(), new ALambdaS518S0200000_46(this, PullType.LOGIN_CHANGE, 125));
            this.d = false;
        } else if (Bz(false)) {
            C2203401B5j.LJIIL(6, "auto", null, false);
            C1B5B.LIZIZ(LJIIIIZZ(), new ALambdaS930S0100000_46(this, 574));
        }
    }
}
