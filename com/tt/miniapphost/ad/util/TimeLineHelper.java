package com.tt.miniapphost.ad.util;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TimeLineHelper {
    public final String adType;
    public final BdpAppContext appContext;
    public boolean hitRitidCache;
    public long initSdkSuccessTimeMillis;
    public long requestAdSuccessTimeMillis;
    public long requestRitIdSuccessTimeMillis;
    public long showSuccessTimeMillis;
    public long startTimeMillis;

    public final String getAdType() {
        return this.adType;
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final void initSdkSuccess() {
        this.initSdkSuccessTimeMillis = SystemClock.elapsedRealtime();
    }

    public final void requestAdSuccess() {
        this.requestAdSuccessTimeMillis = SystemClock.elapsedRealtime();
    }

    public final void showSuccess() {
        this.showSuccessTimeMillis = SystemClock.elapsedRealtime();
    }

    public final void startCreate() {
        this.startTimeMillis = SystemClock.elapsedRealtime();
    }

    public final void renderAdSuccess() {
        long j;
        long j2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        BdpAppContext bdpAppContext = this.appContext;
        String str = this.adType;
        long j3 = this.initSdkSuccessTimeMillis;
        long j4 = this.startTimeMillis;
        long j5 = j3 - j4;
        long j6 = this.requestRitIdSuccessTimeMillis;
        long j7 = j6 - j3;
        long j8 = this.requestAdSuccessTimeMillis;
        long j9 = j8 - j6;
        long j10 = this.showSuccessTimeMillis;
        if (j10 != 0) {
            j = j10 - j8;
        } else {
            j = 0;
        }
        if (j10 != 0) {
            j2 = jElapsedRealtime - j10;
        } else {
            j2 = jElapsedRealtime - j8;
        }
        AdEventServiceImpl.mpPangleBannerRequestTimeLine(bdpAppContext, str, j5, j7, j9, j, j2, jElapsedRealtime - j4, this.hitRitidCache);
    }

    public final void requestSuccess(boolean z) {
        this.hitRitidCache = z;
        this.requestRitIdSuccessTimeMillis = SystemClock.elapsedRealtime();
    }

    public TimeLineHelper(BdpAppContext appContext, String adType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.appContext = appContext;
        this.adType = adType;
    }
}
