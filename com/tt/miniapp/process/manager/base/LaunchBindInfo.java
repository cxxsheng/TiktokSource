package com.tt.miniapp.process.manager.base;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LaunchBindInfo {
    public final long activeRt;
    public final String appId;
    public final Class<? extends Activity> bindActivityClass;
    public final boolean isForeground;
    public final LaunchInfo launchInfo;
    public final Integer pid;
    public final LaunchStatus status;
    public final String uniqueId;
    public final long versionCode;

    public final LaunchInfo component1() {
        return this.launchInfo;
    }

    public final String component2() {
        return this.appId;
    }

    public final LaunchStatus component3() {
        return this.status;
    }

    public final boolean component4() {
        return this.isForeground;
    }

    public final long component5() {
        return this.versionCode;
    }

    public final long component6() {
        return this.activeRt;
    }

    public final Integer component7() {
        return this.pid;
    }

    public final Class<? extends Activity> component8() {
        return this.bindActivityClass;
    }

    public final String component9() {
        return this.uniqueId;
    }

    public final LaunchBindInfo copy(LaunchInfo launchInfo, String appId, LaunchStatus status, boolean z, long j, long j2, Integer num, Class<? extends Activity> cls, String str) {
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new LaunchBindInfo(launchInfo, appId, status, z, j, j2, num, cls, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaunchBindInfo)) {
            return false;
        }
        LaunchBindInfo launchBindInfo = (LaunchBindInfo) obj;
        return Intrinsics.areEqual(this.launchInfo, launchBindInfo.launchInfo) && Intrinsics.areEqual(this.appId, launchBindInfo.appId) && Intrinsics.areEqual(this.status, launchBindInfo.status) && this.isForeground == launchBindInfo.isForeground && this.versionCode == launchBindInfo.versionCode && this.activeRt == launchBindInfo.activeRt && Intrinsics.areEqual(this.pid, launchBindInfo.pid) && Intrinsics.areEqual(this.bindActivityClass, launchBindInfo.bindActivityClass) && Intrinsics.areEqual(this.uniqueId, launchBindInfo.uniqueId);
    }

    public int hashCode() {
        int iHashCode = ((((this.launchInfo.hashCode() * 31) + this.appId.hashCode()) * 31) + this.status.hashCode()) * 31;
        int i = this.isForeground ? 1231 : 1237;
        long j = this.versionCode;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.activeRt;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Integer num = this.pid;
        int iHashCode2 = (i3 + (num == null ? 0 : num.hashCode())) * 31;
        Class<? extends Activity> cls = this.bindActivityClass;
        int iHashCode3 = (iHashCode2 + (cls == null ? 0 : cls.hashCode())) * 31;
        String str = this.uniqueId;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchBindInfo(launchInfo=");
        sb.append(this.launchInfo);
        sb.append(", appId=");
        sb.append(this.appId);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", isForeground=");
        sb.append(this.isForeground);
        sb.append(", versionCode=");
        sb.append(this.versionCode);
        sb.append(", activeRt=");
        sb.append(this.activeRt);
        sb.append(", pid=");
        sb.append(this.pid);
        sb.append(", bindActivityClass=");
        sb.append(this.bindActivityClass);
        sb.append(", uniqueId=");
        sb.append(this.uniqueId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LaunchBindInfo(LaunchInfo launchInfo, String appId, LaunchStatus status, boolean z, long j, long j2, Integer num, Class<? extends Activity> cls, String str) {
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.launchInfo = launchInfo;
        this.appId = appId;
        this.status = status;
        this.isForeground = z;
        this.versionCode = j;
        this.activeRt = j2;
        this.pid = num;
        this.bindActivityClass = cls;
        this.uniqueId = str;
    }
}
