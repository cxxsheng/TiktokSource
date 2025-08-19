package com.ss.android.ugc.aweme.fund.redpacket.panel;

import X.C0MRZ;
import X.C1AYC;
import X.C1AYX;
import X.C2184571AUy;
import Y.ACListenerS16S0200000_2;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.client.callback.RedPacketSuccessEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class RedPacketNormalOpenPanel extends BaseOpenPanel {
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final int H;

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final int LJJIII() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJIJ() {
        super.LJJIJ();
        View viewLJJIFFI = LJJIFFI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIFFI, new ACListenerS16S0200000_2(viewLJJIFFI, this, 580));
        View view = (View) this.F.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 581));
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJJIL() {
        Integer numValueOf;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        super.LJJJIL();
        C1AYX c1ayx = RedPacketType.Companion;
        RedPacketInfoResponse value = LJJIIZI().sl1().getValue();
        if (value != null && (redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null) {
            numValueOf = Integer.valueOf(redPacketInfoLJJLIIIJLLLLLLLZ.getRedPacketType());
        } else {
            numValueOf = null;
        }
        c1ayx.getClass();
        if (C1AYX.LJFF(numValueOf)) {
            EventBusWrapper.post(new RedPacketSuccessEvent("open"));
        }
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJJJIZL() {
        String subTitleTips;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        super.LJJJJIZL();
        LJJJJJL();
        DuxTextView duxTextViewLJJIIJ = LJJIIJ();
        RedPacketInfoResponse value = LJJIIZI().sl1().getValue();
        if (value != null && (redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null) {
            subTitleTips = redPacketInfoLJJLIIIJLLLLLLLZ.getSubTitleTips();
        } else {
            subTitleTips = null;
        }
        duxTextViewLJJIIJ.setText(subTitleTips);
    }

    public final void LJJJJJL() {
        LJIJJLI();
        ((ImageView) this.D.getValue()).setVisibility(0);
        C2184571AUy.LJIIL((View) this.E.getValue());
        ((ImageView) this.E.getValue()).setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0260  */
    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIJIL() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketNormalOpenPanel.LJJIJIL():void");
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public void LJJJJJ(String str) throws Resources.NotFoundException {
        super.LJJJJJ(str);
        LJJIFFI().setVisibility(8);
        LJJIIJ().setVisibility(8);
        C2184571AUy.LJIIL((View) this.E.getValue());
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJJJ(boolean z) {
        RedPacketCoverInfo redPacketCoverInfoLJJLIIIJLJLI;
        Boolean value = LJJIIZI().vl1().getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacket: isOpening=");
        sb.append(value);
        C0MRZ.LIZJ("BaseSpringOpenPanel", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            return;
        }
        LJJIFFI().setEnabled(false);
        ((ImageView) this.D.getValue()).setVisibility(8);
        ImageView imageView = (ImageView) this.E.getValue();
        imageView.setImageDrawable(ContextCompat.getDrawable(this.a, R.drawable.im_red_packet_open_btn_loading));
        imageView.setVisibility(0);
        C2184571AUy.LJIIL(imageView);
        imageView.startAnimation(C2184571AUy.LJIIIZ());
        RedPacketOpenViewModel redPacketOpenViewModelLJJIIZI = LJJIIZI();
        RedPacketCoverManageResponse value2 = ((RedPacketCoverManageViewModel) this.y.getValue()).Yk1().getValue();
        if (value2 != null) {
            redPacketCoverInfoLJJLIIIJLJLI = value2.LJJLIIIJLJLI();
        } else {
            redPacketCoverInfoLJJLIIIJLJLI = null;
        }
        RedPacketOpenViewModel.wl1(redPacketOpenViewModelLJJIIZI, z, 0L, redPacketCoverInfoLJJLIIIJLJLI, 2);
        LJJIJL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketNormalOpenPanel(RedPacketReceiveActivity ctx, ViewGroup container, C1AYC panelHost) {
        super(ctx, container, panelHost);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(panelHost, "panelHost");
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 533));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 534));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 535));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 536));
        this.H = R.layout.__res_0x7f0d1b2a;
    }
}
