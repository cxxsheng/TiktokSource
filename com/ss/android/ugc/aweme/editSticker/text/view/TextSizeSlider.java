package com.ss.android.ugc.aweme.editSticker.text.view;

import X.C0XNL;
import X.C2182101ALl;
import X.C2182111ALm;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes10.dex */
public final class TextSizeSlider extends SizeSlider {
    public static final /* synthetic */ int j = 0;
    public final C2182111ALm f;
    public TextView g;
    public Float h;
    public Function2<? super String, ? super Map<String, String>, Unit> i;

    public final float getTextScale() {
        C2182111ALm c2182111ALm = this.f;
        return c2182111ALm.LIZ(c2182111ALm.LIZ.getProgress());
    }

    public final void setMobCallback(Function2<? super String, ? super Map<String, String>, Unit> function2) {
        this.i = function2;
    }

    public final String LIZLLL(float f) {
        return String.valueOf(MathKt__MathJVMKt.roundToInt(f * 100) / 100.0f);
    }

    public final void setPreviewScale(float f) {
        C2182111ALm c2182111ALm = this.f;
        if (c2182111ALm.LJFF != f) {
            c2182111ALm.LJFF = f;
            int progress = c2182111ALm.LIZ.getProgress();
            C2182101ALl<?> c2182101ALl = c2182111ALm.LIZIZ;
            if (c2182101ALl != null) {
                c2182101ALl.LJI(c2182101ALl.LIZIZ() * c2182111ALm.LIZ(progress) * c2182111ALm.LJFF);
            }
        }
    }

    public final void setProgress(float f) {
        int min;
        C2182111ALm c2182111ALm = this.f;
        c2182111ALm.LJII = true;
        SeekBar seekBar = c2182111ALm.LIZ;
        float f2 = c2182111ALm.LIZLLL;
        float f3 = c2182111ALm.LJ;
        if (Build.VERSION.SDK_INT >= 26) {
            min = seekBar.getMin();
        } else {
            min = 0;
        }
        float f4 = min;
        float max = c2182111ALm.LIZ.getMax();
        if (f > f2) {
            if (f >= f3) {
                f4 = max;
            } else {
                f4 = ((f4 * (f3 - f)) + (max * (f - f2))) / (f3 - f2);
            }
        }
        seekBar.setProgress(MathKt__MathJVMKt.roundToInt(f4));
        c2182111ALm.LJII = false;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.SizeSlider, androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Function2<? super String, ? super Map<String, String>, Unit> function2;
        CharSequence text;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (zOnTouchEvent) {
            int action = event.getAction();
            Float fValueOf2 = null;
            if (action != 0) {
                if ((action == 1 || action == 3) && (function2 = this.i) != null) {
                    Float f = this.h;
                    C2182111ALm c2182111ALm = this.f;
                    C2182101ALl<?> c2182101ALl = c2182111ALm.LIZIZ;
                    if (c2182101ALl != null && (fValueOf = Float.valueOf(c2182101ALl.LIZIZ() * c2182111ALm.LIZ(c2182111ALm.LIZ.getProgress()))) != null) {
                        fValueOf2 = Float.valueOf(MathKt__MathJVMKt.roundToInt(fValueOf.floatValue()));
                    }
                    if (f != null && fValueOf2 != null) {
                        Pair[] pairArr = new Pair[4];
                        C2182111ALm c2182111ALm2 = this.f;
                        int length = 0;
                        pairArr[0] = TuplesKt.to("scale_factor", LIZLLL(c2182111ALm2.LIZ(c2182111ALm2.LIZ.getProgress())));
                        pairArr[1] = TuplesKt.to("pre_text_size", LIZLLL(f.floatValue()));
                        pairArr[2] = TuplesKt.to("text_size", LIZLLL(fValueOf2.floatValue()));
                        TextView textView = this.g;
                        if (textView != null && (text = textView.getText()) != null) {
                            length = text.length();
                        }
                        pairArr[3] = TuplesKt.to("string_num", String.valueOf(length));
                        function2.invoke("sticker_adjust_slider_result", MapsKt__MapsKt.mutableMapOf(pairArr));
                    }
                }
            } else {
                C2182101ALl<?> c2182101ALl2 = this.f.LIZIZ;
                if (c2182101ALl2 != null) {
                    fValueOf2 = Float.valueOf(c2182101ALl2.LIZJ());
                }
                this.h = fValueOf2;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.TextSizeSlider", "com_ss_android_ugc_aweme_editSticker_text_view_TextSizeSlider_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextSizeSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new C2182111ALm(this);
    }

    public static void LJFF(TextSizeSlider textSizeSlider, TextStickerEditText textStickerEditText, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        textSizeSlider.f.LIZIZ(0, textStickerEditText, z);
        textSizeSlider.g = textStickerEditText;
    }
}
