package com.ss.android.ugc.aweme.im.sdk.msgdetail.util;

import X.AbstractC1681660tkn;
import X.C0XUJ;
import X.C1681900tlB;
import X.C2350161GsN;
import X.C23573095k;
import X.C792870Uwk;
import X.RunnableC1681910tlC;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class StoryVideoSeekBarUtil extends AbstractC1681660tkn {
    public final CustomizedUISeekBar a;
    public final TTVideoPlayerManager b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public int g;
    public boolean h;
    public final RunnableC1681910tlC i;
    public final Lazy j;

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tlC] */
    public StoryVideoSeekBarUtil(C1681900tlB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params.LIZ;
        this.b = params.LIZIZ;
        this.c = params.LIZJ;
        this.d = params.LIZLLL;
        this.e = params.LJ;
        this.f = params.LJFF;
        this.g = 1;
        this.i = new Runnable() { // from class: X.0tlC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.LJFF(SeekBarState.Action.TIMEOUT);
            }
        };
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(451));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.h = true;
        if (seekBar != null) {
            this.g = seekBar.getProgress();
        }
        TimonTransmit.android_view_View_removeCallbacks(this.a, this.i);
        this.a.LJFF(SeekBarState.Action.DRAG);
        LinearLayout linearLayout = this.c;
        linearLayout.setAlpha(0.0f);
        linearLayout.setTranslationX(0.0f);
        linearLayout.setTranslationY(C23573095k.LIZIZ(12));
        linearLayout.setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = linearLayout.animate().alpha(1.0f).setDuration(400L).setInterpolator((C0XUJ) this.j.getValue()).translationY(C23573095k.LIZIZ(0));
        if (viewPropertyAnimatorTranslationY != null) {
            viewPropertyAnimatorTranslationY.start();
        }
        this.d.setTextSize(1, 24.0f);
        this.e.setTextSize(1, 24.0f);
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C23573095k.LIZLLL(5);
            layoutParams.height = C23573095k.LIZLLL(17);
        }
        C792870Uwk c792870Uwk = C792870Uwk.LIZ;
        int iLIZJ = C792870Uwk.LIZJ(this.b.c.a.getDuration());
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(c792870Uwk.LIZLLL(this.g / 100.0f, iLIZJ));
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setText(c792870Uwk.LIZ(iLIZJ, false));
        }
    }

    @Override // X.AbstractC1681660tkn
    public final void LIZJ(SeekBar seekBar, boolean z) {
        this.a.setTracking(false);
        Integer numValueOf = Integer.valueOf(this.a.getMax());
        if (numValueOf.intValue() > 0) {
            int iIntValue = numValueOf.intValue();
            this.a.setLastProgress((r2.getProgress() / iIntValue) * 100);
        }
        if (seekBar != null) {
            int iIntValue2 = Integer.valueOf(seekBar.getProgress()).intValue();
            TTVideoPlayerManager tTVideoPlayerManager = this.b;
            if (tTVideoPlayerManager != null) {
                C2350161GsN c2350161GsN = tTVideoPlayerManager.c;
                c2350161GsN.a.seekTo((int) ((iIntValue2 / 10000) * tTVideoPlayerManager.c.a.getDuration()), c2350161GsN);
            }
        }
        this.h = false;
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        this.a.LJFF(SeekBarState.Action.RELEASE);
        TimonTransmit.android_view_View_postDelayed(this.a, this.i, 2000L);
        if (!this.b.LJIIIZ()) {
            this.b.LJIIJJI();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (this.h) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(C792870Uwk.LIZ.LIZLLL(i / 100.0f, C792870Uwk.LIZJ(this.b.c.a.getDuration())));
            }
            this.g = i;
        }
    }
}
