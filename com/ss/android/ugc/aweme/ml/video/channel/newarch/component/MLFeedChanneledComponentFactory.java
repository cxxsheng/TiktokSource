package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChanneledToJingXuanExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MLFeedChanneledComponentFactory implements IMLVideoComponentFactory {
    public static MLFeedChanneledComponentFactory LIZJ() {
        return new MLFeedChanneledComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        Lazy lazy = MLChanneledToJingXuanExp.LIZ;
        return ((Boolean) MLChanneledToJingXuanExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new MLFeedChanneledComponent();
    }
}
