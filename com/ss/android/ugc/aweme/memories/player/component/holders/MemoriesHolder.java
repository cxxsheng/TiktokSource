package com.ss.android.ugc.aweme.memories.player.component.holders;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.memories.player.widgets.MemoriesThumbnailUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesHolder extends VideoViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void isCleanMode(View view, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public List<QUIModule> getDynamicModules() {
        ViewGroup viewGroup;
        FrameLayout frameLayout = new FrameLayout(this.F.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        frameLayout.setId(R.id.e08);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesHolder.getDynamicModules()");
        ArrayList arrayList = new ArrayList();
        View view = this.F;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            viewGroup.addView(frameLayout, 0);
            View mQuickRoot = this.F;
            Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
            VideoViewHolderProducerParams mParams = this.H1;
            Intrinsics.checkNotNullExpressionValue(mParams, "mParams");
            arrayList.add(new MemoriesThumbnailUIModule(this, mQuickRoot, mParams));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        super.bind(aweme);
        this.x.setVisibility(8);
    }
}
