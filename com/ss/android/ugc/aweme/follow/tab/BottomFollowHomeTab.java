package com.ss.android.ugc.aweme.follow.tab;

import X.C1225180hsX;
import X.C1690660tzJ;
import X.C1B2O;
import X.C1BKW;
import X.C1BMZ;
import X.C1BNM;
import X.C1BSL;
import X.C1BUP;
import X.C20267814Cb;
import X.C20267914Cc;
import X.C788130Up6;
import X.InterfaceC1021860cab;
import X.InterfaceC1021880cad;
import X.InterfaceC2254741D6v;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.follow.util.FollowThreadUtil;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BottomFollowHomeTab extends C1BUP implements InterfaceC1021880cad, InterfaceC1021860cab {
    public final Lazy c;

    @Override // X.InterfaceC1021880cad
    public final void LLIIIJ() {
        LJJJLIIL().LLIIIJ();
    }

    @Override // X.InterfaceC1021880cad
    public final void LLIIIL() {
        LJJJLIIL().LLIIIL();
    }

    public final InterfaceC2254741D6v LJJJLIIL() {
        return (InterfaceC2254741D6v) this.c.getValue();
    }

    @Override // X.InterfaceC1021860cab
    public final int LLIZLLLIL() {
        return LJJJLIIL().LLIZLLLIL();
    }

    @Override // X.InterfaceC1021860cab
    public final C20267814Cb LLLILZJ() {
        return LJJJLIIL().LLLILZJ();
    }

    @Override // X.InterfaceC1021860cab
    public final void Ck() {
        final Fragment fragmentTe1;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            fragmentTe1 = bottomTabAbility.te1("homepage_follow");
        } else {
            fragmentTe1 = null;
        }
        Runnable runnable = new Runnable() { // from class: X.0NGK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1B2O c1b2o;
                C1B2O c1b2o2;
                Fragment fragment = fragmentTe1;
                if ((fragment instanceof C1B2O) && (c1b2o2 = (C1B2O) fragment) != null) {
                    c1b2o2.handlePageResume(true);
                }
                Fragment fragment2 = fragmentTe1;
                if ((fragment2 instanceof C1B2O) && (c1b2o = (C1B2O) fragment2) != null) {
                    C1690660tzJ c1690660tzJ = new C1690660tzJ(4, 2, 0);
                    boolean zPush = SceneContextTracker.push(c1b2o, "handleResumeP", "fragment");
                    c1b2o.handleResumeP(c1690660tzJ);
                    SceneContextTracker.pop(zPush);
                }
            }
        };
        Lazy lazy = FollowThreadUtil.LIZ;
        ((Handler) FollowThreadUtil.LIZ.getValue()).post(runnable);
        LJJJLIIL().LLLJ();
    }

    @Override // X.C1BUP
    public final void LJJJJL(Bundle bundle) {
        LJJJLIIL().LIZ();
    }

    @Override // X.InterfaceC1021880cad
    public final void A0(boolean z) {
        LJJJLIIL().A0(false);
    }

    @Override // X.InterfaceC1021880cad
    public final void B0(C20267914Cc modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        LJJJLIIL().B0(modelWrapper);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomFollowHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LIZ(Bundle bundle) {
        super.LIZ(bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Object obj = this.a.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1021860cab.class, this, (LifecycleOwner) obj);
        LJJJLIIL().LLLIZZ();
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        super.LJIILL(bundle);
        LJJJLIIL().onEnter();
        Activity activity = (Activity) this.a.LIZIZ;
        if (activity != null) {
            C1225180hsX.LIZ(activity);
        }
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        Fragment fragmentTe1;
        super.LJIJ(bundle);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        C1B2O c1b2o = null;
        if (bottomTabAbility != null) {
            fragmentTe1 = bottomTabAbility.te1("homepage_follow");
        } else {
            fragmentTe1 = null;
        }
        boolean z = fragmentTe1 instanceof C1B2O;
        if (z) {
            C1B2O c1b2o2 = (C1B2O) fragmentTe1;
            if (c1b2o2 != null) {
                c1b2o2.handlePageStop(true);
            }
            if (z) {
                c1b2o = (C1B2O) fragmentTe1;
            }
        }
        if (c1b2o != null) {
            C1690660tzJ c1690660tzJ = new C1690660tzJ(4, 2, 0);
            boolean zPush = SceneContextTracker.push(c1b2o, "handlePauseP", "fragment");
            c1b2o.handlePauseP(c1690660tzJ);
            SceneContextTracker.pop(zPush);
        }
        if (fragmentTe1 != null) {
            fragmentTe1.setUserVisibleHint(false);
        }
        LJJJLIIL().LJJLIIIJL();
    }

    @Override // X.C1BUP
    public final void LJJJJJ(C1BMZ c1bmz) {
        Fragment fragmentTe1;
        IHomeBottomTabAbility bottomTabAbility;
        if (LJJIJLIJ()) {
            LJJJLIIL().LLLJIL();
            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
            Boolean boolValueOf = null;
            if (bottomTabAbility2 != null) {
                fragmentTe1 = bottomTabAbility2.te1("homepage_follow");
            } else {
                fragmentTe1 = null;
            }
            C1B2O c1b2o = (C1B2O) fragmentTe1;
            if (c1b2o != null) {
                boolValueOf = Boolean.valueOf(c1b2o.nf(true));
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                bottomTabAbility.lm("FOLLOW", true);
                return;
            }
            return;
        }
        String str = c1bmz.LJ;
        if (str == null) {
            str = "bottom_tab_click";
        }
        TabRouteConfig tabRouteConfig = new TabRouteConfig(str, "click", "BottomFollowHomeTab_onTabClick", 0);
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility == null) {
            return;
        }
        iMPFPageAbility.qC("FOLLOW", tabRouteConfig);
    }

    @Override // X.C1BUP, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        return LJJJLIIL().LJLL(event, publicMobParams);
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        LJJJLIIL().LLLILZLLLI(refreshType, params);
    }
}
