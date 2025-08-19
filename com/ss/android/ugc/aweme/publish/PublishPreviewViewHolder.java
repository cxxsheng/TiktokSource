package com.ss.android.ugc.aweme.publish;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes24.dex */
public final class PublishPreviewViewHolder extends VideoViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void bindView() {
        super.bindView();
        LJJLL(false);
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.publishedSuccess) {
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.x;
            if (penetrateTouchRelativeLayout != null) {
                penetrateTouchRelativeLayout.setVisibility(0);
                return;
            }
            return;
        }
        PenetrateTouchRelativeLayout penetrateTouchRelativeLayout2 = this.x;
        if (penetrateTouchRelativeLayout2 == null) {
            return;
        }
        penetrateTouchRelativeLayout2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public List<QUIModule> getDynamicModules() {
        ViewGroup viewGroup;
        FrameLayout frameLayout = new FrameLayout(this.F.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        frameLayout.setId(R.id.u6p);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.publish.PublishPreviewViewHolder.getDynamicModules()");
        ArrayList arrayList = new ArrayList();
        View view = this.F;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            viewGroup.addView(frameLayout);
            View mQuickRoot = this.F;
            Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
            arrayList.add(new PublishProgressModule(this, mQuickRoot));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishPreviewViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        super.bind(aweme);
        LJJLL(false);
        if (aweme != null && aweme.publishedSuccess) {
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.x;
            if (penetrateTouchRelativeLayout != null) {
                penetrateTouchRelativeLayout.setVisibility(0);
                return;
            }
            return;
        }
        PenetrateTouchRelativeLayout penetrateTouchRelativeLayout2 = this.x;
        if (penetrateTouchRelativeLayout2 == null) {
            return;
        }
        penetrateTouchRelativeLayout2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String aid;
        Aweme aweme = this.mAweme;
        if (aweme == null || !aweme.publishedSuccess || ((aid = aweme.getAid()) != null && StringsKt__StringsJVMKt.startsWith$default(aid, "publish_preview_", false, 2, null))) {
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.x;
            if (penetrateTouchRelativeLayout != null) {
                penetrateTouchRelativeLayout.setVisibility(8);
            }
        } else {
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout2 = this.x;
            if (penetrateTouchRelativeLayout2 != null) {
                penetrateTouchRelativeLayout2.setVisibility(0);
            }
        }
        super.onViewHolderSelected(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void isCleanMode(View view, boolean z) {
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.publishedSuccess) {
            super.isCleanMode(view, z);
        }
    }
}
