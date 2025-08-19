package com.ss.android.ugc.aweme.feed.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;

/* loaded from: classes28.dex */
public class VideoViewHolder_ViewBinding implements Unbinder {
    public VideoViewHolder LIZ;

    @Override // butterknife.Unbinder
    public void unbind() {
        VideoViewHolder videoViewHolder = this.LIZ;
        if (videoViewHolder != null) {
            this.LIZ = null;
            videoViewHolder.w = null;
            videoViewHolder.x = null;
            videoViewHolder.y = null;
            videoViewHolder.z = null;
            videoViewHolder.A = null;
            videoViewHolder.B = null;
            videoViewHolder.C = null;
            videoViewHolder.D = null;
            videoViewHolder.E = null;
            videoViewHolder.F = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public VideoViewHolder_ViewBinding(VideoViewHolder videoViewHolder, View view) {
        this.LIZ = videoViewHolder;
        videoViewHolder.w = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.q_0_res_0x7f0a7227, "field 'mMiddleEntranceStyleContainer'", FrameLayout.class);
        videoViewHolder.x = (PenetrateTouchRelativeLayout) Utils.findRequiredViewAsType(view, R.id.jm, "field 'mWidgetContainer'", PenetrateTouchRelativeLayout.class);
        videoViewHolder.y = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.b3i, "field 'mBottomView'", FrameLayout.class);
        videoViewHolder.z = (MultiSegmentMaskView) Utils.findRequiredViewAsType(view, R.id.j8a, "field 'mGradualBottomView'", MultiSegmentMaskView.class);
        videoViewHolder.A = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.v_3, "field 'llRightMenu'", LinearLayout.class);
        videoViewHolder.B = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.bh4, "field 'llAwemeIntro'", ViewGroup.class);
        videoViewHolder.C = (FrameLayout) Utils.findRequiredViewAsType(view, R.id._4ql_res_0x7f0ac745, "field 'mRootView'", FrameLayout.class);
        videoViewHolder.D = (VideoPinchViewContainer) Utils.findRequiredViewAsType(view, R.id.pr2, "field 'mPlayerContainer'", VideoPinchViewContainer.class);
        videoViewHolder.F = Utils.findRequiredView(view, R.id.vac, "field 'mQuickRoot'");
    }
}
