package com.ss.android.ugc.aweme.comment.manager.longclickaction.factory.registers;

import X.C1064630dha;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.ReportActionItem;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ReportItemRegister implements ICommentLongPressItemRegister {
    public static volatile ReportItemRegister LIZ;

    public static ReportItemRegister LIZIZ() {
        if (LIZ == null) {
            synchronized (ReportItemRegister.class) {
                if (LIZ == null) {
                    LIZ = new ReportItemRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final String tag() {
        return "report";
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final CommentLongPressItemModel LIZ(C1064630dha params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new ReportActionItem(params.LIZIZ, params.LIZJ);
    }
}
