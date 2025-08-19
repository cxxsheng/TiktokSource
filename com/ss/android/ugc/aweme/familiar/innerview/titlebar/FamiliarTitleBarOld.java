package com.ss.android.ugc.aweme.familiar.innerview.titlebar;

import X.C03J0;
import X.C1025020cfh;
import X.C20611815eL;
import X.C20612115eO;
import X.C20612315eQ;
import X.C20637015iP;
import X.C20637415iT;
import X.C20639715iq;
import X.InterfaceC1863530yU8;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.manager.FamiliarLeftCornerManager;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarAddFriendsIcon;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FamiliarTitleBarOld extends BaseFamiliarTitleBarForm {
    public CornerExtensionsView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public FamiliarAddFriendsIcon f9746m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final int LJFF() {
        return R.id.zub;
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void onDestroyView() {
        EventBusWrapper.unregister(this);
        this.f9746m = null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void J0() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.l;
        if (view != null) {
            view.setVisibility(8);
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        View view2 = this.l;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.h_z_res_0x7f0a3915)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        FamiliarAddFriendsIcon familiarAddFriendsIcon = this.f9746m;
        if (familiarAddFriendsIcon != null) {
            familiarAddFriendsIcon.setVisibility(8);
        }
        FamiliarIMDotIcon familiarIMDotIcon = this.d;
        if (familiarIMDotIcon != null) {
            familiarIMDotIcon.setVisibility(8);
        }
        CornerExtensionsView cornerExtensionsView = this.k;
        if (cornerExtensionsView != null) {
            cornerExtensionsView.setVisibility(8);
        }
        View view3 = this.g;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final void LJII() {
        Fragment fragment;
        LifecycleOwner viewLifecycleOwner;
        C1025020cfh c1025020cfh;
        QArchLiveData<Boolean> qArchLiveData;
        super.LJII();
        C20612315eQ c20612315eQ = this.a;
        if (c20612315eQ != null && (fragment = c20612315eQ.LIZ) != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && C20637015iP.LIZ() && (c1025020cfh = (C1025020cfh) this.n.getValue()) != null && (qArchLiveData = c1025020cfh.c) != null) {
            qArchLiveData.observe(viewLifecycleOwner, new C03J0(new ALambdaS926S0100000_42(this, 209)));
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final void LJIIIIZZ() {
        CornerExtensionsView cornerExtensionsView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FamiliarIMDotIcon familiarIMDotIcon;
        FamiliarAddFriendsIcon familiarAddFriendsIcon;
        Object layoutParams;
        FrameLayout frameLayout;
        ImPlaneEntranceView imPlaneEntranceViewLIZLLL;
        InterfaceC1863530yU8 imGlobalPlaneService;
        ViewGroup viewGroup = this.c;
        RelativeLayout.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            cornerExtensionsView = (CornerExtensionsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.h9d);
        } else {
            cornerExtensionsView = null;
        }
        this.k = cornerExtensionsView;
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.h___res_0x7f0a3921);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            familiarIMDotIcon = (FamiliarIMDotIcon) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.h_z);
        } else {
            familiarIMDotIcon = null;
        }
        this.d = familiarIMDotIcon;
        C20637415iT.LIZ.getClass();
        if (C20637415iT.LIZIZ()) {
            FrameLayout frameLayout2 = this.e;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            ViewGroup viewGroup4 = this.c;
            if (viewGroup4 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.h_z_res_0x7f0a3915);
            } else {
                frameLayout = null;
            }
            this.e = frameLayout;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (imGlobalPlaneService = iIMServiceCreateIIMServicebyMonsterPlugin.getImGlobalPlaneService()) != null) {
                    imPlaneEntranceViewLIZLLL = ((C20639715iq) imGlobalPlaneService).LIZLLL(frameLayout);
                } else {
                    imPlaneEntranceViewLIZLLL = null;
                }
                this.f = imPlaneEntranceViewLIZLLL;
            }
        } else if (C20637415iT.LIZJ()) {
            FamiliarIMDotIcon familiarIMDotIcon2 = this.d;
            if (familiarIMDotIcon2 != null) {
                familiarIMDotIcon2.setVisibility(0);
            }
        } else if (C20637015iP.LIZ()) {
            ViewGroup viewGroup5 = this.c;
            if (viewGroup5 != null) {
                familiarAddFriendsIcon = (FamiliarAddFriendsIcon) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.h7g);
            } else {
                familiarAddFriendsIcon = null;
            }
            this.f9746m = familiarAddFriendsIcon;
            if (familiarAddFriendsIcon != null) {
                familiarAddFriendsIcon.setVisibility(0);
            }
        } else {
            Keva keva = FamiliarLeftCornerManager.LIZ;
            if (C20611815eL.LIZJ() || (!FamiliarLeftCornerManager.LIZIZ().isEmpty())) {
                CornerExtensionsView cornerExtensionsView2 = this.k;
                if (cornerExtensionsView2 != null) {
                    LJI(cornerExtensionsView2);
                }
                C20612115eO.LIZ(false);
                CornerExtensionsView cornerExtensionsView3 = this.k;
                if (cornerExtensionsView3 != null) {
                    cornerExtensionsView3.setVisibility(0);
                }
            }
        }
        ViewGroup viewGroup6 = this.c;
        if (viewGroup6 != null) {
            viewGroup6.setVisibility(0);
        }
        View view = this.l;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.l;
        if (view2 != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.addRule(20);
            layoutParams2.addRule(9);
        }
        View view3 = this.l;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarTitleBarOld(C20612315eQ param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(param, 183));
    }
}
