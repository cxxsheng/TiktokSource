package com.tt.miniapp.process.manager.base;

import android.app.Activity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LaunchActivityInfo {
    public final Class<? extends Activity> activityClz;
    public final boolean isHostStack;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isHostStack), this.activityClz};
    }

    public final boolean component1() {
        return this.isHostStack;
    }

    public final Class<? extends Activity> component2() {
        return this.activityClz;
    }

    public final LaunchActivityInfo copy(boolean z, Class<? extends Activity> activityClz) {
        Intrinsics.checkNotNullParameter(activityClz, "activityClz");
        return new LaunchActivityInfo(z, activityClz);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LaunchActivityInfo) {
            return CheckNpe.checkEqual(((LaunchActivityInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LaunchActivityInfo:%s,%s", getObjects());
    }

    public LaunchActivityInfo(boolean z, Class<? extends Activity> activityClz) {
        Intrinsics.checkNotNullParameter(activityClz, "activityClz");
        this.isHostStack = z;
        this.activityClz = activityClz;
    }
}
