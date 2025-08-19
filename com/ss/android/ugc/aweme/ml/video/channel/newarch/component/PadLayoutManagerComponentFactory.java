package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1688500tvp;
import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadLayoutManagerComponentFactory implements IMLVideoComponentFactory {
    public static PadLayoutManagerComponentFactory LIZJ() {
        return new PadLayoutManagerComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        return C1688500tvp.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new PadLayoutManagerComponent();
    }
}
