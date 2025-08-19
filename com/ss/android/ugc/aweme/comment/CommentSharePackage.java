package com.ss.android.ugc.aweme.comment;

import X.C1064430dhG;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentSharePackage extends SharePackage {
    public static final /* synthetic */ int c = 0;
    public final Comment a;
    public final CommentRoot<?> b;

    static {
        new C1064430dhG();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentSharePackage(Comment comment, CommentRoot<?> commentRoot, SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = comment;
        this.b = commentRoot;
    }
}
