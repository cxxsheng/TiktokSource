package com.huawei.hms.support.api.safetydetect;

import android.app.Activity;
import android.content.Context;
import com.huawei.hms.support.api.safetydetect.p017default.u;
import com.huawei.hms.utils.Checker;

/* loaded from: classes3.dex */
public class SafetyDetect {
    public static SafetyDetectClient getClient(Activity activity) {
        Checker.assertNonNull(activity);
        return new a(activity, new u());
    }

    public static SafetyDetectClient getClient(Context context) {
        Checker.assertNonNull(context);
        return new a(context, new u());
    }
}
