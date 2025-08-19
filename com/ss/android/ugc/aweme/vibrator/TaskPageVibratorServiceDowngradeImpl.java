package com.ss.android.ugc.aweme.vibrator;

import X.C964490b64;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TaskPageVibratorServiceDowngradeImpl implements ITaskPageVibratorService {
    public static volatile TaskPageVibratorServiceDowngradeImpl LIZ;

    public static TaskPageVibratorServiceDowngradeImpl LIZ() {
        if (LIZ == null) {
            synchronized (TaskPageVibratorServiceDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new TaskPageVibratorServiceDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.vibrator.ITaskPageVibratorService
    public void onFeedBackEvent(String position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
    }

    @Override // com.ss.android.ugc.aweme.vibrator.ITaskPageVibratorService
    public final void tryPlayContinuousWithDuration(String position, C964490b64 c964490b64) {
        Intrinsics.checkNotNullParameter(position, "position");
    }
}
