package com.ss.android.ugc.aweme.comment.adapter.vh.components.spans;

import X.C1042090d7E;
import X.C1042100d7F;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentAtSpanDelegate implements ICommentSpanDelegate {
    public static volatile CommentAtSpanDelegate LIZ;

    public static CommentAtSpanDelegate LJI() {
        if (LIZ == null) {
            synchronized (CommentAtSpanDelegate.class) {
                if (LIZ == null) {
                    LIZ = new CommentAtSpanDelegate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZIZ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final int type() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJ(C1042100d7F param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final X.C1042100d7F r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.spans.CommentAtSpanDelegate.LIZJ(X.0d7F):void");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LIZLLL(C1042100d7F c1042100d7F, MotionEvent motionEvent) {
        C1042090d7E.LIZIZ(c1042100d7F, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.ICommentSpanDelegate
    public final void LJFF(C1042100d7F c1042100d7F, List<? extends TextExtraStruct> list) {
        C1042090d7E.LIZ(c1042100d7F, list);
    }
}
