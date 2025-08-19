package com.ss.android.ugc.aweme.target.adapt;

import X.C840820Wrt;
import android.os.Build;

/* loaded from: classes3.dex */
public final class TargetSdkAdaptKt {
    public static final boolean needAdaptToTarget33() {
        if (Build.VERSION.SDK_INT >= 33 && C840820Wrt.LIZJ().getApplicationInfo().targetSdkVersion >= 33) {
            return true;
        }
        return false;
    }

    public static final boolean needAdaptToTarget34() {
        if (Build.VERSION.SDK_INT >= 34 && C840820Wrt.LIZJ().getApplicationInfo().targetSdkVersion >= 34) {
            return true;
        }
        return false;
    }
}
