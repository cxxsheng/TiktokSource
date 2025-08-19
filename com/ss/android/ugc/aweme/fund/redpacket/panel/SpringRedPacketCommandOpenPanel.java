package com.ss.android.ugc.aweme.fund.redpacket.panel;

import X.C0MRZ;
import X.C1AYC;
import X.C2184571AUy;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.client.callback.ImRedPacketOpenMobBuilder;
import com.bytedance.im.core.client.callback.RedPacketInterface;
import com.bytedance.im.core.client.callback.RedPacketOpenCallback;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketOpenStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenMode;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.panel.SpringRedPacketCommandOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class SpringRedPacketCommandOpenPanel extends BaseOpenPanel implements RedPacketInterface {
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public long H;
    public RedPacketOpenCallback I;

    /* renamed from: J, reason: collision with root package name */
    public long f10288J;
    public final int K;

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final int LJJIII() {
        return this.K;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJJJIZL() {
        super.LJJJJIZL();
        LJJJJJL();
    }

    @Override // com.bytedance.im.core.client.callback.RedPacketInterface
    public final void onProcess() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1AXk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJJJLI();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJIJJ() {
        long msgId;
        RedPacketOpenCallback redPacketOpenCallback = this.I;
        if (redPacketOpenCallback != null) {
            String strLl1 = LJJIIZI().ll1();
            Message message = LJJIIZI().e.LIZLLL;
            if (message != null) {
                msgId = message.getMsgId();
            } else {
                msgId = 0;
            }
            redPacketOpenCallback.openResult(3, strLl1, String.valueOf(msgId));
        }
    }

    public final void LJJJJJL() {
        String subTitleTips;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        LJJJJL();
        C2184571AUy.LJIIL((View) this.E.getValue());
        DuxTextView duxTextViewLJJIIJ = LJJIIJ();
        RedPacketInfoResponse value = LJJIIZI().sl1().getValue();
        if (value != null && (redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null) {
            subTitleTips = redPacketInfoLJJLIIIJLLLLLLLZ.getSubTitleTips();
        } else {
            subTitleTips = null;
        }
        duxTextViewLJJIIJ.setText(subTitleTips);
        LJIIIZ().setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJIL() {
        Long lValueOf;
        long msgId;
        RedPacketOpenCallback redPacketOpenCallback = this.I;
        if (redPacketOpenCallback != null) {
            String strLl1 = LJJIIZI().ll1();
            Message message = LJJIIZI().e.LIZLLL;
            if (message != null) {
                msgId = message.getMsgId();
            } else {
                msgId = 0;
            }
            redPacketOpenCallback.openResult(2, strLl1, String.valueOf(msgId));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("imOpenCallback: fail, ");
        sb.append(LJJIIZI().ll1());
        sb.append(", ");
        Message message2 = LJJIIZI().e.LIZLLL;
        if (message2 != null) {
            lValueOf = Long.valueOf(message2.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C0MRZ.LIZJ("SpringRedPacketCommandOpenPanel", StringBuilderCache.release(sb));
        super.LJJIL();
    }

    public final void LJJJJLI() {
        if (((View) this.E.getValue()).getAnimation() != null) {
            return;
        }
        LJIJJLI();
        ((View) this.D.getValue()).setVisibility(8);
        LJJIFFI().setEnabled(false);
        ImageView imageView = (ImageView) this.E.getValue();
        imageView.setImageResource(R.drawable.im_red_packet_open_btn_loading);
        imageView.setVisibility(0);
        C2184571AUy.LJIIL(imageView);
        imageView.startAnimation(C2184571AUy.LJIIIZ());
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJIZ() {
        boolean z;
        RedPacketOpenResponse value = LJJIIZI().tl1().getValue();
        if (value != null && value.LJJZZI() == RedPacketOpenStatus.SUCCESS.getValue()) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        long msgId = 0;
        if (z) {
            RedPacketOpenCallback redPacketOpenCallback = this.I;
            if (redPacketOpenCallback != null) {
                String strLl1 = LJJIIZI().ll1();
                Message message = LJJIIZI().e.LIZLLL;
                if (message != null) {
                    msgId = message.getMsgId();
                }
                redPacketOpenCallback.openResult(1, strLl1, String.valueOf(msgId));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imOpenCallback: success, ");
            sb.append(LJJIIZI().ll1());
            sb.append(", ");
            Message message2 = LJJIIZI().e.LIZLLL;
            if (message2 != null) {
                lValueOf = Long.valueOf(message2.getMsgId());
            }
            sb.append(lValueOf);
            C0MRZ.LIZJ("SpringRedPacketCommandOpenPanel", StringBuilderCache.release(sb));
        } else {
            RedPacketOpenCallback redPacketOpenCallback2 = this.I;
            if (redPacketOpenCallback2 != null) {
                String strLl12 = LJJIIZI().ll1();
                Message message3 = LJJIIZI().e.LIZLLL;
                if (message3 != null) {
                    msgId = message3.getMsgId();
                }
                redPacketOpenCallback2.openResult(2, strLl12, String.valueOf(msgId));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("imOpenCallback: fail, ");
            sb2.append(LJJIIZI().ll1());
            sb2.append(", ");
            Message message4 = LJJIIZI().e.LIZLLL;
            if (message4 != null) {
                lValueOf = Long.valueOf(message4.getMsgId());
            }
            sb2.append(lValueOf);
            C0MRZ.LIZJ("SpringRedPacketCommandOpenPanel", StringBuilderCache.release(sb2));
        }
        super.LJJIZ();
    }

    public final void LJJJJL() {
        String openMode;
        int i;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ2;
        RedPacketInfoResponse value = LJJIIZI().sl1().getValue();
        if (value != null && (redPacketInfoLJJLIIIJLLLLLLLZ2 = value.LJJLIIIJLLLLLLLZ()) != null) {
            redPacketInfoLJJLIIIJLLLLLLLZ2.getOpenMode();
        }
        View view = (View) this.D.getValue();
        RedPacketInfoResponse value2 = LJJIIZI().sl1().getValue();
        if (value2 != null && (redPacketInfoLJJLIIIJLLLLLLLZ = value2.LJJLIIIJLLLLLLLZ()) != null) {
            openMode = redPacketInfoLJJLIIIJLLLLLLLZ.getOpenMode();
        } else {
            openMode = null;
        }
        if (Intrinsics.areEqual(openMode, RedPacketOpenMode.WORD_COMMAND.getValue())) {
            i = R.drawable.im_red_packet_open_btn_word_command_spring;
        } else if (Intrinsics.areEqual(openMode, RedPacketOpenMode.PHOTO_COMMAND.getValue())) {
            i = R.drawable.__res_0x7f082871;
        } else {
            i = R.drawable.im_red_packet_open_btn_desc_spring;
        }
        view.setBackgroundResource(i);
        ((View) this.D.getValue()).setVisibility(0);
        LJIJJLI();
        LJJIFFI().setEnabled(true);
        ((ImageView) this.E.getValue()).setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0158  */
    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL() {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.panel.SpringRedPacketCommandOpenPanel.LJJIJIL():void");
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJJJJ(String str) throws Resources.NotFoundException {
        super.LJJJJJ(str);
        LJJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJJJ(boolean z) {
        Boolean value = LJJIIZI().vl1().getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacket: isOpening=");
        sb.append(value);
        C0MRZ.LIZJ("SpringRedPacketCommandOpenPanel", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            return;
        }
        LJJJJLI();
        RedPacketOpenViewModel.wl1(LJJIIZI(), z, this.H, null, 4);
    }

    @Override // com.bytedance.im.core.client.callback.RedPacketInterface
    public final void onError(final String str, final int i) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1AYQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean z;
                String str2 = str;
                SpringRedPacketCommandOpenPanel springRedPacketCommandOpenPanel = this;
                int i2 = i;
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    Intrinsics.checkNotNull(str2);
                    DuxToast.showText(springRedPacketCommandOpenPanel.a, str2);
                    C1AYN.LJIJJ("redpacket_photo_toast_show", springRedPacketCommandOpenPanel.LJJIIZI().pl1(0, 0), MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, str2), TuplesKt.to("error_code", Integer.valueOf(i2))));
                }
                SpringRedPacketCommandOpenPanel springRedPacketCommandOpenPanel2 = this;
                springRedPacketCommandOpenPanel2.H = 0L;
                springRedPacketCommandOpenPanel2.LJJJJJL();
                C1AYN.LJIJJ("redpacket_photo_take_task", this.LJJIIZI().pl1(0, 0), MapsKt__MapsKt.mapOf(TuplesKt.to("cost_duration", Long.valueOf(System.currentTimeMillis() - this.f10288J)), TuplesKt.to("is_success", 0L)));
            }
        });
    }

    @Override // com.bytedance.im.core.client.callback.RedPacketInterface
    public final void onSuccess(final Long l, final RedPacketOpenCallback redPacketOpenCallback, ImRedPacketOpenMobBuilder imRedPacketOpenMobBuilder) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1AYV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                long jLongValue;
                SpringRedPacketCommandOpenPanel springRedPacketCommandOpenPanel = this.a;
                Long l2 = l;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                springRedPacketCommandOpenPanel.H = jLongValue;
                SpringRedPacketCommandOpenPanel springRedPacketCommandOpenPanel2 = this.a;
                springRedPacketCommandOpenPanel2.I = redPacketOpenCallback;
                springRedPacketCommandOpenPanel2.LJJJJ(false);
                C1AYN.LJIJJ("redpacket_photo_take_task", this.a.LJJIIZI().pl1(0, 0), MapsKt__MapsKt.mapOf(TuplesKt.to("cost_duration", Long.valueOf(System.currentTimeMillis() - this.a.f10288J)), TuplesKt.to("is_success", 1L)));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpringRedPacketCommandOpenPanel(RedPacketReceiveActivity ctx, ViewGroup container, C1AYC panelHost) {
        super(ctx, container, panelHost);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(panelHost, "panelHost");
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 566));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 567));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 568));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 569));
        this.K = R.layout.__res_0x7f0d1b29;
    }
}
