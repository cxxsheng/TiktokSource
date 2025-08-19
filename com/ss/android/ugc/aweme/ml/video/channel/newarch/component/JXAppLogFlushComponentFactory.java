package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushConfig;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class JXAppLogFlushComponentFactory implements IMLVideoComponentFactory {
    public static JXAppLogFlushComponentFactory LIZJ() {
        return new JXAppLogFlushComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        return ((JingXuanAppLogForceFlushConfig) JingXuanAppLogForceFlushExp.LIZIZ.getValue()).getEnable();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new JXAppLogFlushComponent();
    }
}
