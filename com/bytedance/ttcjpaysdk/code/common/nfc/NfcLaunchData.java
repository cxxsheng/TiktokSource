package com.bytedance.ttcjpaysdk.code.common.nfc;

import android.content.Intent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NfcLaunchData {
    public final long LIZ;
    public final long LIZIZ;
    public final Intent LIZJ;
    public final String bootType;
    public final String callReferrer;
    public final long hostLaunchDurationMs;
    public final boolean isColdLaunch;
    public final boolean launchFromNewIntent;
    public final NfcRouteData routeData;

    public NfcLaunchData() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.bootType, Boolean.valueOf(this.isColdLaunch), Long.valueOf(this.LIZ), Long.valueOf(this.hostLaunchDurationMs), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.launchFromNewIntent), this.callReferrer, this.LIZJ, this.routeData};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NfcLaunchData) {
            return CheckNpe.checkEqual(((NfcLaunchData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NfcLaunchData:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getBootType() {
        return this.bootType;
    }

    public final String getCallReferrer() {
        return this.callReferrer;
    }

    public final long getHostLaunchDurationMs() {
        return this.hostLaunchDurationMs;
    }

    public final long getHostLaunchStartTimestamp() {
        return this.LIZ;
    }

    public final Intent getIntent() {
        return this.LIZJ;
    }

    public final boolean getLaunchFromNewIntent() {
        return this.launchFromNewIntent;
    }

    public final long getNfcLaunchStartTimestamp() {
        return this.LIZIZ;
    }

    public final NfcRouteData getRouteData() {
        return this.routeData;
    }

    public final boolean isColdLaunch() {
        return this.isColdLaunch;
    }

    public /* synthetic */ NfcLaunchData(int i) {
        this("", false, -1L, -1L, -1L, false, "", new Intent(), new NfcRouteData(0));
    }

    public NfcLaunchData(String bootType, boolean z, long j, long j2, long j3, boolean z2, String callReferrer, Intent intent, NfcRouteData routeData) {
        Intrinsics.checkNotNullParameter(bootType, "bootType");
        Intrinsics.checkNotNullParameter(callReferrer, "callReferrer");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        this.bootType = bootType;
        this.isColdLaunch = z;
        this.LIZ = j;
        this.hostLaunchDurationMs = j2;
        this.LIZIZ = j3;
        this.launchFromNewIntent = z2;
        this.callReferrer = callReferrer;
        this.LIZJ = intent;
        this.routeData = routeData;
    }
}
