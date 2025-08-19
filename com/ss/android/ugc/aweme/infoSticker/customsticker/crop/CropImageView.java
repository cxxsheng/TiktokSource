package com.ss.android.ugc.aweme.infoSticker.customsticker.crop;

import X.AnimationAnimationListenerC2183441AQp;
import X.C0XNL;
import X.C1776250wDM;
import X.C1899160zPb;
import X.C1G59;
import X.C2183351AQg;
import X.C2183361AQh;
import X.C2183411AQm;
import X.InterfaceC2183321AQd;
import X.InterfaceC2183391AQk;
import X.InterfaceC2183401AQl;
import X.InterfaceC2183431AQo;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropImageView;
import com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropOverlayView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CropImageView extends FrameLayout implements InterfaceC2183431AQo {
    public float A;
    public float B;
    public boolean C;
    public String a;
    public String b;
    public boolean c;
    public boolean d;
    public InterfaceC2183321AQd e;
    public List<C2183351AQg> f;
    public List<C2183351AQg> g;
    public final PointF h;
    public float i;
    public PointF j;
    public final ImageView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final CropOverlayView f10914m;
    public final Matrix n;
    public final Matrix o;
    public final float[] p;
    public final float[] q;
    public AnimationAnimationListenerC2183441AQp r;
    public ValueAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f10915t;
    public int u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public float z;

    public final void setOnSetCropOverlayMovedListener(InterfaceC2183391AQk interfaceC2183391AQk) {
    }

    public final void setOnSetCropOverlayReleasedListener(InterfaceC2183401AQl interfaceC2183401AQl) {
    }

    public final boolean LJIIZILJ() {
        if (this.f.size() <= 1) {
            return true;
        }
        return false;
    }

    public final RectF getCropWindowRect() {
        CropOverlayView cropOverlayView = this.f10914m;
        if (cropOverlayView != null) {
            return cropOverlayView.getCropWindowRect();
        }
        return null;
    }

    @Override // X.InterfaceC2183431AQo
    public final void LJFF() {
        LJIJI();
        InterfaceC2183321AQd interfaceC2183321AQd = this.e;
        if (interfaceC2183321AQd != null) {
            interfaceC2183321AQd.LIZLLL(true);
        }
        InterfaceC2183321AQd interfaceC2183321AQd2 = this.e;
        if (interfaceC2183321AQd2 != null) {
            interfaceC2183321AQd2.LIZIZ();
        }
    }

    public final boolean LJIILLIIL() {
        AnimationAnimationListenerC2183441AQp animationAnimationListenerC2183441AQp;
        AnimationAnimationListenerC2183441AQp animationAnimationListenerC2183441AQp2 = this.r;
        if ((animationAnimationListenerC2183441AQp2 != null && animationAnimationListenerC2183441AQp2.hasStarted() && (animationAnimationListenerC2183441AQp = this.r) != null && !animationAnimationListenerC2183441AQp.hasEnded()) || this.s != null) {
            return true;
        }
        return false;
    }

    public final Rect getCropRect() {
        Bitmap bitmap = this.f10915t;
        if (bitmap == null) {
            return null;
        }
        return C1899160zPb.LJ(bitmap.getWidth(), getCropPoints(), bitmap.getHeight());
    }

    public final Rect getWholeImageRect() {
        Bitmap bitmap = this.f10915t;
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
    }

    private final Pair<RectF, RectF> getImageAndCropRect() {
        if (this.f10915t == null) {
            return null;
        }
        Bitmap bitmap = this.f10915t;
        Intrinsics.checkNotNull(bitmap);
        float width = bitmap.getWidth();
        Intrinsics.checkNotNull(this.f10915t);
        RectF rectF = new RectF(0.0f, 0.0f, width, r0.getHeight());
        this.n.mapRect(rectF);
        RectF cropWindowRect = getCropWindowRect();
        if (cropWindowRect == null) {
            return null;
        }
        return new Pair<>(rectF, cropWindowRect);
    }

    @Override // X.InterfaceC2183431AQo
    public final boolean LIZIZ() {
        this.c = false;
        boolean zLJIIJJI = LJIIJJI();
        boolean zLJIIJ = LJIIJ();
        boolean zLJIIJJI2 = LJIIJJI();
        boolean zLJIIJ2 = LJIIJ();
        boolean zLJIIJJI3 = LJIIJJI();
        boolean zLJIIJ3 = LJIIJ();
        if (!zLJIIJJI && !zLJIIJ && !zLJIIJJI2 && !zLJIIJ2 && !zLJIIJJI3 && !zLJIIJ3) {
            return false;
        }
        return true;
    }

    public final void LJIJI() {
        float[] fArr = new float[8];
        Matrix matrix = new Matrix();
        RectF rectF = new RectF();
        System.arraycopy(this.p, 0, fArr, 0, 8);
        matrix.set(this.n);
        CropOverlayView cropOverlayView = this.f10914m;
        Intrinsics.checkNotNull(cropOverlayView);
        rectF.set(cropOverlayView.getCropWindowRect());
        this.f.add(new C2183351AQg(fArr, matrix, rectF, this.z, this.v, this.w, this.u));
    }

    public final boolean LJIIJ() {
        boolean z;
        Object first = new RectF();
        Object second = new RectF();
        Pair<RectF, RectF> imageAndCropRect = getImageAndCropRect();
        if (imageAndCropRect != null) {
            first = imageAndCropRect.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            second = imageAndCropRect.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
        }
        RectF rectF = (RectF) first;
        float f = rectF.left;
        RectF rectF2 = (RectF) second;
        float f2 = rectF2.left;
        if (f > f2) {
            LJIILJJIL(f2 - f, 0.0f);
            z = true;
        } else {
            z = false;
        }
        float f3 = rectF.top;
        float f4 = rectF2.top;
        if (f3 > f4) {
            LJIILJJIL(0.0f, f4 - f3);
            z = true;
        }
        float f5 = rectF.right;
        float f6 = rectF2.right;
        if (f5 < f6) {
            LJIILJJIL(f6 - f5, 0.0f);
            z = true;
        }
        float f7 = rectF.bottom;
        float f8 = rectF2.bottom;
        if (f7 < f8) {
            LJIILJJIL(0.0f, f8 - f7);
            return true;
        }
        return z;
    }

    public final boolean LJIIJJI() {
        boolean z;
        Object first = new RectF();
        Object second = new RectF();
        Pair<RectF, RectF> imageAndCropRect = getImageAndCropRect();
        if (imageAndCropRect != null) {
            first = imageAndCropRect.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            second = imageAndCropRect.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
        }
        RectF rectF = (RectF) first;
        RectF rectF2 = (RectF) second;
        if (rectF.left >= rectF2.left && rectF.right <= rectF2.right) {
            LJIILL(rectF2.width() / rectF.width());
            z = true;
        } else {
            z = false;
        }
        Pair<RectF, RectF> imageAndCropRect2 = getImageAndCropRect();
        if (imageAndCropRect2 != null) {
            first = imageAndCropRect2.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            second = imageAndCropRect2.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
        }
        RectF rectF3 = (RectF) first;
        RectF rectF4 = (RectF) second;
        if (rectF3.top >= rectF4.top && rectF3.bottom <= rectF4.bottom) {
            LJIILL(rectF4.height() / rectF3.height());
            return true;
        }
        return z;
    }

    public final void LJIIL() {
        int i;
        this.r = null;
        this.s = null;
        this.f10915t = null;
        this.u = 0;
        this.v = false;
        this.w = false;
        this.z = 1.0f;
        this.A = 0.0f;
        this.B = 0.0f;
        this.n.reset();
        this.k.setImageBitmap(null);
        CropOverlayView cropOverlayView = this.f10914m;
        if (cropOverlayView != null) {
            Intrinsics.checkNotNull(cropOverlayView);
            if (this.f10915t != null) {
                i = 0;
            } else {
                i = 4;
            }
            cropOverlayView.setVisibility(i);
        }
        this.f = new ArrayList();
        this.g = new ArrayList();
        InterfaceC2183321AQd interfaceC2183321AQd = this.e;
        if (interfaceC2183321AQd != null) {
            interfaceC2183321AQd.LIZLLL(false);
        }
        InterfaceC2183321AQd interfaceC2183321AQd2 = this.e;
        if (interfaceC2183321AQd2 != null) {
            interfaceC2183321AQd2.LJ(false);
        }
    }

    public final void LJIJ() {
        float[] fArr = this.p;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        Intrinsics.checkNotNull(this.f10915t);
        fArr[2] = r0.getWidth();
        float[] fArr2 = this.p;
        fArr2[3] = 0.0f;
        Intrinsics.checkNotNull(this.f10915t);
        fArr2[4] = r0.getWidth();
        float[] fArr3 = this.p;
        Intrinsics.checkNotNull(this.f10915t);
        fArr3[5] = r0.getHeight();
        float[] fArr4 = this.p;
        fArr4[6] = 0.0f;
        Intrinsics.checkNotNull(this.f10915t);
        fArr4[7] = r0.getHeight();
        this.n.mapPoints(this.p);
        float[] fArr5 = this.q;
        fArr5[0] = 0.0f;
        fArr5[1] = 0.0f;
        fArr5[2] = 100.0f;
        fArr5[3] = 0.0f;
        fArr5[4] = 100.0f;
        fArr5[5] = 100.0f;
        fArr5[6] = 0.0f;
        fArr5[7] = 100.0f;
        this.n.mapPoints(fArr5);
    }

    public final float[] getCropPoints() {
        CropOverlayView cropOverlayView = this.f10914m;
        Intrinsics.checkNotNull(cropOverlayView);
        RectF cropWindowRect = cropOverlayView.getCropWindowRect();
        float f = cropWindowRect.left;
        int i = 0;
        float f2 = cropWindowRect.top;
        float f3 = cropWindowRect.right;
        float f4 = cropWindowRect.bottom;
        float[] fArr = {f, f2, f3, f2, f3, f4, f, f4};
        this.n.invert(this.o);
        this.o.mapPoints(fArr);
        float[] fArr2 = new float[8];
        do {
            fArr2[i] = fArr[i];
            i++;
        } while (i < 8);
        return fArr2;
    }

    public final Bitmap getCroppedImage() {
        Bitmap bitmap = this.f10915t;
        if (bitmap != null) {
            try {
                Rect rect = C1899160zPb.LIZ;
                float[] points = getCropPoints();
                int i = this.u;
                boolean z = this.v;
                boolean z2 = this.w;
                Intrinsics.checkNotNullParameter(points, "points");
                int i2 = 1;
                do {
                    try {
                        Intrinsics.checkNotNull(bitmap);
                        return C1899160zPb.LIZ(bitmap, points, i, 1 / i2, z, z2);
                    } catch (OutOfMemoryError e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cus3.cro2.bit5", "cropBitmapObjectHandleOOM", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                        i2 *= 2;
                    }
                } while (i2 <= 8);
                throw e;
            } catch (OutOfMemoryError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inf2.cus3.cro2.cro17", "gcro5im", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CropImageView.kt#getCroppedImage failed. Msg:");
                sb.append(e2.getMessage());
                C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
                return null;
            }
        }
        return null;
    }

    public final void setChangingImage(boolean z) {
        this.c = z;
    }

    public final void setOnUIChangeListener(InterfaceC2183321AQd interfaceC2183321AQd) {
        this.e = interfaceC2183321AQd;
    }

    @Override // X.InterfaceC2183431AQo
    public final void LIZ(boolean z) {
        InterfaceC2183321AQd interfaceC2183321AQd = this.e;
        if (interfaceC2183321AQd != null) {
            interfaceC2183321AQd.LIZ(z);
        }
    }

    @Override // X.InterfaceC2183431AQo
    public final void LIZLLL(boolean z) {
        InterfaceC2183321AQd interfaceC2183321AQd = this.e;
        if (interfaceC2183321AQd != null) {
            interfaceC2183321AQd.LIZJ(z);
        }
    }

    public final void setCropRect(Rect rect) {
        CropOverlayView cropOverlayView = this.f10914m;
        Intrinsics.checkNotNull(cropOverlayView);
        cropOverlayView.setInitialCropWindowRect(rect);
    }

    public static PointF LJIJJ(MotionEvent motionEvent) {
        float f = 2;
        return new PointF((motionEvent.getX(1) + motionEvent.getX(0)) / f, (motionEvent.getY(1) + motionEvent.getY(0)) / f);
    }

    @Override // X.InterfaceC2183431AQo
    public final void LJII(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        float x = event.getX(1) - event.getX(0);
        float y = event.getY(1) - event.getY(0);
        this.i = (x * x) + (y * y);
        this.j = LJIJJ(event);
    }

    public final void LJIILL(float f) {
        Matrix matrix = this.n;
        Rect rect = C1899160zPb.LIZ;
        matrix.postScale(f, f, C1899160zPb.LIZJ(this.p), C1899160zPb.LIZLLL(this.p));
        this.k.setImageMatrix(this.n);
        LJIJ();
        LJIJJLI(false);
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cus3.cro2.cro17", "com_ss_android_ugc_aweme_infoSticker_customsticker_crop_CropImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setBitmap(Bitmap bitmap) {
        LJIIL();
        this.f10915t = bitmap;
        this.k.setImageBitmap(bitmap);
        int i = 0;
        LJIIIZ(this.l.getWidth(), this.l.getHeight(), false, true);
        CropOverlayView cropOverlayView = this.f10914m;
        if (cropOverlayView != null) {
            Intrinsics.checkNotNull(cropOverlayView);
            if (cropOverlayView.y) {
                cropOverlayView.setCropWindowRect(C1899160zPb.LIZIZ);
                cropOverlayView.LIZLLL();
                cropOverlayView.invalidate();
            }
            CropOverlayView cropOverlayView2 = this.f10914m;
            if (cropOverlayView2 != null) {
                Intrinsics.checkNotNull(cropOverlayView2);
                if (this.f10915t == null) {
                    i = 4;
                }
                cropOverlayView2.setVisibility(i);
            }
        }
    }

    @Override // X.InterfaceC2183431AQo
    public final void LJI(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.d = true;
        float x = event.getX(1) - event.getX(0);
        float y = event.getY(1) - event.getY(0);
        float f = (x * x) + (y * y);
        float f2 = f / this.i;
        Matrix matrix = this.n;
        PointF pointF = this.j;
        matrix.postScale(f2, f2, pointF.x, pointF.y);
        this.i = f;
        this.j = LJIJJ(event);
        this.k.setImageMatrix(this.n);
        LJIJ();
        LJIJJLI(false);
        this.c = true;
        invalidate();
    }

    public final void LJIJJLI(boolean z) {
        float[] fArr;
        if (this.f10915t != null && !z) {
            Rect rect = C1899160zPb.LIZ;
            float[] points = this.q;
            Intrinsics.checkNotNullParameter(points, "points");
            float fLJI = 100.0f / (C1899160zPb.LJI(points) - C1899160zPb.LJFF(points));
            float[] points2 = this.q;
            Intrinsics.checkNotNullParameter(points2, "points");
            float fLIZIZ = 100.0f / (C1899160zPb.LIZIZ(points2) - C1899160zPb.LJII(points2));
            CropOverlayView cropOverlayView = this.f10914m;
            Intrinsics.checkNotNull(cropOverlayView);
            float width = getWidth();
            float height = getHeight();
            C2183411AQm c2183411AQm = cropOverlayView.h;
            c2183411AQm.LJFF = width;
            c2183411AQm.LJI = height;
            c2183411AQm.LJIIJJI = fLJI;
            c2183411AQm.LJIIL = fLIZIZ;
        }
        CropOverlayView cropOverlayView2 = this.f10914m;
        Intrinsics.checkNotNull(cropOverlayView2);
        if (z) {
            fArr = null;
        } else {
            fArr = this.p;
        }
        cropOverlayView2.LJ(getWidth(), fArr, getHeight());
    }

    public final void setImageBitmap(Bitmap bitmap) {
        int height;
        int width;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        CropOverlayView cropOverlayView = this.f10914m;
        Intrinsics.checkNotNull(cropOverlayView);
        cropOverlayView.setInitialCropWindowRect(null);
        setBitmap(bitmap);
        float width2 = bitmap.getWidth() / bitmap.getHeight();
        if (width2 > getWidth() / getHeight()) {
            width = getWidth();
            height = (int) (width / width2);
        } else {
            height = getHeight();
            width = (int) (height * width2);
        }
        this.z = Math.min(this.l.getWidth() / (width / this.z), this.l.getHeight() / (height / this.z));
        LJIIIZ(getWidth(), getHeight(), false, false);
    }

    @Override // X.InterfaceC2183431AQo
    public final void LJ(boolean z, boolean z2) {
        LJIILIIL(z, true, z2);
    }

    @Override // X.InterfaceC2183431AQo
    public final void LJIIIIZZ(float f, float f2) {
        this.h.set(f, f2);
    }

    public final void LJIILJJIL(float f, float f2) {
        this.n.postTranslate(f, f2);
        this.k.setImageMatrix(this.n);
        LJIJ();
        LJIJJLI(false);
        invalidate();
    }

    @Override // X.InterfaceC2183431AQo
    public final void LIZJ(float f, float f2) {
        Matrix matrix = this.n;
        PointF pointF = this.h;
        matrix.postTranslate(f - pointF.x, f2 - pointF.y);
        this.h.set(f, f2);
        this.k.setImageMatrix(this.n);
        LJIJ();
        LJIJJLI(false);
        this.c = true;
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        double width;
        double height;
        int width2;
        int height2;
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        Bitmap bitmap = this.f10915t;
        if (bitmap != null) {
            if (size2 == 0) {
                size2 = bitmap.getHeight();
            }
            if (size < bitmap.getWidth()) {
                width = size / bitmap.getWidth();
            } else {
                width = Double.POSITIVE_INFINITY;
            }
            if (size2 < bitmap.getHeight()) {
                height = size2 / bitmap.getHeight();
            } else {
                height = Double.POSITIVE_INFINITY;
            }
            if (width == Double.POSITIVE_INFINITY && height == Double.POSITIVE_INFINITY) {
                width2 = bitmap.getWidth();
                height2 = bitmap.getHeight();
            } else if (width <= height) {
                height2 = (int) (bitmap.getHeight() * width);
                width2 = size;
            } else {
                width2 = (int) (bitmap.getWidth() * height);
                height2 = size2;
            }
            if (mode != Integer.MIN_VALUE) {
                if (mode != 1073741824) {
                    size = width2;
                }
            } else {
                size = Math.min(width2, size);
            }
            if (mode2 != Integer.MIN_VALUE) {
                if (mode2 != 1073741824) {
                    size2 = height2;
                }
            } else {
                size2 = Math.min(height2, size2);
            }
            this.x = size;
            this.y = size2;
            setMeasuredDimension(size, size2);
            return;
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropImageView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new PointF();
        this.j = new PointF();
        this.n = new Matrix();
        this.o = new Matrix();
        this.p = new float[8];
        this.q = new float[8];
        this.z = 1.0f;
        C2183361AQh c2183361AQh = new C2183361AQh();
        if (c2183361AQh.LIZIZ >= 0.0f) {
            float f = c2183361AQh.LIZJ;
            if (f >= 0.0f && f < 0.5d) {
                if (c2183361AQh.LIZLLL >= 0.0f) {
                    if (c2183361AQh.LJFF >= 0.0f) {
                        if (c2183361AQh.LJIIIZ >= 0.0f) {
                            if (c2183361AQh.LJIILIIL >= 0) {
                                int i = c2183361AQh.LJIILJJIL;
                                if (i >= 0) {
                                    int i2 = c2183361AQh.LJIILL;
                                    if (i2 >= 0) {
                                        if (c2183361AQh.LJIILLIIL >= i) {
                                            if (c2183361AQh.LJIIZILJ >= i2) {
                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2dcb, this, true);
                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ffn);
                                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                                ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                                this.k = imageView;
                                                imageView.setScaleType(ImageView.ScaleType.MATRIX);
                                                CropOverlayView cropOverlayView = (CropOverlayView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ffq);
                                                this.f10914m = cropOverlayView;
                                                Intrinsics.checkNotNull(cropOverlayView);
                                                cropOverlayView.setCropWindowChangeListener(this);
                                                Intrinsics.checkNotNull(cropOverlayView);
                                                cropOverlayView.setInitialAttributeValues(c2183361AQh);
                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ffo);
                                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                                this.l = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                                return;
                                            }
                                            "Cannot set max crop result height to smaller value than min crop result height".toString();
                                            throw new IllegalArgumentException("Cannot set max crop result height to smaller value than min crop result height");
                                        }
                                        "Cannot set max crop result width to smaller value than min crop result width".toString();
                                        throw new IllegalArgumentException("Cannot set max crop result width to smaller value than min crop result width");
                                    }
                                    "Cannot set min crop result height value to a number < 0 ".toString();
                                    throw new IllegalArgumentException("Cannot set min crop result height value to a number < 0 ");
                                }
                                "Cannot set min crop result width value to a number < 0 ".toString();
                                throw new IllegalArgumentException("Cannot set min crop result width value to a number < 0 ");
                            }
                            "Cannot set min crop window height value to a number < 0 ".toString();
                            throw new IllegalArgumentException("Cannot set min crop window height value to a number < 0 ");
                        }
                        "Cannot set guidelines thickness value to a number less than 0.".toString();
                        throw new IllegalArgumentException("Cannot set guidelines thickness value to a number less than 0.");
                    }
                    "Cannot set corner thickness value to a number less than 0.".toString();
                    throw new IllegalArgumentException("Cannot set corner thickness value to a number less than 0.");
                }
                "Cannot set line thickness value to a number less than 0.".toString();
                throw new IllegalArgumentException("Cannot set line thickness value to a number less than 0.");
            }
            "Cannot set initial crop window padding value to a number < 0 or >= 0.5".toString();
            throw new IllegalArgumentException("Cannot set initial crop window padding value to a number < 0 or >= 0.5");
        }
        "Cannot set touch radius value to a number <= 0 ".toString();
        throw new IllegalArgumentException("Cannot set touch radius value to a number <= 0 ");
    }

    public final void LJIILIIL(boolean z, final boolean z2, boolean z3) {
        final int width = getWidth();
        final int height = getHeight();
        if (this.f10915t != null && width > 0 && height > 0) {
            CropOverlayView cropOverlayView = this.f10914m;
            Intrinsics.checkNotNull(cropOverlayView);
            final RectF cropWindowRect = cropOverlayView.getCropWindowRect();
            if (!z && !z3) {
                getHandler().post(new Runnable() { // from class: X.1AQZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        float fMin = Math.min(this.a.l.getWidth() / (cropWindowRect.width() / this.a.z), r1.l.getHeight() / (cropWindowRect.height() / this.a.z));
                        if (fMin > 0.0f) {
                            if (z2) {
                                CropImageView cropImageView = this.a;
                                if (cropImageView.r == null) {
                                    CropImageView cropImageView2 = this.a;
                                    ImageView imageView = cropImageView2.k;
                                    CropOverlayView cropOverlayView2 = cropImageView2.f10914m;
                                    Intrinsics.checkNotNull(cropOverlayView2);
                                    cropImageView.r = new AnimationAnimationListenerC2183441AQp(imageView, cropOverlayView2);
                                }
                                AnimationAnimationListenerC2183441AQp animationAnimationListenerC2183441AQp = this.a.r;
                                Intrinsics.checkNotNull(animationAnimationListenerC2183441AQp);
                                CropImageView cropImageView3 = this.a;
                                float[] fArr = cropImageView3.p;
                                Matrix matrix = cropImageView3.n;
                                CropOverlayView cropOverlayView3 = cropImageView3.f10914m;
                                Intrinsics.checkNotNull(cropOverlayView3);
                                animationAnimationListenerC2183441AQp.LIZIZ(fArr, matrix, cropOverlayView3.getCropWindowRect());
                            }
                            CropImageView cropImageView4 = this.a;
                            cropImageView4.z = fMin;
                            if (cropImageView4.d) {
                                cropImageView4.LJIIIZ(width, height, false, false);
                                CropImageView cropImageView5 = this.a;
                                cropImageView5.z = Math.min(cropImageView5.l.getWidth() / (cropWindowRect.width() / this.a.z), r1.l.getHeight() / (cropWindowRect.height() / this.a.z));
                            }
                            this.a.LJIIIZ(width, height, true, false);
                            this.a.d = false;
                        }
                        this.a.f10914m.LIZJ(true, true);
                    }
                });
                getHandler().postDelayed(new Runnable() { // from class: X.1AQi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(true);
                    }
                }, 200L);
                return;
            }
            if (getHandler() != null) {
                QmiHandler.removeCallbacksAndMessages2(getHandler(), null);
            }
            if (cropWindowRect.left >= 0.0f && cropWindowRect.top >= 0.0f && cropWindowRect.right <= width && cropWindowRect.bottom <= height) {
                return;
            }
            LJIIIZ(width, height, false, false);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        super.onSizeChanged(i, i2, i3, i4);
        if (i3 > 0 && i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.C = z;
    }

    public final void LJIIIZ(float f, float f2, boolean z, boolean z2) {
        float f3;
        float f4;
        if (this.f10915t != null && f > 0.0f && f2 > 0.0f) {
            this.n.invert(this.o);
            CropOverlayView cropOverlayView = this.f10914m;
            Intrinsics.checkNotNull(cropOverlayView);
            RectF cropWindowRect = cropOverlayView.getCropWindowRect();
            this.o.mapRect(cropWindowRect);
            this.n.reset();
            float f5 = 2;
            this.n.postTranslate((f - r4.getWidth()) / f5, (f2 - r4.getHeight()) / f5);
            LJIJ();
            int i = this.u;
            if (i > 0) {
                Matrix matrix = this.n;
                float f6 = i;
                Rect rect = C1899160zPb.LIZ;
                matrix.postRotate(f6, C1899160zPb.LIZJ(this.p), C1899160zPb.LIZLLL(this.p));
                LJIJ();
            }
            Rect rect2 = C1899160zPb.LIZ;
            float[] points = this.p;
            Intrinsics.checkNotNullParameter(points, "points");
            float fLJI = f / (C1899160zPb.LJI(points) - C1899160zPb.LJFF(points));
            float[] points2 = this.p;
            Intrinsics.checkNotNullParameter(points2, "points");
            float fMin = Math.min(fLJI, f2 / (C1899160zPb.LIZIZ(points2) - C1899160zPb.LJII(points2)));
            this.n.postScale(fMin, fMin, C1899160zPb.LIZJ(this.p), C1899160zPb.LIZLLL(this.p));
            LJIJ();
            if (this.v) {
                f3 = -this.z;
            } else {
                f3 = this.z;
            }
            if (this.w) {
                f4 = -this.z;
            } else {
                f4 = this.z;
            }
            this.n.postScale(f3, f4, C1899160zPb.LIZJ(this.p), C1899160zPb.LIZLLL(this.p));
            LJIJ();
            this.n.mapRect(cropWindowRect);
            if (z2) {
                this.A = 0.0f;
                this.B = 0.0f;
            } else {
                this.A = ((-cropWindowRect.left) + ((f - cropWindowRect.width()) / f5)) / f3;
                this.B = ((-cropWindowRect.top) + ((f2 - cropWindowRect.height()) / f5)) / f4;
            }
            this.n.postTranslate(this.A * f3, this.B * f4);
            cropWindowRect.offset(this.A * f3, this.B * f4);
            CropOverlayView cropOverlayView2 = this.f10914m;
            Intrinsics.checkNotNull(cropOverlayView2);
            cropOverlayView2.setCropWindowRect(cropWindowRect);
            LJIJ();
            CropOverlayView cropOverlayView3 = this.f10914m;
            Intrinsics.checkNotNull(cropOverlayView3);
            cropOverlayView3.invalidate();
            if (z) {
                AnimationAnimationListenerC2183441AQp animationAnimationListenerC2183441AQp = this.r;
                Intrinsics.checkNotNull(animationAnimationListenerC2183441AQp);
                float[] fArr = this.p;
                Matrix matrix2 = this.n;
                CropOverlayView cropOverlayView4 = this.f10914m;
                Intrinsics.checkNotNull(cropOverlayView4);
                animationAnimationListenerC2183441AQp.LIZ(fArr, matrix2, cropOverlayView4.getCropWindowRect());
                this.k.startAnimation(this.r);
                if (!z2) {
                    LJIJI();
                    InterfaceC2183321AQd interfaceC2183321AQd = this.e;
                    if (interfaceC2183321AQd != null) {
                        interfaceC2183321AQd.LIZLLL(true);
                    }
                    InterfaceC2183321AQd interfaceC2183321AQd2 = this.e;
                    if (interfaceC2183321AQd2 != null) {
                        interfaceC2183321AQd2.LIZIZ();
                    }
                }
            } else {
                this.k.setImageMatrix(this.n);
            }
            LJIJJLI(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.x > 0 && this.y > 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = this.x;
            layoutParams.height = this.y;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            if (this.f10915t != null) {
                LJIIIZ(i3 - i, i4 - i2, false, true);
                if (this.C) {
                    this.C = false;
                    LJIILIIL(false, false, true);
                }
                LJIJI();
                return;
            }
            LJIJJLI(true);
            return;
        }
        LJIJJLI(true);
    }
}
