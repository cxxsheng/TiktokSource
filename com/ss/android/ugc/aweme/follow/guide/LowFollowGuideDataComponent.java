package com.ss.android.ugc.aweme.follow.guide;

import X.C849003Dh;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.experiment.FeedRefreshViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LowFollowGuideDataComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LowFollowGuideDataComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LowFollowGuideDataComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            ((LiveData) ((FeedRefreshViewModel) ViewModelProviders.of(fragmentP).get(FeedRefreshViewModel.class)).c.getValue()).observe(fragmentP, new C849003Dh(new ALambdaS885S0100000_1(this, 178)));
        }
    }
}
