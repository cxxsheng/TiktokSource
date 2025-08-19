package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1013680cNP;
import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LoadCacheComponentFactory implements IMLVideoComponentFactory {
    public static LoadCacheComponentFactory LIZJ() {
        return new LoadCacheComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        if (CacheSetting.LIZ().LIZIZ() && !C1013680cNP.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new LoadCacheComponent();
    }
}
