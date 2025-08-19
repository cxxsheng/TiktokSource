package com.bytedance.dux.slider;

import X.C0XNL;
import X.InterfaceC827440WRf;
import android.content.Context;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.slider.DuxSlider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DuxSlider extends ConstraintLayout {
    public final SeekBarFloatCompat a;
    public final TextView b;
    public final TextView c;
    public float d;
    public float e;
    public float f;
    public InterfaceC827440WRf g;
    public final boolean h;
    public Float i;

    public final float getDefaultValue() {
        return D1(this.a.getDefaultValue());
    }

    public final float getMaxValue() {
        return D1(this.a.getMaxValue());
    }

    public final float getMinValue() {
        return D1(this.a.getMinValue());
    }

    public final void setAdsorptionPercent(float f) {
        this.d = f;
    }

    public final void setOnSeekBarChangeListenerExt(InterfaceC827440WRf interfaceC827440WRf) {
        this.g = interfaceC827440WRf;
    }

    public final void setMaxValue(float f) {
        this.f = f;
        this.a.setMinValue(0.0f);
        this.a.setMaxValue(100.0f);
    }

    public final void setMinValue(float f) {
        this.e = f;
        this.a.setMinValue(0.0f);
        this.a.setMaxValue(100.0f);
    }

    public final void setDefaultValue(float f) {
        SeekBarFloatCompat seekBarFloatCompat = this.a;
        float f2 = this.e;
        seekBarFloatCompat.setDefaultProgress((((f - f2) / (this.f - f2)) * 100.0f) + 0.0f);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        float f;
        super.setEnabled(z);
        this.a.setEnabled(z);
        this.b.setEnabled(z);
        this.c.setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        setAlpha(f);
    }

    public final void setProgress(float f) {
        SeekBarFloatCompat seekBarFloatCompat = this.a;
        float f2 = this.e;
        seekBarFloatCompat.setProgress((((f - f2) / (this.f - f2)) * 100.0f) + 0.0f);
    }

    public final float D1(float f) {
        float f2 = this.e;
        float f3 = f2 + (((f - 0.0f) / 100.0f) * (this.f - f2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%.");
        sb.append(2);
        sb.append('f');
        String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Float.valueOf(f3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return Float.parseFloat(str);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.sli29.dux22", "com_bytedance_dux_slider_DuxSlider_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIsAlwaysLight(boolean z) {
        if (z) {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
        } else {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        }
        this.a.setIsAlwaysLight(z);
    }

    public final void setIsAlwaysNight(boolean z) {
        if (z) {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        } else {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        }
        this.a.setIsAlwaysNight(z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxSlider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 0.05f;
        this.f = 100.0f;
        this.h = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c27, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tav);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SeekBarFloatCompat seekBarFloatCompat = (SeekBarFloatCompat) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = seekBarFloatCompat;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2qm_res_0x7f0abaaa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1kf_res_0x7f0ab364);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.b = textView;
        seekBarFloatCompat.setOnSeekBarChangeListenerExt(new InterfaceC827440WRf() { // from class: X.0WRk
            @Override // X.InterfaceC827440WRf
            public final void onStartTrackingTouch(SeekBar seekBar) {
                this.LIZ.getClass();
                InterfaceC827440WRf interfaceC827440WRf = this.LIZ.g;
                if (interfaceC827440WRf != null) {
                    interfaceC827440WRf.onStartTrackingTouch(seekBar);
                }
            }

            @Override // X.InterfaceC827440WRf
            public final void onStopTrackingTouch(SeekBar seekBar) {
                this.LIZ.getClass();
                InterfaceC827440WRf interfaceC827440WRf = this.LIZ.g;
                if (interfaceC827440WRf != null) {
                    interfaceC827440WRf.onStopTrackingTouch(seekBar);
                }
            }

            @Override // X.InterfaceC827440WRf
            public final void LIZ(SeekBar seekBar, float f, boolean z) {
                DuxSlider duxSlider = this.LIZ;
                String strValueOf = String.valueOf((int) duxSlider.D1(f));
                duxSlider.b.setText(strValueOf);
                float x = ((duxSlider.a.getX() + (duxSlider.a.getThumb().getIntrinsicWidth() / 2)) + duxSlider.a.getThumb().getBounds().left) - (duxSlider.b.getPaint().measureText(strValueOf) / 2);
                if (x > 0.0f) {
                    duxSlider.b.setX(x);
                }
                float fD1 = this.LIZ.D1(f);
                if (this.LIZ.getDefaultValue() >= this.LIZ.getMinValue() && this.LIZ.getDefaultValue() <= this.LIZ.getMaxValue()) {
                    float fAbs = Math.abs(fD1 - this.LIZ.getDefaultValue()) / (this.LIZ.getMaxValue() - this.LIZ.getMinValue());
                    DuxSlider duxSlider2 = this.LIZ;
                    if (fAbs <= duxSlider2.d) {
                        if (z) {
                            duxSlider2.setProgress(duxSlider2.getDefaultValue());
                        }
                        Float f2 = this.LIZ.i;
                        if (f2 != null) {
                            Intrinsics.checkNotNull(f2);
                            float fAbs2 = Math.abs(f2.floatValue() - fD1) / (this.LIZ.getMaxValue() - this.LIZ.getMinValue());
                            DuxSlider duxSlider3 = this.LIZ;
                            if (fAbs2 >= duxSlider3.d && duxSlider3.h) {
                                try {
                                    Object systemService = duxSlider3.getContext().getSystemService("vibrator");
                                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                                    ((Vibrator) systemService).vibrate(10L);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.du.sli29.dux22", "vib", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
                this.LIZ.i = Float.valueOf(fD1);
                DuxSlider duxSlider4 = this.LIZ;
                InterfaceC827440WRf interfaceC827440WRf = duxSlider4.g;
                if (interfaceC827440WRf != null) {
                    interfaceC827440WRf.LIZ(seekBar, duxSlider4.D1(f), z);
                }
            }
        });
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0) {
            this.d = TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) / i;
        }
    }
}
