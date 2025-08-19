package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C03UR;
import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshRecallExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AutoRefreshRecallComponentFactory implements IMLVideoComponentFactory {
    public static AutoRefreshRecallComponentFactory LIZJ() {
        return new AutoRefreshRecallComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        C03UR c03urLIZ;
        C03UR c03urLIZ2 = RefreshRecallExp.LIZ();
        if ((c03urLIZ2 == null || !c03urLIZ2.LIZLLL()) && ((c03urLIZ = RefreshRecallExp.LIZ()) == null || !c03urLIZ.LIZ())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new AutoRefreshRecallComponent();
    }
}
