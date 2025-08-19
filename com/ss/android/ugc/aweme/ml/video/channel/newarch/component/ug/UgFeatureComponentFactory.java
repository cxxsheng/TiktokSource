package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.ug;

import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLUGFeatureExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UgFeatureComponentFactory implements IMLVideoComponentFactory {
    public static UgFeatureComponentFactory LIZJ() {
        return new UgFeatureComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        return MLUGFeatureExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new UgFeatureComponent();
    }
}
