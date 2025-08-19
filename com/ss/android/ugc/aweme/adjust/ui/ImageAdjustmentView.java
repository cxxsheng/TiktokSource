package com.ss.android.ugc.aweme.adjust.ui;

import X.C0XNL;
import X.InterfaceC1370120leJ;
import X.InterfaceC2271008oL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ImageAdjustmentView extends View {
    public static final /* synthetic */ int w = 0;
    public InterfaceC1370120leJ a;
    public InterfaceC1370120leJ b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final List<Rect> g;
    public Rect h;
    public float[] i;
    public final List<Rect> j;
    public final int[] k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f8526m;
    public boolean n;
    public final int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f8527t;
    public int u;
    public InterfaceC2271008oL v;

    public final Rect getCurrentCenterCutRect() {
        return this.h;
    }

    public final boolean getDrawFourPointRect() {
        return this.c;
    }

    public final boolean getNeedDrawCenterRectCutLines() {
        return this.n;
    }

    public final boolean getRatioChangeByPinch() {
        return this.r;
    }

    public final boolean getRatioChangeByPinchUp() {
        return this.s;
    }

    public final InterfaceC2271008oL getRatioChangeListener() {
        return this.v;
    }

    private final Paint getCenterRectWhitePaint() {
        return (Paint) this.e.getValue();
    }

    private final Paint getFourAngleRectWhitePaint() {
        return (Paint) this.f.getValue();
    }

    private final Paint getHalfBlackRectPaint() {
        return (Paint) this.d.getValue();
    }

    public final void LJFF() {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingRight();
        if (width > 0 && height > 0) {
            this.f8527t = width;
            this.u = height;
        }
        this.h = LIZ(width, height);
    }

    public final void setDrawFourPointRect(boolean z) {
        this.c = z;
    }

    public final void setNeedDrawCenterRectCutLines(boolean z) {
        this.n = z;
    }

    public final void setRatioChangeByPinch(boolean z) {
        this.r = z;
    }

    public final void setRatioChangeByPinchUp(boolean z) {
        this.s = z;
    }

    public final void setRatioChangeListener(InterfaceC2271008oL interfaceC2271008oL) {
        this.v = interfaceC2271008oL;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.adj1.ui.ImageAdjustmentView", "com_ss_android_ugc_aweme_adjust_ui_ImageAdjustmentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static List LJ(Rect rect) {
        ArrayList arrayList = new ArrayList();
        float fHeight = rect.height() / 3.0f;
        float fWidth = rect.width() / 3.0f;
        for (int i = 1; i < 3; i++) {
            float f = i;
            float f2 = rect.top + (fHeight * f);
            arrayList.add(new float[]{rect.left, f2, rect.right, f2});
            float f3 = rect.left + (f * fWidth) + 1;
            arrayList.add(new float[]{f3, rect.top, f3, rect.bottom});
        }
        return arrayList;
    }

    public final void LIZJ(Rect rect) {
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int right = getRight() - getPaddingRight();
        Rect rect2 = new Rect(paddingLeft, paddingTop, right, rect.top);
        Rect rect3 = new Rect(paddingLeft, rect.top, rect.left, rect.bottom);
        Rect rect4 = new Rect(rect.right, rect.top, right, rect.bottom);
        Rect rect5 = new Rect(paddingLeft, rect.bottom, right, height);
        ((ArrayList) this.g).clear();
        ((ArrayList) this.g).add(rect2);
        ((ArrayList) this.g).add(rect3);
        ((ArrayList) this.g).add(rect4);
        ((ArrayList) this.g).add(rect5);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.p) {
            canvas.drawColor(0);
            this.p = false;
            return;
        }
        if (this.a == null) {
            return;
        }
        Iterator<Rect> it = this.g.iterator();
        while (it.hasNext()) {
            canvas.drawRect(it.next(), getHalfBlackRectPaint());
        }
        getCenterRectWhitePaint().setStyle(Paint.Style.STROKE);
        getCenterRectWhitePaint().setStrokeWidth(this.l);
        Rect rect = this.h;
        Intrinsics.checkNotNull(rect);
        canvas.drawRect(rect, getCenterRectWhitePaint());
        float[] fArr = null;
        if (this.c) {
            Rect rect2 = this.h;
            Intrinsics.checkNotNull(rect2);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context, 24.0f);
            int i = rect2.left;
            int i2 = rect2.top;
            Rect rect3 = new Rect(i - 9, i2, i, i2 + iDip2Px);
            int i3 = rect2.left;
            int i4 = rect2.top;
            Rect rect4 = new Rect(i3 - 9, i4 - 9, i3 + iDip2Px, i4);
            canvas.drawRect(rect3, getFourAngleRectWhitePaint());
            canvas.drawRect(rect4, getFourAngleRectWhitePaint());
            int i5 = rect2.right;
            int i6 = rect2.top;
            Rect rect5 = new Rect(i5, i6, i5 + 9, i6 + iDip2Px);
            int i7 = rect2.right;
            int i8 = rect2.top;
            Rect rect6 = new Rect(i7 - iDip2Px, i8 - 9, i7 + 9, i8);
            canvas.drawRect(rect5, getFourAngleRectWhitePaint());
            canvas.drawRect(rect6, getFourAngleRectWhitePaint());
            int i9 = rect2.left;
            int i10 = rect2.bottom;
            Rect rect7 = new Rect(i9 - 9, i10 - iDip2Px, i9, i10);
            int i11 = rect2.left;
            int i12 = rect2.bottom;
            Rect rect8 = new Rect(i11 - 9, i12, i11 + iDip2Px, i12 + 9);
            canvas.drawRect(rect7, getFourAngleRectWhitePaint());
            canvas.drawRect(rect8, getFourAngleRectWhitePaint());
            int i13 = rect2.right;
            int i14 = rect2.bottom;
            Rect rect9 = new Rect(i13, i14 - iDip2Px, i13 + 9, i14);
            int i15 = rect2.right;
            int i16 = rect2.bottom;
            Rect rect10 = new Rect(i15 - iDip2Px, i16, i15 + 9, i16 + 9);
            canvas.drawRect(rect9, getFourAngleRectWhitePaint());
            canvas.drawRect(rect10, getFourAngleRectWhitePaint());
            if (this.n) {
                getCenterRectWhitePaint().setStrokeWidth(this.f8526m);
                float[] fArr2 = this.i;
                if (fArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropLinesPTS");
                } else {
                    fArr = fArr2;
                }
                canvas.drawLines(fArr, getCenterRectWhitePaint());
            }
        } else {
            getCenterRectWhitePaint().setStrokeWidth(this.f8526m);
            float[] fArr3 = this.i;
            if (fArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cropLinesPTS");
            } else {
                fArr = fArr3;
            }
            canvas.drawLines(fArr, getCenterRectWhitePaint());
        }
        InterfaceC2271008oL interfaceC2271008oL = this.v;
        if (interfaceC2271008oL != null) {
            InterfaceC1370120leJ interfaceC1370120leJ = this.a;
            Intrinsics.checkNotNull(interfaceC1370120leJ);
            boolean z = this.q;
            boolean z2 = this.r;
            boolean z3 = this.s;
            Rect rect11 = this.h;
            Intrinsics.checkNotNull(rect11);
            interfaceC2271008oL.LIZ(interfaceC1370120leJ, z, z2, z3, rect11);
        }
        this.q = false;
        this.r = false;
        this.s = false;
    }

    public final Rect LIZ(int i, int i2) {
        int ratio = i - (this.o * 2);
        InterfaceC1370120leJ interfaceC1370120leJ = this.a;
        Intrinsics.checkNotNull(interfaceC1370120leJ);
        int ratio2 = (int) (ratio / interfaceC1370120leJ.getRatio());
        if (ratio2 > i2) {
            ratio2 = i2 - (this.o * 2);
            InterfaceC1370120leJ interfaceC1370120leJ2 = this.a;
            Intrinsics.checkNotNull(interfaceC1370120leJ2);
            ratio = (int) (ratio2 * interfaceC1370120leJ2.getRatio());
        }
        int i3 = (i - ratio) / 2;
        int i4 = (i2 - ratio2) / 2;
        return new Rect(i3, i4, ratio + i3, ratio2 + i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageAdjustmentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = this.a;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(167));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(166));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(416));
        this.g = new ArrayList();
        this.j = new ArrayList();
        this.k = new int[]{8, 24};
        this.l = 3.0f;
        this.f8526m = 1.0f;
        this.o = (int) UIUtils.dip2Px(16.0f);
    }

    public final void LIZIZ(InterfaceC1370120leJ cutRatio, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(cutRatio, "cutRatio");
        if (Intrinsics.areEqual(this.a, cutRatio) && !z) {
            return;
        }
        this.b = this.a;
        this.a = cutRatio;
        this.p = false;
        this.q = z2;
        LJFF();
        Rect rect = this.h;
        if (rect != null) {
            List listLJ = LJ(rect);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLJ).iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ArraysKt___ArraysKt.asIterable((float[]) it.next()));
            }
            this.i = CollectionsKt___CollectionsKt.toFloatArray(arrayList);
            int[] iArr = this.k;
            LIZLLL(iArr[0], iArr[1], rect);
            LIZJ(rect);
        }
        requestLayout();
    }

    public final void LIZLLL(int i, int i2, Rect rect) {
        ((ArrayList) this.j).clear();
        int i3 = rect.left;
        int i4 = rect.right;
        int i5 = rect.top;
        int i6 = rect.bottom;
        int i7 = i3 - i;
        int i8 = i5 - i;
        int i9 = i5 + i2;
        Rect rect2 = new Rect(i7, i8, i3, i9);
        int i10 = i3 + i2;
        Rect rect3 = new Rect(i7, i8, i10, i5);
        ((ArrayList) this.j).add(rect2);
        ((ArrayList) this.j).add(rect3);
        int i11 = i4 + i;
        Rect rect4 = new Rect(i4, i8, i11, i9);
        int i12 = i4 - i2;
        Rect rect5 = new Rect(i12, i8, i11, i5);
        ((ArrayList) this.j).add(rect4);
        ((ArrayList) this.j).add(rect5);
        int i13 = i6 - i2;
        int i14 = i + i6;
        Rect rect6 = new Rect(i7, i13, i3, i14);
        Rect rect7 = new Rect(i7, i6, i10, i14);
        ((ArrayList) this.j).add(rect6);
        ((ArrayList) this.j).add(rect7);
        Rect rect8 = new Rect(i4, i13, i11, i14);
        Rect rect9 = new Rect(i12, i6, i11, i14);
        ((ArrayList) this.j).add(rect8);
        ((ArrayList) this.j).add(rect9);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.a == null) {
            return;
        }
        LJFF();
        Rect rect = this.h;
        Intrinsics.checkNotNull(rect);
        List listLJ = LJ(rect);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJ).iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ArraysKt___ArraysKt.asIterable((float[]) it.next()));
        }
        this.i = CollectionsKt___CollectionsKt.toFloatArray(arrayList);
        int[] iArr = this.k;
        int i5 = iArr[0];
        int i6 = iArr[1];
        Rect rect2 = this.h;
        Intrinsics.checkNotNull(rect2);
        LIZLLL(i5, i6, rect2);
        Rect rect3 = this.h;
        Intrinsics.checkNotNull(rect3);
        LIZJ(rect3);
    }
}
