package com.ss.android.ugc.aweme.feature.api;

import X.C131S;
import X.C199864131v;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.ugc.clientai.core.api.SmartInputData;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class SmartDataTrackerService implements ISmartDataTrackerService {
    public static final C199864131v Companion = new Object() { // from class: X.131v
    };

    @Override // com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public abstract /* synthetic */ void checkAndInit();

    @Override // com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public abstract /* synthetic */ void configOneNewTrack(OneSmartDataTrackConfig oneSmartDataTrackConfig);

    @Override // com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public abstract /* synthetic */ boolean enable(String str);

    @Override // com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public abstract /* synthetic */ void onScenePredictCheckOrRun(String str, SmartInputData smartInputData);

    @Override // com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public abstract /* synthetic */ void onScenePredictCheckOrRun(String str, SmartInputData smartInputData, TriggerEvent triggerEvent);

    @Override // com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public abstract /* synthetic */ void onSceneRealCheckAndReport(String str, SmartInputData smartInputData);

    @Override // com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService
    public abstract /* synthetic */ void onSceneRealCheckAndReport(String str, SmartInputData smartInputData, TriggerEvent triggerEvent);

    @JvmStatic
    public static final ISmartDataTrackerService instance() {
        Companion.getClass();
        return C131S.LIZ;
    }
}
