package com.ss.android.ugc.aweme.ml.api;

import X.C1219100hij;
import X.C135L;
import X.InterfaceC19954612vd;
import X.InterfaceC199913133s;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class SmartHARService implements ISmartHARService {
    public static final C1219100hij Companion = new C1219100hij();
    public static final boolean debug = MLConstants.debug;

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ void addPredictListener(InterfaceC19954612vd interfaceC19954612vd);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ void addSensorChangedListener(InterfaceC199913133s interfaceC199913133s);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ void checkAndInit();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ boolean enable();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ int getLastRangeMostStatus(int i, boolean z);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ List<Integer> getLastRangeStatus(int i, boolean z);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ Map<String, Float> getLastResult();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ ArrayList<float[]> getLastSensorValue(String str, int i);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ int getLastStatus();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ int getLastStatusForSubTask(int i);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ int getRecentlyStatus();

    public abstract /* synthetic */ String intStatusToName(int i);

    public abstract /* synthetic */ String intStringStatusToName(String str);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ void removePredictListener(InterfaceC19954612vd interfaceC19954612vd);

    public abstract /* synthetic */ void removeSensorChangedListener(InterfaceC199913133s interfaceC199913133s);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartHARService
    public abstract /* synthetic */ boolean triggerSmartHarPredict(String str);

    public static final boolean getDebug() {
        Companion.getClass();
        return debug;
    }

    @JvmStatic
    public static final ISmartHARService instance() {
        Companion.getClass();
        return C135L.LIZ;
    }
}
