package com.ss.android.ugc.aweme.profile.guide.flow;

import X.C05AE;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public abstract class AbsProfileGuideFillFlowSinglePageDialog extends AbsProfileGuideFillFlowDialog {
    public AutoRTLImageView closeView;
    public FlowDialogNextButton nextBtn;
    public FlowDialogPreviousButton previousBtn;
    public DmtStatusView statusView;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public abstract /* synthetic */ boolean canPass();

    public abstract void disableContentView();

    public abstract void enableContentView(boolean z);

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public abstract /* synthetic */ String getDialogTag();

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public abstract /* synthetic */ String getDialogType();

    public abstract String getTitleText();

    public abstract void onNextBtnClick();

    public final AutoRTLImageView getCloseView() {
        return this.closeView;
    }

    public final FlowDialogNextButton getNextBtn() {
        return this.nextBtn;
    }

    public final FlowDialogPreviousButton getPreviousBtn() {
        return this.previousBtn;
    }

    public final DmtStatusView getStatusView() {
        return this.statusView;
    }

    public final DmtTextView getTitleView() {
        return this.titleView;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public void retry() {
        onNextBtnClick();
    }

    public void onLoading() {
        FlowDialogPreviousButton flowDialogPreviousButton = this.previousBtn;
        if (flowDialogPreviousButton != null) {
            flowDialogPreviousButton.setEnable(false);
        }
        FlowDialogNextButton flowDialogNextButton = this.nextBtn;
        if (flowDialogNextButton != null) {
            flowDialogNextButton.setEnable(false);
        }
        disableContentView();
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    public final void setCloseView(AutoRTLImageView autoRTLImageView) {
        this.closeView = autoRTLImageView;
    }

    public final void setNextBtn(FlowDialogNextButton flowDialogNextButton) {
        this.nextBtn = flowDialogNextButton;
    }

    public final void setPreviousBtn(FlowDialogPreviousButton flowDialogPreviousButton) {
        this.previousBtn = flowDialogPreviousButton;
    }

    public final void setStatusView(DmtStatusView dmtStatusView) {
        this.statusView = dmtStatusView;
    }

    public final void setTitleView(DmtTextView dmtTextView) {
        this.titleView = dmtTextView;
    }

    private final void initClose(View view) {
        AutoRTLImageView autoRTLImageView = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f2h);
        this.closeView = autoRTLImageView;
        if (autoRTLImageView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, autoRTLImageView, new ALambdaS912S0100000_28(this, 335));
            C05AE.LIZ(autoRTLImageView, "关闭");
        }
    }

    private final void initStatusView(View view) {
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.statusView = dmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public void resetLoading(boolean z) {
        if (!z) {
            FlowDialogPreviousButton flowDialogPreviousButton = this.previousBtn;
            if (flowDialogPreviousButton != null) {
                flowDialogPreviousButton.setEnable(true);
            }
            FlowDialogNextButton flowDialogNextButton = this.nextBtn;
            if (flowDialogNextButton != null) {
                flowDialogNextButton.setEnable(true);
            }
        }
        enableContentView(z);
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
    }

    private final void initNextBtn(View view) {
        String str;
        FlowDialogNextButton flowDialogNextButton = (FlowDialogNextButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_k_res_0x7f0a7863);
        this.nextBtn = flowDialogNextButton;
        if (flowDialogNextButton != null) {
            if (isLast()) {
                str = "完成";
            } else {
                str = "继续";
            }
            flowDialogNextButton.setText(str);
            ViewExtensionFunctionsKt.onDebounceClick(500L, flowDialogNextButton, new ALambdaS912S0100000_28(this, 336));
            FlowDialogNextButton flowDialogNextButton2 = this.nextBtn;
            if (flowDialogNextButton2 != null) {
                flowDialogNextButton2.setEnable(canPass());
            }
        }
    }

    private final void initPreviousBtn(View view) {
        int i;
        FlowDialogPreviousButton flowDialogPreviousButton = (FlowDialogPreviousButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ul4);
        this.previousBtn = flowDialogPreviousButton;
        if (flowDialogPreviousButton != null) {
            if (isFirst()) {
                i = 8;
            } else {
                i = 0;
            }
            flowDialogPreviousButton.setVisibility(i);
            ViewExtensionFunctionsKt.onDebounceClick(500L, flowDialogPreviousButton, new ALambdaS912S0100000_28(this, 337));
        }
    }

    private final void initTitle(View view) {
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eny);
        String mDialogTitle = getMDialogTitle();
        DmtTextView dmtTextView = this.titleView;
        if (dmtTextView != null) {
            if (mDialogTitle == null || StringsKt__StringsKt.isBlank(mDialogTitle)) {
                mDialogTitle = getTitleText();
            }
            dmtTextView.setText(mDialogTitle);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initTitle(view);
        initClose(view);
        initPreviousBtn(view);
        initNextBtn(view);
        initStatusView(view);
    }
}
