package com.ss.android.ugc.aweme.forward.comment.longpress.item;

import X.C1064630dha;
import com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ForwardAsStoryRegister implements ICommentLongPressItemRegister {
    public static volatile ForwardAsStoryRegister LIZ;

    public static ForwardAsStoryRegister LIZIZ() {
        if (LIZ == null) {
            synchronized (ForwardAsStoryRegister.class) {
                if (LIZ == null) {
                    LIZ = new ForwardAsStoryRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final String tag() {
        return "forward_comment_as_story";
    }

    @Override // com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces.ICommentLongPressItemRegister
    public final CommentLongPressItemModel LIZ(C1064630dha params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new ForwardAsStoryActionItem(params.LIZIZ, params.LIZJ);
    }
}
