package com.bytedance.ies.bullet.ug;

import Y.ACallableS412S0100000_25;
import android.content.Context;
import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BulletOptimize {
    public static final BulletOptimize INSTANCE = new BulletOptimize();
    public static BulletOptimizeConfig LIZ;

    public final synchronized void onBootFinish(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final synchronized void onLogin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void updateConfig(Context context, BulletOptimizeConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Task.callInBackground(new ACallableS412S0100000_25(context, config, 3));
    }
}
