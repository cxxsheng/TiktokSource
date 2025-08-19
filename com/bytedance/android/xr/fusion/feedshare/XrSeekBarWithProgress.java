package com.bytedance.android.xr.fusion.feedshare;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class XrSeekBarWithProgress extends FrameLayout {
    public SeekBar.OnSeekBarChangeListener a;
    public final SeekBar b;
    public final TextView c;

    public final void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.a = l;
    }

    public final void LIZIZ(int i) {
        SeekBar seekBar = this.b;
        if (seekBar != null) {
            seekBar.setProgress(i);
        }
        LIZJ(i);
    }

    public final void LIZ(int i) {
        int width;
        float x;
        float fDip2Px = UIUtils.dip2Px(getContext(), 21.0f);
        TextView textView = this.c;
        if (textView != null) {
            width = textView.getWidth();
        } else {
            width = 0;
        }
        SeekBar seekBar = this.b;
        float width2 = 0.0f;
        if (seekBar != null) {
            x = seekBar.getX();
        } else {
            x = 0.0f;
        }
        SeekBar seekBar2 = this.b;
        if (seekBar2 != null) {
            width2 = seekBar2.getWidth();
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setX(((x + fDip2Px) + ((width2 - (2 * fDip2Px)) * (i / 200.0f))) - (width / 2.0f));
        }
    }

    public final void LIZJ(final int i) {
        if (i == 0) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setText(String.valueOf(i));
            }
        } else {
            TextView textView2 = this.c;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('%');
                textView2.setText(StringBuilderCache.release(sb));
            }
        }
        TextView textView3 = this.c;
        if (textView3 != null && textView3.getWidth() == 0) {
            TextView textView4 = this.c;
            if (textView4 != null) {
                TimonTransmit.android_view_View_post(textView4, new Runnable() { // from class: X.07a3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(i);
                    }
                });
                return;
            }
            return;
        }
        LIZ(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.XrSeekBarWithProgress", "com_bytedance_android_xr_fusion_feedshare_XrSeekBarWithProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrSeekBarWithProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int progress = 0;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d453d, this);
        SeekBar seekBar = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xm2);
        this.b = seekBar;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xmx);
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.07a2
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar2) {
                    SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.a.a;
                    if (onSeekBarChangeListener != null) {
                        onSeekBarChangeListener.onStartTrackingTouch(seekBar2);
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar2) {
                    SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.a.a;
                    if (onSeekBarChangeListener != null) {
                        onSeekBarChangeListener.onStopTrackingTouch(seekBar2);
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                    this.a.LIZJ(i);
                    SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.a.a;
                    if (onSeekBarChangeListener != null) {
                        onSeekBarChangeListener.onProgressChanged(seekBar2, i, z);
                    }
                }
            });
            progress = seekBar.getProgress();
        }
        LIZIZ(progress);
    }
}
