package com.ss.android.ugc.aweme.fund.redpacket.panel;

import X.C05I2;
import X.C0MRZ;
import X.C0MS0;
import X.C1734090v7M;
import X.C1AV7;
import X.C1AYC;
import X.C1AYN;
import X.C1AYO;
import X.C21594819Wl;
import X.C2185271AXq;
import X.C2185381AYb;
import X.C23435090c;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS182S0100000_46;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.model.CommonInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.ContentInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSpecialCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS0S1130000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class SpecialCoverOpenPanel extends C1AV7 {
    public final C1AYC q;
    public final ProgressBar r;
    public final RedPacketReceiveActivity.PanelType s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10285t;
    public boolean u;
    public boolean v;

    @Override // X.C1AV7
    public final void LJJI() {
    }

    @Override // X.C1AV7, X.AbstractC2184481AUp
    public final RedPacketReceiveActivity.PanelType LJIIJJI() {
        return this.s;
    }

    @Override // X.C1AV7, X.C14VC
    public final void LJI() {
        this.r.setVisibility(8);
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILIIL() {
        if (this.v) {
            RedPacketUtils.LJIIL();
        }
    }

    public final RedPacketOpenViewModel LJJIFFI() {
        return (RedPacketOpenViewModel) this.f10285t.getValue();
    }

    @Override // X.C1AV7
    public final void LJIJJLI() {
        LJJIFFI().tl1().observe(this.a, new AObjectS182S0100000_46(this, 132));
        ((LiveData) LJJIFFI().i.getValue()).observe(this.a, new AObjectS182S0100000_46(this, 133));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS42S0100000_4(this, 301));
        LinearLayout linearLayout = this.j;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(linearLayout, this, 582));
    }

    @Override // X.C1AV7
    public final void LJIL(ContentInfo contentInfo) throws Resources.NotFoundException {
        String strLIZJ;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        RedPacketInfoResponse value = LJJIFFI().sl1().getValue();
        if (value == null || (redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) == null || (strLIZJ = redPacketInfoLJJLIIIJLLLLLLLZ.getTitle()) == null) {
            strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114820);
        }
        this.i.LJIJJ(this.n, Integer.valueOf(contentInfo.getFontColor()), strLIZJ);
    }

    public final void LJJIIJ(String str) {
        String string = str;
        this.u = true;
        this.r.setVisibility(8);
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        FragmentActivity fragmentActivity = this.a;
        if (string == null || string.length() == 0) {
            string = this.a.getResources().getString(R.string.__res_0x7f1147e7);
        }
        DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivity, string, null, null, 0, false, null, false, 252, null);
        LJJII("chat_redpacket_window_show", "failed");
    }

    @Override // X.C1AV7, X.AbstractC2184481AUp
    public final void LJIIL(C2185381AYb params) {
        String coverId;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZJ != null && this.b != null) {
            RedPacketOpenViewModel redPacketOpenViewModelLJJIFFI = LJJIFFI();
            RedPacketInfoResponse redPacketInfoResponse = params.LIZJ;
            Intrinsics.checkNotNull(redPacketInfoResponse);
            redPacketOpenViewModelLJJIFFI.ul1(redPacketInfoResponse, params);
            RedPacketInfoResponse redPacketInfoResponse2 = params.LIZJ;
            Intrinsics.checkNotNull(redPacketInfoResponse2);
            RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse2.LJJLIIIJLLLLLLLZ();
            if (redPacketInfoLJJLIIIJLLLLLLLZ == null || (coverId = redPacketInfoLJJLIIIJLLLLLLLZ.getCoverId()) == null) {
                coverId = "";
            }
            this.p = coverId;
            super.LJIIL(params);
            LJJII("chat_redpacket_window_show", "unopened");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open fail: ");
        sb.append(params);
        C0MRZ.LIZIZ("SpecialCoverOpenPanel", StringBuilderCache.release(sb));
        this.a.finish();
    }

    public final void LJJIII(boolean z) {
        Boolean value = LJJIFFI().vl1().getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacket: isOpening=");
        sb.append(value);
        C0MRZ.LIZJ("SpecialCoverOpenPanel", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            return;
        }
        this.r.setVisibility(0);
        Integer numValueOf = null;
        RedPacketOpenViewModel.wl1(LJJIFFI(), z, 0L, null, 6);
        RedPacketInfoResponse value2 = LJJIFFI().sl1().getValue();
        C1AYO c1ayoPl1 = LJJIFFI().pl1(0, 0);
        Pair[] pairArr = new Pair[3];
        String bizMsg = null;
        if (value2 != null) {
            numValueOf = Integer.valueOf(value2.LJJLIIIJLJLI());
        }
        pairArr[0] = TuplesKt.to("error_code", String.valueOf(numValueOf));
        if (value2 != null) {
            bizMsg = value2.getBizMsg();
        }
        pairArr[1] = TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, String.valueOf(bizMsg));
        pairArr[2] = TuplesKt.to("status", "unopened");
        C1AYN.LJIJI("chat_redpacket_window_openbutton_click", c1ayoPl1, MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // X.C1AV7
    public final void LJJ(CommonInfo commonInfo) throws Resources.NotFoundException {
        C2185271AXq c2185271AXqLJJLIIJ;
        String strLIZJ;
        RedPacketInfoResponse value = LJJIFFI().sl1().getValue();
        RedPacketInfoResponse value2 = LJJIFFI().sl1().getValue();
        String strLIZ = null;
        if (value2 != null) {
            c2185271AXqLJJLIIJ = value2.LJJLIIJ();
        } else {
            c2185271AXqLJJLIIJ = null;
        }
        if (value != null && value.isValid()) {
            AvatarImageView avatarImageView = this.g;
            C2185271AXq c2185271AXqLJJLIIJ2 = value.LJJLIIJ();
            if (c2185271AXqLJJLIIJ2 != null) {
                strLIZ = c2185271AXqLJJLIIJ2.LIZ();
            }
            ImFrescoHelper.LIZIZ(avatarImageView, strLIZ, "ImFrescoHelper.bindAvatar0");
            Object[] objArr = new Object[1];
            if (c2185271AXqLJJLIIJ != null) {
                strLIZJ = C1734090v7M.LIZ(c2185271AXqLJJLIIJ.LIZJ(), c2185271AXqLJJLIIJ.LIZIZ(), LJJIFFI().kl1());
            } else {
                strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f1147d3);
            }
            objArr[0] = strLIZJ;
            String strLIZLLL = C23435090c.LIZLLL(R.string.__res_0x7f1147d4, objArr);
            String strLIZJ2 = C23435090c.LIZJ(R.string.__res_0x7f114815);
            Intrinsics.checkNotNull((RedPacketSpecialCoverConfig) this.o.getValue());
            int iRoundToInt = (((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - commonInfo.getLeftMargin()) - commonInfo.getRightMargin()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, commonInfo.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iMeasureText = (int) (this.h.getPaint().measureText(strLIZJ2) + 0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(C0MS0.LIZIZ(strLIZLLL));
            DuxTextView duxTextView = this.h;
            C05I2.LIZ(duxTextView, commonInfo.getFontSize());
            duxTextView.setTextColor(commonInfo.getFontColor());
            TextPaint paint = this.h.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            duxTextView.setText(C21594819Wl.LIZIZ(spannableStringBuilder, paint, iRoundToInt - 5, 1, strLIZJ2.length(), iMeasureText));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshByData invalid: ");
        sb.append(value);
        C0MRZ.LIZIZ("SpecialCoverOpenPanel", StringBuilderCache.release(sb));
    }

    public final void LJJII(String str, String str2) {
        C1AYN.LJIJI(str, LJJIFFI().pl1(0, 0), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", str2)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialCoverOpenPanel(RedPacketReceiveActivity ctx, ViewGroup container, C1AYC panelHost) {
        super(container, ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(panelHost, "panelHost");
        this.q = panelHost;
        this.r = (ProgressBar) LJIJJ(R.id.cka);
        this.s = RedPacketReceiveActivity.PanelType.SPECIAL_OPEN;
        this.f10285t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 554));
    }

    @Override // X.C1AV7, X.C14VC
    public final void LJFF(String str, boolean z, boolean z2, boolean z3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRedPacketVerifyEnd: ");
        sb.append(str);
        C0MRZ.LIZJ("SpecialCoverOpenPanel", StringBuilderCache.release(sb));
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS0S1130000_46(str, z, z3, this, z2, 1));
    }
}
