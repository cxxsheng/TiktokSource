package com.ss.android.ugc.aweme.comment.adapter.vh.components.spans;

import X.C1042090d7E;
import X.C1042100d7F;
import X.C1052020dNF;
import X.C1058150dX8;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.view.CommentTextView;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentGroupChatDelegate implements ICommentSpanDelegate {
    public static volatile CommentGroupChatDelegate LIZ;

    public static CommentGroupChatDelegate LJI() {
        if (LIZ == null) {
            synchronized (CommentGroupChatDelegate.class) {
                if (LIZ == null) {
                    LIZ = new CommentGroupChatDelegate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final int type() {
        return 16;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZ(C1042100d7F param) {
        String conversationId;
        String uid;
        String aid;
        String str;
        User user;
        Aweme awemeLIZIZ;
        User user2;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!param.LJFF) {
            TextExtraStruct textExtraStruct = param.LIZJ;
            Pair[] pairArr = new Pair[4];
            String uid2 = null;
            if (textExtraStruct != null) {
                conversationId = textExtraStruct.getConversationId();
            } else {
                conversationId = null;
            }
            pairArr[0] = TuplesKt.to("conversation_id", conversationId);
            Comment comment = param.LJ;
            if (comment != null && (user2 = comment.getUser()) != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            pairArr[1] = TuplesKt.to("from_user_id", uid);
            CommentRoot<?> commentRoot = param.LJI;
            if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
                aid = awemeLIZIZ.getAid();
            } else {
                aid = null;
            }
            pairArr[2] = TuplesKt.to("group_id", aid);
            String curUserId = AccountProxyService.get().userService().getCurUserId();
            Comment comment2 = param.LJ;
            if (comment2 != null && (user = comment2.getUser()) != null) {
                uid2 = user.getUid();
            }
            if (Intrinsics.areEqual(curUserId, uid2)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[3] = TuplesKt.to("is_author", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_with_group_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.comment.adapter.vh.components.spans.CommentGroupChatDelegate", "com.ss.android.ugc.aweme.comment.adapter.vh.components.spans.CommentGroupChatDelegate", "onShow", "(Lcom/ss/android/ugc/aweme/comment/param/SpanDelegateParam;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZJ(C1042100d7F param) {
        Context context;
        TextExtraStruct textExtraStruct;
        String uid;
        String aid;
        String str;
        User user;
        Aweme awemeLIZIZ;
        User user2;
        Intrinsics.checkNotNullParameter(param, "param");
        CommentTextView commentTextView = param.LIZIZ;
        String uid2 = null;
        if (commentTextView == null || (context = commentTextView.getContext()) == null || (textExtraStruct = param.LIZJ) == null) {
            return;
        }
        String str2 = param.LJIIIIZZ;
        if (str2 == null) {
            str2 = "";
        }
        C1058150dX8.LIZ(context, textExtraStruct, str2, param.LJII);
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("conversation_id", textExtraStruct.getConversationId());
        Comment comment = param.LJ;
        if (comment != null && (user2 = comment.getUser()) != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        pairArr[1] = TuplesKt.to("from_user_id", uid);
        CommentRoot<?> commentRoot = param.LJI;
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        pairArr[2] = TuplesKt.to("group_id", aid);
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        Comment comment2 = param.LJ;
        if (comment2 != null && (user = comment2.getUser()) != null) {
            uid2 = user.getUid();
        }
        if (Intrinsics.areEqual(curUserId, uid2)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_author", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_with_group_click", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.comment.adapter.vh.components.spans.CommentGroupChatDelegate", "com.ss.android.ugc.aweme.comment.adapter.vh.components.spans.CommentGroupChatDelegate", "onClick", "(Lcom/ss/android/ugc/aweme/comment/param/SpanDelegateParam;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZLLL(C1042100d7F c1042100d7F, MotionEvent motionEvent) {
        C1042090d7E.LIZIZ(c1042100d7F, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJFF(C1042100d7F c1042100d7F, List<? extends TextExtraStruct> list) {
        C1042090d7E.LIZ(c1042100d7F, list);
    }
}
