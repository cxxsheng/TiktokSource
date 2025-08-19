package com.ss.android.ugc.aweme.detail.ultra.component.extra;

import X.C0LOB;
import X.C0LOC;
import X.C0M2K;
import X.C0Y1L;
import X.C0YVD;
import X.C1079290e5E;
import X.C1298350jmY;
import X.C138O;
import X.C1690690tzM;
import X.C1970907h2;
import X.C2001707m0;
import X.C20048913Pw;
import X.C2287341EYf;
import X.C546180LNl;
import X.C549580LaD;
import X.C927620a8b;
import X.InterfaceC551280Lcx;
import X.InterfaceC551290Lcy;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.ab.DetailExitCleanPrepareSession;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedSharePlayerViewModel;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class PlayComponent extends C0LOB implements InterfaceC551280Lcx, InterfaceC551290Lcy {
    public final Lazy b = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 223));
    public boolean c;

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        LJIILL().Fu0().LJJI(AFLambdaS426S0000000_13.get$arr$(14));
    }

    public final boolean LJIJJLI() {
        if (C1079290e5E.LIZIZ.LIZJ().LJJLJLI(LJIILL().getActivity(), LJIILL().Iw().LJIJJ(), C549580LaD.LIZ(LJIILL()))) {
            LJIILL().R90().mStoryFeedViewModel.UJ0(true);
            return true;
        }
        return false;
    }

    public final boolean LJIL() {
        String aid;
        C2001707m0 c2001707m0LIZ = C1970907h2.LIZ(LJIILL().getActivity());
        Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
        if (awemeLJIJJ != null) {
            aid = awemeLJIJJ.getAid();
        } else {
            aid = null;
        }
        if (c2001707m0LIZ.Yk1(aid) && !c2001707m0LIZ.c) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
        if (((Number) DetailExitCleanPrepareSession.LIZ.getValue()).intValue() == 2) {
            LJIILL().R90().feedPlayerContext().LIZLLL(C1298350jmY.c);
        }
        C138O.LJ(new DaspSignal("nav_detail_page", false));
        LJIILL().R90().feedPlayerContext().LIZJ();
        int i = C20048913Pw.LIZ;
    }

    public final boolean LJIJJ() {
        AbsFragment absFragment;
        User author;
        Fragment fragment = LJIILL().getFragment();
        if (fragment instanceof AbsFragment) {
            absFragment = (AbsFragment) fragment;
        } else {
            absFragment = null;
        }
        if (absFragment == null || !absFragment.isActive() || !LJIILL().Iw().LJJIFFI()) {
            return true;
        }
        Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
        if ((awemeLJIJJ != null && (author = awemeLJIJJ.getAuthor()) != null && author.isBlock) || LJIJJLI()) {
            return true;
        }
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LJJJJJL(LJIILL().getActivity()) && !LJIL()) {
            if (!SplashAdServices.getSplashAdService().LJJI(LJIILL().getActivity(), LJIILL().Iw().LJIJJ(), C549580LaD.LIZ(LJIILL()), true)) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.ACTIVITY) {
            this.c = false;
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
        if (this.c) {
            PhotosService.LIZIZ.LJJLIIIJILLIZJL("focus", !z);
        }
    }

    @Override // X.C0LOB
    public final void LJIILLIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1970907h2.LIZ(LJIILL().getActivity()).clearData();
    }

    @Override // X.C0LOB
    public final void LJIJI(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (!TextUtils.equals(pageName, "page_feed")) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
            C927620a8b.LIZ().LIZJ();
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == LifecycleOwnerType.ACTIVITY) {
            VideoSpeedService.LJIIL().LJIIIIZZ(LJIILL().getActivity(), LJIILL().LJJIL().getPreviousPage(), LJIILL().LJJIL().getFrom(), LJIILL().LJJIL().getTabName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01af  */
    @Override // X.InterfaceC551500LdJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType r9) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ultra.component.extra.PlayComponent.LJIIIZ(com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType):void");
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = LJIILL().getActivity();
        if (activity != null) {
            IPlayerManager iPlayerManagerLIZ = C0Y1L.LIZIZ().LIZ();
            C0Y1L.LIZIZ().LIZLLL(null);
            if (iPlayerManagerLIZ != null) {
                C0Y1L.LIZIZ().LIZIZ = LJIILL().LJJIL().getAid();
                FeedSharePlayerViewModel.Companion.getClass();
                FeedSharePlayerViewModel.Companion.LIZIZ(activity).bl1(iPlayerManagerLIZ);
                LJIILL().R90().feedMobContext().LJIIJ(C0Y1L.LIZIZ().LIZJ, C0Y1L.LIZIZ().LIZIZ);
                C0Y1L.LIZIZ().LIZJ = -1L;
            } else if (LJIILL().LJJIL().isForceSyncPlayer()) {
                IPlayerManager iPlayerManager = (IPlayerManager) LazyKt__LazyJVMKt.lazy(new ALambdaS189S1100000_13(activity, "out_player_manager", 11)).getValue();
                C0M2K.LIZIZ(activity, "out_player_manager");
                if (iPlayerManager != null) {
                    FeedSharePlayerViewModel.Companion.getClass();
                    FeedSharePlayerViewModel.Companion.LIZIZ(activity).bl1(iPlayerManager);
                } else {
                    FeedSharePlayerViewModel.Companion.getClass();
                    FeedSharePlayerViewModel feedSharePlayerViewModelLIZIZ = FeedSharePlayerViewModel.Companion.LIZIZ(activity);
                    int i = C0YVD.LIZJ;
                    feedSharePlayerViewModelLIZIZ.bl1(C0LOC.LIZ.LIZ());
                }
            } else if (TextUtils.equals(C549580LaD.LIZ(LJIILL()), "similar_ads")) {
                FeedSharePlayerViewModel.Companion.getClass();
                FeedSharePlayerViewModel.Companion.LIZIZ(activity).bl1(C1690690tzM.LIZ(false, false));
            }
        }
        C2287341EYf c2287341EYf = (C2287341EYf) this.b.getValue();
        if (c2287341EYf != null) {
            c2287341EYf.LIZ();
        }
        LJIILL().y80(Reflection.getOrCreateKotlinClass(C546180LNl.class), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 123));
        VerticalViewPager verticalViewPagerLJIL = LJIILL().kV().LJIL();
        if (verticalViewPagerLJIL != null) {
            verticalViewPagerLJIL.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0LOA
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i2) {
                    EventBusWrapper.post(new C871930Y2i(10));
                }
            });
        }
    }
}
