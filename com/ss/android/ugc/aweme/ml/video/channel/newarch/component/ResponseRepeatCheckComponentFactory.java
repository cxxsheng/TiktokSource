package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.MLChannelRepeatFilterOpt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ResponseRepeatCheckComponentFactory implements IMLVideoComponentFactory {
    public static ResponseRepeatCheckComponentFactory LIZJ() {
        return new ResponseRepeatCheckComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        return MLChannelRepeatFilterOpt.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new ResponseRepeatCheckComponent();
    }
}
