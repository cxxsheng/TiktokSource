package com.ss.android.ugc.aweme.feed.recommend.component;

import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import bytekn.foundation.concurrent.lock.AtomicBoolean;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FRDetailOpenDialogComponent extends AbsFeedComponent {
    public final Lazy j;
    public final transient AtomicBoolean k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FRDetailOpenDialogComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FRDetailOpenDialogComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 247));
        this.k = new AtomicBoolean(false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        BaseListFragmentPanel baseListFragmentPanel;
        Fragment fragment;
        LifecycleOwner viewLifecycleOwner;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && baseListFragmentPanel.isDetail() && (fragment = getFragment()) != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
            this.a.feedPlayerContext().observer(viewLifecycleOwner, (FeedPlayContextObserver) this.j.getValue());
        }
    }
}
