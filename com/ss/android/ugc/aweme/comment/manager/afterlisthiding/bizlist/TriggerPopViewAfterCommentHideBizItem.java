package com.ss.android.ugc.aweme.comment.manager.afterlisthiding.bizlist;

import X.C0LNW;
import X.C1053850dQC;
import X.C112J;
import X.C112K;
import X.InterfaceC1056730dUq;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.comment.trigger.CommentListHiddenTrigger;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TriggerPopViewAfterCommentHideBizItem implements InterfaceC1056730dUq {
    @Override // X.InterfaceC1056730dUq
    public final void shouldShow() {
    }

    @Override // X.InterfaceC1056730dUq
    public final void LIZ(C1053850dQC param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Fragment fragment = param.LIZ.e;
        if (fragment == null) {
            return;
        }
        CommentListHiddenTrigger commentListHiddenTrigger = CommentListHiddenTrigger.LIZ;
        commentListHiddenTrigger.getClass();
        PopViewManager.LJIIIIZZ(fragment, new String[]{C0LNW.LIZ(commentListHiddenTrigger)}, new ALambdaS855S0100000_24(param, 332));
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, param.LIZ.b, fragment), commentListHiddenTrigger);
    }
}
