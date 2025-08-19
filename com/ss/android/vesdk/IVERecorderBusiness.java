package com.ss.android.vesdk;

import X.InterfaceC1761510vpa;
import com.ss.android.vesdk.entities.VERecorderContext;
import com.ss.android.vesdk.listener.VERetCallback;

/* loaded from: classes30.dex */
public interface IVERecorderBusiness extends InterfaceC1761510vpa {
    void addCommonCallBack(VERecorderCommonCallBack vERecorderCommonCallBack);

    int init(VERecorderContext vERecorderContext);

    int release();

    int releaseGPUResources(VERetCallback vERetCallback);

    void removeCommonCallBack(VERecorderCommonCallBack vERecorderCommonCallBack);

    void setRecordMode(int i);

    int start();

    int stop();

    int uninit();
}
