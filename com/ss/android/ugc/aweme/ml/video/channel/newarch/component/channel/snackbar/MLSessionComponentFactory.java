package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar;

import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLSessionExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MLSessionComponentFactory implements IMLVideoComponentFactory {
    public static MLSessionComponentFactory LIZJ() {
        return new MLSessionComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        Lazy lazy = MLSessionExp.LIZ;
        return MLSessionExp.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new MLSessionComponent();
    }
}
