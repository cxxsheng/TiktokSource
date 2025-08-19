package com.ss.android.ugc.aweme.comment.service;

import X.C1050820dLJ;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.ICommentPermissionService;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes18.dex */
public final class CommentPermissionServiceImpl implements ICommentPermissionService {
    public static volatile CommentPermissionServiceImpl LIZ;

    public static CommentPermissionServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CommentPermissionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommentPermissionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentPermissionService
    public final boolean LIZ(Aweme aweme) {
        CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(aweme);
        if (CommentControlUtil.LJ(commentRootLIZ)) {
            CommentControlUtil.LIZ.getClass();
            if (!CommentControlUtil.LIZLLL(aweme) && CommentControlUtil.LIZ(commentRootLIZ) && !CommentControlUtil.LJI(commentRootLIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
