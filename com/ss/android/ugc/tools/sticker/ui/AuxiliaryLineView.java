package com.ss.android.ugc.tools.sticker.ui;

import X.C0XNL;
import X.C2363431HWw;
import X.C726540SVd;
import X.C734710Sl8;
import X.C734800SlH;
import X.C734830SlK;
import X.C736370Sno;
import X.C737430SpW;
import X.InterfaceC734820SlJ;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes48.dex */
public class AuxiliaryLineView extends View implements InterfaceC734820SlJ {
    public final C736370Sno a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public int e;
    public boolean f;
    public float g;
    public float h;
    public float i;
    public float j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public int f14099m;
    public int n;
    public int o;
    public int p;

    public void LJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIZILJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public void setCoordinateTransformer(C734710Sl8 c734710Sl8) {
    }

    public final float getBottomBorderMargin() {
        return this.j;
    }

    public final int getBottomPaintColor() {
        return this.p;
    }

    public final C736370Sno getConfig() {
        return this.a;
    }

    public final float getLeftBorderMargin() {
        return this.g;
    }

    public final int getLeftPaintColor() {
        return this.f14099m;
    }

    public final float getRightBorderMargin() {
        return this.i;
    }

    public final int getRightPaintColor() {
        return this.o;
    }

    public final float getTopBorderMargin() {
        return this.h;
    }

    public final int getTopPaintColor() {
        return this.n;
    }

    private final Paint getPaint() {
        return (Paint) this.b.getValue();
    }

    private final DashPathEffect getPathEffect() {
        return (DashPathEffect) this.c.getValue();
    }

    private final Vibrator getVibrator() {
        return (Vibrator) this.d.getValue();
    }

    public final RectF getSafeAreaRectF() {
        return (RectF) this.k.getValue();
    }

    public final RectF getTransformedStickerRect() {
        return (RectF) this.l.getValue();
    }

