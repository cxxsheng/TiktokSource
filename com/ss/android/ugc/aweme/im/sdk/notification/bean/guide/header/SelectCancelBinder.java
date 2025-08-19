package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header;

import X.C0MYV;
import X.C15FB;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentHeaderView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.SimplePairImageView;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SelectCancelBinder extends AbsPushGuideHeaderBinder {
    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder
    public final void LJFF(int i) {
        SimplePairImageView simplePairImageViewLIZJ = LIZJ();
        if (simplePairImageViewLIZJ != null) {
            simplePairImageViewLIZJ.LIZ(CommonBinderKt.LIZJ);
        }
        SmartImageView smartImageViewLIZIZ = LIZIZ();
        if (smartImageViewLIZIZ != null) {
            int iLJIIIIZZ = DuxUnitExtensionKt.LJIIIIZZ(10);
            smartImageViewLIZIZ.setPadding(iLJIIIIZZ, iLJIIIIZZ, iLJIIIIZZ, iLJIIIIZZ);
        }
        SmartImageView smartImageViewLIZIZ2 = LIZIZ();
        if (smartImageViewLIZIZ2 != null) {
            smartImageViewLIZIZ2.setBackgroundResource(R.drawable.im_notice_guide_circle_btn_bg);
        }
        SmartImageView smartImageViewLIZIZ3 = LIZIZ();
        if (smartImageViewLIZIZ3 != null) {
            C0MYV.LIZ(R.drawable.__res_0x7f082b37, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), smartImageViewLIZIZ3);
        }
        DmtTextView dmtTextViewLJ = LJ();
        if (dmtTextViewLJ != null) {
            dmtTextViewLJ.setText("");
            C0MYV.LIZJ(dmtTextViewLJ, AFLambdaS387S0000000_29.get$arr$(101));
            dmtTextViewLJ.setBackgroundResource(R.drawable.im_notice_guide_text_bg);
        }
        DmtTextView dmtTextViewLIZLLL = LIZLLL();
        if (dmtTextViewLIZLLL != null) {
            dmtTextViewLIZLLL.setText("");
            C0MYV.LIZJ(dmtTextViewLIZLLL, AFLambdaS387S0000000_29.get$arr$(102));
            dmtTextViewLIZLLL.setBackgroundResource(R.drawable.im_notice_guide_text_bg);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectCancelBinder(PushGuideDialogFragmentHeaderView contentView, C15FB context) {
        super(contentView, context);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
