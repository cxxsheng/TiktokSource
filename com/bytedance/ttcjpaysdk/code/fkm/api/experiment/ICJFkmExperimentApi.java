package com.bytedance.ttcjpaysdk.code.fkm.api.experiment;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public interface ICJFkmExperimentApi {
    void authorizeBluetooth();

    int getAvailableBatchCodeCount();

    List<Pair<String, String>> getBatchCodeList();

    String getFkmOfflineData(String str, boolean z);

    boolean isBatchCodeMode();

    void registerModeChangeListener(Function1<? super Boolean, Unit> function1);

    void removeOfflineCodeData();

    void setScreenshotSwitch(boolean z);

    void updateOfflineCodeData(String str);
}
