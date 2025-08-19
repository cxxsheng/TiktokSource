package com.ss.android.ugc.aweme.ecommerce.im.edit.preview;

import X.AbstractActivityC706820RhF;
import X.C683660Qkz;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceIMPreviewSavePermissionHelper {
    public final FragmentActivity LIZ;

    public ECommerceIMPreviewSavePermissionHelper(AbstractActivityC706820RhF activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }

    public final void LIZ(Function0<Unit> onSuccess, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (Build.VERSION.SDK_INT >= 30) {
            onSuccess.invoke();
            return;
        }
        FragmentActivity activity = this.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!CreativePermissionManager.LJIIJJI(10, activity)) {
            C683660Qkz.LIZIZ(this.LIZ, new ALambdaS847S0100000_16(onSuccess, (Function0<Unit>) 262), new ALambdaS847S0100000_16(onFail, (Function0<Unit>) 263), true);
        } else {
            onSuccess.invoke();
        }
    }
}
