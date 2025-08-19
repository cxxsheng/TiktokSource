package com.ss.android.ugc.aweme.sticker.videoQa;

import X.C1680510tiw;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoReplyStruct;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.QaCommentStruct;
import com.ss.ugc.aweme.QaUserInfo;
import com.ss.ugc.aweme.QuestionStickerStruct;
import com.ss.ugc.aweme.ReplyAuthorInfo;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import java.util.List;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public final class QuestionAnswerStickerController {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel] */
    public final void LIZ(Context context, InteractStickerStruct stickerStruct, InteractStickerParams interactStickerParams, String str, Aweme aweme, boolean z) {
        Long lValueOf;
        Long lValueOf2;
        VideoReplyStruct videoReplyStruct;
        VideoReplyStruct videoReplyStruct2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerStruct, "stickerStruct");
        if (!z) {
            QuestionStickerStruct questionStickerStruct = stickerStruct.questionInfo;
            if (questionStickerStruct != null) {
                Intrinsics.checkNotNull(questionStickerStruct);
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                if (!C1680510tiw.LIZ(questionStickerStruct, curUserId)) {
                    return;
                }
            } else {
                return;
            }
        }
        ICommentService iCommentService = (ICommentService) ServiceManagerExt.getOrNull(ICommentService.class);
        if (iCommentService != null && iCommentService.isRecording()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.finish();
                return;
            }
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String aid = null;
        String str2 = "";
        if (z) {
            ReplyToCommentStruct replyToCommentStruct = stickerStruct.replyToComment;
            if (replyToCommentStruct != null) {
                String str3 = replyToCommentStruct.commentText;
                if (str3 != null) {
                    str2 = str3;
                }
                if (interactStickerParams != null && (videoReplyStruct2 = interactStickerParams.LJIJJ) != null) {
                    lValueOf = Long.valueOf(videoReplyStruct2.getCommentId());
                } else {
                    lValueOf = null;
                }
                String strValueOf = String.valueOf(lValueOf);
                QaUserInfo qaUserInfo = new QaUserInfo();
                if (interactStickerParams != null && (videoReplyStruct = interactStickerParams.LJIJJ) != null) {
                    lValueOf2 = Long.valueOf(videoReplyStruct.replyUserId);
                } else {
                    lValueOf2 = null;
                }
                qaUserInfo.uid = String.valueOf(lValueOf2);
                qaUserInfo.authorNickname = replyToCommentStruct.commentAuthorNickname;
                qaUserInfo.authorAvatar = replyToCommentStruct.commentAuthorAvatar;
                List<ReplyAuthorInfo> list = replyToCommentStruct.authorInfoList;
                QaCommentStruct qaCommentStruct = new QaCommentStruct();
                qaCommentStruct.commentText = replyToCommentStruct.commentText;
                qaCommentStruct.commentDeleted = replyToCommentStruct.commentDeleted;
                qaCommentStruct.commentSticker = replyToCommentStruct.commentSticker;
                objectRef.element = new QuestionInfoModel(strValueOf, str2, 0, 2, true, qaUserInfo, null, list, replyToCommentStruct.totalReply, 0, qaCommentStruct, "wenda_sticker", null);
            }
        } else {
            QuestionStickerStruct questionStickerStruct2 = stickerStruct.questionInfo;
            if (questionStickerStruct2 != null) {
                int i = questionStickerStruct2.questionType;
                int i2 = questionStickerStruct2.questionSource;
                String str4 = questionStickerStruct2.questionText;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = questionStickerStruct2.questionId;
                if (str5 == null) {
                    str5 = "";
                }
                objectRef.element = new QuestionInfoModel(str5, str4, i, i2, true, questionStickerStruct2.questionAuthorInfo, null, questionStickerStruct2.replyAuthorInfoList, questionStickerStruct2.totalReplyCnt, 0, null, "wenda_sticker", null);
            }
        }
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay(UGCMonitor.TYPE_WENDA_ANSWER);
        T t2 = objectRef.element;
        Intrinsics.checkNotNull(t2);
        builder.questionInfo((QuestionInfoModel) t2);
        builder.enterFrom(str);
        builder.enterMethod("wenda_sticker");
        builder.translationType(3);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        builder.fromGroupId(aid);
        AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS482S0200000_9(context, builder, 145));
    }
}
