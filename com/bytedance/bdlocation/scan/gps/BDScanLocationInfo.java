package com.bytedance.bdlocation.scan.gps;

import android.os.SystemClock;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class BDScanLocationInfo {
    public volatile BDLocation aMapLocation;
    public final boolean gpsUseContinuous;
    public final String locateId;
    public volatile BDLocation sysLocation;
    public final List<BDGpsInfo> mGpsInfoList = new ArrayList(8);
    public final List<BDLocation> mGpsLocationList = new ArrayList(8);
    public final List<BDGnssInfo> mGnssInfoList = new ArrayList(16);
    public final List<Long> mGpsInfoReportClocks = new ArrayList(8);

    public enum TakeStrategy {
        firstResult,
        lastResult
    }

    public BDLocation getAMapLocation() {
        return this.aMapLocation;
    }

    public String getLocateId() {
        return this.locateId;
    }

    public BDLocation getSysLocation() {
        return this.sysLocation;
    }

    public boolean isContinuousGps() {
        return this.gpsUseContinuous;
    }

    public void cleanGnssInfo() {
        synchronized (this.mGnssInfoList) {
            this.mGnssInfoList.clear();
        }
    }

    public void cleanGpsInfo() {
        synchronized (this.mGpsInfoList) {
            this.mGpsInfoList.clear();
        }
    }

    public void cleanGpsLocation() {
        synchronized (this.mGpsLocationList) {
            this.mGpsLocationList.clear();
        }
    }

    public List<BDGnssInfo> getGnssInfoList() {
        ArrayList arrayList;
        synchronized (this.mGnssInfoList) {
            arrayList = new ArrayList(this.mGnssInfoList);
        }
        return arrayList;
    }

    public List<BDGpsInfo> getGpsInfo() {
        ArrayList arrayList;
        synchronized (this.mGpsInfoList) {
            arrayList = new ArrayList(this.mGpsInfoList);
        }
        return arrayList;
    }

    public List<Long> getGpsInfoReportClocks() {
        ArrayList arrayList;
        synchronized (this.mGpsInfoReportClocks) {
            arrayList = new ArrayList(this.mGpsInfoReportClocks);
        }
        return arrayList;
    }

    public List<BDLocation> getGpsLocation() {
        ArrayList arrayList;
        synchronized (this.mGpsLocationList) {
            arrayList = new ArrayList(this.mGpsLocationList);
        }
        return arrayList;
    }

    /* renamed from: com.bytedance.bdlocation.scan.gps.BDScanLocationInfo$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$bdlocation$scan$gps$BDScanLocationInfo$TakeStrategy;

        static {
            int[] iArr = new int[TakeStrategy.values().length];
            $SwitchMap$com$bytedance$bdlocation$scan$gps$BDScanLocationInfo$TakeStrategy = iArr;
            try {
                iArr[TakeStrategy.firstResult.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.sca.gps.BDScanLocationInfo$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$bdlocation$scan$gps$BDScanLocationInfo$TakeStrategy[TakeStrategy.lastResult.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bdl.sca.gps.BDScanLocationInfo$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public void setAMapLocation(BDLocation bDLocation) {
        this.aMapLocation = bDLocation;
    }

    public void setSysLocation(BDLocation bDLocation) {
        this.sysLocation = bDLocation;
    }

    public void addGnssInfo(BDGnssInfo bDGnssInfo) {
        synchronized (this.mGnssInfoList) {
            this.mGnssInfoList.add(bDGnssInfo);
        }
    }

    public void addGpsLocation(BDLocation bDLocation) {
        synchronized (this.mGpsLocationList) {
            this.mGpsLocationList.add(bDLocation);
        }
    }

    public BDGpsInfo takeGpsInfo(TakeStrategy takeStrategy) {
        BDGpsInfo bDGpsInfo;
        synchronized (this.mGpsInfoList) {
            bDGpsInfo = (BDGpsInfo) takeFromSequence(this.mGpsInfoList, takeStrategy);
        }
        return bDGpsInfo;
    }

    public BDLocation takeGpsLocation(TakeStrategy takeStrategy) {
        BDLocation bDLocation;
        synchronized (this.mGpsLocationList) {
            bDLocation = (BDLocation) takeFromSequence(this.mGpsLocationList, takeStrategy);
        }
        return bDLocation;
    }

    public void addGpsInfo(BDGpsInfo bDGpsInfo) {
        synchronized (this.mGpsInfoList) {
            this.mGpsInfoList.add(bDGpsInfo);
        }
        synchronized (this.mGpsInfoReportClocks) {
            this.mGpsInfoReportClocks.add(Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    public BDGnssInfo findNearbyGnssInfo(BDGpsInfo bDGpsInfo) {
        ArrayList arrayList;
        if (bDGpsInfo == null) {
            return null;
        }
        synchronized (this.mGnssInfoList) {
            arrayList = new ArrayList(this.mGnssInfoList);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        BDGnssInfo bDGnssInfo = (BDGnssInfo) arrayList.get(0);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            BDGnssInfo bDGnssInfo2 = (BDGnssInfo) arrayList.get(size);
            if (bDGpsInfo.callbackClock > bDGnssInfo2.callbackClock) {
                return bDGnssInfo2;
            }
        }
        return bDGnssInfo;
    }

    public BDScanLocationInfo(String str, boolean z) {
        this.locateId = str;
        this.gpsUseContinuous = z;
    }

    private <T> T takeFromSequence(List<T> list, TakeStrategy takeStrategy) {
        if (!list.isEmpty()) {
            int i = AnonymousClass1.$SwitchMap$com$bytedance$bdlocation$scan$gps$BDScanLocationInfo$TakeStrategy[takeStrategy.ordinal()];
            int size = 0;
            if (i != 1 && i == 2) {
                size = list.size() - 1;
            }
            return list.get(size);
        }
        return null;
    }
}
