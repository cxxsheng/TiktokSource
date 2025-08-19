package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B7Y;
import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedFastLoadMoreOpt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FastLoadMoreComponentFactory implements IMLVideoComponentFactory {
    public static FastLoadMoreComponentFactory LIZJ() {
        return new FastLoadMoreComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        return ((C1B7Y) MLChannelFeedFastLoadMoreOpt.LIZIZ.getValue()).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new FastLoadMoreComponent();
    }
}
