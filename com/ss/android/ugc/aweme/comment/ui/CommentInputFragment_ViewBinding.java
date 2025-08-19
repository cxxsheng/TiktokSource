package com.ss.android.ugc.aweme.comment.ui;

import android.view.View;
import android.view.ViewGroup;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptAB;
import com.ss.android.ugc.aweme.social.at.MentionEditText;

/* loaded from: classes18.dex */
public final class CommentInputFragment_ViewBinding implements Unbinder {
    public CommentInputFragment LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        CommentInputFragment commentInputFragment = this.LIZ;
        if (commentInputFragment != null) {
            this.LIZ = null;
            commentInputFragment.c = null;
            commentInputFragment.d = null;
            commentInputFragment.e = null;
            commentInputFragment.n = null;
            commentInputFragment.o = null;
            commentInputFragment.p = null;
            commentInputFragment.q = null;
            commentInputFragment.r = null;
            commentInputFragment.s = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public CommentInputFragment_ViewBinding(CommentInputFragment commentInputFragment, View view) {
        this.LIZ = commentInputFragment;
        commentInputFragment.c = (MentionEditText) Utils.findOptionalViewAsType(view, R.id.d_r, "field 'mEditText'", MentionEditText.class);
        commentInputFragment.d = (InterceptTouchFrameLayout) Utils.findOptionalViewAsType(view, R.id._03f_res_0x7f0ab01b, "field 'touchContainer'", InterceptTouchFrameLayout.class);
        commentInputFragment.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        commentInputFragment.n = (ViewGroup) Utils.findOptionalViewAsType(view, R.id.h42, "field 'mExternalInputContainer'", ViewGroup.class);
        commentInputFragment.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h43);
        commentInputFragment.p = (DmtTextView) Utils.findOptionalViewAsType(view, R.id.h44, "field 'mExternalVideoHint'", DmtTextView.class);
        commentInputFragment.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ztx);
        commentInputFragment.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_i);
        if (((Boolean) BravoCommentDetailFeedInputOptAB.LIZJ.getValue()).booleanValue()) {
            commentInputFragment.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eby);
        }
    }
}
