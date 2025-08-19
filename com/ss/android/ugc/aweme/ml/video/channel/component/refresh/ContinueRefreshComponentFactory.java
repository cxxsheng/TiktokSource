package com.ss.android.ugc.aweme.ml.video.channel.component.refresh;

import X.C1AUL;
import X.C1B6Z;
import X.InterfaceC2203521B5v;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelContinueRefreshOpt;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.MLVideoChannelComponentScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ContinueRefreshComponentFactory implements IMLVideoChannelComponentFactory {
    public static ContinueRefreshComponentFactory LIZJ() {
        return new ContinueRefreshComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final boolean LIZ() {
        return MLChannelContinueRefreshOpt.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final MLVideoChannelComponentScope[] scope() {
        return C1AUL.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final C1B6Z LIZIZ(InterfaceC2203521B5v context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContinueRefreshComponent(context);
    }
}
