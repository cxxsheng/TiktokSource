package com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.longpress;

import X.C1064630dha;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchItemRegister implements ICommentLongPressItemRegister {
    public static volatile SearchItemRegister LIZ;

    public static SearchItemRegister LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchItemRegister.class) {
                if (LIZ == null) {
                    LIZ = new SearchItemRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final String tag() {
        return "search";
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final CommentLongPressItemModel LIZ(C1064630dha params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new SearchActionItem(params.LIZIZ, params.LIZJ);
    }
}
