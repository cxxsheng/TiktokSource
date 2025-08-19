package com.ss.android.ugc.aweme.bizmodule.ext;

import X.C1025120cfr;
import X.C1328480kZ9;
import X.C1348700l5l;
import X.InterfaceC1328530kZE;
import X.InterfaceC860503Hs;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;

/* loaded from: classes16.dex */
public final class NearbyFeedDiggExtensionPresenter extends C1348700l5l {
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 625));

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZLLL(InterfaceC1328530kZE.class, (InterfaceC860503Hs) this.u.getValue());
        }
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC1328530kZE.class, (InterfaceC860503Hs) this.u.getValue());
        }
    }
}
