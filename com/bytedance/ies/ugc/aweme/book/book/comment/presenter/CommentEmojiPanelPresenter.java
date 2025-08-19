package com.bytedance.ies.ugc.aweme.book.book.comment.presenter;

import X.C2274708ow;
import Y.ACListenerS18S0200000_4;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import kotlin.jvm.internal.ALambdaS922S0100000_38;

/* loaded from: classes33.dex */
public final class CommentEmojiPanelPresenter extends BaseCommentPresenter {
    public EditText e;
    public FrameLayout f;
    public DuxImageView g;
    public boolean h;
    public IEmojiChoosePanel i;

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        IEmojiChoosePanel iEmojiChoosePanel = this.i;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onDestroy();
        }
        this.d = null;
    }

    @Override // X.C10FX
    public final void W() {
        this.e = (EditText) U(R.id.b2v);
        this.f = (FrameLayout) V(R.id.b2o);
        DuxImageView duxImageView = (DuxImageView) U(R.id.b2s);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 44));
        this.g = duxImageView;
    }

    @Override // X.C10FX
    public final void X() {
        a0().d.observe(getFragment(), new C2274708ow(new ALambdaS922S0100000_38(this, 13)));
        a0().e.observe(getFragment(), new C2274708ow(new ALambdaS922S0100000_38(this, 14)));
        a0().j.observe(getFragment(), new C2274708ow(new ALambdaS922S0100000_38(this, 15)));
    }
}
