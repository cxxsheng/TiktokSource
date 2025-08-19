package com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger;

import X.C151W;
import android.app.Activity;
import android.os.SystemClock;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.ALambdaS872S0100000_41;

/* loaded from: classes37.dex */
public final class PollingTrigger$mAppLifecycleCallback$1 extends EmptyLifecycleCallback {
    public final /* synthetic */ PollingTrigger a;

    public PollingTrigger$mAppLifecycleCallback$1(PollingTrigger pollingTrigger) {
        this.a = pollingTrigger;
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        PollingTrigger pollingTrigger = this.a;
        long j = pollingTrigger.LJIIJ;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PollingTrigger pollingTrigger2 = this.a;
        pollingTrigger.LIZLLL = j - (jElapsedRealtime - pollingTrigger2.LIZJ);
        pollingTrigger2.LJ = SystemClock.elapsedRealtime();
        ScheduledFuture<?> scheduledFuture = this.a.LJFF;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.a.LJI.set(true);
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        ScheduledFuture<?> scheduledFuture = this.a.LJFF;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.a.LJI.set(true);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PollingTrigger pollingTrigger = this.a;
        long j = jElapsedRealtime - pollingTrigger.LJ;
        if (j >= pollingTrigger.LIZLLL) {
            C151W.LIZIZ(new ALambdaS872S0100000_41(this, BuildConfig.VERSION_CODE));
            return;
        }
        pollingTrigger.LJFF = C151W.LIZ(this.a.LIZLLL - j, pollingTrigger.LIZIZ());
        this.a.LJI.set(false);
    }
}
