package com.ss.android.ugc.aweme.brickinter;

import java.util.HashMap;

/* loaded from: classes20.dex */
public interface ISearchMonitorService {
    HashMap<String, Long> getComponentDidMountMap();

    HashMap<String, Long> getMonitorStartMap();

    void monitorBridgeError(Exception exc, String str);

    void onSearchClicked();

    void onStartLoadIntermediatePage(boolean z);
}
