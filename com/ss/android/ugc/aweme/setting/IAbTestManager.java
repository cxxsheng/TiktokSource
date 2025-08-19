package com.ss.android.ugc.aweme.setting;

/* loaded from: classes21.dex */
public interface IAbTestManager {
    void addAbTestDataListener(IAbTestDataListener iAbTestDataListener);

    void loadData();

    void onAbTestCompleteEvent(boolean z);

    void reloadData();

    void removeAbTestDataListener(IAbTestDataListener iAbTestDataListener);
}
