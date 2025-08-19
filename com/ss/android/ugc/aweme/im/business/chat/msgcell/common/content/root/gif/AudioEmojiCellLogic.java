package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C0MXR;
import X.C1704980uMP;
import X.C1723450uqC;
import X.C1724700usD;
import X.C1730830v26;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1746540vRR;
import X.C1751100vYn;
import X.C20433414qf;
import X.C20456814uR;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.experiment.IMAudioEmojiSetting;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioEmojiPlayHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class AudioEmojiCellLogic extends AbsCellLogic<AudioEmojiState, AudioEmojiCellUI> {
    public final AudioEmojiContent content;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public boolean playable;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final void hideAudioEmoji() {
        setState(AFLambdaS392S0000000_34.get$arr$(168));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        StateHelper stateHelper = StateHelper.LIZ;
        AudioEmojiContent audioEmojiContent = this.content;
        SessionInfo sessionInfo = getSessionInfo();
        stateHelper.getClass();
        setState(new ALambdaS102S0110000_34(this, StateHelper.LJIIIZ(audioEmojiContent, sessionInfo), 8));
    }

    public final boolean canShow() {
        AudioEmojiContent audioEmojiContent;
        if (IMAudioEmojiSetting.LIZ() || (audioEmojiContent = this.content) == null || audioEmojiContent.getType() != 514) {
            return false;
        }
        return true;
    }

    public final String playUUid(boolean z) {
        if (z) {
            return getCurrentMessage().getUuid();
        }
        return null;
    }

    public final void setPlayable(boolean z) {
        this.playable = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayable, value=");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AudioEmojiCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        AudioEmojiContent audioEmojiContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof AudioEmojiContent) {
            audioEmojiContent = (AudioEmojiContent) t2;
        } else {
            audioEmojiContent = null;
        }
        this.content = audioEmojiContent;
        this.playable = true;
    }

    public final void tryPlay(boolean z, String enterMethod, int i) {
        IMUrlModel voiceUrl;
        long imageId;
        long jLongValue;
        String str;
        String strLJIL;
        Long longOrNull;
        AudioEmojiPlayHelper audioEmojiPlayHelper;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StateHelper stateHelper = StateHelper.LIZ;
        AudioEmojiContent audioEmojiContent = this.content;
        SessionInfo sessionInfo = getSessionInfo();
        stateHelper.getClass();
        String strPlayUUid = playUUid(StateHelper.LJIIIZ(audioEmojiContent, sessionInfo));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPlay,isClick=");
        sb.append(z);
        sb.append(",from=");
        sb.append(enterMethod);
        sb.append(",uuid=");
        sb.append(strPlayUUid);
        sb.append(",playable=");
        sb.append(this.playable);
        IMLog.i(StringBuilderCache.release(sb));
        if (strPlayUUid != null && this.playable) {
            AudioEmojiContent audioEmojiContent2 = this.content;
            String conversationId = null;
            if (audioEmojiContent2 != null && (voiceUrl = audioEmojiContent2.getVoiceUrl()) != null) {
                String voiceMd5 = audioEmojiContent2.getVoiceMd5();
                Long lValueOf = Long.valueOf(audioEmojiContent2.getVoiceDuration());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("msgcard-");
                sb2.append(enterMethod);
                C1746540vRR c1746540vRR = new C1746540vRR(i, voiceMd5, strPlayUUid, StringBuilderCache.release(sb2), lValueOf, voiceUrl);
                C1730830v26.LIZ();
                C1751100vYn c1751100vYn = (C1751100vYn) InjectionViewModelKt.LIZIZ(getContext(), "audio_helper");
                if (c1751100vYn != null && (audioEmojiPlayHelper = c1751100vYn.LJIILJJIL) != null) {
                    audioEmojiPlayHelper.LJ(c1746540vRR, false);
                }
                if (z) {
                    C1724700usD.LJIILJJIL(getCurrentMessage());
                    Lazy lazy = EmojiBusinessMobHelper.LIZ;
                    C1739040vFL c1739040vFL = new C1739040vFL();
                    c1739040vFL.LIZ.LIZ = "chat";
                    String conversationId2 = getCurrentMessage().getConversationId();
                    C1739000vFH c1739000vFH = c1739040vFL.LIZ;
                    c1739000vFH.LJIIIIZZ = conversationId2;
                    c1739000vFH.LIZLLL = enterMethod;
                    AudioEmojiContent audioEmojiContent3 = this.content;
                    if (audioEmojiContent3 != null) {
                        imageId = audioEmojiContent3.getImageId();
                    } else {
                        imageId = 0;
                    }
                    c1739040vFL.LIZ.LJIILIIL = imageId;
                    SessionInfo sessionInfo2 = getSessionInfo();
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    if (sessionInfo2 != null) {
                        conversationId = sessionInfo2.getConversationId();
                    }
                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                    if (conversationLJII != null && (strLJIL = ConversationExtKt.LJIL(conversationLJII)) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJIL)) != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    c1739040vFL.LIZ.LJIIJJI = jLongValue;
                    Message currentMessage = getCurrentMessage();
                    if (C20456814uR.LIZJ(currentMessage)) {
                        str = "private";
                    } else if (C20456814uR.LIZIZ(currentMessage)) {
                        str = "group";
                    } else {
                        str = "";
                    }
                    C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
                    c1739000vFH2.LJIIJ = str;
                    EmojiBusinessMobHelper.LJIIIIZZ(c1739000vFH2);
                    return;
                }
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("playSource is null, content=");
            sb3.append(this.content);
            IMLog.LIZJ(StringBuilderCache.release(sb3));
        }
    }
}
