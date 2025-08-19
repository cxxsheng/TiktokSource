package com.ss.android.ugc.aweme.comment.manager.longclickaction.factory.registers;

import X.C1064630dha;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.CommentPermission;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPermissionRegister implements ICommentLongPressItemRegister {
    public static volatile CommentPermissionRegister LIZ;

    public static CommentPermissionRegister LIZIZ() {
        if (LIZ == null) {
            synchronized (CommentPermissionRegister.class) {
                if (LIZ == null) {
                    LIZ = new CommentPermissionRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final String tag() {
        return "comment_permission";
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final CommentLongPressItemModel LIZ(C1064630dha params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new CommentPermission(params.LIZIZ, params.LIZJ);
    }
}
