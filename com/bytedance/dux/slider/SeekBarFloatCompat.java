package com.bytedance.dux.slider;

import X.C0XNL;
import X.C827460WRh;
import X.InterfaceC827440WRf;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.slider.SeekBarFloatCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SeekBarFloatCompat extends C827460WRh {
    public InterfaceC827440WRf h;

    public SeekBarFloatCompat() {
        throw null;
    }

    public final float getDefaultValue() {
        return LJFF(super.getDefaultProgress());
    }

    public final float getFloatProgress() {
        return LJFF(super.getProgress());
    }

    public final float getMaxValue() {
        return LJFF(getMaxRealValue());
    }

    public final float getMinValue() {
        return LJFF(getMinRealValue());
    }

    public final void setDefaultProgress(float f) {
        super.setDefaultProgress((int) (f * 100));
    }

    public final void setMaxValue(float f) {
        setMaxValue((int) (f * 100));
    }

    public final void setMinValue(float f) {
        setMinValue((int) (f * 100));
    }

    public final void setOnSeekBarChangeListenerExt(InterfaceC827440WRf interfaceC827440WRf) {
        this.h = interfaceC827440WRf;
        super.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0WRg
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                InterfaceC827440WRf interfaceC827440WRf2 = this.a.h;
                if (interfaceC827440WRf2 != null) {
                    interfaceC827440WRf2.onStartTrackingTouch(seekBar);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                InterfaceC827440WRf interfaceC827440WRf2 = this.a.h;
                if (interfaceC827440WRf2 != null) {
                    interfaceC827440WRf2.onStopTrackingTouch(seekBar);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                InterfaceC827440WRf interfaceC827440WRf2 = this.a.h;
                if (interfaceC827440WRf2 != null) {
                    interfaceC827440WRf2.LIZ(seekBar, SeekBarFloatCompat.LJFF(i), z);
                }
            }
        });
    }

    public final void setProgress(float f) {
        super.setProgress((int) (f * 100));
    }

    public static float LJFF(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%.");
        sb.append(2);
        sb.append('f');
        String str = String.format(Locale.CHINA, StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Float.valueOf(i / 100)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return Float.parseFloat(str);
    }

    @Override // X.C827460WRh, X.C830120Wad, androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.sli29.SeekBarFloatCompat", "com_bytedance_dux_slider_SeekBarFloatCompat_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBarFloatCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
