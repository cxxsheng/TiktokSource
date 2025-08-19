package com.bytedance.ies.ugc.aweme.commercialize.splash.util;

import X.C1232730i4i;
import X.C1232760i4l;
import X.C18U6;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableInterceptPlayOnNormalColdStartOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.LiteMaskInterceptVideoExp;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAdPlayInterceptController {
    public boolean LIZ;
    public final WeakReference<Activity> LIZIZ;
    public final Lazy LIZJ;

    public static boolean LIZ() {
        boolean z;
        boolean z2;
        Lazy<SplashStateMachine> lazy = SplashStateMachine.LIZLLL;
        C18U6 c18u6 = lazy.getValue().LIZ.LIZIZ.LJIIL;
        if (c18u6 != null) {
            z = c18u6.LJII;
        } else {
            z = false;
        }
        C18U6 c18u62 = lazy.getValue().LIZ.LIZIZ.LJIIL;
        if (c18u62 != null) {
            z2 = c18u62.LJIIIZ;
        } else {
            z2 = false;
        }
        Lazy lazy2 = EnableInterceptPlayOnNormalColdStartOpt.LIZ;
        if (z && z2 && ((Boolean) EnableInterceptPlayOnNormalColdStartOpt.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return ((Boolean) LiteMaskInterceptVideoExp.LIZ.getValue()).booleanValue();
    }

    public SplashAdPlayInterceptController(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZIZ = new WeakReference<>(activity);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(68));
    }

    public final void LIZIZ(boolean z) {
        Activity activity;
        if (!LIZ() || (activity = this.LIZIZ.get()) == null || this.LIZ == z || !(activity instanceof FragmentActivity)) {
            return;
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptPlay: ");
        sb.append(z);
        splashAdLogger.i("SplashAdPlayInterceptController", StringBuilderCache.release(sb));
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        C1232760i4l c1232760i4lLIZ = C1232730i4i.LIZ(fragmentActivity);
        c1232760i4lLIZ.Yk1(z);
        String value = c1232760i4lLIZ.b.getValue();
        if (value == null) {
            value = "";
        }
        if (!z && value.length() > 0) {
            ((IInterceptVideoPlay) this.LIZJ.getValue()).LIZIZ(false, value, "splash_ad", fragmentActivity, false, true, null);
            c1232760i4lLIZ.b.setValue("");
        }
        this.LIZ = z;
    }
}