    public final void LJJ() {
        try {
            getVibrator().vibrate(30L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.st.ui.aux", "vib1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void setBottomBorderMargin(float f) {
        this.j = f;
    }

    public final void setBottomPaintColor(int i) {
        this.p = i;
    }

    public final void setLeftBorderMargin(float f) {
        this.g = f;
    }

    public final void setLeftPaintColor(int i) {
        this.f14099m = i;
    }

    public final void setRightBorderMargin(float f) {
        this.i = f;
    }

    public final void setRightPaintColor(int i) {
        this.o = i;
    }

    public final void setTopBorderMargin(float f) {
        this.h = f;
    }

    public final void setTopPaintColor(int i) {
        this.n = i;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public boolean LJIIJJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIILJJIL(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final void LJII(boolean z) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LJ)) {
            i = this.e & (-17);
        } else {
            i = this.e | 16;
        }
        this.e = i;
        postInvalidate();
    }

    public final void LJIIJ(boolean z) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LJFF)) {
            i = this.e & (-33);
        } else {
            i = this.e | 32;
        }
        this.e = i;
        postInvalidate();
    }

    public final void LJIILL(boolean z) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        C2363431HWw c2363431HWw2;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw2 = c736370Sno.LJIILL) != null && c2363431HWw2.LJIIIIZZ)) {
            i = this.e & (-257);
        } else {
            if ((this.e & 256) != 256 || (c736370Sno != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LJIIIIZZ)) {
                LJJ();
            }
            i = this.e | 256;
        }
        this.e = i;
        postInvalidate();
    }

    public final void LJIJI(boolean z) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        C2363431HWw c2363431HWw2;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw2 = c736370Sno.LJIILL) != null && c2363431HWw2.LJIIIZ)) {
            i = this.e & (-513);
        } else {
            if ((this.e & 512) != 512 || (c736370Sno != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LJIIIZ)) {
                LJJ();
            }
            i = this.e | 512;
        }
        this.e = i;
        postInvalidate();
    }

    public final void LJIJJ(boolean z) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        C2363431HWw c2363431HWw2;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw2 = c736370Sno.LJIILL) != null && c2363431HWw2.LJI)) {
            i = this.e & (-65);
        } else {
            if ((this.e & 64) != 64 || (c736370Sno != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LJI)) {
                LJJ();
            }
            i = this.e | 64;
        }
        this.e = i;
        postInvalidate();
    }

    public final void LJIJJLI(boolean z) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        C2363431HWw c2363431HWw2;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw2 = c736370Sno.LJIILL) != null && c2363431HWw2.LJII)) {
            i = this.e & (-129);
        } else {
            if ((this.e & 128) != 128 || (c736370Sno != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LJII)) {
                LJJ();
            }
            i = this.e | 128;
        }
        this.e = i;
        postInvalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.ui.aux", "com_ss_android_ugc_tools_sticker_ui_AuxiliaryLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIIZZ(BaseSticker item) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(item, "item");
        setVisibility(0);
        PointF[] pointFArrLJJJJJ = item.LJJJJJ();
        getTransformedStickerRect().set(C726540SVd.LIZ(pointFArrLJJJJJ));
        getTransformedStickerRect().offset(-getLeft(), -getTop());
        LIZ(item, getTransformedStickerRect());
        PointF pointF = pointFArrLJJJJJ[1];
        float f = pointF.x;
        PointF pointF2 = pointFArrLJJJJJ[0];
        float f2 = f - pointF2.x;
        float f3 = pointF.y - pointF2.y;
        try {
            iRoundToInt = MathKt__MathJVMKt.roundToInt((float) ((Math.atan(f3 / f2) / 3.141592653589793d) * 180));
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.ui.aux", "orot", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            C737430SpW.LIZIZ("[AuxiliaryLineView:onRotation] " + f2 + ", " + f3);
            iRoundToInt = UserPublishActiveness.INVALID_VALUE;
        }
        if (!StickerHelpBoxBtnOpt.LIZ()) {
            float f4 = iRoundToInt;
            if (Math.abs(f4 - 0.0f) < 1.0f) {
                LJIJJ(true);
            } else {
                LJIJJ(false);
            }
            if (Math.abs(Math.abs(iRoundToInt) - 90.0f) < 1.0f) {
                LJIJJLI(true);
            } else {
                LJIJJLI(false);
            }
            if (Math.abs(f4 - 45.0f) < 1.0f) {
                LJIILL(true);
            } else {
                LJIILL(false);
            }
            if (Math.abs(f4 - (-45.0f)) < 1.0f) {
                LJIJI(true);
            } else {
                LJIJI(false);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        C2363431HWw c2363431HWw;
        float fCenterX;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw2;
        C736370Sno c736370Sno2;
        C2363431HWw c2363431HWw3;
        C736370Sno c736370Sno3;
        C2363431HWw c2363431HWw4;
        C736370Sno c736370Sno4;
        C2363431HWw c2363431HWw5;
        C736370Sno c736370Sno5;
        C2363431HWw c2363431HWw6;
        C736370Sno c736370Sno6;
        C2363431HWw c2363431HWw7;
        C736370Sno c736370Sno7;
        C2363431HWw c2363431HWw8;
        C736370Sno c736370Sno8;
        C2363431HWw c2363431HWw9;
        C736370Sno c736370Sno9;
        C2363431HWw c2363431HWw10;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        getPaint().setPathEffect(null);
        if ((this.e & 1) == 1 && ((c736370Sno9 = this.a) == null || (c2363431HWw10 = c736370Sno9.LJIILL) == null || !c2363431HWw10.LIZ)) {
            getPaint().setColor(this.f14099m);
            canvas.drawLine(getSafeAreaRectF().left, 0.0f, getSafeAreaRectF().left, getHeight(), getPaint());
        }
        if ((this.e & 2) == 2 && ((c736370Sno8 = this.a) == null || (c2363431HWw9 = c736370Sno8.LJIILL) == null || !c2363431HWw9.LIZIZ)) {
            getPaint().setColor(this.n);
            canvas.drawLine(0.0f, getSafeAreaRectF().top, getWidth(), getSafeAreaRectF().top, getPaint());
        }
        if ((this.e & 4) == 4 && ((c736370Sno7 = this.a) == null || (c2363431HWw8 = c736370Sno7.LJIILL) == null || !c2363431HWw8.LIZJ)) {
            getPaint().setColor(this.o);
            canvas.drawLine(getSafeAreaRectF().right, 0.0f, getSafeAreaRectF().right, getHeight(), getPaint());
        }
        if ((this.e & 8) == 8 && ((c736370Sno6 = this.a) == null || (c2363431HWw7 = c736370Sno6.LJIILL) == null || !c2363431HWw7.LIZLLL)) {
            getPaint().setColor(this.p);
            canvas.drawLine(0.0f, getSafeAreaRectF().bottom, getWidth(), getSafeAreaRectF().bottom, getPaint());
        }
        getPaint().setColor(-16717825);
        if ((this.e & 16) == 16 && ((c736370Sno5 = this.a) == null || (c2363431HWw6 = c736370Sno5.LJIILL) == null || !c2363431HWw6.LJ)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.drawLine(0.0f, getHeight() / 2.0f, getWidth(), getHeight() / 2.0f, getPaint());
        }
        if ((this.e & 32) == 32 && ((c736370Sno4 = this.a) == null || (c2363431HWw5 = c736370Sno4.LJIILL) == null || !c2363431HWw5.LJFF)) {
            canvas.drawLine(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, getHeight(), getPaint());
        }
        getPaint().setPathEffect(getPathEffect());
        if ((this.e & 64) == 64 && ((c736370Sno3 = this.a) == null || (c2363431HWw4 = c736370Sno3.LJIILL) == null || !c2363431HWw4.LJI)) {
            canvas.drawLine(0.0f, getTransformedStickerRect().centerY(), getWidth(), getTransformedStickerRect().centerY(), getPaint());
        }
        if ((this.e & 128) == 128 && ((c736370Sno2 = this.a) == null || (c2363431HWw3 = c736370Sno2.LJIILL) == null || !c2363431HWw3.LJII)) {
            canvas.drawLine(getTransformedStickerRect().centerX(), 0.0f, getTransformedStickerRect().centerX(), getHeight(), getPaint());
        }
        if ((this.e & 256) == 256 && ((c736370Sno = this.a) == null || (c2363431HWw2 = c736370Sno.LJIILL) == null || !c2363431HWw2.LJIIIIZZ)) {
            z2 = true;
        } else {
            z2 = false;
        }
        float fCenterX2 = 0.0f;
        if (z2) {
            float height = getHeight() - ((getHeight() - getTransformedStickerRect().centerY()) + getTransformedStickerRect().centerX());
            float width = getWidth();
            float fCenterY = (getTransformedStickerRect().centerY() + getWidth()) - getTransformedStickerRect().centerX();
            if (height < 0.0f) {
                fCenterX = getTransformedStickerRect().centerX() - getTransformedStickerRect().centerY();
                height = 0.0f;
            } else {
                if (fCenterY > getHeight()) {
                    fCenterY = getHeight();
                    width = (getTransformedStickerRect().centerX() + getHeight()) - getTransformedStickerRect().centerY();
                }
                fCenterX = 0.0f;
            }
            canvas.drawLine(fCenterX, height, width, fCenterY, getPaint());
        }
        if ((this.e & 512) == 512) {
            C736370Sno c736370Sno10 = this.a;
            if (c736370Sno10 == null || (c2363431HWw = c736370Sno10.LJIILL) == null || !c2363431HWw.LJIIIZ) {
                float width2 = getWidth();
                float height2 = getHeight() - ((getWidth() - getTransformedStickerRect().centerX()) + (getHeight() - getTransformedStickerRect().centerY()));
                float fCenterY2 = getTransformedStickerRect().centerY() + getTransformedStickerRect().centerX();
                if (height2 < 0.0f) {
                    width2 = getTransformedStickerRect().centerX() + getTransformedStickerRect().centerY();
                    height2 = 0.0f;
                } else if (fCenterY2 > getHeight()) {
                    fCenterY2 = getHeight();
                    fCenterX2 = (getTransformedStickerRect().centerX() + getTransformedStickerRect().centerY()) - getHeight();
                }
                canvas.drawLine(width2, height2, fCenterX2, fCenterY2, getPaint());
            }
        }
    }

    public final void LIZIZ(boolean z, boolean z2) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        C2363431HWw c2363431HWw2;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw2 = c736370Sno.LJIILL) != null && c2363431HWw2.LIZLLL)) {
            i = this.e & (-9);
        } else {
            if (((this.e & 8) != 8 || (c736370Sno != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LIZLLL)) && z2) {
                LJJ();
            }
            i = this.e | 8;
        }
        this.e = i;
        postInvalidate();
    }

    public final void LJIILIIL(boolean z, boolean z2) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        C2363431HWw c2363431HWw2;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw2 = c736370Sno.LJIILL) != null && c2363431HWw2.LIZ)) {
            i = this.e & (-2);
        } else {
            if (((this.e & 1) != 1 || (c736370Sno != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LIZ)) && z2) {
                LJJ();
            }
            i = this.e | 1;
        }
        this.e = i;
        postInvalidate();
    }

    public final void LJIILLIIL(boolean z, boolean z2) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        C2363431HWw c2363431HWw2;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw2 = c736370Sno.LJIILL) != null && c2363431HWw2.LIZJ)) {
            i = this.e & (-5);
        } else {
            if (((this.e & 4) != 4 || (c736370Sno != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LIZJ)) && z2) {
                LJJ();
            }
            i = this.e | 4;
        }
        this.e = i;
        postInvalidate();
    }

    public final void LJIL(boolean z, boolean z2) {
        int i;
        C736370Sno c736370Sno;
        C2363431HWw c2363431HWw;
        C2363431HWw c2363431HWw2;
        if (!z || ((c736370Sno = this.a) != null && (c2363431HWw2 = c736370Sno.LJIILL) != null && c2363431HWw2.LIZIZ)) {
            i = this.e & (-3);
        } else {
            if (((this.e & 2) != 2 || (c736370Sno != null && (c2363431HWw = c736370Sno.LJIILL) != null && c2363431HWw.LIZIZ)) && z2) {
                LJJ();
            }
            i = this.e | 2;
        }
        this.e = i;
        postInvalidate();
    }

    public void LIZ(BaseSticker sticker, RectF viewRect) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(viewRect, "viewRect");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AuxiliaryLineView:checkBorderMode] leftInterval: ");
        sb.append(Math.abs(viewRect.left - getSafeAreaRectF().left));
        sb.append(", topInterval: ");
        sb.append(Math.abs(viewRect.top - getSafeAreaRectF().top));
        sb.append(", rightInterval: ");
        sb.append(Math.abs(viewRect.right - getSafeAreaRectF().right));
        sb.append(", bottomInterval: ");
        sb.append(Math.abs(viewRect.bottom - getSafeAreaRectF().bottom));
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (sticker.LJJIJL() && Math.abs(viewRect.left - getSafeAreaRectF().left) < 2.0f) {
            LJIILIIL(true, true);
        } else {
            LJIILIIL(false, true);
        }
        if (sticker.LJJIJL() && Math.abs(viewRect.top - getSafeAreaRectF().top) < 2.0f) {
            LJIL(true, true);
        } else {
            LJIL(false, true);
        }
        if (sticker.LJJIJL() && Math.abs(viewRect.right - getSafeAreaRectF().right) < 2.0f) {
            LJIILLIIL(true, true);
        } else {
            LJIILLIIL(false, true);
        }
        if (sticker.LJJIJL() && Math.abs(viewRect.bottom - getSafeAreaRectF().bottom) < 2.0f) {
            LIZIZ(true, true);
        } else {
            LIZIZ(false, true);
        }
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIL(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJFF(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuxiliaryLineView(Context context, C736370Sno c736370Sno, AttributeSet attributeSet, int i) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        Float f;
        Float f2;
        Float f3;
        Float f4;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c736370Sno;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 555));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, BuildConfig.VERSION_CODE));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(context, 1283));
        if (c736370Sno != null && (f4 = c736370Sno.LJIIJ) != null) {
            fFloatValue = f4.floatValue();
        } else {
            fFloatValue = 8.0f;
        }
        this.g = UIUtils.dip2Px(context, fFloatValue);
        if (c736370Sno != null && (f3 = c736370Sno.LJIIJJI) != null) {
            fFloatValue2 = f3.floatValue();
        } else {
            fFloatValue2 = 86.0f;
        }
        this.h = UIUtils.dip2Px(context, fFloatValue2);
        if (c736370Sno != null && (f2 = c736370Sno.LJIIL) != null) {
            fFloatValue3 = f2.floatValue();
        } else {
            fFloatValue3 = 56.0f;
        }
        this.i = UIUtils.dip2Px(context, fFloatValue3);
        if (c736370Sno != null && (f = c736370Sno.LJIILIIL) != null) {
            fFloatValue4 = f.floatValue();
        } else {
            fFloatValue4 = 201.0f;
        }
        this.j = UIUtils.dip2Px(context, fFloatValue4);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(235));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(236));
        setWillNotDraw(false);
        this.f14099m = -16717825;
        this.n = -16717825;
        this.o = -16717825;
        this.p = -16717825;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.f) {
            this.f = true;
            getSafeAreaRectF().set(this.g, this.h, getWidth() - this.i, getHeight() - this.j);
        }
    }

    public boolean LIZJ(BaseSticker item, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(item, "item");
        setVisibility(0);
        getTransformedStickerRect().set(C726540SVd.LIZ(item.LJJJJJ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AuxiliaryLineView:onMove] getMinRect: ");
        sb.append(getTransformedStickerRect());
        sb.append(", left: ");
        sb.append(getLeft());
        sb.append(", top: ");
        sb.append(getTop());
        sb.append(", right: ");
        sb.append(getRight());
        sb.append(", bottom: ");
        sb.append(getBottom());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        getTransformedStickerRect().offset(-getLeft(), -getTop());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[AuxiliaryLineView:onMove] transformedStickerRect: ");
        sb2.append(getTransformedStickerRect());
        sb2.append(", borderRectF: ");
        sb2.append(getSafeAreaRectF());
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        LIZ(item, getTransformedStickerRect());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[AuxiliaryLineView:onMove] containerCenterHorizon: ");
        sb3.append(Math.abs(getTransformedStickerRect().centerY() - (getHeight() / 2.0f)));
        sb3.append(", containerCenterVertical: ");
        sb3.append(Math.abs(getTransformedStickerRect().centerX() - (getWidth() / 2.0f)));
        C737430SpW.LIZ(StringBuilderCache.release(sb3));
        LJIILL(false);
        LJIJI(false);
        if (Math.abs(getTransformedStickerRect().centerY() - (getHeight() / 2.0f)) < 2.0f) {
            LJII(true);
        } else {
            LJII(false);
        }
        if (Math.abs(getTransformedStickerRect().centerX() - (getWidth() / 2.0f)) < 2.0f) {
            LJIIJ(true);
            return false;
        }
        LJIIJ(false);
        return false;
    }

    public C734800SlH LJIJ(BaseSticker baseSticker, int i, float f, float f2, float f3, float f4, float f5) {
        C734830SlK.LIZ(this, baseSticker, i, f, f2, f3, f4);
        return null;
    }

    public C734800SlH LIZLLL(BaseSticker baseSticker, int i, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        C734830SlK.LIZIZ(this, baseSticker, f, f2, f3, f4, f5, f6);
        return null;
    }
}
