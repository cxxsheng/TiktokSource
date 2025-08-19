package com.ss.android.ugc.aweme.im.sdk.group.utils;

import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS180S0101000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ViewExtentionKt {
    public static final boolean LIZIZ(DialogFragment dialogFragment) {
        Dialog dialog;
        if (dialogFragment == null || !dialogFragment.isAdded() || dialogFragment.isHidden() || (dialog = dialogFragment.getDialog()) == null || !dialog.isShowing()) {
            return false;
        }
        return true;
    }

    public static final View LIZ(int i, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragment.requireView(), i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static final Lazy LIZJ(int i, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS180S0101000_36(fragment, i, 8));
    }

    public static final <T extends View> Lazy<T> LIZLLL(Dialog dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "<this>");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS180S0101000_36(dialog, i, 9));
    }
}
