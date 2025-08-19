package com.bytedance.dux.picker;

import X.C0XNL;
import X.C1CTT;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes43.dex */
public final class WheelView extends View {
    public static final /* synthetic */ int u = 0;
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public Rect f;
    public Rect g;
    public Rect h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7512m;
    public final List<String> n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7513t;

    public final int getHighlightConorRadiusPx() {
        return this.o;
    }

    public final int getItemCount() {
        return this.c;
    }

    public final int getItemHeightPx() {
        return this.e;
    }

    public final int getItemWidthPx() {
        return this.d;
    }

    public final boolean getShowBottomLeftCorner() {
        return this.s;
    }

    public final boolean getShowBottomRightCorner() {
        return this.f7513t;
    }

    public final boolean getShowDivider() {
        return this.a;
    }

    public final boolean getShowTopLeftCorner() {
        return this.q;
    }

    public final boolean getShowTopRightCorner() {
        return this.r;
    }

    public final int getStartIndex() {
        return this.b;
    }

    public final OnWheelChangedListener getOnWheelChangedListener() {
        return getMScroller().LJFF;
    }

    private final Paint getMDividerPaint() {
        return (Paint) this.k.getValue();
    }

    private final Paint getMHighlightPaint() {
        return (Paint) this.l.getValue();
    }

    private final C1CTT getMScroller() {
        return (C1CTT) this.f7512m.getValue();
    }

    private final TextPaint getMSelectedTextPaint() {
        return (TextPaint) this.j.getValue();
    }

    private final TextPaint getMTextPaint() {
        return (TextPaint) this.i.getValue();
    }

    private final int getWheelWidth() {
        return getPaddingLeft() + getPaddingRight() + this.d;
    }

    public final int getClipMiddleRectBottom() {
        Rect rect = this.g;
        if (rect != null) {
            return rect.bottom;
        }
        return 0;
    }

    public final int getClipMiddleRectTop() {
        Rect rect = this.g;
        if (rect != null) {
            return rect.top;
        }
        return 0;
    }

    public final int getCurrentIndex() {
        return getMScroller().LIZIZ();
    }

    public final int getHighlightColor() {
        return getMHighlightPaint().getColor();
    }

    public final int getItemSize() {
        return ((ArrayList) this.n).size();
    }

    public final int getSelectedTextColor() {
        return getMSelectedTextPaint().getColor();
    }

    public final float getSelectedTextSizePx() {
        return getMSelectedTextPaint().getTextSize();
    }

    public final int getTextColor() {
        return getMTextPaint().getColor();
    }

    public final float getTextSizePx() {
        return getMTextPaint().getTextSize();
    }

    public final String getCurrentItem() {
        int currentIndex = getCurrentIndex();
        if (currentIndex < 0 && currentIndex >= ((ArrayList) this.n).size()) {
            return null;
        }
        return (String) ((ArrayList) this.n).get(currentIndex);
    }

