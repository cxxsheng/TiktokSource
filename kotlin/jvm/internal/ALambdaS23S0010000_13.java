package kotlin.jvm.internal;

import X.C0MQQ;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAIAtState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.PetAIAtState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.UploadSendState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatcall.ChatCallState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare.CommentShareState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewpicture.SimplifyOnceViewPictureState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewvideo.SimplifyOnceViewVideoState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.LivePhotoLabelState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceToTextState;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.DataLoadStatus;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS23S0010000_13 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0010000_13(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        WallpaperMaskState setState = (WallpaperMaskState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS23S0010000_13.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        LivePhotoLabelState setState = (LivePhotoLabelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new LivePhotoLabelState(aLambdaS23S0010000_13.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        SendState setState = (SendState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.message, setState.stateContext, aLambdaS23S0010000_13.z0, setState.clickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        GroupAIAtState setState = (GroupAIAtState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.message, setState.enterFrom, aLambdaS23S0010000_13.z0, setState.wallPaperBgRes, setState.commonBgRes, setState.clickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        UploadSendState setState = (UploadSendState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.message, setState.stateContext, aLambdaS23S0010000_13.z0, setState.clickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        GroupCreateContentState setState = (GroupCreateContentState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS23S0010000_13.z0, setState.groupType, setState.isSocialGroup, setState.onClickListener, setState.onReportMob);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        ChatCallState setState = (ChatCallState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.content, setState.msg, aLambdaS23S0010000_13.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        CommentShareState setState = (CommentShareState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.message, setState.content, setState.isSelfMessage, setState.splitData, aLambdaS23S0010000_13.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        SimplifyOnceViewPictureState setState = (SimplifyOnceViewPictureState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.content, setState.msg, Boolean.valueOf(aLambdaS23S0010000_13.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        SimplifyOnceViewVideoState setState = (SimplifyOnceViewVideoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.content, setState.msg, Boolean.valueOf(aLambdaS23S0010000_13.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        BackReplyState setState = (BackReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.msg, setState.showBackReply, setState.isRecognize, aLambdaS23S0010000_13.z0, setState.canReply);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        NoticeState setState = (NoticeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.info, aLambdaS23S0010000_13.z0, setState.belowInfo, setState.msg, setState.content, setState.smartAssistantTipsData, setState.groupNoticeData, setState.noticeViewMaxWidth);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        VoiceToTextState setState = (VoiceToTextState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.msg, aLambdaS23S0010000_13.z0, setState.bgRes, setState.ivDrawable);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        DataLoadStatus dataLoadStatus;
        C0MQQ setState = (C0MQQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS23S0010000_13.z0) {
            dataLoadStatus = DataLoadStatus.LOADING_MORE;
        } else {
            dataLoadStatus = DataLoadStatus.LOADING_FIRST_PAGE;
        }
        return C0MQQ.LIZ(setState, null, null, false, dataLoadStatus, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        PetAIAtState setState = (PetAIAtState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.message, aLambdaS23S0010000_13.z0, setState.wallPaperBgRes, setState.commonBgRes, setState.clickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        RefState setState = (RefState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.msg, setState.refHint, setState.isSender, setState.isHighLight, aLambdaS23S0010000_13.z0, setState.showMsgBubble, setState.isLimitedWidth);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        RefState setState = (RefState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.msg, setState.refHint, setState.isSender, aLambdaS23S0010000_13.z0, setState.isWallpaperSet, setState.showMsgBubble, setState.isLimitedWidth);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        RefState setState = (RefState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.msg, setState.refHint, setState.isSender, setState.isHighLight, setState.isWallpaperSet, setState.showMsgBubble, aLambdaS23S0010000_13.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        RefState setState = (RefState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.msg, setState.refHint, setState.isSender, setState.isHighLight, setState.isWallpaperSet, Boolean.valueOf(aLambdaS23S0010000_13.z0), setState.isLimitedWidth);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        TimeState setState = (TimeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.text, setState.contentDescription, setState.unreadTipsInfoVisible, aLambdaS23S0010000_13.z0, setState.visible, setState.layoutMarginBottom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        TimeState setState = (TimeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.text, setState.contentDescription, setState.unreadTipsInfoVisible, setState.hasWallpaper, aLambdaS23S0010000_13.z0, setState.layoutMarginBottom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS23S0010000_13 aLambdaS23S0010000_13, Object obj) {
        TextOnlyState setState = (TextOnlyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.msg, setState.sessionInfo, setState.originalContent, setState.content, setState.text, setState.isSupportLanguage, setState.textColor, setState.isSelfMessage, setState.textBackgroundDrawable, setState.refCellNeedResetBg, setState.otherCellNeedResetBg, setState.calculateEmojiSpan, setState.isHighLight, setState.isPetAIMsg, setState.maxLines, setState.screenWidth, aLambdaS23S0010000_13.z0);
    }
}
