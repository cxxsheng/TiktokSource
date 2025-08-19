package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B5F;
import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DynamicDecorationComponentFactory implements IMLVideoComponentFactory {
    public static DynamicDecorationComponentFactory LIZJ() {
        return new DynamicDecorationComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        if (PageLayoutSetting.LIZLLL().LIZ() != 2 && C1B5F.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new DynamicDecorationComponent();
    }
}
