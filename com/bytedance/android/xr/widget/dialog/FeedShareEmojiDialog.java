package com.bytedance.android.xr.widget.dialog;

import X.C1362040lRH;
import X.InterpolatorC836960Wlf;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.PopupWindow;
import com.bytedance.android.xr.widget.dialog.FeedShareEmojiDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class FeedShareEmojiDialog extends PopupWindow {
    public final Context LIZ;
    public boolean LIZIZ;
    public final int[] LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public C1362040lRH LJI;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (isShowing()) {
            LIZIZ(false);
        }
    }

    public static void LIZ(FeedShareEmojiDialog feedShareEmojiDialog) {
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareEmojiDialog(Context context) {
        super(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4531, (ViewGroup) null), -1, -2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = new int[2];
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 50));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 49));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 48));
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
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.8f, 1, 1.0f);
        if (z) {
            interpolatorC836960Wlf = new InterpolatorC836960Wlf(0.3f, 1.0f, 0.7f, 1.0f);
        } else {
            interpolatorC836960Wlf = new InterpolatorC836960Wlf(0.25f, 0.1f, 0.25f, 1.0f);
        }
        TimonTransmit.android_view_View_postDelayed((View) this.LIZLLL.getValue(), new Runnable() { // from class: X.0lWA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedShareEmojiDialog feedShareEmojiDialog = this.a;
                feedShareEmojiDialog.LIZIZ = false;
                ((View) feedShareEmojiDialog.LIZLLL.getValue()).clearAnimation();
                if (!z && this.a.isShowing()) {
                    FeedShareEmojiDialog feedShareEmojiDialog2 = this.a;
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        FeedShareEmojiDialog.LIZ(feedShareEmojiDialog2);
                        return;
                    }
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZ(feedShareEmojiDialog2);
                    }
                    FeedShareEmojiDialog.LIZ(feedShareEmojiDialog2);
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
        ((View) this.LIZLLL.getValue()).startAnimation(animationSet);
    }
}
