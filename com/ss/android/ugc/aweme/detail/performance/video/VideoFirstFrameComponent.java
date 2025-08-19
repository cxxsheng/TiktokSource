package com.ss.android.ugc.aweme.detail.performance.video;

import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.ss.android.ugc.aweme.feed.vm.DetailFeedFakeCoverFirstFrameOpt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoFirstFrameComponent extends AbsFeedComponent {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "VideoFirstFrameComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        BaseListFragmentPanel baseListFragmentPanel;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && baseListFragmentPanel.isDetail() && ((Boolean) DetailFeedFakeCoverFirstFrameOpt.LIZ.getValue()).booleanValue()) {
            super.onDestroyView();
            this.a.feedPlayerContext().removeObserverForever((FeedPlayListener) this.j.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFirstFrameComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 154));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        BaseListFragmentPanel baseListFragmentPanel;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && baseListFragmentPanel.isDetail() && ((Boolean) DetailFeedFakeCoverFirstFrameOpt.LIZ.getValue()).booleanValue()) {
            this.a.feedPlayerContext().observerForever((FeedPlayListener) this.j.getValue());
        }
    }
}
