package com.ss.android.ugc.aweme.lancet;

import X.C699102hO;
import android.os.Looper;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class MainLooperLancet {
    public static Looper mainLooper;

    public static Looper getMainLooper() {
        if (C699102hO.LIZ == 1) {
            Looper looper = mainLooper;
            if (looper == null) {
                Looper looper2 = (Looper) Origin.call();
                mainLooper = looper2;
                return looper2;
            }
            return looper;
        }
        return (Looper) Origin.call();
    }
}
