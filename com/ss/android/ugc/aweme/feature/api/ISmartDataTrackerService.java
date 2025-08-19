package com.ss.android.ugc.aweme.feature.api;

import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.ugc.clientai.core.api.SmartInputData;

/* loaded from: classes36.dex */
public interface ISmartDataTrackerService {
    void checkAndInit();

    void configOneNewTrack(OneSmartDataTrackConfig oneSmartDataTrackConfig);

    boolean enable(String str);

    void onScenePredictCheckOrRun(String str, SmartInputData smartInputData);

    void onScenePredictCheckOrRun(String str, SmartInputData smartInputData, TriggerEvent triggerEvent);

    void onSceneRealCheckAndReport(String str, SmartInputData smartInputData);

    void onSceneRealCheckAndReport(String str, SmartInputData smartInputData, TriggerEvent triggerEvent);
}
