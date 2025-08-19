package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.jingxuan;

import X.C1B8J;
import X.C778302uA;
import com.ss.android.ugc.aweme.c2page.api.IC2ComponentService;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class JingxuanLeftSlideOptComponentFactory implements IMLVideoComponentFactory {
    public static JingxuanLeftSlideOptComponentFactory LIZJ() {
        return new JingxuanLeftSlideOptComponentFactory();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.newarch.component.base.IMLVideoComponentFactory
    public final C1B8J LIZIZ(C778302uA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IC2ComponentService.LIZ.getClass();
        return IC2ComponentService.Companion.LIZ().LIZJ("homepage_mediumvideo");
    }
}
