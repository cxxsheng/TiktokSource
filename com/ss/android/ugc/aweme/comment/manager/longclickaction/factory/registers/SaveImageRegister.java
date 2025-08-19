package com.ss.android.ugc.aweme.comment.manager.longclickaction.factory.registers;

import X.C1064630dha;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.SaveImageActionItem;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SaveImageRegister implements ICommentLongPressItemRegister {
    public static volatile SaveImageRegister LIZ;

    public static SaveImageRegister LIZIZ() {
        if (LIZ == null) {
            synchronized (SaveImageRegister.class) {
                if (LIZ == null) {
                    LIZ = new SaveImageRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final String tag() {
        return "save_image";
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final CommentLongPressItemModel LIZ(C1064630dha params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new SaveImageActionItem(params.LIZIZ, params.LIZJ);
    }
}
