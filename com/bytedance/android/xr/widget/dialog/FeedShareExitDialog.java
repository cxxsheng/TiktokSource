package com.bytedance.android.xr.widget.dialog;

import X.InterpolatorC836960Wlf;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.PopupWindow;
import com.bytedance.android.xr.widget.dialog.FeedShareExitDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class FeedShareExitDialog extends PopupWindow {
    public final int[] LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (isShowing()) {
            LIZIZ(false);
        }
    }

    public static void LIZ(FeedShareExitDialog feedShareExitDialog) {
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareExitDialog(Context context) {
        super(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4533, (ViewGroup) null), -2, -2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new int[2];
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 215));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 213));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 214));
        setOutsideTouchable(true);
        setFocusable(true);
    }

    public final void LIZIZ(final boolean z) {
        float f;
        float f2;
        long j;
        InterpolatorC836960Wlf interpolatorC836960Wlf;
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            j = 250;
        } else {
            f = 1.0f;
            f2 = 0.0f;
            j = 300;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.1f, 1, 0.0f);
        if (z) {
            interpolatorC836960Wlf = new InterpolatorC836960Wlf(0.3f, 1.0f, 0.7f, 1.0f);
        } else {
            interpolatorC836960Wlf = new InterpolatorC836960Wlf(0.25f, 0.1f, 0.25f, 1.0f);
        }
        TimonTransmit.android_view_View_postDelayed((View) this.LIZJ.getValue(), new Runnable() { // from class: X.0xAV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedShareExitDialog feedShareExitDialog = this.a;
                feedShareExitDialog.LIZIZ = false;
                ((View) feedShareExitDialog.LIZJ.getValue()).clearAnimation();
                if (!z && this.a.isShowing()) {
                    FeedShareExitDialog feedShareExitDialog2 = this.a;
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        FeedShareExitDialog.LIZ(feedShareExitDialog2);
                        return;
                    }
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZ(feedShareExitDialog2);
                    }
                    FeedShareExitDialog.LIZ(feedShareExitDialog2);
                }
            }
        }, j);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(j);
        animationSet.setInterpolator(interpolatorC836960Wlf);
        ((View) this.LIZJ.getValue()).startAnimation(animationSet);
    }
}
