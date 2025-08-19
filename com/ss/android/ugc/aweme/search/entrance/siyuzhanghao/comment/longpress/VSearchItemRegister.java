package com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress;

import X.C1064630dha;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VSearchItemRegister implements ICommentLongPressItemRegister {
    public static volatile VSearchItemRegister LIZ;

    public static VSearchItemRegister LIZIZ() {
        if (LIZ == null) {
            synchronized (VSearchItemRegister.class) {
                if (LIZ == null) {
                    LIZ = new VSearchItemRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final String tag() {
        return "visual_search";
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final CommentLongPressItemModel LIZ(C1064630dha params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VisualSearchActionItem(params.LIZIZ, params.LIZJ);
    }
}
