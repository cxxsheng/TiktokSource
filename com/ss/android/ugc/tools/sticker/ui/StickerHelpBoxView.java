package com.ss.android.ugc.tools.sticker.ui;

import X.C05BW;
import X.C0S4R;
import X.C0XNL;
import X.C733580SjJ;
import X.C734750SlC;
import X.C737430SpW;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxView", imports = {}))
/* loaded from: classes10.dex */
public final class StickerHelpBoxView extends View {
    public boolean A;
    public boolean B;
    public float C;
    public float D;
    public String E;
    public boolean F;
    public final Rect G;
    public boolean H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f14100J;
    public final Lazy K;
    public final Lazy L;
    public float M;
    public final float N;

    /* renamed from: O, reason: collision with root package name */
    public float f14101O;
    public final Lazy P;
    public final Lazy Q;
    public boolean R;
    public final Rect a;
    public final Rect b;
    public final RectF c;
    public final Rect d;
    public final Rect e;
    public final RectF f;
    public final Rect g;
    public final Rect h;
    public final RectF i;
    public final Rect j;
    public final Rect k;
    public final RectF l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f14102m;
    public final RectF n;
    public final Rect o;
    public final RectF p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14103t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public final float getHelpBoxBtnPadding() {
        return this.M;
    }

    public final float getHelpBoxOutSideDefaultPadding() {
        return this.N;
    }

    public final float getHelpBoxOutSidePadding() {
        return this.f14101O;
    }

    public final String getHint() {
        return this.E;
    }

    public final boolean getHintTextShowInCenter() {
        return this.H;
    }

    public final float getRotate() {
        return this.D;
    }

    public final float getScale() {
        return this.C;
    }

    public final void LIZLLL() {
        setHideDelete(true);
    }

    public final void LJI() {
        setShowHelpBoxRotationBtn(false);
    }

    public final void LJII() {
        setHideMirror(true);
    }

    public final void LJIJJ() {
        setHideMirror(false);
    }

    private final Paint getDebugPaint() {
        return (Paint) this.L.getValue();
    }

    private final Paint getGuideHelpBoxPaint() {
        return (Paint) this.K.getValue();
    }

    private final Paint getHelpBoxPaint() {
        return (Paint) this.f14100J.getValue();
    }

    private final Paint getHintPaint() {
        return (Paint) this.I.getValue();
    }

    private final RectF getSrcViewRect() {
        return (RectF) this.P.getValue();
    }

    private final RectF getTargetDrawRect() {
        return (RectF) this.Q.getValue();
    }

    public final void LJIIL() {
        this.E = "点击调整模板素材";
        setShowGuideHelpBox(true);
    }

    public final void LJIILIIL() {
        setShowGuideHelpBox(false);
        setShowHelpBox(true);
    }

    public final void LJIILJJIL() {
        setShowGuideHelpBox(false);
        setShowHelpBoxWithButton(true);
    }

    public final void LJIILL() {
        setShowGuideHelpBox(false);
        setShowHelpBoxWithButtonV2(true);
    }

    public final void LJIILLIIL() {
        setShowGuideHelpBox(false);
        setShowHelpBoxWithButtonV3(true);
    }

    public final void LJIIZILJ() {
        setShowGuideHelpBox(false);
        setShowHelpBoxWithCopyBtn(true);
    }

    public final void LJIJ() {
        setShowGuideHelpBox(false);
        setShowHelpBoxWithEditBtn(true);
    }

    public final RectF getHelpBoxRectF() {
        return new RectF(getTargetDrawRect());
    }

    public final void LJ() {
        setShowGuideHelpBox(false);
        setShowHelpBox(false);
        setShowHelpBoxWithButton(false);
        setShowHelpBoxWithButtonV2(false);
        setShowHelpBoxWithButtonV3(false);
    }

    public final boolean LJIIIIZZ() {
        if (!this.s && !this.u && !this.v && !this.w && !this.x) {
            return false;
        }
        return true;
    }

    public final Pair<Float, Float> getHelpBoxBtnSize() {
        int i = BaseSticker.H;
        float f = 2;
        return new Pair<>(Float.valueOf(BaseSticker.I + (this.M * f)), Float.valueOf(BaseSticker.I + (this.M * f)));
    }

    public final void LJFF() {
        if (!LJIIIIZZ()) {
            return;
        }
        setShowGuideHelpBox(false);
        setShowHelpBox(false);
        setShowHelpBoxWithButton(false);
        setShowHelpBoxWithButtonV2(false);
        setShowHelpBoxWithButtonV3(false);
        setShowHelpBoxWithReplaceBtn(false);
        setShowHelpBoxWithEditBtn(false);
        invalidate();
    }

