package com.ss.android.ugc.aweme.flowfeed.view;

import X.C0QY6;
import X.C0XNL;
import X.C871930Y2i;
import Y.AConsumerS108S0100000_21;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class MusicTimeView extends DmtTextView {
    public int a;
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final MusicTimeView$mRunnable$1 f;

    public static final class a {
    }

    public final boolean getShouldShieldUnnecessaryRequestLayout() {
        return this.e;
    }

    public final void LJJ() {
        this.c = false;
        TimonTransmit.android_view_View_removeCallbacks(this, this.f);
        TimonTransmit.android_view_View_post(this, this.f);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.f);
        this.c = true;
        setText(C0QY6.LIZ(this.a));
    }

    @Override // android.view.View
    public final void requestLayout() {
        if (this.e && getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
            return;
        }
        super.requestLayout();
    }

    public final void setShouldShieldUnnecessaryRequestLayout(boolean z) {
        this.e = z;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.v.MusicTimeView", "com_ss_android_ugc_aweme_flowfeed_view_MusicTimeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView$mRunnable$1] */
    public MusicTimeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = true;
        this.f = new Runnable() { // from class: com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView$mRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MusicTimeView musicTimeView = this.a;
                if (musicTimeView.c) {
                    return;
                }
                Observable.just(C0QY6.LIZ(musicTimeView.b)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(this.a, 126), 10));
                TimonTransmit.android_view_View_postDelayed(this.a, this, 1000L);
                MusicTimeView musicTimeView2 = this.a;
                musicTimeView2.b -= 1000;
            }
        };
        setTypeface(Typeface.defaultFromStyle(1));
    }

    public final void LJIL(int i, C871930Y2i c871930Y2i) {
        long j = c871930Y2i.LIZ;
        if (j != 0) {
            this.a = i;
            this.b = (int) (j - c871930Y2i.LIZIZ);
        }
        switch (c871930Y2i.LIZJ) {
            case 3:
                LJJ();
                break;
            case 4:
                TimonTransmit.android_view_View_removeCallbacks(this, this.f);
                break;
            case 5:
                LJJ();
                break;
            case 6:
                LJJ();
                break;
            case 7:
                this.d = false;
                if (this.b < 1000) {
                    this.b = this.a;
                    LJJ();
                    break;
                }
                break;
            case 8:
                if (this.d) {
                    if (c871930Y2i.LIZLLL) {
                        TimonTransmit.android_view_View_removeCallbacks(this, this.f);
                        break;
                    } else {
                        LJJ();
                        break;
                    }
                }
                break;
            case 10:
                this.d = true;
                break;
            case 11:
                LJJ();
                break;
            case 12:
                TimonTransmit.android_view_View_removeCallbacks(this, this.f);
                break;
        }
    }
}
