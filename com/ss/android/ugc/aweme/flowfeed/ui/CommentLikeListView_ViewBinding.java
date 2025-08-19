package com.ss.android.ugc.aweme.flowfeed.ui;

import android.view.View;
import android.view.ViewGroup;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes15.dex */
public class CommentLikeListView_ViewBinding implements Unbinder {
    public CommentLikeListView LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        CommentLikeListView commentLikeListView = this.LIZ;
        if (commentLikeListView != null) {
            this.LIZ = null;
            commentLikeListView.b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public CommentLikeListView_ViewBinding(CommentLikeListView commentLikeListView, View view) {
        this.LIZ = commentLikeListView;
        commentLikeListView.a = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.or5, "field 'mHeadViews'", ViewGroup.class);
        commentLikeListView.b = (DmtTextView) Utils.findRequiredViewAsType(view, R.id.or6, "field 'mTvContent'", DmtTextView.class);
        commentLikeListView.c = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.jcs, "field 'mLikeListLayout'", ViewGroup.class);
    }
}
