package com.ss.android.ugc.aweme.comment.ui.page.pad;

import X.C1038650d1g;
import X.C1048390dHO;
import X.C1053120dP1;
import X.C1057070dVO;
import X.C1057190dVa;
import X.C1058840dYF;
import X.C1I11;
import X.C961820b1l;
import X.InterfaceC1048380dHN;
import X.InterfaceC1056560dUZ;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.ui.page.pad.CommentPadModule;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPadModule extends C1038650d1g<C961820b1l, C1057190dVa> {
    public final C1057070dVO e;
    public ViewGroup f;
    public CommentNestedLayout g;
    public Observer<C1I11> h;

    public final void LJJIIJ(FragmentActivity fragmentActivity) {
        int i;
        CommentOrientationViewModel commentOrientationViewModel;
        int i2 = C1053120dP1.f2860t;
        if (IPadMultiScreenDelegate.INSTANCE.LJIIJ(null)) {
            i = 2;
        } else {
            i = 1;
        }
        CommentOrientationViewModel commentOrientationViewModel2 = this.e.LJI;
        if (commentOrientationViewModel2 != null) {
            commentOrientationViewModel2.el1(i, true);
        }
        CommentNestedLayout commentNestedLayout = this.g;
        if (commentNestedLayout != null && (commentOrientationViewModel = this.e.LJI) != null) {
            commentOrientationViewModel.hl1(fragmentActivity, commentNestedLayout);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        int i;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ixe);
        this.g = (CommentNestedLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.root_layout);
        ViewPager viewPager = null;
        if (this.e.LJ) {
            int i2 = C1053120dP1.f2860t;
            if (IPadMultiScreenDelegate.INSTANCE.LJIIJ(null)) {
                i = 2;
            } else {
                i = 1;
            }
            CommentOrientationViewModel commentOrientationViewModel = this.e.LJI;
            if (commentOrientationViewModel != null) {
                commentOrientationViewModel.el1(i, false);
            }
        }
        C1057070dVO c1057070dVO = this.e;
        FragmentActivity fragmentActivity = c1057070dVO.LIZJ;
        ViewGroup viewGroup = this.f;
        C1048390dHO c1048390dHO = InterfaceC1048380dHN.j2;
        C1058840dYF c1058840dYF = c1057070dVO.LIZLLL;
        c1048390dHO.getClass();
        InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(c1058840dYF);
        if (interfaceC1048380dHNLIZ != null) {
            viewPager = interfaceC1048380dHNLIZ.getViewPager();
        }
        GlobalApiKt.LIZ(fragmentActivity, viewGroup, viewPager, new ALambdaS1010S0100000_24(this, 11));
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dVk
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1056890dV6) {
                    CommentPadModule commentPadModule = this.LIZ;
                    commentPadModule.getClass();
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    Observer<C1I11> observer = commentPadModule.h;
                    duxWindowAdaptManager.getClass();
                    DuxWindowAdaptManager.LJIJJ(observer);
                    commentPadModule.h = null;
                }
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentPadModule(C1057070dVO cmtContext, C1057190dVa viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
    }
}
