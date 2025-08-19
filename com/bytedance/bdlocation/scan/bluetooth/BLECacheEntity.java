package com.bytedance.bdlocation.scan.bluetooth;

import java.util.List;

/* loaded from: classes41.dex */
public class BLECacheEntity {
    public List<BDBleInfo> bleInfoList;
    public long timeStamp;

    public List<BDBleInfo> getBleInfoList() {
        return this.bleInfoList;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public void setBleInfoList(List<BDBleInfo> list) {
        this.bleInfoList = list;
    }

    public void setTimeStamp(long j) {
        this.timeStamp = j;
    }
}
