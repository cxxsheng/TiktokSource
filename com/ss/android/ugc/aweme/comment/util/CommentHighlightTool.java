package com.ss.android.ugc.aweme.comment.util;

import X.InterfaceC2072107xM;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommentHighlightTool implements InterfaceC2072107xM {
    public final Lazy LIZ;

    public CommentHighlightTool(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 162));
    }

    @Override // X.InterfaceC2072107xM
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (((CommentAnimManager) this.LIZ.getValue()).LJ == 2) {
            return;
        }
        ((CommentAnimManager) this.LIZ.getValue()).LIZ(view);
        if (((CommentAnimManager) this.LIZ.getValue()).LJ == 0) {
            CommentAnimManager commentAnimManager = (CommentAnimManager) this.LIZ.getValue();
            ((ValueAnimator) commentAnimManager.LJFF.getValue()).start();
            commentAnimManager.LJ = 1;
        }
    }
}
