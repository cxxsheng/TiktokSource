package com.bytedance.bdlocation.network.model;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes41.dex */
public class RefreshBaseStationInfo {
    public BaseStation mBaseStation;
    public CountDownLatch downLatch = new CountDownLatch(1);
    public int mRequestCellInfoResult = 0;

    public BaseStation getBaseStation() {
        return this.mBaseStation;
    }

    public int getRequestCellInfoResult() {
        return this.mRequestCellInfoResult;
    }

    public void setBaseStation(BaseStation baseStation) {
        this.mBaseStation = baseStation;
    }

    public void setRequestCellInfoResult(int i) {
        this.mRequestCellInfoResult = i;
    }
}
