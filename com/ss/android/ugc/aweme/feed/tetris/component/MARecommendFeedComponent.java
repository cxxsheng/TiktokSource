package com.ss.android.ugc.aweme.feed.tetris.component;

import X.AnonymousClass0362;
import X.C039G;
import X.C0O4K;
import X.C1256870ihe;
import X.C1267060iy5;
import X.C1295970jii;
import X.C206400k7;
import X.C21626919dg;
import X.C788130Up6;
import X.InterfaceC1269790j2U;
import X.InterfaceC1295980jij;
import Y.AObjectS141S0100000_1;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotFeedDataMonitor;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.feed.tetris.component.MARecommendFeedComponent;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.requesttask.p0.FeedPreloadRequest;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MARecommendFeedComponent extends BaseComponent<ViewModel> implements InterfaceC1269790j2U {
    public static int c;
    public static final /* synthetic */ Collection d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 149));
    public final C1256870ihe b = new IAccountService.ILoginOrLogoutListener() { // from class: X.0ihe
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "MARecommendFeedComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        d = arrayList;
        arrayList.add(new C0O4K(101, 10, State.BEFORE_SUPER_ON_CREATE, false, "onBeforeSuperCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.BEFORE_SUPER_ON_DESTROY, false, "onBeforeSuperDestroy"));
        arrayList.add(new C0O4K(104, 0, State.ON_WINDOW_FOCUS_CHANGED_END, false, "onWindowFocusChangedEnd"));
    }

    @Override // X.InterfaceC1269790j2U
    public final void PT() {
        c = 2;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MARecommendFeedComponent";
    }

    @Override // X.InterfaceC1269790j2U
    public final void SB0() {
        if (C206400k7.LIZ && c == 0) {
            ((C21626919dg) this.a.getValue()).f4534m.observe(getActivity(), new AObjectS141S0100000_1(this, 39));
            ((C21626919dg) this.a.getValue()).n.observe(getActivity(), new AObjectS141S0100000_1(this, 40));
            ViewTreeObserver viewTreeObserver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow()).getViewTreeObserver();
            Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cNV
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getActivity().getWindow()).getViewTreeObserver();
                    Intrinsics.checkNotNullExpressionValue(viewTreeObserver2, "getViewTreeObserver(...)");
                    if (viewTreeObserver2.isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    MARecommendFeedComponent mARecommendFeedComponent = this.a;
                    mARecommendFeedComponent.getClass();
                    C788130Up6 c788130Up6 = C788130Up6.LIZ;
                    FragmentActivity activity = mARecommendFeedComponent.getActivity();
                    c788130Up6.getClass();
                    IAbility iAbilityLJFF = C788130Up6.LJFF(InterfaceC1005800cAh.class, activity);
                    Intrinsics.checkNotNull(iAbilityLJFF);
                    if (((InterfaceC1005800cAh) iAbilityLJFF).isUnderRecommendFeed()) {
                        MARecommendFeedComponent.c = 2;
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
    }

    public final void onFeedCacheEvent(int i) {
        if (i != 1) {
            if (i == 2) {
                c = 2;
            }
        } else {
            if (c != 0) {
                return;
            }
            c = 1;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1269790j2U
    public final void QA(boolean z, boolean z2, boolean z3) {
        C1267060iy5.LIZIZ("start preload cache");
        if (SurfaceSnapShotAB.LIZIZ()) {
            C1295970jii c1295970jii = SnapShotPlayer.LJIILIIL;
            ConcurrentHashSet<InterfaceC1295980jij> concurrentHashSet = SnapShotFeedDataMonitor.LJ;
            if (!concurrentHashSet.contains(c1295970jii)) {
                concurrentHashSet.add(c1295970jii);
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            FeedCacheLoader.LIZ.getClass();
            FeedCacheLoader.LJIILJJIL(z3);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.addRequest(new FeedPreloadRequest(z, z2));
        transaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC1269790j2U.class, this, activity);
            AccountProxyService.get().addLoginOrLogoutListener(this.b);
            return;
        }
        if (i == 102) {
            AnonymousClass0362.LIZ().initPosterSRProcessorOnHotStart();
            return;
        }
        if (i == 103) {
            AccountProxyService.get().removeLoginOrLogoutListener(this.b);
            AnonymousClass0362.LIZ().posterSRProcessorOnDestroy();
        } else if (i == 104) {
            if (bundle == null || !bundle.getBoolean("onWindowFocusChanged_hasFocus")) {
                c = 2;
            }
        }
    }
}
