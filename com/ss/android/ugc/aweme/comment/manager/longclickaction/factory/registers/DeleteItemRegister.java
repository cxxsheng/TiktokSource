package com.ss.android.ugc.aweme.comment.manager.longclickaction.factory.registers;

import X.C1064630dha;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.DeleteActionItem;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DeleteItemRegister implements ICommentLongPressItemRegister {
    public static volatile DeleteItemRegister LIZ;

    public static DeleteItemRegister LIZIZ() {
        if (LIZ == null) {
            synchronized (DeleteItemRegister.class) {
                if (LIZ == null) {
                    LIZ = new DeleteItemRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final String tag() {
        return "delete";
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final CommentLongPressItemModel LIZ(C1064630dha params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new DeleteActionItem(params.LIZIZ, params.LIZJ);
    }
}
