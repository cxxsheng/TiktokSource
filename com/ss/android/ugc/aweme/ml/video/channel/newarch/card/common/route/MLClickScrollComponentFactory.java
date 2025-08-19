package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route;

import X.C1B8J;
import X.C2389071IXm;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewRouteExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLClickScrollComponentFactory implements IMLVideoComponentFactory {
    public static MLClickScrollComponentFactory LIZJ() {
        return new MLClickScrollComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        C2389071IXm c2389071IXm = MLChannelNewRouteExp.LIZ;
        return MLChannelNewRouteExp.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new MLClickScrollComponent();
    }
}
