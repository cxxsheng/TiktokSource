package com.ss.android.ugc.aweme.other.search;

import X.C03AF;
import X.C1052000dND;
import X.C1052020dNF;
import X.C1IUN;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.router.ICommentRouteParamsAppender;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentAvatarRouteSearchParamsAppender implements ICommentRouteParamsAppender {
    public static volatile CommentAvatarRouteSearchParamsAppender LIZ;

    public static CommentAvatarRouteSearchParamsAppender LIZIZ() {
        if (LIZ == null) {
            synchronized (CommentAvatarRouteSearchParamsAppender.class) {
                if (LIZ == null) {
                    LIZ = new CommentAvatarRouteSearchParamsAppender();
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
        Aweme awemeLIZIZ;
        String searchParams;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C1052000dND c1052000dND = (C1052000dND) contextGetter.LIZ(C1052000dND.class);
        if (c1052000dND == null) {
            return;
        }
        CommentRoot<?> commentRoot = c1052000dND.LJFF;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(awemeLIZIZ, c1052000dND.LJI);
        if (searchParamsFromPipeline == null || (searchParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(searchParamsFromPipeline)) == null) {
            searchParams = "";
        }
        VideoCommentPageParam videoCommentPageParam = c1052000dND.LJ;
        if (TextUtils.isEmpty(searchParams) && (videoCommentPageParam == null || (searchParams = videoCommentPageParam.getSearchParams()) == null)) {
            searchParams = "";
        }
        C1IUN c1iun = C1IUN.LIZJ;
        c1iun.getClass();
        c1iun.LIZIZ.getClass();
        route.withParam("event_map_json", "");
        route.withParam("search_params", searchParams);
    }
}
