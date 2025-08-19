package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert;

import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLLocalForceInsertExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DynamicInsertComponentFactory implements IMLVideoComponentFactory {
    public static DynamicInsertComponentFactory LIZJ() {
        return new DynamicInsertComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        MLLocalForceInsertExp.LIZ.getClass();
        if (MLLocalForceInsertExp.LIZ()) {
            if (PageLayoutSetting.LJFF() || PageLayoutSetting.LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new DynamicInsertComponent();
    }
}
