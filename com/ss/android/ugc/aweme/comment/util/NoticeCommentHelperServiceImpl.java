package com.ss.android.ugc.aweme.comment.util;

import X.C1042140d7J;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.notice.api.helper.NoticeCommentHelperService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class NoticeCommentHelperServiceImpl implements NoticeCommentHelperService {
    public static volatile NoticeCommentHelperServiceImpl LIZ;

    public static NoticeCommentHelperServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (NoticeCommentHelperServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NoticeCommentHelperServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static NoticeCommentHelperService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(NoticeCommentHelperService.class, false);
        if (serviceFromMap != null) {
            return (NoticeCommentHelperService) serviceFromMap;
        }
        return LIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.NoticeCommentHelperService
    public final String getDisplayText(Comment comment, boolean z) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        return C1042140d7J.LJI(comment, z, false, false, false);
    }
}
