package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import X.C08VK;
import X.C08W9;
import X.C1717290ugG;
import X.C2171008Vt;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class UploadReadSendStatusUI extends BasicReadSendStatusUI {
    public static final /* synthetic */ int k = 0;
    public ImImageView i;
    public CircleProgressView j;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LJFF(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y04);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nh__res_0x7f0a5ac6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        CircleProgressView circleProgressView = (CircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.j = circleProgressView;
        ImImageView imImageView = null;
        if (circleProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendingProgressView");
            circleProgressView = null;
        }
        ImImageView imImageView2 = this.i;
        if (imImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            imImageView2 = null;
        }
        circleProgressView.setProgressColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imImageView2.getContext(), R.color.__res_0x7f0600f3));
        CircleProgressView circleProgressView2 = this.j;
        if (circleProgressView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendingProgressView");
            circleProgressView2 = null;
        }
        ImImageView imImageView3 = this.i;
        if (imImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            imImageView = imImageView3;
        }
        circleProgressView2.setHintProgressColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imImageView.getContext(), R.color.BGInput));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadReadSendStatusUI(C08VK sendStatusInitializer, C2171008Vt context) {
        super(sendStatusInitializer, context);
        Intrinsics.checkNotNullParameter(sendStatusInitializer, "sendStatusInitializer");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LIZJ(Message msg, C1717290ugG statusUIState) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(statusUIState, "statusUIState");
        int i = C08W9.LIZ[statusUIState.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (this.e) {
                        ImImageView imImageView = this.i;
                        CircleProgressView circleProgressView = null;
                        if (imImageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("statusView");
                            imImageView = null;
                        }
                        imImageView.setVisibility(8);
                        CircleProgressView circleProgressView2 = this.j;
                        if (circleProgressView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sendingProgressView");
                        } else {
                            circleProgressView = circleProgressView2;
                        }
                        circleProgressView.setVisibility(8);
                        return;
                    }
                    return;
                }
                LIZIZ(new ALambdaS835S0100000_4(this, 327));
                return;
            }
            LIZIZ(new ALambdaS835S0100000_4(this, 326));
            return;
        }
        LIZIZ(new ALambdaS529S0200000_4(statusUIState, this, 70));
    }
}
