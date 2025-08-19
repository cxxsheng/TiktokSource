package com.ss.android.ugc.aweme.comment.ui;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;

/* loaded from: classes18.dex */
public class NormalCommentEditManager_ViewBinding implements Unbinder {
    public NormalCommentEditManager LIZ;

    @Override // butterknife.Unbinder
    public void unbind() {
        NormalCommentEditManager normalCommentEditManager = this.LIZ;
        if (normalCommentEditManager != null) {
            this.LIZ = null;
            normalCommentEditManager.LIZIZ = null;
            normalCommentEditManager.LIZJ = null;
            normalCommentEditManager.LIZLLL = null;
            normalCommentEditManager.LJ = null;
            normalCommentEditManager.LJFF = null;
            normalCommentEditManager.LJI = null;
            normalCommentEditManager.LJII = null;
            normalCommentEditManager.LJIIIIZZ = null;
            normalCommentEditManager.LJIIIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public NormalCommentEditManager_ViewBinding(NormalCommentEditManager normalCommentEditManager, View view) {
        this.LIZ = normalCommentEditManager;
        normalCommentEditManager.LIZIZ = (FadeImageView) Utils.findOptionalViewAsType(view, R.id.a56, "field 'ivAt'", FadeImageView.class);
        normalCommentEditManager.LIZJ = (FadeImageView) Utils.findOptionalViewAsType(view, R.id.mxm, "field 'ivEmoji'", FadeImageView.class);
        normalCommentEditManager.LIZLLL = (FadeImageView) Utils.findOptionalViewAsType(view, R.id.iv_image, "field 'ivImage'", FadeImageView.class);
        normalCommentEditManager.LJ = (FadeImageView) Utils.findOptionalViewAsType(view, R.id.m_h, "field 'ivMulti'", FadeImageView.class);
        normalCommentEditManager.LJFF = (EditText) Utils.findOptionalViewAsType(view, R.id.d_r, "field 'mEditText'", EditText.class);
        normalCommentEditManager.LJI = (FastCommentEmojiBar) Utils.findOptionalViewAsType(view, R.id.d_w, "field 'fastCommentEmojiBar'", FastCommentEmojiBar.class);
        normalCommentEditManager.LJII = (FadeImageView) Utils.findOptionalViewAsType(view, R.id.v26, "field 'report'", FadeImageView.class);
        normalCommentEditManager.LJIIIIZZ = (FadeImageView) Utils.findOptionalViewAsType(view, R.id.v2x, "field 'mVideoCommentIcon'", FadeImageView.class);
        normalCommentEditManager.LJIIIZ = (TextView) Utils.findOptionalViewAsType(view, R.id.v2y, "field 'mVideoCommentGuide'", TextView.class);
    }
}
