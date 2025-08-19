package com.ss.android.ugc.aweme.comment.adapter.vh.components.spans;

import X.C1042090d7E;
import X.C1042100d7F;
import android.view.MotionEvent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentHashTagSpanDelegate implements ICommentSpanDelegate {
    public static volatile CommentHashTagSpanDelegate LIZ;

    public static CommentHashTagSpanDelegate LJI() {
        if (LIZ == null) {
            synchronized (CommentHashTagSpanDelegate.class) {
                if (LIZ == null) {
                    LIZ = new CommentHashTagSpanDelegate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final int type() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZJ(C1042100d7F param) {
        String str;
        String hashTagName;
        String string;
        Intrinsics.checkNotNullParameter(param, "param");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null) {
            TextExtraStruct textExtraStruct = param.LIZJ;
            Integer numValueOf = null;
            if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZL(null, textExtraStruct)) {
                str = "aweme://topic/detail";
            } else {
                str = "aweme://challenge/detail/";
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), str);
            smartRouteBuildRoute.withParam("aweme_id", param.LJII);
            if (textExtraStruct != null) {
                hashTagName = textExtraStruct.getHashTagName();
            } else {
                hashTagName = null;
            }
            smartRouteBuildRoute.withParam("id", hashTagName);
            smartRouteBuildRoute.withParam("extra_challenge_from", param.LJIIIIZZ);
            smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
            smartRouteBuildRoute.withParam("extra_challenge_is_hashtag", true);
            if (textExtraStruct != null) {
                string = Boolean.valueOf(textExtraStruct.isCommerce()).toString();
            } else {
                string = null;
            }
            smartRouteBuildRoute.withParam("is_commerce", string);
            smartRouteBuildRoute.open();
            Function4<String, String, TextExtraStruct, String, Unit> function4 = param.LJIILJJIL;
            if (textExtraStruct != null) {
                numValueOf = Integer.valueOf(textExtraStruct.getType());
            }
            function4.invoke(String.valueOf(numValueOf), str, textExtraStruct, param.LIZLLL);
        }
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
