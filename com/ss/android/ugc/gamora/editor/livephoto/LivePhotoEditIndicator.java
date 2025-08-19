package com.ss.android.ugc.gamora.editor.livephoto;

import X.C0XNL;
import X.RunnableC1369930le0;
import X.RunnableC1369940le1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.livephoto.LivePhotoEditIndicator;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class LivePhotoEditIndicator extends StyleTextView {
    public boolean b;
    public RunnableC1369930le0 c;
    public Integer d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final RunnableC1369940le1 h;
    public final RunnableC1369930le0 i;

    public final String getLiveStateText() {
        return (String) this.e.getValue();
    }

    public final String getLoopStateText() {
        return (String) this.f.getValue();
    }

    public final String getStaticStateText() {
        return (String) this.g.getValue();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.h);
    }

    public /* synthetic */ LivePhotoEditIndicator(Context context) {
        this(context, null, 0);
    }

    @Override // com.ss.android.ugc.tools.view.style.StyleTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.liv219.LivePhotoEditIndicator", "com_ss_android_ugc_gamora_editor_livephoto_LivePhotoEditIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0le1] */
    public LivePhotoEditIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(752));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(context, 1194));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(context, 1195));
        this.h = new Runnable() { // from class: X.0le1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPropertyAnimator viewPropertyAnimatorAlpha = this.a.animate().alpha(0.0f);
                final LivePhotoEditIndicator livePhotoEditIndicator = this.a;
                viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.0le2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        livePhotoEditIndicator.setVisibility(8);
                    }
                }).setDuration(200L).start();
            }
        };
        this.i = new RunnableC1369930le0(this);
        setText(getLiveStateText());
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061be9));
        setTextSize(1, 32.0f);
        setGravity(17);
        setVisibility(4);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b = true;
        RunnableC1369930le0 runnableC1369930le0 = this.c;
        if (runnableC1369930le0 != null) {
            runnableC1369930le0.run();
        }
        this.c = null;
    }
}
