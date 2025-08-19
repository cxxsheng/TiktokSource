package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1751100vYn;
import X.C1751110vYo;
import X.C1849320y7D;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class VoiceAndTextContentCellLogic extends AbsCellLogic<VoiceAndTextState, VoiceAndTextContentCellUI> {
    public final Lazy audioHelper$delegate;
    public final Function1<Boolean, Unit> notifyVisibleCallback;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final AudioContent voiceContent;
    public boolean voiceTextIsVisible;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    public final boolean getVoiceTextIsVisible() {
        return this.voiceTextIsVisible;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final C1751100vYn getAudioHelper() {
        return (C1751100vYn) this.audioHelper$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS918S0100000_34(this, 616));
    }

    public final int getLineColor() {
        if (getSplitData().LIZIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0600f2);
    }

    public final int getPauseIcon() {
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            if (getSplitData().LIZIZ()) {
                return R.drawable.im_audio_pause_icon_sender_new;
            }
            if (!C1865790yXm.LJIILJJIL()) {
                return R.drawable.im_audio_pause_icon_receive_new;
            }
            return R.drawable.im_audio_pause_icon_receive_black_opt;
        }
        if (getSplitData().LIZIZ()) {
            return R.drawable.im_audio_pause_icon_sender_opt;
        }
        if (!C1865790yXm.LJIILJJIL()) {
            return R.drawable.im_audio_pause_icon_opt;
        }
        return R.drawable.im_audio_pause_icon_receive_black_opt;
    }

    public final int getPlayIcon() {
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            if (getSplitData().LIZIZ()) {
                return R.drawable.im_audio_play_icon_sender_new;
            }
            if (!C1865790yXm.LJIILJJIL()) {
                return R.drawable.im_audio_play_icon_receive_new;
            }
            return R.drawable.im_audio_play_icon_receive_black_opt;
        }
        if (getSplitData().LIZIZ()) {
            return R.drawable.im_audio_play_icon_sender_opt;
        }
        if (!C1865790yXm.LJIILJJIL()) {
            return R.drawable.im_audio_play_icon_opt;
        }
        return R.drawable.im_audio_play_icon_receive_black_opt;
    }

    public final int getTextColor() {
        if (getSplitData().LIZIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary);
    }

    public final void updateMsgBubbleShowState(boolean z) {
        setState(new ALambdaS41S0010000_34(z, 22));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VoiceAndTextContentCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        AudioContent audioContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof AudioContent) {
            audioContent = (AudioContent) t2;
        } else {
            audioContent = null;
        }
        this.voiceContent = audioContent;
        this.audioHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 497));
        this.notifyVisibleCallback = new ALambdaS918S0100000_34(this, 617);
    }

    public final void clickVoiceToText(String clickMethod) {
        String uuid;
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        if (!this.voiceTextIsVisible) {
            VoiceToTextCellLogic voiceToTextCellLogic = (VoiceToTextCellLogic) getCellInteract().LJIJI(VoiceToTextCellLogic.class);
            if (voiceToTextCellLogic != null) {
                voiceToTextCellLogic.hideToTextButton(true);
            }
            C1751100vYn audioHelper = getAudioHelper();
            if (audioHelper != null) {
                audioHelper.LIZLLL.LIZIZ(getCurrentMessage(), false);
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("click_method", clickMethod);
            c1849320y7D.LJI(Boolean.FALSE, "auto");
            C1866710yZG.LJFF("audio_convert_to_text", c1849320y7D.builder());
            return;
        }
        VoiceToTextCellLogic voiceToTextCellLogic2 = (VoiceToTextCellLogic) getCellInteract().LJIJI(VoiceToTextCellLogic.class);
        if (voiceToTextCellLogic2 != null) {
            voiceToTextCellLogic2.hideToTextButton(false);
        }
        C1751100vYn audioHelper2 = getAudioHelper();
        if (audioHelper2 != null) {
            Message currentMessage = getCurrentMessage();
            C1751110vYo c1751110vYo = audioHelper2.LIZLLL;
            c1751110vYo.getClass();
            if (currentMessage != null && (uuid = currentMessage.getUuid()) != null) {
                c1751110vYo.LIZLLL.remove(uuid);
            }
        }
        setState(AFLambdaS392S0000000_34.get$arr$(184));
        C1866710yZG.onEventV3("fold_audio_text_click");
    }

    public final InterfaceC1709500uTh provideTextConfig(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = getContext();
        final boolean zIsSelfMessage = isSelfMessage();
        return new C575070MaE(message, baseContent, context, zIsSelfMessage) { // from class: X.0vZI
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJJLI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJJ() {
                return this.voiceTextIsVisible;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        setState(new ALambdaS918S0100000_34(this, 618));
    }
}
