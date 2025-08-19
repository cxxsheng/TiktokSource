package com.ss.android.ugc.aweme.fund.redpacket.panel;

import X.C0MRZ;
import X.C1751630vZe;
import X.C1AYC;
import X.C1AYN;
import X.C2184571AUy;
import X.C23435090c;
import X.InterfaceC2268308nu;
import Y.ACListenerS16S0200000_2;
import android.content.res.Resources;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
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
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.panel.SpringRedPacketAudioOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.spring.widget.AudioRecordLayout;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class SpringRedPacketAudioOpenPanel extends BaseOpenPanel implements RedPacketInterface, InterfaceC2268308nu {
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10286J;
    public final Lazy K;
    public final Lazy L;
    public long M;
    public RedPacketOpenCallback N;

    /* renamed from: O, reason: collision with root package name */
    public long f10287O;
    public long P;
    public final int Q;
    public final Lazy R;

    @Override // com.bytedance.im.core.client.callback.RedPacketInterface
    public final void onProcess() {
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final int LJJIII() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJJJIZL() {
        super.LJJJJIZL();
        LJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel, X.AbstractC2184481AUp
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        ((CountDownTimer) this.R.getValue()).cancel();
    }

    public final View LJJJJJL() {
        return (View) this.E.getValue();
    }

    @Override // X.InterfaceC2268308nu
    public final void LJ() {
        ((View) this.D.getValue()).setVisibility(8);
        ((View) this.F.getValue()).setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJIJJ() {
        long msgId;
        RedPacketOpenCallback redPacketOpenCallback = this.N;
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

    public final void LJJJJL() {
        String subTitleTips;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        LJJJJLI();
        DuxTextView duxTextViewLJJIIJ = LJJIIJ();
        RedPacketInfoResponse value = LJJIIZI().sl1().getValue();
        if (value != null && (redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null) {
            subTitleTips = redPacketInfoLJJLIIIJLLLLLLLZ.getSubTitleTips();
        } else {
            subTitleTips = null;
        }
        duxTextViewLJJIIJ.setText(subTitleTips);
        ((CountDownTimer) this.R.getValue()).cancel();
        LJIIIZ().setVisibility(0);
    }

    @Override // X.InterfaceC2268308nu
    public final void onRecordStart() {
        this.M = 0L;
        ((View) this.D.getValue()).setVisibility(0);
        ((View) this.F.getValue()).setVisibility(8);
        C1AYN.LJIJI("click_chat_audio_bar", LJJIIZI().pl1(0, 0), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "redpacket")));
        LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJIL() {
        Long lValueOf;
        long msgId;
        RedPacketOpenCallback redPacketOpenCallback = this.N;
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
        C0MRZ.LIZJ("SpringRedPacketAudioOpenPanel", StringBuilderCache.release(sb));
        super.LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJIJIL() {
        String openTitle;
        super.LJJIJIL();
        ((TextView) this.G.getValue()).getPaint().setFakeBoldText(true);
        RedPacketInfoResponse value = LJJIIZI().sl1().getValue();
        LJJI().setShadowLayer(16.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f0610d1));
        if (value != null) {
            DuxTextView duxTextViewLJJI = LJJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 8220);
            RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
            String subTitleTips = null;
            if (redPacketInfoLJJLIIIJLLLLLLLZ != null) {
                openTitle = redPacketInfoLJJLIIIJLLLLLLLZ.getOpenTitle();
            } else {
                openTitle = null;
            }
            sb.append(openTitle);
            sb.append((char) 8221);
            duxTextViewLJJI.setText(StringBuilderCache.release(sb));
            DuxTextView duxTextViewLJJIIJ = LJJIIJ();
            RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ2 = value.LJJLIIIJLLLLLLLZ();
            if (redPacketInfoLJJLIIIJLLLLLLLZ2 != null) {
                subTitleTips = redPacketInfoLJJLIIIJLLLLLLLZ2.getSubTitleTips();
            }
            duxTextViewLJJIIJ.setText(subTitleTips);
        }
        new AudioRecordLayout(this.b, this);
        LJJIJIIJI(C23435090c.LIZJ(R.string.__res_0x7f114763));
        LJJJJJL().setVisibility(0);
        LJJIFFI().setVisibility(8);
        LJJJJLI();
        View viewLJJIFFI = LJJIFFI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIFFI, new ACListenerS16S0200000_2(viewLJJIFFI, this, 583));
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
        long msgId = 0;
        Long lValueOf = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imOpenCallback: success, ");
            sb.append(LJJIIZI().ll1());
            sb.append(", ");
            Message message = LJJIIZI().e.LIZLLL;
            if (message != null) {
                lValueOf = Long.valueOf(message.getMsgId());
            }
            sb.append(lValueOf);
            C0MRZ.LIZJ("SpringRedPacketAudioOpenPanel", StringBuilderCache.release(sb));
            RedPacketOpenCallback redPacketOpenCallback = this.N;
            if (redPacketOpenCallback != null) {
                String strLl1 = LJJIIZI().ll1();
                Message message2 = LJJIIZI().e.LIZLLL;
                if (message2 != null) {
                    msgId = message2.getMsgId();
                }
                redPacketOpenCallback.openResult(1, strLl1, String.valueOf(msgId));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("imOpenCallback: fail, ");
            sb2.append(LJJIIZI().ll1());
            sb2.append(", ");
            Message message3 = LJJIIZI().e.LIZLLL;
            if (message3 != null) {
                lValueOf = Long.valueOf(message3.getMsgId());
            }
            sb2.append(lValueOf);
            C0MRZ.LIZJ("SpringRedPacketAudioOpenPanel", StringBuilderCache.release(sb2));
            RedPacketOpenCallback redPacketOpenCallback2 = this.N;
            if (redPacketOpenCallback2 != null) {
                String strLl12 = LJJIIZI().ll1();
                Message message4 = LJJIIZI().e.LIZLLL;
                if (message4 != null) {
                    msgId = message4.getMsgId();
                }
                redPacketOpenCallback2.openResult(2, strLl12, String.valueOf(msgId));
            }
        }
        super.LJJIZ();
    }

    public final void LJJJJLI() {
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        RedPacketInfoResponse value = LJJIIZI().sl1().getValue();
        if (value != null && (redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null) {
            redPacketInfoLJJLIIIJLLLLLLLZ.getOpenMode();
        }
        if (LJJJJJL().getVisibility() == 0) {
            ((View) this.F.getValue()).setVisibility(0);
            LJJJJJL().setEnabled(true);
            ((View) this.H.getValue()).setEnabled(true);
            LJJJJJL().setBackgroundResource(0);
            LJJIFFI().setVisibility(8);
        } else {
            LJJJJJL().setVisibility(8);
            LJIJJLI();
            ((ImageView) this.f10286J.getValue()).setVisibility(0);
            LJJIFFI().setEnabled(true);
        }
        ((ImageView) this.K.getValue()).setVisibility(8);
        C2184571AUy.LJIIL((View) this.K.getValue());
        ((ImageView) this.L.getValue()).setVisibility(8);
        C2184571AUy.LJIIL((View) this.L.getValue());
    }

    public final void LJJJJLL() {
        if (LJJJJJL().getVisibility() == 0) {
            if (((View) this.K.getValue()).getAnimation() != null) {
                return;
            }
            ((View) this.F.getValue()).setVisibility(8);
            LJJJJJL().setEnabled(false);
            ((View) this.H.getValue()).setEnabled(false);
            LJJJJJL().setBackgroundResource(R.drawable.__res_0x7f082863);
            ImageView imageView = (ImageView) this.K.getValue();
            imageView.setImageResource(R.drawable.im_red_packet_open_btn_loading);
            imageView.setVisibility(0);
            C2184571AUy.LJIIL(imageView);
            imageView.startAnimation(C2184571AUy.LJIIIZ());
            LJJIIJ().setText(C23435090c.LIZJ(R.string.__res_0x7f114a83));
            return;
        }
        if (LJJIFFI().getVisibility() != 0 || ((View) this.L.getValue()).getAnimation() != null) {
            return;
        }
        LJIJJLI();
        ((ImageView) this.f10286J.getValue()).setVisibility(8);
        LJJIFFI().setEnabled(false);
        ImageView imageView2 = (ImageView) this.L.getValue();
        imageView2.setImageResource(R.drawable.im_red_packet_open_btn_loading);
        imageView2.setVisibility(0);
        C2184571AUy.LJIIL(imageView2);
        imageView2.startAnimation(C2184571AUy.LJIIIZ());
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJJJJ(String str) throws Resources.NotFoundException {
        super.LJJJJJ(str);
        LJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel
    public final void LJJJJ(boolean z) {
        Boolean value = LJJIIZI().vl1().getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacket: isOpening=");
        sb.append(value);
        C0MRZ.LIZJ("SpringRedPacketAudioOpenPanel", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            return;
        }
        LJJJJLL();
        RedPacketOpenViewModel.wl1(LJJIIZI(), z, this.M, null, 4);
    }

    @Override // X.InterfaceC2268308nu
    public final void LIZLLL(C1751630vZe c1751630vZe) {
        File file;
        String absolutePath;
        File file2;
        String absolutePath2;
        long jLongValue;
        ((View) this.D.getValue()).setVisibility(8);
        boolean z = false;
        if (c1751630vZe != null && (file2 = c1751630vZe.LIZ) != null && (absolutePath2 = file2.getAbsolutePath()) != null && absolutePath2.length() != 0) {
            LJJJJLL();
            LJIIIZ().setVisibility(8);
            CountDownTimer countDownTimer = (CountDownTimer) this.R.getValue();
            if (countDownTimer != null) {
                CallbackContextCarrier.captureAndSet(countDownTimer);
            }
            countDownTimer.start();
            Long l = c1751630vZe.LIZIZ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            this.f10287O = jLongValue;
            this.P = System.currentTimeMillis();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecordSuccess: ");
        if (c1751630vZe == null || (file = c1751630vZe.LIZ) == null || (absolutePath = file.getAbsolutePath()) == null || absolutePath.length() == 0) {
            z = true;
        }
        sb.append(z);
        C0MRZ.LIZJ("SpringRedPacketAudioOpenPanel", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.client.callback.RedPacketInterface
    public final void onError(final String str, final int i) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1AYP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean z;
                String str2 = str;
                SpringRedPacketAudioOpenPanel springRedPacketAudioOpenPanel = this;
                int i2 = i;
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    Intrinsics.checkNotNull(str2);
                    DuxToast.showText(springRedPacketAudioOpenPanel.a, str2);
                    C1AYN.LJIJJ("redpacket_audio_toast_show", springRedPacketAudioOpenPanel.LJJIIZI().pl1(0, 0), MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, str2), TuplesKt.to("error_code", Integer.valueOf(i2))));
                }
                SpringRedPacketAudioOpenPanel springRedPacketAudioOpenPanel2 = this;
                springRedPacketAudioOpenPanel2.M = 0L;
                springRedPacketAudioOpenPanel2.LJJJJL();
                C1AYN.LJIJJ("redpacket_audio_recognition", this.LJJIIZI().pl1(0, 0), MapsKt__MapsKt.mapOf(TuplesKt.to("cost_duration", Long.valueOf(System.currentTimeMillis() - this.P)), TuplesKt.to("audio_duration", Long.valueOf(this.f10287O)), TuplesKt.to("is_success", 0L)));
            }
        });
    }

    @Override // X.InterfaceC2268308nu
    public final void LIZ(int i, String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((View) this.D.getValue()).setVisibility(8);
        ((View) this.F.getValue()).setVisibility(0);
        if (errorMsg.length() > 0) {
            C1AYN.LJIJJ("redpacket_audio_toast_show", LJJIIZI().pl1(0, 0), MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, errorMsg), TuplesKt.to("error_code", Integer.valueOf(i))));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode: ");
        sb.append(i);
        sb.append(", errorMsg: ");
        sb.append(errorMsg);
        C0MRZ.LIZJ("SpringRedPacketAudioOpenPanel", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.client.callback.RedPacketInterface
    public final void onSuccess(final Long l, final RedPacketOpenCallback redPacketOpenCallback, ImRedPacketOpenMobBuilder imRedPacketOpenMobBuilder) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1AYU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                long jLongValue;
                SpringRedPacketAudioOpenPanel springRedPacketAudioOpenPanel = this.a;
                Long l2 = l;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                springRedPacketAudioOpenPanel.M = jLongValue;
                SpringRedPacketAudioOpenPanel springRedPacketAudioOpenPanel2 = this.a;
                springRedPacketAudioOpenPanel2.N = redPacketOpenCallback;
                springRedPacketAudioOpenPanel2.LJJJJ(false);
                C1AYN.LJIJJ("redpacket_audio_recognition", this.a.LJJIIZI().pl1(0, 0), MapsKt__MapsKt.mapOf(TuplesKt.to("cost_duration", Long.valueOf(System.currentTimeMillis() - this.a.P)), TuplesKt.to("audio_duration", Long.valueOf(this.a.f10287O)), TuplesKt.to("is_success", 1L)));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpringRedPacketAudioOpenPanel(RedPacketReceiveActivity ctx, ViewGroup container, C1AYC panelHost) {
        super(ctx, container, panelHost);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(panelHost, "panelHost");
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 564));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 556));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 563));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 562));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 561));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 558));
        this.f10286J = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 559));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 557));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 560));
        this.Q = R.layout.__res_0x7f0d1b28;
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 565));
    }
}
