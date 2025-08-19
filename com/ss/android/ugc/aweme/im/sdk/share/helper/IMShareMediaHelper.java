package com.ss.android.ugc.aweme.im.sdk.share.helper;

import Y.ACallableS110S0200000_13;
import Y.AContinuationS300S0200000_12;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes5.dex */
public final class IMShareMediaHelper {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(final List<String> list, final List<String> list2, final Function1<? super String, Unit> function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("input params, covList: ");
        sb.append(list);
        sb.append(", filePathList: ");
        sb.append(list2);
        IMLog.i("IMShareMediaHelper", StringBuilderCache.release(sb));
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            Runnable runnable = new Runnable() { // from class: X.0JiG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImTask.callInBackground("IMShareMediaHelper_shareLocalVideo", new ACallableS110S0200000_13(list, list2, 13)).continueWith(new AContinuationS300S0200000_12(list, function1, 4), Task.UI_THREAD_EXECUTOR);
                }
            };
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getAvTools().LJIIZILJ()) {
                runnable.run();
            } else {
                platformAbility.getAvTools().LJIIIZ(false, null, new ALambdaS888S0100000_4(runnable, 300), AFLambdaS309S0000000_12.get$arr$(264));
            }
        }
    }
}
