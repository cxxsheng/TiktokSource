package com.ss.android.ugc.aweme.minilunaplayer.views.seek;

import X.C1098904Bk;
import X.C1900440zRf;
import X.C2179861ACv;
import X.C2198471AuI;
import X.C2200111Aww;
import X.C2200121Awx;
import X.C2200131Awy;
import X.C2200171Ax2;
import X.InterfaceC2193901Amv;
import X.InterfaceC2200151Ax0;
import X.InterfaceC2200181Ax3;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class SeekBar extends AppCompatSeekBar {
    public boolean a;
    public boolean b;
    public boolean c;
    public Long d;
    public float e;
    public float f;
    public final Lazy g;
    public final Lazy h;
    public final Rect i;
    public final Rect j;
    public final RectF k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11289m;
    public final Lazy n;
    public final Lazy o;
    public int p;
    public C2200131Awy q;
    public boolean r;
    public ValueAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC2193901Amv f11290t;
    public final Lazy u;
    public final Lazy v;
    public final SeekbarAnimationController w;
    public static final Lazy<Paint> x = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(409));
    public static final Lazy<Paint> y = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(408));
    public static final float z = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070913);
    public static final int A = C1098904Bk.LIZIZ(9);

    public final InterfaceC2193901Amv getAccessibilityUpdateListener() {
        return this.f11290t;
    }

    private final Paint getMBgPaint() {
        return (Paint) this.h.getValue();
    }

    private final C2200171Ax2 getMExternalAreaSeekInterceptor() {
        return (C2200171Ax2) this.o.getValue();
    }

    private final int getMMoveDetectDistance() {
        return ((Number) this.g.getValue()).intValue();
    }

    private final C2200111Aww getMOnSeekBarChangeListener() {
        return (C2200111Aww) this.u.getValue();
    }

    private final ArrayList<InterfaceC2200181Ax3> getMSeekInterceptors() {
        return (ArrayList) this.n.getValue();
    }

    private final Path getSecondaryPath() {
        return (Path) this.l.getValue();
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        if (isIndeterminate()) {
            return getIndeterminateDrawable();
        }
        return getProgressDrawable();
    }

    public final C2200121Awx getMCompositeListener() {
        return (C2200121Awx) this.v.getValue();
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        if (isIndeterminate()) {
            return this.p;
        }
        return super.getProgress();
    }

    public final void setAccessibilityUpdateListener(InterfaceC2193901Amv interfaceC2193901Amv) {
        this.f11290t = interfaceC2193901Amv;
    }

    public final void LIZJ(InterfaceC2200151Ax0 seekBarListener) {
        Intrinsics.checkNotNullParameter(seekBarListener, "seekBarListener");
        C2200121Awx mCompositeListener = getMCompositeListener();
        mCompositeListener.getClass();
        if (!mCompositeListener.a.contains(seekBarListener)) {
            mCompositeListener.a.add(seekBarListener);
        }
    }

    public final void LJFF(InterfaceC2200151Ax0 seekBarListener) {
        Intrinsics.checkNotNullParameter(seekBarListener, "seekBarListener");
        C2200121Awx mCompositeListener = getMCompositeListener();
        mCompositeListener.getClass();
        mCompositeListener.a.remove(seekBarListener);
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        super.setProgress(i);
        this.p = RangesKt___RangesKt.coerceIn(i, 0, getMax());
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminate(boolean z2) {
        Rect bounds;
        Drawable currentDrawable = getCurrentDrawable();
        if (currentDrawable != null) {
            bounds = currentDrawable.getBounds();
        } else {
            bounds = null;
        }
        super.setIndeterminate(z2);
        Drawable currentDrawable2 = getCurrentDrawable();
        if (currentDrawable2 != null && bounds != null) {
            currentDrawable2.setBounds(bounds.left, bounds.top, bounds.right, bounds.bottom);
        }
    }

    public final void LJII(C2200131Awy seekBarViewData) {
        LayerDrawable layerDrawable;
        Intrinsics.checkNotNullParameter(seekBarViewData, "seekBarViewData");
        this.q = seekBarViewData;
        int i = C2179861ACv.LIZ[seekBarViewData.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    UpdateSeekBarType updateSeekBarType = seekBarViewData.LIZ;
                    Drawable progressDrawable = getProgressDrawable();
                    if ((progressDrawable instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) progressDrawable) != null) {
                        int numberOfLayers = layerDrawable.getNumberOfLayers();
                        for (int i2 = 0; i2 < numberOfLayers; i2++) {
                            int id = layerDrawable.getId(i2);
                            if (id != 16908301) {
                                if (id == 16908303) {
                                    layerDrawable.getDrawable(i2).setColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), seekBarViewData.LJ), PorterDuff.Mode.SRC));
                                }
                            } else {
                                layerDrawable.getDrawable(i2).setColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), seekBarViewData.LIZLLL), PorterDuff.Mode.SRC));
                            }
                        }
                        invalidate();
                    }
                    float f = seekBarViewData.LJIIIZ;
                    if (!this.r && !this.c && f <= 1.0f) {
                        setProgress((int) (getMax() * f));
                    }
                    LJI(seekBarViewData.LJIIJ, updateSeekBarType);
                    if (seekBarViewData.LJIIJJI) {
                        setIndeterminate(true);
                        return;
                    } else {
                        setIndeterminate(false);
                        return;
                    }
                }
                if (seekBarViewData.LJIIJJI) {
                    setIndeterminate(true);
                    return;
                } else {
                    setIndeterminate(false);
                    return;
                }
            }
            LJI(seekBarViewData.LJIIJ, seekBarViewData.LIZ);
            if (seekBarViewData.LJIIJJI) {
                setIndeterminate(true);
            } else {
                setIndeterminate(false);
            }
            invalidate();
            return;
        }
        float f2 = seekBarViewData.LJIIIZ;
        if (!this.r && !this.c && f2 <= 1.0f) {
            setProgress((int) (getMax() * f2));
        }
        LJI(seekBarViewData.LJIIJ, seekBarViewData.LIZ);
        if (seekBarViewData.LJIIJJI) {
            setIndeterminate(true);
        } else {
            setIndeterminate(false);
        }
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        C2198471AuI c2198471AuI;
        C2198471AuI c2198471AuI2;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f2 = this.w.LIZLLL;
        canvas.drawRoundRect(this.k, f2, f2, getMBgPaint());
        canvas.save();
        C2200131Awy c2200131Awy = this.q;
        float f3 = 0.0f;
        if (c2200131Awy != null && (c2198471AuI2 = c2200131Awy.LJI) != null) {
            int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            int iHeight = (int) this.k.height();
            int paddingTop = getPaddingTop() + ((height - iHeight) / 2);
            int i = paddingTop + iHeight;
            long j = c2198471AuI2.LIZLLL;
            long j2 = c2200131Awy.LIZIZ;
            if (j2 == 0) {
                f = 0.0f;
            } else {
                f = j / j2;
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt((f * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft());
            int i2 = iHeight + iRoundToInt;
            Rect rect = this.i;
            if (rect.top != paddingTop || rect.bottom != i || rect.left != iRoundToInt || rect.right != i2) {
                this.f11289m = true;
            }
            rect.top = paddingTop;
            rect.bottom = i;
            rect.left = iRoundToInt;
            rect.right = i2;
        }
        C2200131Awy c2200131Awy2 = this.q;
        if (c2200131Awy2 != null && (c2198471AuI = c2200131Awy2.LJII) != null) {
            int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
            int iHeight2 = (int) this.k.height();
            int paddingTop2 = getPaddingTop() + ((height2 - iHeight2) / 2);
            int i3 = paddingTop2 + iHeight2;
            long j3 = c2198471AuI.LIZLLL;
            long j4 = c2200131Awy2.LIZIZ;
            if (j4 != 0) {
                f3 = j3 / j4;
            }
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt((f3 * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft());
            if (iRoundToInt2 > getWidth() - getPaddingRight()) {
                iRoundToInt2 = (getWidth() - getPaddingRight()) - (iHeight2 / 2);
            }
            int i4 = iHeight2 + iRoundToInt2;
            Rect rect2 = this.j;
            if (rect2.top != paddingTop2 || rect2.bottom != i3 || rect2.left != iRoundToInt2 || rect2.right != i4) {
                this.f11289m = true;
            }
            rect2.top = paddingTop2;
            rect2.bottom = i3;
            rect2.left = iRoundToInt2;
            rect2.right = i4;
        }
        C2200131Awy c2200131Awy3 = this.q;
        if (c2200131Awy3 != null && c2200131Awy3.LJFF) {
            if (this.f11289m) {
                this.f11289m = false;
                RectF rectF = this.k;
                float f4 = rectF.top;
                float f5 = rectF.bottom;
                float f6 = this.i.left;
                float f7 = this.j.right;
                Path secondaryPath = getSecondaryPath();
                secondaryPath.reset();
                float f8 = z;
                secondaryPath.addRoundRect(f6, f4, f7, f5, f8, f8, Path.Direction.CW);
            }
            canvas.clipPath(getSecondaryPath());
        }
        super.onDraw(canvas);
        canvas.restore();
        C2200131Awy c2200131Awy4 = this.q;
        if (c2200131Awy4 != null) {
            SeekBarType seekBarType = c2200131Awy4.LIZJ;
            C2198471AuI c2198471AuI3 = c2200131Awy4.LJI;
            if (c2198471AuI3 != null && ((seekBarType == SeekBarType.SHOW_CHORUS_START_POINT || seekBarType == SeekBarType.SHOW_CHORUS_START_AND_END_POINT || seekBarType == SeekBarType.SHOW_CHORUS_LINE) && seekBarType != SeekBarType.SHOW_CHORUS_LINE)) {
                LIZLLL(canvas, c2198471AuI3, this.i);
            }
        }
        C2200131Awy c2200131Awy5 = this.q;
        if (c2200131Awy5 != null) {
            SeekBarType seekBarType2 = c2200131Awy5.LIZJ;
            C2198471AuI c2198471AuI4 = c2200131Awy5.LJII;
            if (c2198471AuI4 != null && ((seekBarType2 == SeekBarType.SHOW_CHORUS_END_POINT || seekBarType2 == SeekBarType.SHOW_CHORUS_START_AND_END_POINT || seekBarType2 == SeekBarType.SHOW_CHORUS_LINE) && seekBarType2 != SeekBarType.SHOW_CHORUS_LINE)) {
                LIZLLL(canvas, c2198471AuI4, this.j);
            }
        }
        C2200131Awy c2200131Awy6 = this.q;
        if (c2200131Awy6 != null && c2200131Awy6.LJIIIIZZ) {
            Intrinsics.checkNotNullExpressionValue(getThumb().getBounds(), "getBounds(...)");
            float f9 = 2;
            canvas.drawCircle(((r5.left + r5.right) / f9) + getPaddingLeft(), ((r5.top + r5.bottom) / f9) + getPaddingTop(), this.w.LIZJ, x.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0105  */
    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(final android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.ProgressBar
    public final void setProgress(int i, boolean z2) {
        super.setProgress(i, z2);
        this.p = RangesKt___RangesKt.coerceIn(i, 0, getMax());
    }

    public final void LJI(float f, UpdateSeekBarType updateSeekBarType) {
        if (!this.r && !this.c) {
            int max = (int) (getMax() * f);
            if (updateSeekBarType != UpdateSeekBarType.INIT && updateSeekBarType != UpdateSeekBarType.REFRESH) {
                max = RangesKt___RangesKt.coerceAtLeast(max, getSecondaryProgress());
            }
            setSecondaryProgress(max);
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        long j;
        if (this.f11290t == null || (i != 8192 && i != 4096)) {
            return super.performAccessibilityAction(i, bundle);
        }
        if (!isEnabled()) {
            return false;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(getMax() / 20.0f);
        if (i == 8192) {
            iRoundToInt = -iRoundToInt;
        }
        int progress = getProgress() + iRoundToInt;
        C2200131Awy c2200131Awy = this.q;
        if (c2200131Awy != null) {
            j = c2200131Awy.LIZIZ;
        } else {
            j = 0;
        }
        float max = progress / getMax();
        InterfaceC2193901Amv interfaceC2193901Amv = this.f11290t;
        if (interfaceC2193901Amv != null) {
            interfaceC2193901Amv.LIZIZ(RangesKt___RangesKt.coerceIn((long) (max * j), 0L, j));
            return true;
        }
        return true;
    }

    public static void LIZLLL(Canvas canvas, C2198471AuI c2198471AuI, Rect rect) {
        if (c2198471AuI.LIZ) {
            if (c2198471AuI.LIZIZ != null) {
                canvas.drawCircle((rect.left + rect.right) / 2.0f, (rect.top + rect.bottom) / 2.0f, C1098904Bk.LIZIZ(r0.intValue()), c2198471AuI.LIZJ);
                return;
            }
            return;
        }
        canvas.drawRect(rect, c2198471AuI.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 272));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 271));
        this.i = new Rect();
        this.j = new Rect();
        RectF rectF = new RectF();
        this.k = rectF;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(411));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(480));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 877));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 878));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(410));
        this.w = new SeekbarAnimationController(this, rectF);
        setOnSeekBarChangeListener(getMOnSeekBarChangeListener());
        C2200171Ax2 interceptor = getMExternalAreaSeekInterceptor();
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!getMSeekInterceptors().contains(interceptor)) {
            getMSeekInterceptors().add(interceptor);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int paddingTop = getPaddingTop() + ((((i2 - getPaddingBottom()) - getPaddingTop()) - C1900440zRf.LIZLLL(R.dimen.__res_0x7f070912)) / 2);
        this.k.left = getPaddingLeft();
        this.k.right = i - getPaddingRight();
        RectF rectF = this.k;
        rectF.top = paddingTop;
        rectF.bottom = r3 + paddingTop;
    }
}
