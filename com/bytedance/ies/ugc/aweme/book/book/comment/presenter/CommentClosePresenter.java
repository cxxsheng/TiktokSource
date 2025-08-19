package com.bytedance.ies.ugc.aweme.book.book.comment.presenter;

import X.C03KZ;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CommentClosePresenter extends BaseCommentPresenter {
    public View e;

    @Override // X.C10FX
    public final void X() {
        a0().b.observe(getQContext().lifecycleOwner(), new C03KZ(new ALambdaS922S0100000_38(this, 12)));
    }

    @Override // X.C10FX
    public final void W() {
        View viewV = V(R.id.b2t);
        this.e = viewV;
        if (viewV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyView");
            viewV = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewV, new ACListenerS18S0200000_4(viewV, this, 43));
        U(R.id.b2v);
        U(R.id.b20);
    }
}
