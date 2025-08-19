package com.ss.android.ugc.aweme.ml.video.channel.component;

import X.C1121520fBL;
import X.C1AUL;
import X.C1B6Z;
import X.InterfaceC2203521B5v;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLVideoChannelDesktopGuideExp;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.MLVideoChannelComponentScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MLVDesktopGuideViewComponentFactory implements IMLVideoChannelComponentFactory {
    public static MLVDesktopGuideViewComponentFactory LIZJ() {
        return new MLVDesktopGuideViewComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final MLVideoChannelComponentScope[] scope() {
        return C1AUL.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final boolean LIZ() {
        return ((Boolean) MLVideoChannelDesktopGuideExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final C1B6Z LIZIZ(InterfaceC2203521B5v context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1121520fBL(context);
    }
}
