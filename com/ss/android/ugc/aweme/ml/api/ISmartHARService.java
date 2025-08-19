package com.ss.android.ugc.aweme.ml.api;

import X.InterfaceC19954612vd;
import X.InterfaceC199913133s;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public interface ISmartHARService {
    void addPredictListener(InterfaceC19954612vd interfaceC19954612vd);

    void addSensorChangedListener(InterfaceC199913133s interfaceC199913133s);

    void checkAndInit();

    boolean enable();

    int getLastRangeMostStatus(int i, boolean z);

    List<Integer> getLastRangeStatus(int i, boolean z);

    Map<String, Float> getLastResult();

    ArrayList<float[]> getLastSensorValue(String str, int i);

    int getLastStatus();

    int getLastStatusForSubTask(int i);

    int getRecentlyStatus();

    void removePredictListener(InterfaceC19954612vd interfaceC19954612vd);

    boolean triggerSmartHarPredict(String str);
}
