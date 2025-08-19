package com.ss.android.ugc.aweme.im.sdk.chat.location.utils;

import android.app.Activity;
import android.os.Build;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS367S0300000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LocationPermissionUtil {
    public static final LocationPermissionUtil LIZ = new LocationPermissionUtil();

    public static void LIZ(Activity context, String bpeaCert, Callback callback, Function0 function0) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String[] strArr = new String[2];
        strArr[0] = "android.permission.ACCESS_FINE_LOCATION";
        if (Build.VERSION.SDK_INT >= 31) {
            str = "android.permission.ACCESS_COARSE_LOCATION";
        } else {
            str = null;
        }
        strArr[1] = str;
        PlatformAbility.LIZIZ.getPermission().LJII(context, bpeaCert, ArraysKt___ArraysKt.filterNotNull(strArr), new ALambdaS367S0300000_36(callback, (Callback<Boolean>) context, (Activity) function0, (Function0<Unit>) 1));
    }
}