    private final int getWheelHeight() {
        return ((getPaddingTop() + getPaddingBottom()) + (this.e * this.c)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // android.view.View
    public final void computeScroll() {
        C1CTT mScroller = getMScroller();
        if (mScroller.LIZLLL) {
            mScroller.LIZLLL = mScroller.computeScrollOffset();
            mScroller.LIZ(mScroller.getCurrY() - mScroller.LIZIZ);
            if (mScroller.LIZLLL) {
                mScroller.LIZ.postInvalidate();
            } else {
                mScroller.LIZJ();
            }
        }
    }

    public final void setShowBottomLeftCorner(boolean z) {
        this.s = z;
    }

    public final void setShowBottomRightCorner(boolean z) {
        this.f7513t = z;
    }

    public final void setShowTopLeftCorner(boolean z) {
        this.q = z;
    }

    public final void setShowTopRightCorner(boolean z) {
        this.r = z;
    }

    public final void setCurrentIndex(int i) {
        setCurrentIndex(i, false);
    }

    public final void setHighlightConorRadiusPx(int i) {
        this.o = i;
        invalidate();
    }

    public final void setItemCount(int i) {
        this.c = i;
        invalidate();
    }

    public final void setItemHeightPx(int i) {
        this.e = i;
        invalidate();
    }

    public final void setItemWidthPx(int i) {
        this.d = i;
        invalidate();
    }

    public final void setOnWheelChangedListener(OnWheelChangedListener onWheelChangedListener) {
        getMScroller().LJFF = onWheelChangedListener;
    }

    public final void setShowDivider(boolean z) {
        this.a = z;
        invalidate();
    }

    public final void setHighlightColor(int i) {
        getMHighlightPaint().setColor(i);
        invalidate();
    }

    public final void setSelectedTextColor(int i) {
        getMSelectedTextPaint().setColor(i);
        invalidate();
    }

    public final void setSelectedTextSizePx(float f) {
        getMSelectedTextPaint().setTextSize(f);
        invalidate();
    }

    public final void setStartIndex(int i) {
        this.b = i;
        getMScroller().LIZLLL(i, false);
    }

    public final void setTextColor(int i) {
        getMTextPaint().setColor(i);
        invalidate();
    }

    public final void setTextSizePx(float f) {
        getMTextPaint().setTextSize(f);
        invalidate();
    }

    public final void setCyclic(boolean z) {
        this.p = z;
        C1CTT mScroller = getMScroller();
        mScroller.LIZLLL = false;
        mScroller.LIZIZ = 0;
        mScroller.LJI = -1;
        int iLIZIZ = mScroller.LIZIZ();
        if (-1 != iLIZIZ) {
            mScroller.LJI = iLIZIZ;
            mScroller.LIZ.performHapticFeedback(1, 2);
            OnWheelChangedListener onWheelChangedListener = mScroller.LJFF;
            if (onWheelChangedListener != null) {
                onWheelChangedListener.onChanged(-1, iLIZIZ);
            }
        }
        mScroller.forceFinished(true);
        invalidate();
    }

    public final void setEntries(List<String> list) {
        ((ArrayList) this.n).clear();
        if (list != null && !list.isEmpty()) {
            ((ArrayList) this.n).addAll(list);
        }
        C1CTT mScroller = getMScroller();
        mScroller.LIZLLL = false;
        mScroller.LIZIZ = 0;
        mScroller.LJI = -1;
        int iLIZIZ = mScroller.LIZIZ();
        if (-1 != iLIZIZ) {
            mScroller.LJI = iLIZIZ;
            mScroller.LIZ.performHapticFeedback(1, 2);
            OnWheelChangedListener onWheelChangedListener = mScroller.LJFF;
            if (onWheelChangedListener != null) {
                onWheelChangedListener.onChanged(-1, iLIZIZ);
            }
        }
        mScroller.forceFinished(true);
        setCurrentIndex(this.b, false);
        invalidate();
    }

    public final void setEntries(String... entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        ((ArrayList) this.n).clear();
        if (entries.length != 0) {
            CollectionsKt__MutableCollectionsKt.addAll(this.n, entries);
        }
        C1CTT mScroller = getMScroller();
        mScroller.LIZLLL = false;
        mScroller.LIZIZ = 0;
        mScroller.LJI = -1;
        int iLIZIZ = mScroller.LIZIZ();
        if (-1 != iLIZIZ) {
            mScroller.LJI = iLIZIZ;
            mScroller.LIZ.performHapticFeedback(1, 2);
            OnWheelChangedListener onWheelChangedListener = mScroller.LJFF;
            if (onWheelChangedListener != null) {
                onWheelChangedListener.onChanged(-1, iLIZIZ);
            }
        }
        mScroller.forceFinished(true);
        setCurrentIndex(this.b, false);
        invalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        float yVelocity;
        Intrinsics.checkNotNullParameter(event, "event");
        C1CTT mScroller = getMScroller();
        mScroller.getClass();
        if (mScroller.LJ == null) {
            mScroller.LJ = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = mScroller.LJ;
        if (velocityTracker != null) {
            velocityTracker.addMovement(event);
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        VelocityTracker velocityTracker2 = mScroller.LJ;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                        }
                        mScroller.LJ = null;
                    }
                } else {
                    float y = event.getY();
                    int i = (int) (y - mScroller.LIZJ);
                    if (i != 0) {
                        mScroller.LIZ(-i);
                        mScroller.LIZ.invalidate();
                    }
                    mScroller.LIZJ = y;
                }
            } else {
                VelocityTracker velocityTracker3 = mScroller.LJ;
                if (velocityTracker3 != null) {
                    velocityTracker3.computeCurrentVelocity(1000);
                }
                VelocityTracker velocityTracker4 = mScroller.LJ;
                if (velocityTracker4 != null) {
                    yVelocity = velocityTracker4.getYVelocity();
                } else {
                    yVelocity = 0.0f;
                }
                if (Math.abs(yVelocity) > 0.0f) {
                    int itemSize = (mScroller.LIZ.getItemSize() - 1) * mScroller.LIZ.getItemHeightPx();
                    int itemHeightPx = (int) (mScroller.LIZ.getItemHeightPx() * 0.4d);
                    mScroller.LIZLLL = true;
                    if (mScroller.LIZ.p) {
                        mScroller.fling(0, mScroller.LIZIZ, 0, ((int) (-yVelocity)) / 2, 0, 0, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
                    } else {
                        mScroller.fling(0, mScroller.LIZIZ, 0, ((int) (-yVelocity)) / 2, 0, 0, 0, itemSize, 0, itemHeightPx);
                    }
                    mScroller.LIZ.invalidate();
                } else {
                    mScroller.LIZJ();
                }
                VelocityTracker velocityTracker5 = mScroller.LJ;
                if (velocityTracker5 != null) {
                    velocityTracker5.recycle();
                }
                mScroller.LJ = null;
            }
        } else {
            mScroller.LIZJ = event.getY();
            mScroller.forceFinished(true);
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.pic.whe", "com_bytedance_dux_picker_WheelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.picker.WheelView.onDraw(android.graphics.Canvas):void");
    }

    public final void setCurrentIndex(int i, boolean z) {
        getMScroller().LIZLLL(i, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r9, int r10) {
        /*
            r8 = this;
            int r4 = android.view.View.MeasureSpec.getMode(r9)
            int r3 = android.view.View.MeasureSpec.getSize(r9)
            int r2 = android.view.View.MeasureSpec.getMode(r10)
            int r1 = android.view.View.MeasureSpec.getSize(r10)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 != r0) goto L77
            if (r2 != r0) goto L8f
            r8.setMeasuredDimension(r3, r1)
        L19:
            int r6 = r8.getPaddingLeft()
            int r5 = r8.getMeasuredWidth()
            int r0 = r8.getPaddingRight()
            int r5 = r5 - r0
            int r7 = r8.getPaddingTop()
            int r4 = r8.getMeasuredHeight()
            int r0 = r8.getPaddingBottom()
            int r4 = r4 - r0
            int r0 = r7 + r4
            int r3 = r0 / 2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r2.left = r6
            r2.right = r5
            int r0 = r8.e
            int r1 = r0 / 2
            int r0 = r3 - r1
            r2.top = r0
            int r1 = r1 + r3
            r2.bottom = r1
            r8.g = r2
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r1.left = r6
            r1.right = r5
            r1.top = r7
            int r0 = r8.e
            int r0 = r0 / 2
            int r0 = r3 - r0
            r1.bottom = r0
            r8.f = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r1.left = r6
            r1.right = r5
            int r0 = r8.e
            int r0 = r0 / 2
            int r3 = r3 + r0
            r1.top = r3
            r1.bottom = r4
            r8.h = r1
            return
        L77:
            if (r4 == r0) goto L8f
            if (r2 != r0) goto L83
            int r0 = r8.getWheelWidth()
            r8.setMeasuredDimension(r0, r1)
            goto L19
        L83:
            int r1 = r8.getWheelWidth()
            int r0 = r8.getWheelHeight()
            r8.setMeasuredDimension(r1, r0)
            goto L19
        L8f:
            int r0 = r8.getWheelHeight()
            r8.setMeasuredDimension(r3, r0)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.picker.WheelView.onMeasure(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelView(Context context, AttributeSet attributeSet) {
        ArrayList arrayList;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 5;
        float f = 343;
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 48;
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(56));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(55));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(34));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(35));
        this.f7512m = LazyKt__LazyJVMKt.lazy(new ALambdaS572S0200000_47(context, this, 18));
        this.n = new ArrayList();
        float f3 = 4;
        this.o = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.q = true;
        this.r = true;
        this.s = true;
        this.f7513t = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040f12, R.attr.__res_0x7f040f13, R.attr.__res_0x7f040f14, R.attr.__res_0x7f040f15, R.attr.__res_0x7f040f16, R.attr.__res_0x7f040f17, R.attr.__res_0x7f040f18, R.attr.__res_0x7f040f19, R.attr.__res_0x7f040f1a, R.attr.__res_0x7f040f1b, R.attr.__res_0x7f040f1c, R.attr.__res_0x7f040f1d, R.attr.__res_0x7f040f1e});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        int i = typedArrayObtainStyledAttributes.getInt(10, 0);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(9, false);
        int i2 = typedArrayObtainStyledAttributes.getInt(4, 5);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int color = typedArrayObtainStyledAttributes.getColor(11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3));
        int color2 = typedArrayObtainStyledAttributes.getColor(7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int color3 = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInputReverse));
        int dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(1);
        if (textArray != null) {
            arrayList = new ArrayList(textArray.length);
            for (CharSequence charSequence : textArray) {
                arrayList.add(charSequence.toString());
            }
        } else {
            arrayList = null;
        }
        typedArrayObtainStyledAttributes.recycle();
        setCyclic(z);
        setShowDivider(z2);
        setStartIndex(i);
        setItemCount(i2);
        setItemWidthPx(dimensionPixelOffset);
        setItemHeightPx(dimensionPixelOffset2);
        setHighlightConorRadiusPx(dimensionPixelOffset3);
        TextPaint mTextPaint = getMTextPaint();
        mTextPaint.setTextAlign(Paint.Align.CENTER);
        mTextPaint.setTextSize(dimensionPixelSize);
        mTextPaint.setColor(color);
        TextPaint mSelectedTextPaint = getMSelectedTextPaint();
        mSelectedTextPaint.setTextAlign(Paint.Align.CENTER);
        mSelectedTextPaint.setTextSize(dimensionPixelSize2);
        mSelectedTextPaint.setColor(color2);
        mSelectedTextPaint.setTypeface(Typeface.DEFAULT_BOLD);
        Paint mDividerPaint = getMDividerPaint();
        mDividerPaint.setStrokeWidth(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        mDividerPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2));
        Paint mHighlightPaint = getMHighlightPaint();
        mHighlightPaint.setStyle(Paint.Style.FILL);
        mHighlightPaint.setColor(color3);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.n.addAll(arrayList);
            setCurrentIndex(i, false);
        }
    }
}
