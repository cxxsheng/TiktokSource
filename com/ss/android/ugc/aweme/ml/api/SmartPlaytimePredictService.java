package com.ss.android.ugc.aweme.ml.api;

import X.C136I;
import X.C136J;
import X.C136L;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class SmartPlaytimePredictService implements ISmartPlaytimePredictService {
    public static final C136L Companion = new Object() { // from class: X.136L
    };

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public abstract /* synthetic */ void checkAndInit();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public abstract /* synthetic */ void configOneNewService(OnePlaytimePredictConfig onePlaytimePredictConfig);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public abstract /* synthetic */ boolean enable(String str);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public abstract /* synthetic */ void ensureEnvAvailable(String str);

    public abstract /* synthetic */ boolean isEnvReady(String str);

    public abstract /* synthetic */ SmartOutputData lastResult(String str);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public abstract /* synthetic */ void predict(String str, SmartInputData smartInputData, C136I c136i);

    @JvmStatic
    public static final ISmartPlaytimePredictService instance() {
        Companion.getClass();
        return C136J.LIZ;
    }
}
