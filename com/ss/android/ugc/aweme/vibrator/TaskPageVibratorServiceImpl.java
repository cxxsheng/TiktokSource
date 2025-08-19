package com.ss.android.ugc.aweme.vibrator;

import X.C1013180cMb;
import X.C964490b64;
import android.content.Context;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.openadsdk.playable.SensorHub;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TaskPageVibratorServiceImpl implements ITaskPageVibratorService {
    public static final C1013180cMb Companion = new Object() { // from class: X.0cMb
    };

    public boolean supportsHaptics(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SensorHub.supportsHaptics(context);
    }

    public void playTransientWithIntensity(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        SensorHub.playTransientWithIntensity(context, i);
    }

    @Override // com.ss.android.ugc.aweme.vibrator.ITaskPageVibratorService
    public void onFeedBackEvent(String position, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(position, "position");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", position);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_user_gold_shake_feedback", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.vibrator.TaskPageVibratorServiceImpl", "com.ss.android.ugc.aweme.vibrator.TaskPageVibratorServiceImpl", "onFeedBackEvent", "(Ljava/lang/String;Z)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.vibrator.ITaskPageVibratorService
    public void tryPlayContinuousWithDuration(String position, C964490b64 c964490b64) {
        Boolean boolLIZIZ;
        Integer numLIZJ;
        Long lLIZ;
        int iIntValue;
        long jLongValue;
        Intrinsics.checkNotNullParameter(position, "position");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable = ");
        String strLIZLLL = null;
        if (c964490b64 != null) {
            boolLIZIZ = c964490b64.LIZIZ();
        } else {
            boolLIZIZ = null;
        }
        sb.append(boolLIZIZ);
        sb.append(", intensity = ");
        if (c964490b64 != null) {
            numLIZJ = c964490b64.LIZJ();
        } else {
            numLIZJ = null;
        }
        sb.append(numLIZJ);
        sb.append(", duration = ");
        if (c964490b64 != null) {
            lLIZ = c964490b64.LIZ();
        } else {
            lLIZ = null;
        }
        sb.append(lLIZ);
        sb.append(", style = ");
        if (c964490b64 != null) {
            strLIZLLL = c964490b64.LIZLLL();
        }
        sb.append(strLIZLLL);
        ALog.i("TaskPageVibratorServiceImpl", StringBuilderCache.release(sb));
        if (c964490b64 != null) {
            Boolean boolLIZIZ2 = c964490b64.LIZIZ();
            boolean z = false;
            if (boolLIZIZ2 != null && boolLIZIZ2.booleanValue()) {
                Integer numLIZJ2 = c964490b64.LIZJ();
                if (numLIZJ2 != null) {
                    iIntValue = numLIZJ2.intValue();
                    if (iIntValue >= 0 && iIntValue < 256) {
                    }
                    onFeedBackEvent(position, z);
                }
                iIntValue = 50;
                Long lLIZ2 = c964490b64.LIZ();
                if (lLIZ2 != null) {
                    jLongValue = lLIZ2.longValue();
                } else {
                    jLongValue = 30;
                }
                if (supportsHaptics(UGFileUtilsKt.getContext())) {
                    playContinuousWithDuration(UGFileUtilsKt.getContext(), jLongValue, iIntValue);
                    z = true;
                }
                onFeedBackEvent(position, z);
            }
        }
    }

    public void playContinuousWithDuration(Context context, long j, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        SensorHub.playContinuousWithDuration(context, j, i);
    }
}
