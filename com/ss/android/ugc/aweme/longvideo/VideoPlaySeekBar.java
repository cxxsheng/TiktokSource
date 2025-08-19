package com.ss.android.ugc.aweme.longvideo;

import X.C0XNL;
import X.C568660MBx;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class VideoPlaySeekBar extends LinearLayout {
    public TextView a;
    public TextView b;
    public SeekBar c;
    public int d;
    public Float e;
    public SeekBar.OnSeekBarChangeListener f;

    public final SeekBar.OnSeekBarChangeListener getMOnSeekBarChangeListener() {
        return this.f;
    }

    public final Float getMProgress() {
        return this.e;
    }

    public final void setMOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.f = onSeekBarChangeListener;
    }

    public final void setMProgress(Float f) {
        this.e = f;
    }

    public final void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    public final void setSecondaryProgress(int i) {
        SeekBar seekBar = this.c;
        if (seekBar != null) {
            seekBar.setSecondaryProgress(i);
        }
    }

    public final void setTotalTime(int i) {
        this.d = i;
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(C568660MBx.LIZ(i));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.VideoPlaySeekBar", "com_ss_android_ugc_aweme_longvideo_VideoPlaySeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setProgress(float f) {
        this.e = Float.valueOf(f);
        if (Build.VERSION.SDK_INT >= 24) {
            SeekBar seekBar = this.c;
            if (seekBar != null) {
                seekBar.setProgress((int) (100.0f * f), false);
            }
        } else {
            SeekBar seekBar2 = this.c;
            if (seekBar2 != null) {
                seekBar2.setProgress((int) (100.0f * f));
            }
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C568660MBx.LIZ((int) ((f * this.d) / 100)));
        }
    }

    public final void setSeekBarThumb(int i) {
        if (1 == i) {
            SeekBar seekBar = this.c;
            if (seekBar != null) {
                seekBar.setThumb(getContext().getResources().getDrawable(R.drawable.__res_0x7f084277));
                return;
            }
            return;
        }
        SeekBar seekBar2 = this.c;
        if (seekBar2 == null) {
            return;
        }
        seekBar2.setThumb(getContext().getResources().getDrawable(R.drawable.__res_0x7f084276));
    }

    public VideoPlaySeekBar(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2189, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xwy);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ygy);
        SeekBar seekBar = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tay);
        this.c = seekBar;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0Qet
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar2) {
                    SeekBar.OnSeekBarChangeListener mOnSeekBarChangeListener = this.a.getMOnSeekBarChangeListener();
                    if (mOnSeekBarChangeListener != null) {
                        mOnSeekBarChangeListener.onStartTrackingTouch(seekBar2);
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar2) {
                    SeekBar.OnSeekBarChangeListener mOnSeekBarChangeListener = this.a.getMOnSeekBarChangeListener();
                    if (mOnSeekBarChangeListener != null) {
                        mOnSeekBarChangeListener.onStopTrackingTouch(seekBar2);
                    }
                    EventBusWrapper.post(new Object() { // from class: X.0Qev
                    });
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                    TextView textView = this.a.a;
                    if (textView != null) {
                        textView.setText(C568660MBx.LIZ((int) (((i / 100.0f) * r3.d) / 100)));
                    }
                    SeekBar.OnSeekBarChangeListener mOnSeekBarChangeListener = this.a.getMOnSeekBarChangeListener();
                    if (mOnSeekBarChangeListener != null) {
                        mOnSeekBarChangeListener.onProgressChanged(seekBar2, i, z);
                    }
                }
            });
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C568660MBx.LIZ(0));
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(C568660MBx.LIZ(0));
        }
    }
}
