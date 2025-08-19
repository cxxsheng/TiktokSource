package com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view;

import X.C0XNL;
import X.C1371600lgh;
import X.C2182041ALf;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditText;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view.MomentTextStickerSliderHelper;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class MomentTextSizeSlider extends MomentSizeSlider {
    public final MomentTextStickerSliderHelper f;
    public TextView g;
    public Float h;
    public Function2<? super String, ? super Map<String, String>, Unit> i;
    public Function1<? super Integer, Unit> j;

    public final void setMobCallback(Function2<? super String, ? super Map<String, String>, Unit> function2) {
        this.i = function2;
    }

    public final void setSizeChangeListener(Function1<? super Integer, Unit> function1) {
        this.j = function1;
    }

    public final String LIZJ(float f) {
        return String.valueOf(MathKt__MathJVMKt.roundToInt(f * 100) / 100.0f);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view.MomentSizeSlider, androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Float f;
        int min;
        CharSequence text;
        int min2;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (zOnTouchEvent) {
            int action = event.getAction();
            Float fValueOf = null;
            numValueOf = null;
            Integer numValueOf = null;
            if (action != 0) {
                if (action == 1 || action == 3) {
                    MomentTextStickerSliderHelper momentTextStickerSliderHelper = this.f;
                    C2182041ALf<?> c2182041ALf = momentTextStickerSliderHelper.LIZIZ;
                    int length = 0;
                    if (c2182041ALf != null) {
                        float fLIZIZ = c2182041ALf.LIZIZ();
                        float progress = momentTextStickerSliderHelper.LIZ.getProgress();
                        if (Build.VERSION.SDK_INT >= 26) {
                            min2 = momentTextStickerSliderHelper.LIZ.getMin();
                        } else {
                            min2 = 0;
                        }
                        float f2 = min2;
                        float max = momentTextStickerSliderHelper.LIZ.getMax();
                        float f3 = momentTextStickerSliderHelper.LIZJ;
                        float f4 = momentTextStickerSliderHelper.LIZLLL;
                        if (progress > f2) {
                            if (progress >= max) {
                                f3 = f4;
                            } else {
                                f3 = ((f3 * (max - progress)) + (f4 * (progress - f2))) / (max - f2);
                            }
                        }
                        Float fValueOf2 = Float.valueOf(fLIZIZ * f3);
                        if (fValueOf2 != null) {
                            numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(fValueOf2.floatValue()));
                        }
                    }
                    Function1<? super Integer, Unit> function1 = this.j;
                    if (function1 != null) {
                        function1.invoke(numValueOf);
                    }
                    Function2<? super String, ? super Map<String, String>, Unit> function2 = this.i;
                    if (function2 != null && (f = this.h) != null && numValueOf != null) {
                        Pair[] pairArr = new Pair[4];
                        MomentTextStickerSliderHelper momentTextStickerSliderHelper2 = this.f;
                        float progress2 = momentTextStickerSliderHelper2.LIZ.getProgress();
                        if (Build.VERSION.SDK_INT >= 26) {
                            min = momentTextStickerSliderHelper2.LIZ.getMin();
                        } else {
                            min = 0;
                        }
                        float f5 = min;
                        float max2 = momentTextStickerSliderHelper2.LIZ.getMax();
                        float f6 = momentTextStickerSliderHelper2.LIZJ;
                        float f7 = momentTextStickerSliderHelper2.LIZLLL;
                        if (progress2 > f5) {
                            if (progress2 >= max2) {
                                f6 = f7;
                            } else {
                                f6 = ((f6 * (max2 - progress2)) + (f7 * (progress2 - f5))) / (max2 - f5);
                            }
                        }
                        pairArr[0] = TuplesKt.to("scale_factor", LIZJ(f6));
                        pairArr[1] = TuplesKt.to("pre_text_size", LIZJ(f.floatValue()));
                        pairArr[2] = TuplesKt.to("text_size", LIZJ(numValueOf.intValue()));
                        TextView textView = this.g;
                        if (textView != null && (text = textView.getText()) != null) {
                            length = text.length();
                        }
                        pairArr[3] = TuplesKt.to("string_num", String.valueOf(length));
                        function2.invoke("sticker_adjust_slider_result", MapsKt__MapsKt.mutableMapOf(pairArr));
                    }
                }
            } else {
                C2182041ALf<?> c2182041ALf2 = this.f.LIZIZ;
                if (c2182041ALf2 != null) {
                    fValueOf = Float.valueOf(c2182041ALf2.LIZJ());
                }
                this.h = fValueOf;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.tex34.v.MomentTextSizeSlider", "com_ss_android_ugc_aweme_closefriends_runtime_textsticker_view_MomentTextSizeSlider_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentTextSizeSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new MomentTextStickerSliderHelper(this);
    }

    public static void LIZLLL(MomentTextSizeSlider momentTextSizeSlider, MomentTextStickerEditText view, C1371600lgh viewModel) {
        Object obj;
        C2182041ALf<?> c2182041ALf;
        momentTextSizeSlider.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        MomentTextStickerSliderHelper momentTextStickerSliderHelper = momentTextSizeSlider.f;
        momentTextStickerSliderHelper.getClass();
        momentTextStickerSliderHelper.LJ = true;
        C2182041ALf<?> c2182041ALf2 = momentTextStickerSliderHelper.LIZIZ;
        if (c2182041ALf2 != null) {
            obj = c2182041ALf2.LIZ;
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, view)) {
            C2182041ALf<?> c2182041ALf3 = momentTextStickerSliderHelper.LIZIZ;
            if (c2182041ALf3 != null) {
                c2182041ALf3.LJ();
            }
            MomentTextStickerSliderHelper.TextStickerEditTextAdapter textStickerEditTextAdapter = new MomentTextStickerSliderHelper.TextStickerEditTextAdapter(view, viewModel, momentTextStickerSliderHelper, new MomentTextStickerSliderHelper$setTextView$1(momentTextStickerSliderHelper));
            textStickerEditTextAdapter.LIZLLL();
            momentTextStickerSliderHelper.LIZIZ = textStickerEditTextAdapter;
        } else if (momentTextStickerSliderHelper.LJ && (c2182041ALf = momentTextStickerSliderHelper.LIZIZ) != null) {
            momentTextStickerSliderHelper.LIZ(c2182041ALf.LIZJ() / c2182041ALf.LIZIZ());
        }
        momentTextSizeSlider.g = view;
    }
}
