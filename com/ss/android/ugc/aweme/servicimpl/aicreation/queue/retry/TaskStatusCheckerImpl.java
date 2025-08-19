package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import X.C0GTX;
import android.content.Context;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import kotlin.jvm.internal.ALambdaS16S3100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TaskStatusCheckerImpl {
    public static final TaskStatusCheckerImpl LIZ = new TaskStatusCheckerImpl();

    public final boolean LIZ(Long l) {
        if (!AIGCRetryConfig.LIZ()) {
            return false;
        }
        if (l != null && l.longValue() > 0 && NetworkUtils.getServerTime() - l.longValue() <= ((C0GTX) AIGCRetryConfig.LIZIZ.getValue()).LIZIZ()) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(Context context, String enterFrom, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS16S3100000_9(context, str, enterFrom, str2, 0));
    }
}
