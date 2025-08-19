package com.ss.android.ugc.aweme.ad.feed.detailfeed.ui;

import X.C1405230mYw;
import X.InterfaceC1659530tB6;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AdDetailFeedComponent extends AbsFeedComponent {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AdDetailFeedComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdDetailFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(feedContext, 99));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C1405230mYw c1405230mYw;
        MutableLiveData<Integer> mutableLiveData;
        super.onPageSelected(i);
        if (i > 0 && (c1405230mYw = (C1405230mYw) this.j.getValue()) != null && (mutableLiveData = c1405230mYw.a) != null) {
            mutableLiveData.postValue(1);
        }
    }
}
