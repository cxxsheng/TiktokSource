package com.ss.android.ugc.aweme.c2feed.component;

import X.InterfaceC1659530tB6;
import Y.AObjectS166S0100000_29;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FeedOtherEntranceOptComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedOtherEntranceOptComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedOtherEntranceOptComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        IPinchViewModel pinchViewModel;
        FragmentActivity nullableActivity = getNullableActivity();
        LifecycleOwner viewLifecycleOwner = null;
        if (nullableActivity != null && (pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(nullableActivity, getEventType())) != null) {
            Fragment fragment = getFragment();
            if (fragment != null) {
                viewLifecycleOwner = fragment.getViewLifecycleOwner();
            }
            pinchViewModel.TI0(viewLifecycleOwner, new AObjectS166S0100000_29(this, 56));
        }
    }
}
