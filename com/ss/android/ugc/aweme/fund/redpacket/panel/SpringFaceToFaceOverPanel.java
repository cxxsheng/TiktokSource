package com.ss.android.ugc.aweme.fund.redpacket.panel;

import X.C0MRZ;
import X.C1748690vUu;
import X.C1AYC;
import X.C2185271AXq;
import X.C568800MCl;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class SpringFaceToFaceOverPanel extends RedPacketOverDuePanel {
    public final RedPacketReceiveActivity.PanelType x;
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketOverDuePanel, X.AbstractC2184481AUp
    public final RedPacketReceiveActivity.PanelType LJIIJJI() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketOverDuePanel
    public final void LJJIII() {
        super.LJJIII();
        ((View) this.g.getValue()).setVisibility(8);
        ViewGroup.LayoutParams layoutParams = LJIJJLI().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIJJLI(), layoutParams2);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketOverDuePanel
    public final void LJJIIZ(RedPacketInfo redPacketInfo, C2185271AXq userInfo) {
        int i;
        Intrinsics.checkNotNullParameter(redPacketInfo, "redPacketInfo");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        DuxTextView duxTextViewLJIJJLI = LJIJJLI();
        if (redPacketInfo.getCurUserReceivedAmount() > 0) {
            i = R.string.__res_0x7f1147f0;
        } else if (redPacketInfo.isAllReceived()) {
            i = R.string.__res_0x7f1147ef;
        } else {
            if (!redPacketInfo.isOverDue()) {
                C0MRZ.LIZIZ("SpringFaceToFaceOpenPanel", "Illegal state when open over-due panel");
            }
            i = R.string.__res_0x7f1147ee;
        }
        duxTextViewLJIJJLI.setText(i);
        LJIJJLI().setVisibility(0);
        String strLIZJ = userInfo.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        if (!C568800MCl.LJIIIIZZ(strLIZJ) && redPacketInfo.getCurUserReceivedAmount() <= 0 && redPacketInfo.isOverDue()) {
            LJIL().setVisibility(8);
            if (C1748690vUu.LIZ(redPacketInfo.getSubTitleTips())) {
                ((TextView) this.y.getValue()).setText(redPacketInfo.getSubTitleTips());
                ((View) this.y.getValue()).setVisibility(0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpringFaceToFaceOverPanel(RedPacketReceiveActivity ctx, ViewGroup container, C1AYC panelHost) {
        super(ctx, container, panelHost);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(panelHost, "panelHost");
        this.x = RedPacketReceiveActivity.PanelType.FACE_TO_FACE_OVER;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 555));
    }
}
