package com.ss.android.ugc.aweme.search.vision.crop;

import X.C1199050hCO;
import X.C1199820hDd;
import X.C1199830hDe;
import X.C1199930hDo;
import X.C1199940hDp;
import X.C1199970hDs;
import X.C1200050hE0;
import X.InterfaceC1199900hDl;
import X.InterpolatorC1383470lzq;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow;
import com.ss.android.ugc.aweme.search.vision.widget.scandot.PhotoSearchScanDotContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class CropCoverWindow extends View {
    public static final float G = UnitUtils.dp2px(72.0d);
    public static final float H = UnitUtils.dp2px(1.0d);
    public static final float I = UnitUtils.dp2px(30.0d);

    /* renamed from: J, reason: collision with root package name */
    public static final float f12159J = UnitUtils.dp2px(12.0d);
    public static final float K = UnitUtils.dp2px(12.0d);
    public static final float L = UnitUtils.dp2px(8.0d);
    public C1199830hDe A;
    public List<C1199830hDe> B;
    public boolean C;
    public C1199050hCO D;
    public final RectF E;
    public InterfaceC1199900hDl F;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final C1199930hDo f;
    public final C1199940hDp g;
    public boolean h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f12160m;
    public final float n;
    public final PointF o;
    public C1200050hE0 p;
    public Animator q;
    public Animator r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12161t;
    public boolean u;
    public RectF v;
    public final RectF w;
    public final RectF x;
    public C1199830hDe y;
    public PhotoSearchScanDotContainer z;

    public void LJIILJJIL(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
    }

    public RectF getPhotoDisplayRect() {
        return null;
    }

    public final C1199830hDe getCurrentExpandedPoint() {
        return this.y;
    }

    public final PhotoSearchScanDotContainer getDotContainer() {
        return this.z;
    }

    public final RectF getInnerRect() {
        return this.E;
    }

    public final C1199050hCO getMBottomPanelViewModel() {
        return this.D;
    }

    public final RectF getMContainerRect() {
        return this.x;
    }

    public final boolean getNeedInvalidCorner() {
        return this.h;
    }

    public final boolean getNeedUpdateRect() {
        return this.u;
    }

    public final InterfaceC1199900hDl getOnRectMoveListener() {
        return this.F;
    }

    public final List<C1199830hDe> getPointList() {
        return this.B;
    }

    public final boolean getTouchable() {
        return this.C;
    }

    public final C1199830hDe getVirtualCirclePoint() {
        return this.A;
    }

    public void LJIILIIL() {
        RectF rectF = this.x;
        rectF.left = getLeft();
        rectF.top = getTop();
        rectF.right = getRight();
        rectF.bottom = getBottom();
    }

    public final RectF getCurrentRect() {
        RectF rectF = this.w;
        C1199930hDo c1199930hDo = this.f;
        rectF.left = c1199930hDo.LIZ.LIZ;
        rectF.top = c1199930hDo.LIZIZ.LIZ;
        rectF.right = c1199930hDo.LIZJ.LIZ;
        rectF.bottom = c1199930hDo.LIZLLL.LIZ;
        return rectF;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        Animator animator = this.q;
        if (animator != null) {
            Intrinsics.checkNotNull(animator);
            if (animator.isRunning()) {
                Animator animator2 = this.q;
                Intrinsics.checkNotNull(animator2);
                animator2.cancel();
            }
        }
        Animator animator3 = this.r;
        if (animator3 != null) {
            animator3.cancel();
        }
        super.onDetachedFromWindow();
    }

    public final void LJIIIZ() {
        RectF rectF;
        this.s = true;
        LJIIJJI();
        C1199830hDe c1199830hDe = this.y;
        if (c1199830hDe != null && (rectF = c1199830hDe.LIZIZ) != null) {
            C1199930hDo c1199930hDo = this.f;
            c1199930hDo.LIZ.LIZ = rectF.left;
            c1199930hDo.LIZIZ.LIZ = rectF.top;
            c1199930hDo.LIZJ.LIZ = rectF.right;
            c1199930hDo.LIZLLL.LIZ = rectF.bottom;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r6 = this;
            java.util.List<X.0hDe> r0 = r6.B
            if (r0 == 0) goto L3d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Iterator r5 = r0.iterator()
            r4 = 0
        Lc:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L3d
            int r3 = r4 + 1
            java.lang.Object r2 = r5.next()
            X.0hDe r2 = (X.C1199830hDe) r2
            r1 = 1
            if (r4 != 0) goto L3b
            r0 = 1
        L1e:
            r2.LJ = r0
            if (r4 == 0) goto L39
            java.util.List<X.0hDe> r0 = r6.B
            if (r0 == 0) goto L37
            int r0 = r0.size()
        L2a:
            int r0 = r0 - r1
            if (r4 == r0) goto L39
        L2d:
            r2.LIZLLL = r1
            boolean r0 = r2.LJ
            if (r0 == 0) goto L35
            r6.y = r2
        L35:
            r4 = r3
            goto Lc
        L37:
            r0 = 0
            goto L2a
        L39:
            r1 = 0
            goto L2d
        L3b:
            r0 = 0
            goto L1e
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow.LJIIJJI():void");
    }

    public final void setCurrentExpandedPoint(C1199830hDe c1199830hDe) {
        this.y = c1199830hDe;
    }

    public final void setMBottomPanelViewModel(C1199050hCO c1199050hCO) {
        this.D = c1199050hCO;
    }

    public final void setNeedInvalidCorner(boolean z) {
        this.h = z;
    }

    public final void setNeedUpdateRect(boolean z) {
        this.u = z;
    }

    public final void setOnRectMoveListener(InterfaceC1199900hDl interfaceC1199900hDl) {
        this.F = interfaceC1199900hDl;
    }

    public final void setTouchable(boolean z) {
        this.C = z;
    }

    public final void setVirtualCirclePoint(C1199830hDe c1199830hDe) {
        this.A = c1199830hDe;
    }

    public float LJIIIIZZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return event.getY();
    }

    public final void setDotContainer(PhotoSearchScanDotContainer photoSearchScanDotContainer) {
        this.z = photoSearchScanDotContainer;
        if (photoSearchScanDotContainer != null) {
            photoSearchScanDotContainer.setPointClickCallback(new ALambdaS910S0100000_26(this, 567));
        }
    }

    public static RectF LJFF(C1199830hDe c1199830hDe) {
        RectF rectF = new RectF();
        PointF pointF = c1199830hDe.LIZJ;
        float f = pointF.x;
        float f2 = H / 4;
        rectF.left = f - f2;
        float f3 = pointF.y;
        rectF.top = f3 - f2;
        rectF.right = f + f2;
        rectF.bottom = f3 + f2;
        return rectF;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawColor(C1199970hDs.LIZLLL);
        if (this.s) {
            RectF rectF = this.v;
            if (rectF != null) {
                LJII(canvas, rectF);
            }
            LJII(canvas, getCurrentRect());
        }
    }

    public final void setCurrentRect(RectF rectF) {
        C1199930hDo c1199930hDo = this.f;
        c1199930hDo.LIZ.LIZ = rectF.left;
        c1199930hDo.LIZIZ.LIZ = rectF.top;
        c1199930hDo.LIZJ.LIZ = rectF.right;
        c1199930hDo.LIZLLL.LIZ = rectF.bottom;
    }

    public final void setPointList(List<C1199830hDe> list) {
        int size;
        this.B = list;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        C1199830hDe c1199830hDe = new C1199830hDe(size, new RectF(-1.0f, -1.0f, -1.0f, -1.0f), false, true, 52);
        this.A = c1199830hDe;
        if (list != null) {
            Intrinsics.checkNotNull(c1199830hDe);
            list.add(c1199830hDe);
        }
        PhotoSearchScanDotContainer photoSearchScanDotContainer = this.z;
        if (photoSearchScanDotContainer != null) {
            photoSearchScanDotContainer.setPoints(list);
        }
    }

    public final RectF LJI(C1199830hDe c1199830hDe) {
        RectF rectF = c1199830hDe.LIZIZ;
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        float fWidth = rectF2.width();
        float f = G;
        if (fWidth < f) {
            float fWidth2 = (f - rectF2.width()) / 2;
            float f2 = rectF2.left - fWidth2;
            rectF2.left = f2;
            float f3 = rectF2.right + fWidth2;
            rectF2.right = f3;
            if (f2 <= 0.0f) {
                rectF2.left = 0.0f;
            }
            if (f3 >= getRight() && getRight() != 0) {
                rectF2.right = getRight();
            }
        }
        if (rectF2.height() < f) {
            float fHeight = (f - rectF2.height()) / 2;
            float f4 = rectF2.top - fHeight;
            rectF2.top = f4;
            float f5 = rectF2.bottom + fHeight;
            rectF2.bottom = f5;
            if (f4 <= 0.0f) {
                rectF2.top = 0.0f;
            }
            if (f5 >= getBottom() && getBottom() != 0) {
                rectF2.bottom = getBottom();
            }
        }
        return rectF2;
    }

    public final void LJIIL(Function0<Unit> function0) {
        C1199830hDe c1199830hDe;
        List<C1199830hDe> list = this.B;
        if (list == null || list.get(0) == null) {
            C1199820hDd.LJIIL = System.currentTimeMillis();
            if (function0 != null) {
                function0.invoke();
            }
        }
        List<C1199830hDe> list2 = this.B;
        if (list2 != null && (c1199830hDe = (C1199830hDe) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
            ScrollableCropWindowView scrollableCropWindowView = (ScrollableCropWindowView) this;
            LIZIZ(LJFF(c1199830hDe), LJI(c1199830hDe), new AUListenerS211S0100000_26(scrollableCropWindowView, 35), new AUListenerS211S0100000_26(scrollableCropWindowView, 34), function0, Boolean.TRUE);
        }
    }

    public final void setCurrentPoint(int i) {
        this.s = true;
        List<C1199830hDe> list = this.B;
        if (list != null && !list.isEmpty()) {
            List<C1199830hDe> list2 = this.B;
            Intrinsics.checkNotNull(list2);
            for (C1199830hDe c1199830hDe : list2) {
                int i2 = c1199830hDe.LIZ;
                if (i2 == i && i == 0) {
                    RectF rectF = c1199830hDe.LIZIZ;
                    if (rectF.left >= 0.0f && rectF.top >= 0.0f && rectF.right >= 0.0f && rectF.bottom >= 0.0f) {
                        LJIIJJI();
                        setCurrentRect(LJI(c1199830hDe));
                        invalidate();
                    }
                }
                if (i2 == i && c1199830hDe.LIZLLL) {
                    LJIIJJI();
                    setCurrentRect(LJI(c1199830hDe));
                    c1199830hDe.LIZLLL = false;
                    invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 1137
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.crop.CropCoverWindow.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropCoverWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, X.0hDe, java.lang.Object] */
    public final void LJIIJ(final C1199830hDe c1199830hDe, boolean z) {
        setCurrentRect(c1199830hDe.LIZIZ);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = this.y;
        objectRef.element = r0;
        if (Intrinsics.areEqual(c1199830hDe, (Object) r0)) {
            objectRef.element = null;
        }
        RectF rectFLJFF = LJFF(c1199830hDe);
        this.y = c1199830hDe;
        RectF rectFLJI = LJI(c1199830hDe);
        if (objectRef.element != 0) {
            InterfaceC1199900hDl interfaceC1199900hDl = this.F;
            if (interfaceC1199900hDl != null && !z) {
                interfaceC1199900hDl.LIZ(rectFLJI, c1199830hDe);
            }
            final RectF rectFLJFF2 = LJFF((C1199830hDe) objectRef.element);
            final RectF rectFLJI2 = LJI((C1199830hDe) objectRef.element);
            LIZIZ(rectFLJFF, rectFLJI, new AUListenerS211S0100000_26(this, 31), new ValueAnimator.AnimatorUpdateListener() { // from class: X.0hDm
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    CropCoverWindow cropCoverWindow = this.a;
                    if (cropCoverWindow.v == null) {
                        cropCoverWindow.v = new RectF();
                    }
                    RectF rectF = this.a.v;
                    Intrinsics.checkNotNull(rectF);
                    rectF.left = rectFLJI2.left + (it.getAnimatedFraction() * (rectFLJFF2.left - rectFLJI2.left));
                    RectF rectF2 = this.a.v;
                    Intrinsics.checkNotNull(rectF2);
                    rectF2.top = rectFLJI2.top + (it.getAnimatedFraction() * (rectFLJFF2.top - rectFLJI2.top));
                    RectF rectF3 = this.a.v;
                    Intrinsics.checkNotNull(rectF3);
                    rectF3.right = rectFLJI2.right + (it.getAnimatedFraction() * (rectFLJFF2.right - rectFLJI2.right));
                    RectF rectF4 = this.a.v;
                    Intrinsics.checkNotNull(rectF4);
                    rectF4.bottom = rectFLJI2.bottom + (it.getAnimatedFraction() * (rectFLJFF2.bottom - rectFLJI2.bottom));
                    CropCoverWindow cropCoverWindow2 = this.a;
                    float f = 2;
                    float strokeWidth = cropCoverWindow2.k + (cropCoverWindow2.a.getStrokeWidth() / f);
                    RectF rectF5 = this.a.v;
                    Intrinsics.checkNotNull(rectF5);
                    float f2 = rectF5.right;
                    RectF rectF6 = this.a.v;
                    Intrinsics.checkNotNull(rectF6);
                    float f3 = strokeWidth * f;
                    if (f2 - rectF6.left <= f3) {
                        this.a.e.setColor(C1199970hDs.LIZLLL);
                    }
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.RectF");
                    float f4 = ((RectF) animatedValue).right;
                    Object animatedValue2 = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type android.graphics.RectF");
                    if (f4 - ((RectF) animatedValue2).left >= f3) {
                        c1199830hDe.LIZLLL = false;
                    }
                }
            }, new ALambdaS551S0200000_26(objectRef, (Ref.ObjectRef<C1199830hDe>) this, (CropCoverWindow) 63), Boolean.FALSE);
            return;
        }
        LIZIZ(getCurrentRect(), rectFLJI, new AUListenerS211S0100000_26(this, 33), new AUListenerS211S0100000_26(this, 32), null, Boolean.FALSE);
    }

    public final void LJII(Canvas canvas, RectF rectF) {
        LJIILJJIL(rectF);
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        float f5 = K;
        Canvas canvas2 = canvas;
        canvas2.drawRoundRect(rectF, f5, f5, this.b);
        if (this.h) {
            this.E.set(f, f2, f3, (f4 - (2.0f * f5)) - this.n);
            canvas2.drawRoundRect(this.E, f5, f5, this.c);
        }
        RectF rectF2 = this.E;
        float f6 = this.n;
        rectF2.set(f + f6, f2 + f6, f3 - f6, f4 - f6);
        RectF rectF3 = this.E;
        float f7 = L;
        canvas2.drawRoundRect(rectF3, f7, f7, this.d);
        float f8 = I;
        float f9 = f + f8;
        float f10 = f3 - f8;
        float fWidth = rectF.width();
        float f11 = G;
        if (fWidth < f11) {
            float fCenterX = rectF.centerX();
            float f12 = f12159J;
            f9 = fCenterX - (f12 / 2);
            f10 = f12 + f9;
        }
        float f13 = f2 + f8;
        float f14 = f4 - f8;
        if (rectF.height() < f11) {
            float fCenterY = rectF.centerY();
            float f15 = f12159J;
            f13 = fCenterY - (f15 / 2);
            f14 = f15 + f13;
        }
        Animator animator = this.q;
        if (animator != null && animator.isRunning()) {
            float f16 = 2;
            if (rectF.width() < this.l * f16 || rectF.height() < this.l * f16) {
                return;
            }
        }
        if (f10 > f9) {
            float f17 = this.n;
            canvas2.drawRect(f9, ((f17 / 2) + f2) - 1.0f, f10, f17 + f2 + 1.0f, this.d);
            float f18 = this.n;
            canvas2.drawRect(f9, (f4 - f18) - 1.0f, f10, (f4 - (f18 / 2)) + 1.0f, this.d);
        }
        if (f14 > f13) {
            float f19 = this.n;
            canvas2.drawRect(((f19 / 2) + f) - 1.0f, f13, f19 + f + 1.0f, f14, this.d);
            float f20 = this.n;
            canvas2.drawRect((f3 - f20) - 1.0f, f13, (f3 - (f20 / 2)) + 1.0f, f14, this.d);
        }
        if (f10 > f9) {
            float f21 = f9;
            float f22 = f10;
            canvas2.drawRect(f21, f2 - 1.0f, f22, f2 + (this.n / 2) + 1.0f, this.e);
            canvas2 = canvas2;
            canvas2.drawRect(f21, (f4 - (this.n / 2)) - 1.0f, f22, f4 + 1.0f, this.e);
        }
        if (f14 > f13) {
            Canvas canvas3 = canvas2;
            canvas3.drawRect(f - 1.0f, f13, f + (this.n / 2) + 1.0f, f14, this.e);
            canvas3.drawRect((f3 - (this.n / 2)) - 1.0f, f13, f3 + 1.0f, f14, this.e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropCoverWindow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = C1199970hDs.LIZ;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setAlpha(51);
        this.a = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(C1199970hDs.LIZIZ);
        this.b = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(C1199970hDs.LIZJ);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.c = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.d = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(Paint.Style.FILL);
        paint5.setColor(C1199970hDs.LIZLLL);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.e = paint5;
        C1199930hDo c1199930hDo = new C1199930hDo();
        this.f = c1199930hDo;
        this.g = new C1199940hDp(c1199930hDo);
        this.i = UnitUtils.dp2px(20.0d);
        this.j = UnitUtils.dp2px(3.0d);
        this.k = UnitUtils.dp2px(8.0d);
        this.l = UnitUtils.dp2px(12.0d);
        this.f12160m = UnitUtils.dp2px(5.0d);
        this.n = UnitUtils.dp2px(5.0d);
        this.o = new PointF();
        this.s = true;
        this.w = new RectF();
        this.x = new RectF();
        this.C = true;
        Paint paint6 = new Paint();
        paint6.setFilterBitmap(true);
        setLayerType(1, paint6);
        this.E = new RectF();
    }

    public final void LIZIZ(RectF rectF, RectF rectF2, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener2, final Function0<Unit> function0, final Boolean bool) {
        final RectF rectF3 = new RectF();
        Animator animator = this.q;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.r;
        if (animator2 != null) {
            animator2.cancel();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator() { // from class: X.0WMn
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f, Object obj, Object obj2) {
                RectF rectF4 = (RectF) obj;
                RectF rectF5 = (RectF) obj2;
                RectF rectF6 = rectF3;
                float f2 = rectF4.left;
                rectF6.left = f2 + ((rectF5.left - f2) * f);
                float f3 = rectF4.right;
                rectF6.right = f3 + ((rectF5.right - f3) * f);
                float f4 = rectF4.top;
                rectF6.top = f4 + ((rectF5.top - f4) * f);
                float f5 = rectF4.bottom;
                rectF6.bottom = f5 + (f * (rectF5.bottom - f5));
                return rectF6;
            }
        }, rectF, rectF2);
        valueAnimatorOfObject.setInterpolator(new InterpolatorC1383470lzq() { // from class: X.0lzx
            {
                PointF pointF = this.LIZIZ;
                pointF.x = 0.0f;
                pointF.y = 0.0f;
                PointF pointF2 = this.LIZJ;
                pointF2.x = 0.2f;
                pointF2.y = 1.0f;
            }
        });
        valueAnimatorOfObject.addUpdateListener(animatorUpdateListener);
        valueAnimatorOfObject.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0hDn
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.f12161t = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Function0<Unit> function02;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                if (Intrinsics.areEqual(bool, Boolean.FALSE) && (function02 = function0) != null) {
                    function02.invoke();
                }
                this.a.f12161t = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (this.a.f12161t) {
                    C1199820hDd.LJIIL = System.currentTimeMillis();
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
                this.a.f12161t = false;
            }
        });
        this.q = valueAnimatorOfObject;
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new TypeEvaluator() { // from class: X.0WMo
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f, Object obj, Object obj2) {
                RectF rectF4 = (RectF) obj;
                RectF rectF5 = (RectF) obj2;
                RectF rectF6 = rectF3;
                float f2 = rectF4.left;
                rectF6.left = f2 + ((rectF5.left - f2) * f);
                float f3 = rectF4.right;
                rectF6.right = f3 + ((rectF5.right - f3) * f);
                float f4 = rectF4.top;
                rectF6.top = f4 + ((rectF5.top - f4) * f);
                float f5 = rectF4.bottom;
                rectF6.bottom = f5 + (f * (rectF5.bottom - f5));
                return rectF6;
            }
        }, rectF, rectF2);
        valueAnimatorOfObject2.setInterpolator(new InterpolatorC1383470lzq() { // from class: X.0lzx
            {
                PointF pointF = this.LIZIZ;
                pointF.x = 0.0f;
                pointF.y = 0.0f;
                PointF pointF2 = this.LIZJ;
                pointF2.x = 0.2f;
                pointF2.y = 1.0f;
            }
        });
        valueAnimatorOfObject2.addUpdateListener(animatorUpdateListener2);
        valueAnimatorOfObject2.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject2, new AnimatorListenerAdapter() { // from class: X.0hDq
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.e.setColor(C1199970hDs.LIZLLL);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.e.setColor(C1199970hDs.LIZLLL);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.e.setColor(C1199970hDs.LJ);
            }
        });
        this.r = valueAnimatorOfObject2;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C1199820hDd.LJIIJJI = System.currentTimeMillis();
        }
        Animator animator3 = this.q;
        if (animator3 != null) {
            animator3.start();
        }
        Animator animator4 = this.r;
        if (animator4 != null) {
            animator4.start();
        }
    }
}
