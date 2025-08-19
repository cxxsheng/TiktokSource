package com.ss.android.ugc.aweme.flowfeed.ui;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;

/* loaded from: classes15.dex */
public class FollowFeedCommentLayout_ViewBinding implements Unbinder {
    public FollowFeedCommentLayout LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        FollowFeedCommentLayout followFeedCommentLayout = this.LIZ;
        if (followFeedCommentLayout != null) {
            this.LIZ = null;
            followFeedCommentLayout.a = null;
            followFeedCommentLayout.b = null;
            followFeedCommentLayout.c = null;
            followFeedCommentLayout.d = null;
            followFeedCommentLayout.f = null;
            followFeedCommentLayout.g = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public FollowFeedCommentLayout_ViewBinding(FollowFeedCommentLayout followFeedCommentLayout, View view) {
        this.LIZ = followFeedCommentLayout;
        followFeedCommentLayout.a = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.vqe, "field 'mRecComments'", RecyclerView.class);
        followFeedCommentLayout.b = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.n_7, "field 'mLayoutAddComment'", LinearLayout.class);
        followFeedCommentLayout.c = (CircleImageView) Utils.findRequiredViewAsType(view, R.id.ljq, "field 'mImgAvatar'", CircleImageView.class);
        followFeedCommentLayout.d = (DmtTextView) Utils.findRequiredViewAsType(view, R.id._2_2_res_0x7f0abe0a, "field 'mShowAllComments'", DmtTextView.class);
        followFeedCommentLayout.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.space);
        followFeedCommentLayout.g = (CommentLikeListView) Utils.findRequiredViewAsType(view, R.id.odn, "field 'mLayoutLikes'", CommentLikeListView.class);
        followFeedCommentLayout.e = view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705db);
    }
}
