package kotlin.jvm.internal;

import X.C1709250uTI;
import X.C1719790ukI;
import X.C1719800ukJ;
import X.C1720120ukp;
import X.C1720150uks;
import X.C1721370umq;
import X.C1728150uxm;
import X.C1734270v7e;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LegacySendState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgGuidanceState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgLikeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgSugLoadingState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.GeneralReplyEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsJoinState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AiMsgReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharevideo.ThreadExternalInfoState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS41S0010000_34 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0010000_34(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1720150uks postState = (C1720150uks) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1720150uks.LIZ(postState, aLambdaS41S0010000_34.z0, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        SelfEmojiDataRepository.b = ((Number) obj).intValue();
        if (aLambdaS41S0010000_34.z0) {
            SelfEmojiDataRepository.a.r0(SelfEmojiDataRepository.f9692m);
        } else {
            SelfEmojiDataRepository.a.onGetSelfEmojis(SelfEmojiDataRepository.f9692m);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, aLambdaS41S0010000_34.z0, null, false, true, false, false, 110);
        c1720120ukpLIZ.i = "refresh1";
        return c1720120ukpLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1721370umq setState = (C1721370umq) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1721370umq.LIZ(setState, null, null, 0, aLambdaS41S0010000_34.z0, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1721370umq setState = (C1721370umq) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1721370umq.LIZ(setState, null, null, 0, aLambdaS41S0010000_34.z0, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        LegacySendState setState = (LegacySendState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.message, setState.stateContext, aLambdaS41S0010000_34.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        AiMsgGuidanceState setState = (AiMsgGuidanceState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.canShow, setState.msg, aLambdaS41S0010000_34.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        AiMsgLikeState setState = (AiMsgLikeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.canShow, setState.msg, aLambdaS41S0010000_34.z0, setState.showPublish);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        AiMsgSugLoadingState setState = (AiMsgSugLoadingState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.canShow, setState.msg, aLambdaS41S0010000_34.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        GeneralReplyEmojiState setState = (GeneralReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, aLambdaS41S0010000_34.z0, setState.emojiList, setState.click, setState.config);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        GroupChainsJoinState setState = (GroupChainsJoinState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.isSelfMessage, aLambdaS41S0010000_34.z0, setState.clickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1719790ukI setState = (C1719790ukI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS41S0010000_34.z0;
        setState.getClass();
        return new C1719790ukI(false, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, aLambdaS41S0010000_34.z0, setState.emojiList, setState.emojiNames, setState.click);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        AiMsgReplyState setState = (AiMsgReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.canShow, setState.msg, aLambdaS41S0010000_34.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        ThreadExternalInfoState setState = (ThreadExternalInfoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.canShow, setState.msg, aLambdaS41S0010000_34.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1719790ukI setState = (C1719790ukI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS41S0010000_34.z0;
        setState.getClass();
        return new C1719790ukI(true, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1719800ukJ setState = (C1719800ukJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS41S0010000_34.z0;
        setState.getClass();
        return new C1719800ukJ(false, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1719800ukJ setState = (C1719800ukJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS41S0010000_34.z0;
        setState.getClass();
        return new C1719800ukJ(true, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1734270v7e setState = (C1734270v7e) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1734270v7e(aLambdaS41S0010000_34.z0, false, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1728150uxm postState = (C1728150uxm) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1728150uxm.LIZ(postState, null, false, null, aLambdaS41S0010000_34.z0, false, false, 53);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        C1709250uTI setState = (C1709250uTI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS41S0010000_34.z0;
        setState.getClass();
        return new C1709250uTI(true, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        AvatarState setState = (AvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isSender, setState.uri, Integer.valueOf(R.drawable.im_ic_img_signin_defaultavatar), aLambdaS41S0010000_34.z0, setState.uiEnable, setState.contentDesc, setState.visibility, setState.clickListener, setState.longClickListener, setState.doubleClickListener, setState.blurAvatar, setState.blurRadius);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        GifState setState = (GifState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.content, setState.message, setState.isSender, setState.itemData, setState.uiData, setState.useCropViewOutlineRoundCorner, aLambdaS41S0010000_34.z0, setState.pictureRoundCornerRadius, setState.mentionTipsStr, setState.onInvalidViewBind, setState.onReportMob, setState.contentClickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS41S0010000_34 aLambdaS41S0010000_34, Object obj) {
        VoiceAndTextState setState = (VoiceAndTextState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.msg, setState.voiceSessionInfo, setState.content, setState.isSelf, setState.textHide, setState.playIcon, setState.pauseIcon, setState.voiceWaveSize, setState.voiceTimeText, setState.textColor, setState.lineColor, Boolean.valueOf(aLambdaS41S0010000_34.z0), setState.notifyVisibleCallback, setState.textClickSelectAllListener);
    }
}
