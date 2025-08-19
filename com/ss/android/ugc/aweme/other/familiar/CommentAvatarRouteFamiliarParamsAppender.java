package com.ss.android.ugc.aweme.other.familiar;

import X.C028G;
import X.C03AF;
import X.C1052000dND;
import X.C1052020dNF;
import com.bytedance.router.SmartRoute;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.router.ICommentRouteParamsAppender;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentAvatarRouteFamiliarParamsAppender implements ICommentRouteParamsAppender {
    public static volatile CommentAvatarRouteFamiliarParamsAppender LIZ;

    public static CommentAvatarRouteFamiliarParamsAppender LIZIZ() {
        if (LIZ == null) {
            synchronized (CommentAvatarRouteFamiliarParamsAppender.class) {
                if (LIZ == null) {
                    LIZ = new CommentAvatarRouteFamiliarParamsAppender();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.router.ICommentRouteParamsAppender
    public final boolean match(String bizType) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        return Intrinsics.areEqual(bizType, "AVATAR_CLICK");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.router.ICommentRouteParamsAppender
    public final void LIZ(SmartRoute route, C03AF contextGetter) {
        String awemeId;
        String enterFrom;
        String uid;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C1052000dND c1052000dND = (C1052000dND) contextGetter.LIZ(C1052000dND.class);
        if (c1052000dND == null) {
            return;
        }
        Comment comment = c1052000dND.LIZIZ;
        RelationService relationService = RelationService.INSTANCE;
        Aweme awemeLIZIZ = null;
        if (comment != null) {
            awemeId = comment.getAwemeId();
        } else {
            awemeId = null;
        }
        if (relationService.isAwemeFamiliar(awemeId)) {
            route.withParam("extra_previous_page_position", UGCMonitor.EVENT_COMMENT);
            route.withParam("extra_follow_from_familiar_path", 3);
        } else {
            route.withParam("extra_follow_from_familiar_path", 1);
        }
        if (c1052000dND.LIZJ) {
            IFamiliar24StoryService familiar24StoryService = FamiliarFeedService.INSTANCE.getFamiliar24StoryService();
            VideoCommentPageParam videoCommentPageParam = c1052000dND.LJ;
            if (videoCommentPageParam != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            User user = c1052000dND.LIZ;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            CommentRoot<?> commentRoot = c1052000dND.LJFF;
            if (commentRoot != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            }
            if (familiar24StoryService.LJIILJJIL(awemeLIZIZ, enterFrom, uid)) {
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("tpsa_biz_scene", "story_24_item");
                String str = c1052000dND.LIZLLL;
                if (str == null) {
                    str = "";
                }
                pairArr[1] = TuplesKt.to("enter_method", str);
                route.withParam("original_url", C028G.LIZ(MapsKt__MapsKt.mapOf(pairArr)));
            }
        }
    }
}
