package com.ss.ugc.aweme.large_font_mode_impl.view.opt;

import X.C0XNL;
import X.C831550Wcw;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class FontSettingSlider extends AppCompatSeekBar {
    public static final /* synthetic */ int i = 0;
    public final Drawable a;
    public final List<C831550Wcw> b;
    public Function1<? super C831550Wcw, Unit> c;
    public final Paint d;
    public final int e;
    public final int f;
    public final Rect g;
    public int h;

    public final int getCurrentItemIndex() {
        return this.h;
    }

    private final int getTickMarkCount() {
        return ((ArrayList) this.b).size() - 1;
    }

    private final void setCurrentItemIndex(int i2) {
        this.h = i2;
        setProgress(i2 * Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.v.op.FontSettingSlider", "com_ss_ugc_aweme_large_font_mode_impl_view_opt_FontSettingSlider_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        String str;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable drawable = this.a;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
            drawable.setBounds(-intrinsicWidth, -intrinsicHeight, intrinsicWidth, intrinsicHeight);
            float width = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - (intrinsicWidth * 2)) / getTickMarkCount();
            int iSave = canvas.save();
            canvas.translate(getPaddingLeft() + intrinsicWidth, getHeight() / 2.0f);
            int tickMarkCount = getTickMarkCount();
            if (tickMarkCount >= 0) {
                int i2 = 0;
                while (true) {
                    drawable.draw(canvas);
                    C831550Wcw c831550Wcw = (C831550Wcw) CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
                    if (c831550Wcw != null && (str = c831550Wcw.LIZIZ) != null && str.length() != 0 && str != null) {
                        Paint paint = this.d;
                        if (this.h == i2) {
                            paint.setColor(this.e);
                            paint.setTextSize(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            paint.setTypeface(Typeface.DEFAULT_BOLD);
                        } else {
                            paint.setColor(this.f);
                            paint.setTextSize(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            paint.setTypeface(Typeface.DEFAULT);
                        }
                        paint.getTextBounds(str, 0, str.length(), this.g);
                        canvas.drawText(str, (-this.g.width()) / 2.0f, -TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), this.d);
                    }
                    canvas.translate(width, 0.0f);
                    if (i2 == tickMarkCount) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            canvas.restoreToCount(iSave);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontSettingSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.__res_0x7f040bfc);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZIZ(int i2, boolean z) {
        boolean z2;
        Function1<? super C831550Wcw, Unit> function1;
        if (i2 >= 0 && i2 < ((ArrayList) this.b).size()) {
            if (i2 != this.h) {
                z2 = true;
            } else {
                z2 = false;
            }
            setCurrentItemIndex(i2);
            if (z && z2 && (function1 = this.c) != null) {
                function1.invoke(CollectionsKt___CollectionsKt.getOrNull(this.b, i2));
            }
        }
    }

    public final void LIZJ(List<C831550Wcw> data, Function1<? super C831550Wcw, Unit> itemSelectedListener) {
        int iWidth;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemSelectedListener, "itemSelectedListener");
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(data);
        setMax(getTickMarkCount() * Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        C831550Wcw c831550Wcw = (C831550Wcw) CollectionsKt___CollectionsKt.firstOrNull((List) this.b);
        int iWidth2 = 0;
        if (c831550Wcw != null && (str2 = c831550Wcw.LIZIZ) != null) {
            this.d.getTextBounds(str2, 0, str2.length(), this.g);
            iWidth = this.g.width();
        } else {
            iWidth = 0;
        }
        C831550Wcw c831550Wcw2 = (C831550Wcw) CollectionsKt___CollectionsKt.lastOrNull((List) this.b);
        if (c831550Wcw2 != null && (str = c831550Wcw2.LIZIZ) != null) {
            this.d.getTextBounds(str, 0, str.length(), this.g);
            iWidth2 = this.g.width();
        }
        Math.max(iWidth, iWidth2);
        this.c = itemSelectedListener;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i2, int i3) {
        int intrinsicHeight;
        int intrinsicHeight2;
        int iApplyDimension;
        Drawable thumb = getThumb();
        if (thumb != null) {
            intrinsicHeight = thumb.getIntrinsicHeight();
        } else {
            intrinsicHeight = 0;
        }
        Drawable drawable = this.a;
        if (drawable != null) {
            intrinsicHeight2 = drawable.getIntrinsicHeight();
        } else {
            intrinsicHeight2 = 0;
        }
        if (!this.b.isEmpty()) {
            iApplyDimension = (int) TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            iApplyDimension = 0;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            int intrinsicWidth = progressDrawable.getIntrinsicWidth();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 29) {
                intrinsicWidth = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(intrinsicWidth, getMaxWidth()), getMinWidth());
            }
            intRef.element = Integer.valueOf(intrinsicWidth).intValue();
            int intrinsicHeight3 = progressDrawable.getIntrinsicHeight();
            if (i4 >= 29) {
                intrinsicHeight3 = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(intrinsicHeight3, getMaxHeight()), getMinHeight());
            }
            int iIntValue = Integer.valueOf(intrinsicHeight3).intValue();
            intRef2.element = iIntValue;
            intRef2.element = ComparisonsKt___ComparisonsJvmKt.maxOf(iIntValue, intrinsicHeight2, intrinsicHeight, iApplyDimension * 2);
        }
        intRef.element += getPaddingLeft() + getPaddingRight();
        intRef2.element += getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(SeekBar.resolveSizeAndState(intRef.element, i2, 0), SeekBar.resolveSizeAndState(intRef2.element, i3, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontSettingSlider(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        setThumb(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0841a1));
        setProgressDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0841a0));
        this.a = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0841a2);
        setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0Waf
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                if (seekBar == null) {
                    return;
                }
                this.a.LIZIZ(MathKt__MathJVMKt.roundToInt(seekBar.getProgress() / Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), true);
            }
        });
        this.b = new ArrayList();
        this.d = new Paint();
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        this.g = new Rect();
    }
}
