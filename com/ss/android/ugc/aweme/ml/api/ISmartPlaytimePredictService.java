package com.ss.android.ugc.aweme.ml.api;

import X.C136I;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;

/* loaded from: classes36.dex */
public interface ISmartPlaytimePredictService {
    void checkAndInit();

    void configOneNewService(OnePlaytimePredictConfig onePlaytimePredictConfig);

    boolean enable(String str);

    void ensureEnvAvailable(String str);

    void predict(String str, SmartInputData smartInputData, C136I c136i);
}
