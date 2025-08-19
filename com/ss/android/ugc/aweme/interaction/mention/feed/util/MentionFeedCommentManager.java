package com.ss.android.ugc.aweme.interaction.mention.feed.util;

import X.C1066510dkc;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MentionFeedCommentManager {
    public InterfaceC1659530tB6 LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(630));
    public ICommentInputManager LIZJ;

    public final CommentService LIZ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommentService) value;
    }

    public final void LIZJ(String enterMethod, Aweme aweme, Map logMap) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, "mention_feed", 0, CommentListScene.MENTION_FEED);
        videoCommentPageParam.setEnterMethod(enterMethod);
        videoCommentPageParam.setExtra(MapsKt__MapsKt.toMutableMap(logMap));
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        if (interfaceC1659530tB6 != null && interfaceC1659530tB6.getFragmentP() != null) {
            Fragment fragmentP = interfaceC1659530tB6.getFragmentP();
            if ((fragmentP != null && fragmentP.isDetached()) || interfaceC1659530tB6.getActivityP() == null) {
                return;
            }
            Activity activityP = interfaceC1659530tB6.getActivityP();
            if (activityP != null && activityP.isFinishing()) {
                return;
            }
            LIZ().LJJJJ(interfaceC1659530tB6.getActivityP(), aweme, FeedCommentDialogParam.LIZ(interfaceC1659530tB6.getFragmentP(), this.LIZ, aweme, videoCommentPageParam, null));
        }
    }

    public final void LIZIZ(Aweme aweme, String insertCid, C1066510dkc controlParam, String enterMethod, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(insertCid, "insertCid");
        Intrinsics.checkNotNullParameter(controlParam, "controlParam");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, "mention_feed", 0, CommentListScene.MENTION_FEED);
        videoCommentPageParam.setShowReplyWithInsert(true);
        videoCommentPageParam.setShowEmojiPanel(controlParam.LIZ);
        videoCommentPageParam.setShowMentionPanel(controlParam.LIZIZ);
        videoCommentPageParam.setShowImagePanel(controlParam.LIZJ);
        videoCommentPageParam.setEnterMethod(enterMethod);
        videoCommentPageParam.setExtra(MapsKt__MapsKt.toMutableMap(logMap));
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        if (interfaceC1659530tB6 != null && interfaceC1659530tB6.getFragmentP() != null) {
            Fragment fragmentP = interfaceC1659530tB6.getFragmentP();
            if ((fragmentP != null && fragmentP.isDetached()) || interfaceC1659530tB6.getActivityP() == null) {
                return;
            }
            Activity activityP = interfaceC1659530tB6.getActivityP();
            if (activityP != null && activityP.isFinishing()) {
                return;
            }
            VideoCommentPageParam videoCommentPageParamLIZ = FeedCommentDialogParam.LIZ(interfaceC1659530tB6.getFragmentP(), this.LIZ, aweme, videoCommentPageParam, insertCid);
            videoCommentPageParamLIZ.setForceOpenReply(true);
            LIZ().LJJJJ(interfaceC1659530tB6.getActivityP(), aweme, videoCommentPageParamLIZ);
        }
    }
}