    private final void setHideDelete(boolean z) {
        this.r = z;
    }

    private final void setHideMirror(boolean z) {
        this.q = z;
    }

    public final void setHelpBoxBtnPadding(float f) {
        this.M = f;
    }

    public final void setHelpBoxOutSidePadding(float f) {
        this.f14101O = f;
    }

    public final void setHint(String str) {
        this.E = str;
    }

    public final void setHintTextShowInCenter(boolean z) {
        this.H = z;
    }

    private final void setHideReplaceBtn(boolean z) {
        this.y = z;
        invalidate();
    }

    private final void setShowGuideHelpBox(boolean z) {
        this.f14103t = z;
        invalidate();
    }

    private final void setShowHelpBox(boolean z) {
        this.s = z;
        invalidate();
    }

    private final void setShowHelpBoxRotationBtn(boolean z) {
        this.B = z;
        invalidate();
    }

    private final void setShowHelpBoxWithButton(boolean z) {
        this.u = z;
        invalidate();
    }

    private final void setShowHelpBoxWithButtonV2(boolean z) {
        this.v = z;
        invalidate();
    }

    private final void setShowHelpBoxWithButtonV3(boolean z) {
        this.w = z;
        invalidate();
    }

    private final void setShowHelpBoxWithCopyBtn(boolean z) {
        this.A = z;
        invalidate();
    }

    private final void setShowHelpBoxWithEditBtn(boolean z) {
        this.z = z;
        invalidate();
    }

    private final void setShowHelpBoxWithReplaceBtn(boolean z) {
        this.x = z;
        invalidate();
    }

    public final void setGuideHelpBoxVisibility(boolean z) {
        this.R = z;
        invalidate();
    }

    public final void setRotate(float f) {
        this.D = f;
        invalidate();
    }

    public final void LJIJI(boolean z) {
        setShowGuideHelpBox(false);
        setShowHelpBoxWithReplaceBtn(true);
        setHideReplaceBtn(z);
    }

    public final void setScale(float f) {
        this.C = f;
        LJIJJLI(f, getSrcViewRect());
        invalidate();
    }

