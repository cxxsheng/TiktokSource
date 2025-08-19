package com.ss.android.ugc.aweme.familiar.innerview.titlebar;

import X.C0ZMO;
import X.C119Z;
import X.C1308204xR;
import X.C1365210lWO;
import X.C1365220lWP;
import X.C16ES;
import X.C19362310iI;
import X.C19391710n2;
import X.C19394610nV;
import X.C1BTL;
import X.C20612315eQ;
import X.C20637015iP;
import X.C20637415iT;
import X.C20639715iq;
import X.InterfaceC1863530yU8;
import X.InterfaceC20636315iI;
import X.InterfaceC20637115iQ;
import Y.ACListenerS7S0101000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeSearchDegradeAB;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarAddFriendsIcon;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarFriendsIcon;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarNewFriendsIcon;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.rightentrance.FamiliarTitleBarRightEntranceDefaultImpl;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarTitleBarRightEntrance;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes38.dex */
public final class FamiliarTitleBarMultiTab extends BaseFamiliarTitleBarForm {
    public Function2<? super Integer, ? super Boolean, Unit> k;
    public Lambda l;

    /* renamed from: m, reason: collision with root package name */
    public String f9745m;
    public FamiliarAddFriendsIcon n;
    public FamiliarNewFriendsIcon o;
    public FamiliarFriendsIcon p;
    public DuxImageView q;

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final int LJFF() {
        return R.id.h7b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0<android.view.View>, kotlin.jvm.internal.Lambda] */
    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final Function0<View> I0() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final Function0<View> H0() {
        return new ALambdaS873S0100000_42(this, 182);
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final View G0() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zut);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void onDestroyView() {
        this.k = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void z0() {
        DuxImageView duxImageView = this.q;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void E0() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.c;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jw__res_0x7f0a4375)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void D0() {
        DuxImageView duxImageView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup = this.c;
        DuxImageView duxImageView2 = null;
        marginLayoutParams = null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        duxImageView2 = null;
        if (viewGroup != null && (duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.h_e)) != null) {
            if (StoryExpManager.LIZ()) {
                duxImageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxImageView.getContext(), R.color.TextPrimary), PorterDuff.Mode.SRC_IN);
            } else {
                duxImageView.setImageResource(R.drawable.__res_0x7f081de6);
            }
            duxImageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(this.a.LIZLLL.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705ae));
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, marginLayoutParams2);
            duxImageView.setContentDescription(BrandService.INSTANCE.getString(R.string.__res_0x7f112ed1));
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxImageView, new ALambdaS926S0100000_42((BaseFamiliarTitleBarForm) this, 206));
            duxImageView2 = duxImageView;
        }
        this.q = duxImageView2;
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void J0() {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup2 = this.c;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup2 != null) {
            layoutParams = viewGroup2.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = 0;
            ViewGroup viewGroup3 = this.c;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams);
            }
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.h_z_res_0x7f0a3915)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        FamiliarIMDotIcon familiarIMDotIcon = this.d;
        if (familiarIMDotIcon != null) {
            familiarIMDotIcon.setVisibility(8);
        }
        FamiliarAddFriendsIcon familiarAddFriendsIcon = this.n;
        if (familiarAddFriendsIcon != null) {
            familiarAddFriendsIcon.setVisibility(8);
        }
        ViewGroup viewGroup5 = this.c;
        if (viewGroup5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.on1)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        FamiliarNewFriendsIcon familiarNewFriendsIcon = this.o;
        if (familiarNewFriendsIcon != null) {
            familiarNewFriendsIcon.setVisibility(8);
        }
        FamiliarFriendsIcon familiarFriendsIcon = this.p;
        if (familiarFriendsIcon != null) {
            familiarFriendsIcon.setVisibility(8);
        }
        E0();
        z0();
        ViewGroup viewGroup6 = this.c;
        if (viewGroup6 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.ztr)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final void LJII() {
        super.LJII();
        try {
            LifecycleOwner viewLifecycleOwner = this.a.LIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            if (C19362310iI.LIZIZ.LJIIIIZZ()) {
                C119Z c119z = C119Z.LIZ;
                C119Z.LIZIZ.observe(viewLifecycleOwner, new C1308204xR(new ALambdaS922S0100000_38(this, 282)));
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.tit.fam28", "inend", "java/lang/IllegalStateException", ProfileManager.VERSION);
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get viewLifecycleOwner failed: ");
            sb.append(e.getMessage());
            ALog.i(str, StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void LLJL() {
        Animation animation;
        final ViewGroup viewGroup = this.c;
        if (viewGroup != null && viewGroup.getVisibility() != 0) {
            Animation animation2 = viewGroup.getAnimation();
            if (animation2 != null && animation2.hasStarted() && (animation = viewGroup.getAnimation()) != null && !animation.hasEnded()) {
                return;
            }
            viewGroup.animate().translationY(0.0f).alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: X.0UZA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup.setVisibility(0);
                }
            }).start();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void w0() {
        Animation animation;
        final ViewGroup viewGroup = this.c;
        if (viewGroup != null && viewGroup.getVisibility() != 8) {
            Animation animation2 = viewGroup.getAnimation();
            if (animation2 != null && animation2.hasStarted() && (animation = viewGroup.getAnimation()) != null && !animation.hasEnded()) {
                return;
            }
            viewGroup.animate().translationY(-viewGroup.getMeasuredHeight()).alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.0UZ9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup.setVisibility(8);
                }
            }).start();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void x0() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jw__res_0x7f0a4375);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPaddingRelative(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingStart(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingTop(), this.a.LIZLLL.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705ae), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            }
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS926S0100000_42(this, 208));
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            LJIIIZ(viewGroup2);
        }
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            Pair pair = new Pair(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.jw__res_0x7f0a4375), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.jxa));
            View viewLJIILIIL = C1BTL.LIZIZ.LJIILIIL((View) pair.getSecond(), (ViewGroup) pair.getFirst());
            if (viewLJIILIIL != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, viewLJIILIIL, new ALambdaS897S0100000_13(this, 148));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final void LJIIIIZZ() {
        CornerExtensionsView cornerExtensionsView;
        FamiliarAddFriendsIcon familiarAddFriendsIcon;
        FrameLayout frameLayout;
        InterfaceC1863530yU8 imGlobalPlaneService;
        IFamiliarTitleBarRightEntrance iFamiliarTitleBarRightEntranceLIZIZ;
        FamiliarNewFriendsIcon familiarNewFriendsIcon;
        FamiliarFriendsIcon familiarFriendsIcon;
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        FamiliarAddFriendsIcon familiarAddFriendsIcon2 = null;
        familiarFriendsIcon = null;
        FamiliarFriendsIcon familiarFriendsIcon2 = null;
        familiarNewFriendsIcon = null;
        FamiliarNewFriendsIcon familiarNewFriendsIcon2 = null;
        imPlaneEntranceViewLIZLLL = null;
        ImPlaneEntranceView imPlaneEntranceViewLIZLLL = null;
        FamiliarIMDotIcon familiarIMDotIcon = null;
        familiarAddFriendsIcon2 = null;
        if (c19362310iI.LJIIIIZZ()) {
            if (C19391710n2.LIZIZ.LJIIIIZZ().LIZIZ()) {
                ViewGroup viewGroup = this.c;
                if (viewGroup != null && (familiarFriendsIcon = (FamiliarFriendsIcon) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.h9z)) != null) {
                    familiarFriendsIcon.setVisibility(0);
                    ViewExtKt.setMarginStart(familiarFriendsIcon, this.a.LIZLLL.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705af));
                    familiarFriendsIcon2 = familiarFriendsIcon;
                }
                this.p = familiarFriendsIcon2;
            } else {
                ViewGroup viewGroup2 = this.c;
                if (viewGroup2 != null && (familiarNewFriendsIcon = (FamiliarNewFriendsIcon) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.h_5_res_0x7f0a391b)) != null) {
                    familiarNewFriendsIcon.setVisibility(0);
                    ViewExtKt.setMarginStart(familiarNewFriendsIcon, this.a.LIZLLL.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705af));
                    familiarNewFriendsIcon2 = familiarNewFriendsIcon;
                }
                this.o = familiarNewFriendsIcon2;
            }
        } else {
            C20637415iT.LIZ.getClass();
            if (C20637415iT.LIZIZ()) {
                ViewGroup viewGroup3 = this.c;
                if (viewGroup3 != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.h_z_res_0x7f0a3915);
                } else {
                    frameLayout = null;
                }
                this.e = frameLayout;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                    ViewExtKt.setMarginStart(frameLayout, LJ());
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (imGlobalPlaneService = iIMServiceCreateIIMServicebyMonsterPlugin.getImGlobalPlaneService()) != null) {
                        imPlaneEntranceViewLIZLLL = ((C20639715iq) imGlobalPlaneService).LIZLLL(frameLayout);
                    }
                    this.f = imPlaneEntranceViewLIZLLL;
                }
            } else if (C20637415iT.LIZJ()) {
                ViewGroup viewGroup4 = this.c;
                if (viewGroup4 != null) {
                    familiarIMDotIcon = (FamiliarIMDotIcon) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.h_z);
                }
                this.d = familiarIMDotIcon;
                if (familiarIMDotIcon != null) {
                    familiarIMDotIcon.setVisibility(0);
                }
                FamiliarIMDotIcon familiarIMDotIcon2 = this.d;
                if (familiarIMDotIcon2 != null) {
                    ViewExtKt.setMarginStart(familiarIMDotIcon2, LJ());
                }
            } else if (C20637015iP.LIZ()) {
                ViewGroup viewGroup5 = this.c;
                if (viewGroup5 != null && (familiarAddFriendsIcon = (FamiliarAddFriendsIcon) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.h7g)) != null) {
                    familiarAddFriendsIcon.setVisibility(0);
                    ViewExtKt.setMarginStart(familiarAddFriendsIcon, LJ());
                    familiarAddFriendsIcon2 = familiarAddFriendsIcon;
                }
                this.n = familiarAddFriendsIcon2;
            } else {
                ViewGroup viewGroup6 = this.c;
                if (viewGroup6 != null && (cornerExtensionsView = (CornerExtensionsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.on1)) != null) {
                    cornerExtensionsView.setVisibility(0);
                    ViewExtKt.setMarginStart(cornerExtensionsView, LJ());
                    cornerExtensionsView.setAlpha(1.0f);
                    LJI(cornerExtensionsView);
                }
            }
        }
        ViewGroup viewGroup7 = this.c;
        if (viewGroup7 != null) {
            C0ZMO.LIZ(viewGroup7);
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarTitleBarRightEntrance.class, false);
        if (serviceFromMap != null) {
            iFamiliarTitleBarRightEntranceLIZIZ = (IFamiliarTitleBarRightEntrance) serviceFromMap;
        } else {
            iFamiliarTitleBarRightEntranceLIZIZ = FamiliarTitleBarRightEntranceDefaultImpl.LIZIZ();
        }
        if (iFamiliarTitleBarRightEntranceLIZIZ != null) {
            iFamiliarTitleBarRightEntranceLIZIZ.LIZ(this);
        } else if (c19362310iI.LJIIIIZZ()) {
            E0();
            D0();
        } else {
            z0();
            x0();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void C0(Function2<? super Integer, ? super Boolean, Unit> function2) {
        this.k = function2;
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void F0(int i) {
        InterfaceC20636315iI interfaceC20636315iI = this.f;
        if (interfaceC20636315iI != null) {
            interfaceC20636315iI.LLFFF(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarTitleBarMultiTab(C20612315eQ param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.l = AFLambdaS340S0000000_42.get$arr$(106);
        this.f9745m = "";
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void A0(ViewGroup container) {
        InterfaceC20637115iQ interfaceC20637115iQ;
        Intrinsics.checkNotNullParameter(container, "container");
        Iterator<Integer> it = RangesKt___RangesKt.until(0, container.getChildCount()).iterator();
        while (it.hasNext()) {
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(container, ((IntIterator) it).nextInt());
            if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC20637115iQ) && (interfaceC20637115iQ = (InterfaceC20637115iQ) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                interfaceC20637115iQ.update();
            }
        }
    }

    public final void LJIIIZ(ViewGroup viewGroup) {
        if (!AwemeSearchDegradeAB.LIZ("friend_page_search_icon")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jw__res_0x7f0a4375).setVisibility(0);
            if (Intrinsics.areEqual(this.f9745m, "friend_recommend")) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jxa)).setImageResource(R.drawable.__res_0x7f0827b0);
                return;
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jxa)).setImageResource(R.drawable.__res_0x7f083229);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jw__res_0x7f0a4375).setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void setUserVisibleHint(boolean z) {
        boolean z2;
        FamiliarAddFriendsIcon familiarAddFriendsIcon;
        super.setUserVisibleHint(z);
        int iIntValue = 0;
        if (z) {
            C20637415iT.LIZ.getClass();
            if (C20637415iT.LIZJ()) {
                C20637415iT.LJFF(IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).getIMUnreadCount(), false);
            }
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null && FamiliarTabService.INSTANCE.baseService().LLIIL(validTopActivity) && z) {
            if (C20637015iP.LIZ() && (familiarAddFriendsIcon = this.n) != null) {
                familiarAddFriendsIcon.LIZ();
            }
            FamiliarNewFriendsIcon familiarNewFriendsIcon = this.o;
            if (familiarNewFriendsIcon != null && familiarNewFriendsIcon.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && this.o != null) {
                C119Z c119z = C119Z.LIZ;
                FamiliarNewFriendsIcon.LIZ(C119Z.LJII(), "show");
            }
            DuxImageView duxImageView = this.q;
            if (duxImageView != null && duxImageView.getVisibility() == 0) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_familiar_shoot_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarMultiTab", "com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarMultiTab", "mobNewStoryIconShow", "()V", "0");
            }
            FamiliarFriendsIcon familiarFriendsIcon = this.p;
            if (familiarFriendsIcon != null) {
                if (familiarFriendsIcon.LIZ()) {
                    C119Z c119z2 = C119Z.LIZ;
                    FamiliarFriendsIcon.LIZIZ(C119Z.LJII(), "show");
                }
                if (!familiarFriendsIcon.LIZ()) {
                    Integer num = familiarFriendsIcon.c;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    C19394610nV.LIZ(iIntValue, "show");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void B0(FlippableViewPager flippableViewPager, ViewGroup container, C16ES pagerAdapter) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(pagerAdapter, "pagerAdapter");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        Iterator<Integer> it = RangesKt___RangesKt.until(0, pagerAdapter.getCount()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            C1365220lWP c1365220lWP = (C1365220lWP) CollectionsKt___CollectionsKt.getOrNull(pagerAdapter.a, iNextInt);
            if (c1365220lWP != null) {
                Context context = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1365210lWO c1365210lWO = new C1365210lWO(context);
                c1365210lWO.e = c1365220lWP;
                c1365210lWO.update();
                container.addView(c1365210lWO, new RelativeLayout.LayoutParams(-2, -2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1365210lWO, new ACListenerS7S0101000_2(iNextInt, this, 28));
            }
        }
        this.l = new ALambdaS567S0200000_42(container, flippableViewPager, 25);
        pagerAdapter.LJJI("friend_list");
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void y0(ViewGroup viewGroup, int i, String type) {
        InterfaceC20637115iQ interfaceC20637115iQ;
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (viewGroup == null) {
            return;
        }
        Iterator<Integer> it = RangesKt___RangesKt.until(0, viewGroup.getChildCount()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, iNextInt);
            if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof InterfaceC20637115iQ) && (interfaceC20637115iQ = (InterfaceC20637115iQ) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                if (i == iNextInt) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC20637115iQ.setSelected(z);
            }
        }
        this.f9745m = type;
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null && !C19362310iI.LIZIZ.LJIIIIZZ()) {
            LJIIIZ(viewGroup2);
        }
    }
}
