package com.ss.android.ugc.aweme.ml.api;

import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public interface SmartVirtualPreloadTrainService {

    public static final class Holder {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(647));
    }

    void collectTrainInput(String str);

    void collectTrainLabel(String str, int i);

    void setup(SmartSceneConfig smartSceneConfig);
}
