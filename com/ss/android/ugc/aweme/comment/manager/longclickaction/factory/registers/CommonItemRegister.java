package com.ss.android.ugc.aweme.comment.manager.longclickaction.factory.registers;

import X.C1064630dha;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.CommonActionItem;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommonItemRegister implements ICommentLongPressItemRegister {
    public static volatile CommonItemRegister LIZ;

    public static CommonItemRegister LIZIZ() {
        if (LIZ == null) {
            synchronized (CommonItemRegister.class) {
                if (LIZ == null) {
                    LIZ = new CommonItemRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final String tag() {
        return "common";
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final CommentLongPressItemModel LIZ(C1064630dha params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new CommonActionItem(params.LIZ, params.LIZIZ, params.LIZJ);
    }
}
