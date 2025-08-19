package com.ss.android.ugc.aweme.page;

import X.AbstractC1035220cw9;
import X.C1052020dNF;
import X.C1065480dix;
import X.C112O;
import X.C1972807hL;
import Y.ACallableS392S0100000_4;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS908S0100000_24;

/* loaded from: classes18.dex */
public final class LikePage extends AbstractC1035220cw9 {
    public int LIZ;

    @Override // X.InterfaceC1035130cw0
    public final int getPageType() {
        return 2;
    }

    @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
    public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
        if (!super.LIZ(commentRoot, videoCommentPageParam, map)) {
            return false;
        }
        Task.callInBackground(new ACallableS392S0100000_4(C1052020dNF.LIZIZ(commentRoot), 26));
        if (!C1972807hL.LIZ(C1052020dNF.LIZIZ(commentRoot), false, new ALambdaS908S0100000_24(this, 575), 2) || C112O.LIZJ.getDisableDiggList()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1035130cw0
    public final Fragment LIZLLL(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
        Aweme awemeLIZIZ = null;
        if (videoCommentPageParam == null) {
            return null;
        }
        videoCommentPageParam.setFromLocal(this.LIZ);
        C1065480dix c1065480dix = C1065480dix.LIZIZ;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        }
        String insertLikeUserIds = videoCommentPageParam.getInsertLikeUserIds();
        String eventType = videoCommentPageParam.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        return c1065480dix.LIZ(awemeLIZIZ, insertLikeUserIds, eventType, videoCommentPageParam.getNoticeAccountType(), videoCommentPageParam);
    }
}
