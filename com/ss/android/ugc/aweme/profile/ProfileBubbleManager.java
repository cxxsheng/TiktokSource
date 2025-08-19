package com.ss.android.ugc.aweme.profile;

import X.C08RA;
import X.C098S;
import X.C0XVK;
import X.C10N2;
import X.C10PI;
import X.C10SE;
import X.C10TZ;
import X.C10U1;
import X.C10U2;
import X.C10U7;
import X.C10U9;
import X.C10UE;
import X.C10XR;
import X.C19276610Mv;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.experiment.ProfileBubbleFix;
import com.ss.android.ugc.aweme.profile.moment.bubble.MomentTabBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.CouponGuideBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.FavoritesBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.GuideBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.HtsAccountSwitchBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.MentionTabRawGuideBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.PrivateMixListBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.ProfilePostTabFilterGuideBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.ProfilePostTabFilterGuideBubbleV2Manager;
import com.ss.android.ugc.aweme.profile.panda.bubble.QuickToTopGuideBubbleManager;
import com.ss.android.ugc.aweme.social.relation.mate.ProfileMateEntranceGuideManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class ProfileBubbleManager {
    public final C10TZ LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;

    public final ProfilePostTabFilterGuideBubbleV2Manager LIZIZ() {
        return (ProfilePostTabFilterGuideBubbleV2Manager) this.LJIIIIZZ.getValue();
    }

    public final C10U2 LIZJ() {
        return (C10U2) this.LJI.getValue();
    }

    public final boolean LIZLLL() {
        if (!this.LIZIZ && !LJ()) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        if (((Boolean) ProfileBubbleFix.LIZ.getValue()).booleanValue()) {
            ProfilePopViewTrigger trigger = ProfilePopViewTrigger.LIZ;
            if (PopViewManager.LJIIIZ(trigger)) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                if (!(!PopViewManagerDelegate.LJII(trigger).isEmpty())) {
                    return false;
                }
            } else {
                return false;
            }
        } else {
            ProfilePopViewTrigger trigger2 = ProfilePopViewTrigger.LIZ;
            if (!PopViewManager.LJIIIZ(trigger2)) {
                Intrinsics.checkNotNullParameter(trigger2, "trigger");
                if (!PopViewManagerDelegate.LJII(trigger2).isEmpty()) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final void LJI() {
        IMusicService iMusicService;
        IMusicService iMusicService2;
        BubblePopupWindow bubblePopupWindow;
        GuideBubbleManager guideBubbleManager = (GuideBubbleManager) this.LIZLLL.getValue();
        if (!((Boolean) guideBubbleManager.LIZLLL.getValue()).booleanValue() && !guideBubbleManager.LIZ.q.LIZLLL() && ((bubblePopupWindow = guideBubbleManager.LIZIZ) == null || !bubblePopupWindow.isShowing())) {
            View viewLIZ = guideBubbleManager.LIZ();
            if (viewLIZ != null && viewLIZ.getWidth() == 0) {
                View viewLIZ2 = guideBubbleManager.LIZ();
                if (viewLIZ2 != null) {
                    TimonTransmit.android_view_View_post(viewLIZ2, new C10U9(guideBubbleManager.LIZJ));
                }
            } else {
                guideBubbleManager.LIZJ.invoke();
            }
        }
        CouponGuideBubbleManager couponGuideBubbleManager = (CouponGuideBubbleManager) this.LJFF.getValue();
        if (!((Boolean) couponGuideBubbleManager.LIZIZ.getValue()).booleanValue() && (iMusicService = (IMusicService) ServiceManagerExt.getOrNull(IMusicService.class)) != null && iMusicService.LJIILL() && (iMusicService2 = (IMusicService) ServiceManagerExt.getOrNull(IMusicService.class)) != null && !iMusicService2.LJIILLIIL() && !couponGuideBubbleManager.LIZ.q.LIZLLL()) {
            View viewLIZ3 = couponGuideBubbleManager.LIZ();
            if (viewLIZ3 != null && viewLIZ3.getWidth() == 0) {
                View viewLIZ4 = couponGuideBubbleManager.LIZ();
                if (viewLIZ4 != null) {
                    TimonTransmit.android_view_View_post(viewLIZ4, new C10U7(couponGuideBubbleManager.LIZLLL));
                    return;
                }
                return;
            }
            couponGuideBubbleManager.LIZLLL.invoke();
        }
    }

    public final void LIZ() {
        boolean z;
        DuxPopover duxPopover;
        BubblePopupWindow bubblePopupWindow;
        BubblePopupWindow bubblePopupWindow2;
        ((C10U1) this.LIZJ.getValue()).LIZ(true);
        GuideBubbleManager guideBubbleManager = (GuideBubbleManager) this.LIZLLL.getValue();
        BubblePopupWindow bubblePopupWindow3 = guideBubbleManager.LIZIZ;
        if (bubblePopupWindow3 != null && bubblePopupWindow3.isShowing() && (bubblePopupWindow2 = guideBubbleManager.LIZIZ) != null) {
            bubblePopupWindow2.LIZLLL();
        }
        FavoritesBubbleManager favoritesBubbleManager = (FavoritesBubbleManager) this.LJ.getValue();
        C10XR c10xr = favoritesBubbleManager.LIZIZ;
        if (c10xr != null && c10xr.isShowing()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = null;
        if (z) {
            C10XR c10xr2 = favoritesBubbleManager.LIZIZ;
            if (c10xr2 != null) {
                c10xr2.LIZLLL();
            }
            favoritesBubbleManager.LIZIZ = null;
        }
        CouponGuideBubbleManager couponGuideBubbleManager = (CouponGuideBubbleManager) this.LJFF.getValue();
        BubblePopupWindow bubblePopupWindow4 = couponGuideBubbleManager.LIZJ;
        if (bubblePopupWindow4 != null && bubblePopupWindow4.isShowing() && (bubblePopupWindow = couponGuideBubbleManager.LIZJ) != null) {
            bubblePopupWindow.LIZLLL();
        }
        C10U2 c10u2LIZJ = LIZJ();
        DuxPopover duxPopover2 = c10u2LIZJ.LIZIZ;
        if (duxPopover2 != null && duxPopover2.isShowing()) {
            DuxPopover duxPopover3 = c10u2LIZJ.LIZIZ;
            if (duxPopover3 != null) {
                duxPopover3.LJFF();
            }
            c10u2LIZJ.LIZIZ = null;
        }
        C10UE c10ue = (C10UE) this.LJIIL.getValue();
        C10XR c10xr3 = c10ue.LIZ;
        if (c10xr3 != null) {
            c10xr3.LIZLLL();
            c10ue.LIZ = null;
        }
        this.LIZ.q.LIZIZ = false;
        ((ProfilePostTabFilterGuideBubbleManager) this.LJII.getValue()).LIZ();
        LIZIZ().LIZ();
        ((MentionTabRawGuideBubbleManager) this.LJIIIZ.getValue()).LIZ();
        QuickToTopGuideBubbleManager quickToTopGuideBubbleManager = (QuickToTopGuideBubbleManager) this.LJIIJJI.getValue();
        DuxPopover duxPopover4 = quickToTopGuideBubbleManager.LIZIZ;
        if (duxPopover4 != null) {
            duxPopover4.LJIILJJIL();
        }
        View view = quickToTopGuideBubbleManager.LIZJ;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, new C10N2(quickToTopGuideBubbleManager.LJFF));
        }
        C10SE c10se = (C10SE) this.LJIILIIL.getValue();
        DuxPopover duxPopover5 = c10se.LIZJ;
        if (duxPopover5 != null && duxPopover5.isShowing()) {
            DuxPopover duxPopover6 = c10se.LIZJ;
            if (duxPopover6 != null) {
                duxPopover6.LJFF();
            }
            c10se.LIZJ = null;
        }
        this.LJIIJ.getValue().getClass();
        C10PI.LIZ.getClass();
        DuxPopover duxPopover7 = C10PI.LIZIZ;
        if (duxPopover7 != null) {
            duxPopover7.LJFF();
        }
        HtsAccountSwitchBubbleManager htsAccountSwitchBubbleManager = (HtsAccountSwitchBubbleManager) this.LJIILJJIL.getValue();
        DuxPopover duxPopover8 = htsAccountSwitchBubbleManager.LIZJ;
        if (duxPopover8 != null && duxPopover8.isShowing() && (duxPopover = htsAccountSwitchBubbleManager.LIZJ) != null) {
            duxPopover.LJFF();
        }
        htsAccountSwitchBubbleManager.LIZJ = null;
        htsAccountSwitchBubbleManager.LIZLLL = null;
        ((MomentTabBubbleManager) this.LJIILL.getValue()).LIZ();
        DuxPopover duxPopover9 = ((PrivateMixListBubbleManager) this.LJIJJ.getValue()).LIZIZ;
        if (duxPopover9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover9);
        }
        DuxPopover duxPopover10 = ((C19276610Mv) this.LJIJJLI.getValue()).LIZIZ;
        if (duxPopover10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover10);
        }
        ProfileMateEntranceGuideManager profileMateEntranceGuideManager = (ProfileMateEntranceGuideManager) this.LJIJI.getValue();
        profileMateEntranceGuideManager.getClass();
        if (!SettingsManager.getInstance().getBooleanValue("profile_mate_entrance_guide_force_dismiss_downgrade", false)) {
            DuxPopover duxPopover11 = profileMateEntranceGuideManager.LIZJ;
            if (duxPopover11 != null) {
                boolValueOf = Boolean.valueOf(duxPopover11.isShowing());
            }
            if (C098S.LIZIZ(boolValueOf)) {
                profileMateEntranceGuideManager.LIZLLL = true;
                DuxPopover duxPopover12 = profileMateEntranceGuideManager.LIZJ;
                if (duxPopover12 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover12);
                }
            }
        }
    }

    public final void LJFF() {
        C10U1 c10u1 = (C10U1) this.LIZJ.getValue();
        C0XVK c0xvkLIZIZ = c10u1.LIZIZ();
        if (c0xvkLIZIZ != null) {
            TimonTransmit.android_view_View_removeCallbacks(c0xvkLIZIZ, c10u1.LJ);
        }
        C10XR c10xr = c10u1.LIZLLL;
        if (c10xr != null) {
            c10xr.LJIIJ();
        }
        GuideBubbleManager guideBubbleManager = (GuideBubbleManager) this.LIZLLL.getValue();
        BubblePopupWindow bubblePopupWindow = guideBubbleManager.LIZIZ;
        if (bubblePopupWindow != null) {
            bubblePopupWindow.LJIIIZ();
        }
        View viewLIZ = guideBubbleManager.LIZ();
        if (viewLIZ != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewLIZ, new C10U9(guideBubbleManager.LIZJ));
        }
        FavoritesBubbleManager favoritesBubbleManager = (FavoritesBubbleManager) this.LJ.getValue();
        C10XR c10xr2 = favoritesBubbleManager.LIZIZ;
        if (c10xr2 != null) {
            c10xr2.LJIIJ();
        }
        View viewLIZ2 = favoritesBubbleManager.LIZ();
        if (viewLIZ2 != null) {
            final Function0<Unit> function0 = favoritesBubbleManager.LIZJ;
            TimonTransmit.android_view_View_removeCallbacks(viewLIZ2, new Runnable(function0) { // from class: X.10U8
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
        CouponGuideBubbleManager couponGuideBubbleManager = (CouponGuideBubbleManager) this.LJFF.getValue();
        BubblePopupWindow bubblePopupWindow2 = couponGuideBubbleManager.LIZJ;
        if (bubblePopupWindow2 != null) {
            bubblePopupWindow2.LJIIIZ();
        }
        View viewLIZ3 = couponGuideBubbleManager.LIZ();
        if (viewLIZ3 != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewLIZ3, new C10U7(couponGuideBubbleManager.LIZLLL));
        }
        C10U2 c10u2LIZJ = LIZJ();
        DuxPopover duxPopover = c10u2LIZJ.LIZIZ;
        if (duxPopover != null) {
            duxPopover.LJIILJJIL();
        }
        IProfileCardEntryView iProfileCardEntryView = c10u2LIZJ.LIZLLL;
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.removeCallbacks(c10u2LIZJ.LJIIJJI);
        }
        ProfilePostTabFilterGuideBubbleManager profilePostTabFilterGuideBubbleManager = (ProfilePostTabFilterGuideBubbleManager) this.LJII.getValue();
        DuxPopover duxPopover2 = profilePostTabFilterGuideBubbleManager.LIZIZ;
        if (duxPopover2 != null) {
            duxPopover2.LJIILJJIL();
        }
        View view = profilePostTabFilterGuideBubbleManager.LIZJ;
        if (view != null) {
            final Function0<Unit> function02 = profilePostTabFilterGuideBubbleManager.LIZLLL;
            TimonTransmit.android_view_View_removeCallbacks(view, new Runnable(function02) { // from class: X.10UB
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function02, "function");
                    this.a = function02;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
        ProfilePostTabFilterGuideBubbleV2Manager profilePostTabFilterGuideBubbleV2ManagerLIZIZ = LIZIZ();
        DuxPopover duxPopover3 = profilePostTabFilterGuideBubbleV2ManagerLIZIZ.LIZIZ;
        if (duxPopover3 != null) {
            duxPopover3.LJIILJJIL();
        }
        View view2 = profilePostTabFilterGuideBubbleV2ManagerLIZIZ.LIZJ;
        if (view2 != null) {
            final Function0<Unit> function03 = profilePostTabFilterGuideBubbleV2ManagerLIZIZ.LJ;
            TimonTransmit.android_view_View_removeCallbacks(view2, new Runnable(function03) { // from class: X.10UC
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function03, "function");
                    this.a = function03;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
        DuxPopover duxPopover4 = ((MentionTabRawGuideBubbleManager) this.LJIIIZ.getValue()).LIZIZ;
        if (duxPopover4 != null) {
            duxPopover4.LJIILJJIL();
        }
        QuickToTopGuideBubbleManager quickToTopGuideBubbleManager = (QuickToTopGuideBubbleManager) this.LJIIJJI.getValue();
        DuxPopover duxPopover5 = quickToTopGuideBubbleManager.LIZIZ;
        if (duxPopover5 != null) {
            duxPopover5.LJIILJJIL();
        }
        View view3 = quickToTopGuideBubbleManager.LIZJ;
        if (view3 != null) {
            TimonTransmit.android_view_View_removeCallbacks(view3, new C10N2(quickToTopGuideBubbleManager.LJFF));
        }
        C10SE c10se = (C10SE) this.LJIILIIL.getValue();
        DuxPopover duxPopover6 = c10se.LIZJ;
        if (duxPopover6 != null) {
            duxPopover6.LJIILJJIL();
        }
        View view4 = c10se.LIZLLL;
        if (view4 != null) {
            TimonTransmit.android_view_View_removeCallbacks(view4, c10se.LJ);
        }
        this.LJIIJ.getValue().getClass();
        C10PI.LIZ.getClass();
        DuxPopover duxPopover7 = C10PI.LIZIZ;
        if (duxPopover7 != null) {
            duxPopover7.LJIILJJIL();
        }
        HtsAccountSwitchBubbleManager htsAccountSwitchBubbleManager = (HtsAccountSwitchBubbleManager) this.LJIILJJIL.getValue();
        DuxPopover duxPopover8 = htsAccountSwitchBubbleManager.LIZJ;
        if (duxPopover8 != null) {
            duxPopover8.LJIILJJIL();
        }
        View view5 = htsAccountSwitchBubbleManager.LIZLLL;
        if (view5 != null) {
            final Function0<Unit> function04 = htsAccountSwitchBubbleManager.LJ;
            TimonTransmit.android_view_View_removeCallbacks(view5, new Runnable(function04) { // from class: X.10UA
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function04, "function");
                    this.a = function04;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
        MomentTabBubbleManager momentTabBubbleManager = (MomentTabBubbleManager) this.LJIILL.getValue();
        DuxPopover duxPopover9 = momentTabBubbleManager.LIZIZ;
        if (duxPopover9 != null) {
            duxPopover9.LJIILJJIL();
        }
        View view6 = momentTabBubbleManager.LIZJ;
        if (view6 != null) {
            final Function0<Unit> function05 = momentTabBubbleManager.LIZLLL;
            TimonTransmit.android_view_View_removeCallbacks(view6, new Runnable(function05) { // from class: X.10U6
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function05, "function");
                    this.a = function05;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
        DuxPopover duxPopover10 = ((PrivateMixListBubbleManager) this.LJIJJ.getValue()).LIZIZ;
        if (duxPopover10 != null) {
            duxPopover10.LJIILJJIL();
        }
        DuxPopover duxPopover11 = ((C19276610Mv) this.LJIJJLI.getValue()).LIZIZ;
        if (duxPopover11 != null) {
            duxPopover11.LJIILJJIL();
        }
        Object value = this.LJIJI.getValue();
        value.getClass();
        if (!SettingsManager.getInstance().getBooleanValue("profile_mate_entrance_guide_memory_leak_downgrade", false)) {
            EventBusWrapper.unregister(value);
        }
    }

    public final void LJII(boolean z) {
        Float fValueOf;
        String strLIZ;
        C10U1 c10u1 = (C10U1) this.LIZJ.getValue();
        if (c10u1.LIZJ && !c10u1.LIZ.q.LIZLLL()) {
            C0XVK c0xvkLIZIZ = c10u1.LIZIZ();
            if (c0xvkLIZIZ != null && c0xvkLIZIZ.getVisibility() == 8) {
                return;
            }
            C0XVK c0xvkLIZIZ2 = c10u1.LIZIZ();
            if (c0xvkLIZIZ2 != null) {
                fValueOf = Float.valueOf(c0xvkLIZIZ2.getAlpha());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                return;
            }
            Keva keva = c10u1.LIZIZ;
            if (c10u1.LIZ.a) {
                strLIZ = C08RA.LIZ("show_my_personal_search_bubble_guide");
            } else {
                strLIZ = C08RA.LIZ("show_others_personal_search_bubble_guide");
            }
            if (keva.getInt(strLIZ, 0) >= 1) {
                return;
            }
            C0XVK c0xvkLIZIZ3 = c10u1.LIZIZ();
            if (c0xvkLIZIZ3 != null) {
                TimonTransmit.android_view_View_removeCallbacks(c0xvkLIZIZ3, c10u1.LJ);
            }
            c10u1.LJ.a = z;
            C0XVK c0xvkLIZIZ4 = c10u1.LIZIZ();
            if (c0xvkLIZIZ4 == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(c0xvkLIZIZ4, c10u1.LJ, 1000L);
        }
    }

    public ProfileBubbleManager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 508));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 507));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 506));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 509));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, BuildConfig.VERSION_CODE));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 512));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 515));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 517));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 505));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 516));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 522));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 523));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 521));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 519));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 518));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 520));
    }

    public static boolean LJIIIIZZ(ProfileBubbleManager profileBubbleManager, String str, IProfileCardEntryView cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        C10U2 c10u2LIZJ = profileBubbleManager.LIZJ();
        c10u2LIZJ.getClass();
        if (!c10u2LIZJ.LIZ.q.LIZLLL() && !c10u2LIZJ.LJIIIIZZ && !c10u2LIZJ.LJI && !c10u2LIZJ.LJII) {
            c10u2LIZJ.LIZJ = null;
            c10u2LIZJ.LJFF = null;
            IProfileCardEntryView iProfileCardEntryView = c10u2LIZJ.LIZLLL;
            if (iProfileCardEntryView != null) {
                iProfileCardEntryView.removeCallbacks(c10u2LIZJ.LJIIJJI);
            }
            c10u2LIZJ.LIZJ = str;
            c10u2LIZJ.LIZLLL = cardView;
            c10u2LIZJ.LJ = c10u2LIZJ.LIZ.LJIIIIZZ();
            c10u2LIZJ.LJFF = null;
            c10u2LIZJ.LJIIIIZZ = true;
            IProfileCardEntryView iProfileCardEntryView2 = c10u2LIZJ.LIZLLL;
            if (iProfileCardEntryView2 != null) {
                iProfileCardEntryView2.postDelayed(c10u2LIZJ.LJIIJJI, 300L);
            }
            return true;
        }
        return false;
    }
}
