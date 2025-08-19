package com.bytedance.qss.common.device;

import X.C0G0I;
import X.C0WT1;
import android.content.Context;
import android.content.res.Resources;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DeviceUtils {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        Intrinsics.checkExpressionValueIsNotNull(Locale.getDefault(), "Locale.getDefault()");
        Context context = C0WT1.LIZIZ;
        if (context == null) {
            Intrinsics.throwNpe();
        }
        LIZ = C0G0I.LIZ(AFLambdaS318S0000000_20.get$arr$(133));
        LIZIZ = C0G0I.LIZ(AFLambdaS318S0000000_20.get$arr$(132));
        Resources resources = context.getResources();
        if (resources != null) {
            resources.getDisplayMetrics();
        }
        LIZJ = C0G0I.LIZ(AFLambdaS318S0000000_20.get$arr$(131));
    }
}
