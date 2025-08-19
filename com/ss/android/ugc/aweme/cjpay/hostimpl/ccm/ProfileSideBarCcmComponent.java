package com.ss.android.ugc.aweme.cjpay.hostimpl.ccm;

import X.AbstractC829770Wa4;
import X.C0XF7;
import X.C829780Wa5;
import X.C829790Wa6;
import X.C829800Wa7;
import X.C829810Wa8;
import X.C849860XFl;
import X.C852090XOa;
import X.InterfaceC828980WXd;
import Y.AObjectS158S0100000_20;
import com.bytedance.caijing.sdk.biz.ccm.CJCcm;
import com.bytedance.caijing.sdk.biz.ccm.api.host.ICJSideBarListener;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ProfileSideBarCcmComponent extends C852090XOa {
    public ICJSideBarListener q;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
        super.LJJIIJZLJL();
        ICJSideBarListener iCJSideBarListener = this.q;
        if (iCJSideBarListener != null) {
            iCJSideBarListener.onComponentHide();
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        super.LJJIIZ();
        ICJSideBarListener iCJSideBarListener = this.q;
        if (iCJSideBarListener != null) {
            iCJSideBarListener.onComponentShow();
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        super.LJJIIZI();
        this.q = CJCcm.INSTANCE.getSideBarListener();
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        super.LJJIJL();
        ICJSideBarListener iCJSideBarListener = this.q;
        if (iCJSideBarListener != null) {
            iCJSideBarListener.onSideBarClose();
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        ICJSideBarListener iCJSideBarListener = this.q;
        if (iCJSideBarListener != null) {
            iCJSideBarListener.onSideBarOpen();
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        ICJSideBarListener iCJSideBarListener = this.q;
        if (iCJSideBarListener != null) {
            iCJSideBarListener.onViewCreated(LJJIFFI(), new ICJSideBarListener.IActionListener() { // from class: com.ss.android.ugc.aweme.cjpay.hostimpl.ccm.ProfileSideBarCcmComponent$onViewCreated$1
                @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.ICJSideBarListener.IActionListener
                public final ICJSideBarListener.DotTipsState getCurrentDotTipsState() {
                    AbstractC829770Wa4 abstractC829770Wa4LJIILJJIL = this.LIZ.p.LJIILJJIL();
                    if (Intrinsics.areEqual(abstractC829770Wa4LJIILJJIL, C829780Wa5.LIZ)) {
                        return ICJSideBarListener.DotTipsState.NONE;
                    }
                    if (Intrinsics.areEqual(abstractC829770Wa4LJIILJJIL, C829790Wa6.LIZ)) {
                        return ICJSideBarListener.DotTipsState.NUM_DOT;
                    }
                    if (Intrinsics.areEqual(abstractC829770Wa4LJIILJJIL, C829800Wa7.LIZ)) {
                        return ICJSideBarListener.DotTipsState.RED_DOT;
                    }
                    if (Intrinsics.areEqual(abstractC829770Wa4LJIILJJIL, C829810Wa8.LIZ)) {
                        return ICJSideBarListener.DotTipsState.TEXT_DOT;
                    }
                    throw new NoWhenBranchMatchedException();
                }

                @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.ICJSideBarListener.IActionListener
                public final void updateDotTip(boolean z) {
                    this.LIZ.LJJJLZIJ(z);
                }

                @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.ICJSideBarListener.IActionListener
                public final void updateSubTitle(String str) {
                    this.LIZ.LJJJZ(str);
                }
            });
        }
        HomeSideBarDataViewModel homeSideBarDataViewModelLIZJ = this.p.LIZJ();
        if (homeSideBarDataViewModelLIZJ != null) {
            homeSideBarDataViewModelLIZJ.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 14));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileSideBarCcmComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        super.LJJJLL(interfaceC828980WXd, c0xf7);
        ICJSideBarListener iCJSideBarListener = this.q;
        if (iCJSideBarListener != null) {
            iCJSideBarListener.onClick();
        }
    }
}
