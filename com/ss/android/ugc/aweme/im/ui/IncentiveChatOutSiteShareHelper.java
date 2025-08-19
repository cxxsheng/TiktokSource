package com.ss.android.ugc.aweme.im.ui;

import Y.ACallableS437S0100000_51;
import android.content.Context;
import bolts.Task;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS225S1100000_51;

/* loaded from: classes48.dex */
public final class IncentiveChatOutSiteShareHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str) {
        if (str != null && str.length() != 0) {
            ALambdaS225S1100000_51 aLambdaS225S1100000_51 = new ALambdaS225S1100000_51(context, str, 15);
            if (MainThreadPostUtils.LIZ()) {
                aLambdaS225S1100000_51.invoke();
            } else {
                Task.call(new ACallableS437S0100000_51((Function0) aLambdaS225S1100000_51, 2), Task.UI_THREAD_EXECUTOR);
            }
        }
    }
}
