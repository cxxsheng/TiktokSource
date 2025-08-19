package com.ss.android.ugc.aweme.sticker.utils;

import X.C1FA1;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS596S0200000_20;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PermissionUtilsKt {
    public static void ensureStoragePermission$default(FragmentActivity activity, C1FA1 c1fa1, Boolean bool, Function0 function0, Function0 onPermissionGranted, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = Boolean.TRUE;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onPermissionGranted, "onPermissionGranted");
        if (c1fa1 == null) {
            int i2 = Build.VERSION.SDK_INT;
            if ((i2 >= 33 && (ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_IMAGES") == 0 || ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_VIDEO") == 0 || (i2 >= 34 && ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0))) || ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                onPermissionGranted.invoke();
                return;
            }
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                CukaieToast.LJ.getClass();
                new CukaieToast(activity, activity.getString(R.string.__res_0x7f1166c4), 0, 1).LIZ();
            }
            if (function0 == null) {
                return;
            }
            function0.invoke();
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        new ALambdaS881S0100000_50(function0, (Function0<Unit>) 317);
        new ALambdaS881S0100000_50(function0, (Function0<Unit>) 318);
        new ALambdaS596S0200000_20(onPermissionGranted, (Function0<Unit>) function0, (Function0<Unit>) 5);
        c1fa1.LIZ();
    }
}
