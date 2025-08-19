package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DebugComponentFactory implements IMLVideoComponentFactory {
    public static DebugComponentFactory LIZJ() {
        return new DebugComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        return LocalTest.get().isMLChannelDebugOpen();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new DebugComponent();
    }
}