    public final void LJIL(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        getSrcViewRect().set(rect);
        LJIJJLI(this.C, getSrcViewRect());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.ui.StickerHelpBoxView", "com_ss_android_ugc_tools_sticker_ui_StickerHelpBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Canvas canvas) {
        if (this.q) {
            return;
        }
        canvas.save();
        PointF pointFLJIIJ = LJIIJ(getTargetDrawRect().right, getTargetDrawRect().top, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY());
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.__res_0x7f085c94);
        Intrinsics.checkNotNull(bitmapDecodeResource);
        Bitmap bitmapLJIIIZ = LJIIIZ(bitmapDecodeResource, this.D);
        float f = BaseSticker.I / 2;
        float width = (bitmapLJIIIZ.getWidth() / bitmapDecodeResource.getWidth()) * f;
        Rect rect = this.g;
        float f2 = pointFLJIIJ.x;
        float f3 = pointFLJIIJ.y;
        rect.set((int) (f2 - f), (int) (f3 - f), (int) (f2 + f), (int) (f3 + f));
        Rect rect2 = this.h;
        float f4 = pointFLJIIJ.x;
        float f5 = pointFLJIIJ.y;
        rect2.set((int) (f4 - width), (int) (f5 - width), (int) (f4 + width), (int) (f5 + width));
        canvas.drawBitmap(bitmapLJIIIZ, (Rect) null, this.h, getHelpBoxPaint());
        LJIIJJI(this.g, this.i);
        if (C734750SlC.LIZ) {
            getDebugPaint().setColor(-65536);
            canvas.drawRect(this.i, getDebugPaint());
        }
        canvas.restore();
    }

    public final void LIZIZ(Canvas canvas) {
        canvas.save();
        PointF pointFLJIIJ = LJIIJ(getTargetDrawRect().right, getTargetDrawRect().bottom, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY());
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.__res_0x7f085c96);
        Intrinsics.checkNotNull(bitmapDecodeResource);
        Bitmap bitmapLJIIIZ = LJIIIZ(bitmapDecodeResource, this.D);
        float f = BaseSticker.I / 2;
        float width = (bitmapLJIIIZ.getWidth() / bitmapDecodeResource.getWidth()) * f;
        Rect rect = this.d;
        float f2 = pointFLJIIJ.x;
        float f3 = pointFLJIIJ.y;
        rect.set((int) (f2 - f), (int) (f3 - f), (int) (f2 + f), (int) (f3 + f));
        Rect rect2 = this.e;
        float f4 = pointFLJIIJ.x;
        float f5 = pointFLJIIJ.y;
        rect2.set((int) (f4 - width), (int) (f5 - width), (int) (f4 + width), (int) (f5 + width));
        canvas.drawBitmap(bitmapLJIIIZ, (Rect) null, this.e, getHelpBoxPaint());
        LJIIJJI(this.d, this.f);
        if (C734750SlC.LIZ) {
            getDebugPaint().setColor(-65536);
            canvas.drawRect(this.f, getDebugPaint());
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String str;
        int length;
        Number numberValueOf;
        int length2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (C0S4R.LIZ()) {
            return;
        }
        if (C734750SlC.LIZ) {
            canvas.save();
            canvas.rotate(this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY());
            getDebugPaint().setColor(-65536);
            canvas.drawRect(getSrcViewRect(), getDebugPaint());
            getDebugPaint().setColor(-16776961);
            canvas.drawRect(getTargetDrawRect(), getDebugPaint());
            canvas.restore();
        }
        if (this.f14103t && this.R) {
            canvas.save();
            canvas.rotate(this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY());
            canvas.drawRect(getTargetDrawRect(), getGuideHelpBoxPaint());
            String str2 = this.E;
            if (str2 != null && !TextUtils.isEmpty(str2)) {
                Paint hintPaint = getHintPaint();
                String str3 = this.E;
                if (str3 != null) {
                    length2 = str3.length();
                } else {
                    length2 = 0;
                }
                hintPaint.getTextBounds(str3, 0, length2, this.G);
                String str4 = this.E;
                Intrinsics.checkNotNull(str4);
                canvas.drawText(str4, (((getTargetDrawRect().right - getTargetDrawRect().left) - this.G.width()) / 2) + getTargetDrawRect().left, getTargetDrawRect().bottom + this.G.height() + UIUtils.dip2Px(2.0f), getHintPaint());
            }
            canvas.restore();
            return;
        }
        if (!this.s && !this.u && !this.v && !this.w && !this.x) {
            return;
        }
        if (this.F && (str = this.E) != null && !TextUtils.isEmpty(str)) {
            Paint hintPaint2 = getHintPaint();
            String str5 = this.E;
            if (str5 != null) {
                length = str5.length();
            } else {
                length = 0;
            }
            hintPaint2.getTextBounds(str5, 0, length, this.G);
            if (this.v) {
                numberValueOf = Float.valueOf(UIUtils.dip2Px(10.0f));
            } else {
                numberValueOf = 0;
            }
            if (this.H) {
                String str6 = this.E;
                Intrinsics.checkNotNull(str6);
                canvas.drawText(str6, getTargetDrawRect().left + (((getTargetDrawRect().width() - this.G.width()) - numberValueOf.intValue()) / 2), getTargetDrawRect().bottom + this.G.height() + UIUtils.dip2Px(2.0f), getHintPaint());
            } else {
                String str7 = this.E;
                Intrinsics.checkNotNull(str7);
                canvas.drawText(str7, (getTargetDrawRect().right - this.G.width()) - numberValueOf.intValue(), getTargetDrawRect().bottom + this.G.height() + UIUtils.dip2Px(2.0f), getHintPaint());
            }
        }
        canvas.save();
        canvas.rotate(this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY());
        RectF targetDrawRect = getTargetDrawRect();
        Paint helpBoxPaint = getHelpBoxPaint();
        helpBoxPaint.setStrokeWidth(BaseSticker.f14093J);
        canvas.drawRect(targetDrawRect, helpBoxPaint);
        canvas.restore();
        if (this.u && !this.r) {
            canvas.save();
            PointF pointFLJIIJ = LJIIJ(getTargetDrawRect().left, getTargetDrawRect().top, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY());
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.__res_0x7f085c92);
            Intrinsics.checkNotNull(bitmapDecodeResource);
            Bitmap bitmapLJIIIZ = LJIIIZ(bitmapDecodeResource, this.D);
            float f = BaseSticker.I / 2;
            float width = (bitmapLJIIIZ.getWidth() / bitmapDecodeResource.getWidth()) * f;
            Rect rect = this.a;
            float f2 = pointFLJIIJ.x;
            float f3 = pointFLJIIJ.y;
            rect.set((int) (f2 - f), (int) (f3 - f), (int) (f2 + f), (int) (f3 + f));
            Rect rect2 = this.b;
            float f4 = pointFLJIIJ.x;
            float f5 = pointFLJIIJ.y;
            rect2.set((int) (f4 - width), (int) (f5 - width), (int) (f4 + width), (int) (f5 + width));
            canvas.drawBitmap(bitmapLJIIIZ, (Rect) null, this.b, getHelpBoxPaint());
            LJIIJJI(this.a, this.c);
            if (C734750SlC.LIZ) {
                getDebugPaint().setColor(-65536);
                canvas.drawRect(this.c, getDebugPaint());
            }
            canvas.restore();
        }
        boolean z = true;
        if (this.w) {
            if (this.B) {
                LIZIZ(canvas);
            }
            if (this.z) {
                canvas.save();
                PointF pointFLJIIJ2 = LJIIJ(getTargetDrawRect().right, getTargetDrawRect().top, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY());
                Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.__res_0x7f085c93);
                Intrinsics.checkNotNull(bitmapDecodeResource2);
                Bitmap bitmapLJIIIZ2 = LJIIIZ(bitmapDecodeResource2, this.D);
                float f6 = BaseSticker.I / 2;
                float width2 = (bitmapLJIIIZ2.getWidth() / bitmapDecodeResource2.getWidth()) * f6;
                Rect rect3 = this.j;
                float f7 = pointFLJIIJ2.x;
                float f8 = pointFLJIIJ2.y;
                rect3.set((int) (f7 - f6), (int) (f8 - f6), (int) (f7 + f6), (int) (f8 + f6));
                Rect rect4 = this.k;
                float f9 = pointFLJIIJ2.x;
                float f10 = pointFLJIIJ2.y;
                rect4.set((int) (f9 - width2), (int) (f10 - width2), (int) (f9 + width2), (int) (f10 + width2));
                canvas.drawBitmap(bitmapLJIIIZ2, (Rect) null, this.k, getHelpBoxPaint());
                LJIIJJI(this.j, this.l);
                if (C734750SlC.LIZ) {
                    getDebugPaint().setColor(-65536);
                    canvas.drawRect(this.l, getDebugPaint());
                }
                canvas.restore();
            } else {
                LIZ(canvas);
            }
            if (this.A) {
                canvas.save();
                Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.__res_0x7f085c91);
                double d = BaseSticker.I / 2;
                double width3 = (d / bitmapDecodeResource3.getWidth()) * bitmapDecodeResource3.getHeight();
                int i = 0;
                for (Object obj : CollectionsKt__CollectionsJVMKt.listOf(LJIIJ(getTargetDrawRect().left, getTargetDrawRect().bottom, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY()))) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    PointF pointF = (PointF) obj;
                    if (i != r17.size() - 1) {
                        z = false;
                    }
                    Intrinsics.checkNotNull(bitmapDecodeResource3);
                    Rect rect5 = new Rect();
                    double d2 = pointF.x;
                    double d3 = pointF.y;
                    rect5.set((int) (d2 - d), (int) (d3 - width3), (int) (d2 + d), (int) (d3 + width3));
                    if (!z) {
                        Rect clipBounds = canvas.getClipBounds();
                        Intrinsics.checkNotNullExpressionValue(clipBounds, "getClipBounds(...)");
                        if (rect5.left <= clipBounds.left || rect5.top <= clipBounds.top || rect5.right >= clipBounds.right || rect5.bottom >= clipBounds.bottom) {
                            z = true;
                            i = i2;
                        }
                    }
                    this.o.set(rect5);
                    canvas.drawBitmap(bitmapDecodeResource3, (Rect) null, this.o, getHelpBoxPaint());
                    LJIIJJI(this.o, this.p);
                    if (C734750SlC.LIZ) {
                        getDebugPaint().setColor(-65536);
                        canvas.drawRect(this.p, getDebugPaint());
                    }
                    canvas.restore();
                }
                canvas.restore();
            }
        } else if (this.v) {
            LIZIZ(canvas);
            LIZ(canvas);
        }
        if (this.x && !this.y) {
            canvas.save();
            Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.__res_0x7f085c95);
            float f11 = 2;
            double d4 = (BaseSticker.I / f11) * 1.5d;
            double width4 = (d4 / bitmapDecodeResource4.getWidth()) * bitmapDecodeResource4.getHeight();
            int i3 = 0;
            boolean z2 = true;
            for (Object obj2 : CollectionsKt__CollectionsKt.listOf((Object[]) new PointF[]{LJIIJ(getTargetDrawRect().left, getTargetDrawRect().bottom, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY()), LJIIJ(getTargetDrawRect().left, getTargetDrawRect().top, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY()), LJIIJ(getTargetDrawRect().right, getTargetDrawRect().top, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY()), LJIIJ(getTargetDrawRect().right, getTargetDrawRect().bottom, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY()), LJIIJ(getTargetDrawRect().left, (getTargetDrawRect().height() / f11) + getTargetDrawRect().top, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY()), LJIIJ(getTargetDrawRect().right, (getTargetDrawRect().height() / f11) + getTargetDrawRect().top, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY()), LJIIJ((getTargetDrawRect().width() / f11) + getTargetDrawRect().left, getTargetDrawRect().bottom, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY()), LJIIJ((getTargetDrawRect().width() / f11) + getTargetDrawRect().left, getTargetDrawRect().top, this.D, getTargetDrawRect().centerX(), getTargetDrawRect().centerY()), LJIIJ((float) (canvas.getClipBounds().left + d4), (float) (canvas.getClipBounds().top + width4), 0.0f, getTargetDrawRect().centerX(), getTargetDrawRect().centerY())})) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PointF pointF2 = (PointF) obj2;
                if (i3 != r17.size() - 1) {
                    z2 = false;
                }
                Intrinsics.checkNotNull(bitmapDecodeResource4);
                Rect rect6 = new Rect();
                double d5 = pointF2.x;
                double d6 = pointF2.y;
                rect6.set((int) (d5 - d4), (int) (d6 - width4), (int) (d5 + d4), (int) (d6 + width4));
                if (!z2) {
                    Rect clipBounds2 = canvas.getClipBounds();
                    Intrinsics.checkNotNullExpressionValue(clipBounds2, "getClipBounds(...)");
                    if (rect6.left <= clipBounds2.left || rect6.top <= clipBounds2.top || rect6.right >= clipBounds2.right || rect6.bottom >= clipBounds2.bottom) {
                        z2 = true;
                        i3 = i4;
                    }
                }
                this.f14102m.set(rect6);
                canvas.drawBitmap(bitmapDecodeResource4, (Rect) null, this.f14102m, getHelpBoxPaint());
                LJIIJJI(this.f14102m, this.n);
                if (C734750SlC.LIZ) {
                    getDebugPaint().setColor(-65536);
                    canvas.drawRect(this.n, getDebugPaint());
                }
                canvas.restore();
                return;
            }
            canvas.restore();
        }
    }

    public final void LJIIJJI(Rect rect, RectF rectF) {
        float f = rect.left;
        float f2 = this.M;
        rectF.set(f - f2, rect.top - f2, rect.right + f2, rect.bottom + f2);
    }

    public static Bitmap LJIIIZ(Bitmap source, float f) {
        Intrinsics.checkNotNullParameter(source, "source");
        Matrix matrix = new Matrix();
        matrix.postRotate(f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final void LJIJJLI(float f, RectF rectF) {
        getTargetDrawRect().set(LIZJ(f, rectF, true));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerHelpBoxView, transformRect: ");
        sb.append(getTargetDrawRect());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerHelpBoxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Rect();
        this.b = new Rect();
        this.c = new RectF();
        this.d = new Rect();
        this.e = new Rect();
        this.f = new RectF();
        this.g = new Rect();
        this.h = new Rect();
        this.i = new RectF();
        this.j = new Rect();
        this.k = new Rect();
        this.l = new RectF();
        this.f14102m = new Rect();
        new Rect();
        this.n = new RectF();
        this.o = new Rect();
        new Rect();
        this.p = new RectF();
        this.B = true;
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.C = 1.0f;
        this.F = true;
        this.G = new Rect();
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(427));
        this.f14100J = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 505));
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(951));
        this.L = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(426));
        this.M = C05BW.LIZIZ(context, 2.0f);
        float fLIZIZ = C05BW.LIZIZ(context, 2.0f);
        this.N = fLIZIZ;
        this.f14101O = fLIZIZ;
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(428));
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(429));
        this.R = true;
    }

    public final RectF LIZJ(float f, RectF srcViewRect, boolean z) {
        Intrinsics.checkNotNullParameter(srcViewRect, "srcViewRect");
        RectF rectF = new RectF(srcViewRect);
        C733580SjJ.LIZLLL(f, rectF);
        RectF rectF2 = new RectF();
        rectF2.set(rectF);
        if (z) {
            float f2 = this.f14101O;
            rectF2.inset(-f2, -f2);
        }
        return rectF2;
    }

    public static PointF LJIIJ(float f, float f2, float f3, float f4, float f5) {
        double radians = Math.toRadians(f3);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d = f - f4;
        double d2 = f2 - f5;
        return new PointF((float) (((dCos * d) - (dSin * d2)) + f4), (float) ((dSin * d) + (dCos * d2) + f5));
    }
}
