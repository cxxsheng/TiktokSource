package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan;

import X.C1B6Z;
import X.InterfaceC2203521B5v;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.MLVideoChannelComponentScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class JingxuanDataLoadComponentComponentFactory implements IMLVideoChannelComponentFactory {
    public static JingxuanDataLoadComponentComponentFactory LIZJ() {
        return new JingxuanDataLoadComponentComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final MLVideoChannelComponentScope[] scope() {
        return new MLVideoChannelComponentScope[]{MLVideoChannelComponentScope.Jingxuan};
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final C1B6Z LIZIZ(InterfaceC2203521B5v context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new JingxuanDataLoadComponent(context);
    }
}
