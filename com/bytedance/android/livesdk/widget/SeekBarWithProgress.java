package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import X.C1621630sBy;
import X.InterfaceC661230Ppu;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsSeekBar;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class SeekBarWithProgress extends FrameLayout {
    public Map<Integer, View> a;
    public SeekBar.OnSeekBarChangeListener b;
    public InterfaceC661230Ppu c;
    public final boolean d;
    public int e;
    public boolean f;

    public final int getProgress() {
        return ((ProgressBar) LIZ(R.id.xm2)).getProgress();
    }

    public final int getRealProgress() {
        if (this.f) {
            return (int) ((getProgress() / this.e) * 100);
        }
        return getProgress();
    }

    public final void setInterceptCallBack(InterfaceC661230Ppu cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.c = cb;
    }

    public final void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.b = l;
    }

    public final void LIZJ(int i) {
        ((ProgressBar) LIZ(R.id.xm2)).setProgress(i);
        LIZLLL(i);
    }

    public final void setSeekBarProgressTvColor(int i) {
        ((TextView) LIZ(R.id.xmx)).setTextColor(i);
    }

    public final void setSeekEnable(boolean z) {
        View viewLIZ = LIZ(R.id.xm2);
        if (viewLIZ != null) {
            viewLIZ.setEnabled(z);
        }
    }

    public final void setProgressBarDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ((ProgressBar) LIZ(R.id.xm2)).setProgressDrawable(drawable);
    }

    public final void setThumbColor(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ((AbsSeekBar) LIZ(R.id.xm2)).setThumb(drawable);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        InterfaceC661230Ppu interfaceC661230Ppu = this.c;
        if (interfaceC661230Ppu != null) {
            zOnInterceptTouchEvent = interfaceC661230Ppu.LIZ();
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.SeekBarWithProgress", "com_bytedance_android_livesdk_widget_SeekBarWithProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.SeekBarWithProgress", "com_bytedance_android_livesdk_widget_SeekBarWithProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setThumbColor(int i) {
        ((AbsSeekBar) LIZ(R.id.xm2)).setThumb(C1621630sBy.LJIIJJI(i));
    }

    public final void LIZIZ(int i) {
        float fDip2Px = UIUtils.dip2Px(getContext(), 21.0f);
        LIZ(R.id.xmx).setX(((LIZ(R.id.xm2).getX() + fDip2Px) + ((LIZ(R.id.xm2).getWidth() - (2 * fDip2Px)) * (i / 100.0f))) - (LIZ(R.id.xmx).getWidth() / 2.0f));
    }

    public final void LIZLLL(final int i) {
        String strValueOf;
        TextView textView = (TextView) LIZ(R.id.xmx);
        if (!this.f) {
            strValueOf = String.valueOf(i);
        } else {
            strValueOf = String.valueOf((int) ((i / this.e) * 100));
        }
        textView.setText(strValueOf);
        if (this.d) {
            return;
        }
        if (LIZ(R.id.xmx).getWidth() == 0) {
            TimonTransmit.android_view_View_post(LIZ(R.id.xmx), new Runnable() { // from class: X.0Ppz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(i);
                }
            });
        } else {
            LIZIZ(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBarWithProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.d = true;
        this.e = 100;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4158, this);
        ((SeekBar) LIZ(R.id.xm2)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0Ppw
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.a.b;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStartTrackingTouch(seekBar);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.a.b;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStopTrackingTouch(seekBar);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                this.a.LIZLLL(i);
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.a.b;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(seekBar, i, z);
                }
            }
        });
        LIZJ(((ProgressBar) LIZ(R.id.xm2)).getProgress());
    }
}
