package com.ss.android.ugc.aweme.pad_impl.feed.unread;

import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class ReplaceRequestDispatcher {
    public static Job LIZ;

    public static void LIZ(Function0 windowType, AvailableWindowSize windowSize) {
        Intrinsics.checkNotNullParameter(windowType, "windowType");
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        Job job = LIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LIZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new ReplaceRequestDispatcher$emit$1(windowType, windowSize, null), 3, null);
    }
}
