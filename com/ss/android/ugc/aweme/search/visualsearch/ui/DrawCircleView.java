package com.ss.android.ugc.aweme.search.visualsearch.ui;

import X.C1195890h7I;
import X.C1991907kQ;
import X.C901003Xh;
import X.C938603ev;
import X.C962460b2n;
import X.InterfaceC1195850h7E;
import X.InterfaceC1195860h7F;
import X.InterfaceC2152508Oq;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS211S0100000_26;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchBorderAnimConfig;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchBorderConfig;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchCirclePaint;
import com.ss.android.ugc.aweme.search.visualsearch.ui.DrawCircleView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class DrawCircleView extends RelativeLayout {
    public RectF A;
    public Matrix B;
    public RectF C;
    public Paint C1;
    public final View C2;
    public int D;
    public int E;
    public float F;
    public float G;
    public final View G2;
    public long H;
    public boolean H0;
    public final Paint H1;
    public int H2;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public float f12211J;
    public final ValueAnimator K;
    public Bitmap L;
    public int L0;
    public final Paint L1;
    public final Path M;
    public final Paint N;

    /* renamed from: O, reason: collision with root package name */
    public Bitmap f12212O;
    public final PointF P;
    public int P0;
    public ArrayList<RectF> P1;
    public final Paint Q;
    public final Paint R;
    public final Lazy S;
    public boolean T;
    public ArrayList<RectF> T1;
    public RectF U;
    public RectF V;
    public RectF V0;
    public InterfaceC1195860h7F V1;
    public boolean W;
    public final AttributeSet a;
    public boolean b;
    public RectF b1;
    public InterfaceC1195850h7E b2;
    public boolean c;
    public final float d;
    public final float e;
    public Integer f;
    public final float g;
    public RectF g1;
    public InterfaceC2152508Oq g2;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f12213m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int p1;
    public final Lazy p2;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f12214t;
    public final RectF u;
    public int u1;
    public PopupType u2;
    public final RectF v;
    public Bitmap v1;
    public boolean v2;
    public Bitmap w;
    public final Drawable x;
    public Bitmap x1;
    public boolean x2;
    public final PointF y;
    public int y1;
    public boolean y2;
    public final Path z;

    public final long getAnimDuration() {
        return this.H;
    }

    public final AttributeSet getAttrs() {
        return this.a;
    }

    public final float getBorderRadius() {
        return this.F;
    }

    public final int getBorderWidth() {
        return this.D;
    }

    public final RectF getCacheBoundRect() {
        return this.C;
    }

    public final RectF getCacheOcrRect() {
        return this.A;
    }

    public final int getChangingPart() {
        return this.f12214t;
    }

    public final int getCollapsedViewTop() {
        return this.H2;
    }

    public final float getCornerLineWidth() {
        return this.f12213m;
    }

    public final Path getCornerPath() {
        return this.z;
    }

    public final float getCornerStokeWidth() {
        return this.l;
    }

    public final int getCursorIndex() {
        return this.P0;
    }

    public final int getCursorIndexEnd() {
        return this.u1;
    }

    public final int getCursorIndexStart() {
        return this.p1;
    }

    public final Bitmap getCursorLeftBmp() {
        return this.v1;
    }

    public final Paint getCursorPaint() {
        return this.C1;
    }

    public final RectF getCursorRectCurrent() {
        return this.V0;
    }

    public final Bitmap getCursorRightBmp() {
        return this.x1;
    }

    public final int getCursorWidth() {
        return this.y1;
    }

    public final boolean getDragBoxTrigger() {
        return this.o;
    }

    public final boolean getDragCornerTrigger() {
        return this.r;
    }

    public final InterfaceC1195860h7F getDrawListener() {
        return this.V1;
    }

    public final boolean getDrawTrigger() {
        return this.n;
    }

    public final boolean getEnableBorderAction() {
        return this.b;
    }

    public final boolean getEnableRectMoveAction() {
        return this.c;
    }

    public final RectF getEndCursorRect() {
        return this.g1;
    }

    public final RectF getEndCursorRectArea() {
        return this.V;
    }

    public final int getFreezeCursorIndex() {
        return this.L0;
    }

    public final Matrix getGradientBmpMatrix() {
        return this.B;
    }

    public final Paint getHighlightPaint() {
        return this.H1;
    }

    public final Paint getHighlightPaintTest() {
        return this.L1;
    }

    public final int getInnerPending() {
        return this.E;
    }

    public final float getMinRectHeight() {
        return this.e;
    }

    public final float getMinRectWidth() {
        return this.d;
    }

    public final boolean getMoveRectTrigger() {
        return this.s;
    }

    public final boolean getNeedAnim() {
        return this.I;
    }

    public final boolean getNoRectFlag() {
        return this.x2;
    }

    public final InterfaceC1195850h7E getOcrListener() {
        return this.b2;
    }

    public final boolean getOcrMode() {
        return this.T;
    }

    public final float getPadding() {
        return this.k;
    }

    public final float getPathWidth() {
        return this.G;
    }

    public final InterfaceC2152508Oq getPopupAction() {
        return this.g2;
    }

    public final PopupType getPopupWindowType() {
        return this.u2;
    }

    public final float getRectScaleHotZoneRadius() {
        return this.g;
    }

    public final boolean getSkipPopupOnece() {
        return this.v2;
    }

    public final RectF getStartCursorRect() {
        return this.b1;
    }

    public final RectF getStartCursorRectArea() {
        return this.U;
    }

    public final ArrayList<RectF> getTextArea() {
        return this.P1;
    }

    public final ArrayList<RectF> getTextAreaForAll() {
        return this.T1;
    }

    public final boolean getTextTrigger() {
        return this.p;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PopupType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PopupType[] $VALUES;
        public static final PopupType ALERT;
        public static final PopupType COPY;
        public static final PopupType NONE;

        public static EnumEntries<PopupType> getEntries() {
            return $ENTRIES;
        }

        public static PopupType[] values() {
            return (PopupType[]) $VALUES.clone();
        }

        static {
            PopupType popupType = new PopupType("NONE", 0);
            NONE = popupType;
            PopupType popupType2 = new PopupType("COPY", 1);
            COPY = popupType2;
            PopupType popupType3 = new PopupType("ALERT", 2);
            ALERT = popupType3;
            PopupType[] popupTypeArr = {popupType, popupType2, popupType3};
            $VALUES = popupTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(popupTypeArr);
        }

        public static PopupType valueOf(String str) {
            return (PopupType) Enum.valueOf(PopupType.class, str);
        }

        public PopupType(String str, int i) {
        }
    }

    private final int getBmpHeight() {
        Bitmap bitmap = this.L;
        if (bitmap != null) {
            return bitmap.getHeight();
        }
        return getHeight();
    }

    private final int getBmpWidth() {
        Bitmap bitmap = this.L;
        if (bitmap != null) {
            return bitmap.getWidth();
        }
        return getWidth();
    }

    private final Keva getKeva() {
        return (Keva) this.p2.getValue();
    }

    private final Paint getStrokePaint() {
        return (Paint) this.S.getValue();
    }

    private final int getSlop() {
        Integer num = this.f;
        if (num != null) {
            return num.intValue();
        }
        int iLIZ = (int) C938603ev.LIZ(10);
        this.f = Integer.valueOf(iLIZ);
        return iLIZ;
    }

    public final void LJI() {
        if (!this.r && !this.s) {
            if (this.K.isRunning()) {
                this.K.cancel();
            }
            if (this.I) {
                this.K.start();
            }
        }
    }

    public final List<RectF> LJIIJ() {
        InterfaceC1195850h7E interfaceC1195850h7E;
        String str = null;
        if (!this.p || (interfaceC1195850h7E = this.b2) == null) {
            return null;
        }
        RectF rectFLJIIIIZZ = LJIIIIZZ(this.u);
        if (this.r || this.s) {
            str = "user_draw_text";
        }
        return interfaceC1195850h7E.LIZ(str, rectFLJIIIIZZ);
    }

    public final void LJIIIZ() {
        if (this.p) {
            if (!this.P1.isEmpty()) {
                setupPopupType(PopupType.COPY);
                return;
            }
            InterfaceC1195850h7E interfaceC1195850h7E = this.b2;
            if (interfaceC1195850h7E != null && interfaceC1195850h7E.LIZLLL(LJIIIIZZ(this.u))) {
                setupPopupType(PopupType.ALERT);
            } else {
                setupPopupType(PopupType.NONE);
            }
        }
    }

    public final void LJIIJJI() {
        if (this.P1.isEmpty()) {
            return;
        }
        RectF rectF = (RectF) CollectionsKt___CollectionsKt.first((List) this.P1);
        this.U.set(rectF.left - C938603ev.LIZ(22), rectF.top, rectF.left + C938603ev.LIZ(10), rectF.bottom + C938603ev.LIZ(8));
        this.b1 = rectF;
        this.p1 = this.T1.indexOf(rectF);
        RectF rectF2 = (RectF) CollectionsKt___CollectionsKt.last((List) this.P1);
        this.V.set(rectF2.right - C938603ev.LIZ(10), rectF2.top, rectF2.right + C938603ev.LIZ(22), rectF2.bottom + C938603ev.LIZ(8));
        this.g1 = rectF2;
        this.u1 = this.T1.indexOf(rectF2);
    }

    public final RectF getOCRDegradeRect() {
        RectF rectFLJII = LJII(new RectF(0.1f, 0.1f, 0.9f, 0.9f));
        if (this.P1.isEmpty()) {
            RectF rectF = this.A;
            if (rectF != null) {
                return rectF;
            }
            return rectFLJII;
        }
        RectF rectFLJII2 = LJII(new RectF(1.0f, 1.0f, 0.0f, 0.0f));
        float fCoerceAtMost = rectFLJII2.left;
        float fCoerceAtMost2 = rectFLJII2.top;
        float fCoerceAtLeast = rectFLJII2.right;
        float fCoerceAtLeast2 = rectFLJII2.bottom;
        Iterator<RectF> it = this.P1.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            RectF next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            RectF rectF2 = next;
            fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fCoerceAtMost, rectF2.left);
            fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(fCoerceAtMost2, rectF2.top);
            fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast, rectF2.right);
            fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast2, rectF2.bottom);
        }
        rectFLJII.set(fCoerceAtMost, fCoerceAtMost2, fCoerceAtLeast, fCoerceAtLeast2);
        return rectFLJII;
    }

    public final void LIZ() {
        float bmpWidth;
        float bmpHeight;
        float fWidth = this.u.width();
        float f = this.d;
        if (fWidth < f) {
            float fWidth2 = f - this.u.width();
            RectF rectF = this.u;
            float f2 = fWidth2 / 2;
            rectF.left -= f2;
            rectF.right += f2;
        }
        float fHeight = this.u.height();
        float f3 = this.e;
        if (fHeight < f3) {
            float fHeight2 = f3 - this.u.height();
            RectF rectF2 = this.u;
            float f4 = fHeight2 / 2;
            rectF2.top -= f4;
            rectF2.bottom += f4;
        }
        if (this.b) {
            RectF rectF3 = this.u;
            float f5 = rectF3.left;
            float f6 = this.k;
            if (f5 - f6 < 0.0f) {
                bmpWidth = (-f5) + f6;
            } else if (rectF3.right - f6 > getBmpWidth()) {
                bmpWidth = (getBmpWidth() - this.u.right) - this.k;
            } else {
                bmpWidth = 0.0f;
            }
            RectF rectF4 = this.u;
            float f7 = rectF4.top;
            float f8 = this.k;
            if (f7 - f8 < 0.0f) {
                bmpHeight = (-f7) + f8;
            } else if (rectF4.bottom + f8 > getBmpHeight()) {
                bmpHeight = (getBmpHeight() - this.u.bottom) - this.k;
            } else {
                bmpHeight = 0.0f;
            }
            if (bmpWidth == 0.0f && bmpHeight == 0.0f) {
                return;
            }
            this.u.offset(bmpWidth, bmpHeight);
        }
    }

    public final void LJIIL() {
        if (!this.u.isEmpty()) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((int) this.u.width()) + (this.D * 2) + (this.E * 2), ((int) this.u.height()) + (this.D * 2) + (this.E * 2), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            }
            Drawable drawable2 = this.x;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
            Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
            canvas2.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, (Paint) null);
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            float f = this.D;
            float width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() - this.D;
            float height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() - this.D;
            float f2 = this.F;
            canvas2.drawRoundRect(f, f, width, height, f2, f2, paint);
            this.w = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
        }
    }

    public final void setAnimDuration(long j) {
        this.H = j;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.L = bitmap;
    }

    public final void setBorderRadius(float f) {
        this.F = f;
    }

    public final void setBorderWidth(int i) {
        this.D = i;
    }

    public final void setCacheOcrRect(RectF rectF) {
        this.A = rectF;
    }

    public final void setChangingPart(int i) {
        this.f12214t = i;
    }

    public final void setCollapsedViewTop(int i) {
        this.H2 = i;
    }

    public final void setCursorAction(boolean z) {
        this.W = z;
    }

    public final void setCursorInStart(boolean z) {
        this.H0 = z;
    }

    public final void setCursorIndex(int i) {
        this.P0 = i;
    }

    public final void setCursorIndexEnd(int i) {
        this.u1 = i;
    }

    public final void setCursorIndexStart(int i) {
        this.p1 = i;
    }

    public final void setCursorLeftBmp(Bitmap bitmap) {
        this.v1 = bitmap;
    }

    public final void setCursorRightBmp(Bitmap bitmap) {
        this.x1 = bitmap;
    }

    public final void setCursorWidth(int i) {
        this.y1 = i;
    }

    public final void setDragBoxTrigger(boolean z) {
        this.o = z;
    }

    public final void setDragCornerTrigger(boolean z) {
        this.r = z;
    }

    public final void setDrawListener(InterfaceC1195860h7F interfaceC1195860h7F) {
        this.V1 = interfaceC1195860h7F;
    }

    public final void setDrawTrigger(boolean z) {
        this.n = z;
    }

    public final void setEnableBorderAction(boolean z) {
        this.b = z;
    }

    public final void setEnableRectMoveAction(boolean z) {
        this.c = z;
    }

    public final void setFreezeCursorIndex(int i) {
        this.L0 = i;
    }

    public final void setInnerPending(int i) {
        this.E = i;
    }

    public final void setMoveRectTrigger(boolean z) {
        this.s = z;
    }

    public final void setMoved(boolean z) {
        this.q = z;
    }

    public final void setNeedAnim(boolean z) {
        this.I = z;
    }

    public final void setNoRectFlag(boolean z) {
        this.x2 = z;
    }

    public final void setOcrListener(InterfaceC1195850h7E interfaceC1195850h7E) {
        this.b2 = interfaceC1195850h7E;
    }

    public final void setOcrMode(boolean z) {
        this.T = z;
    }

    public final void setPathWidth(float f) {
        this.G = f;
    }

    public final void setPopupAction(InterfaceC2152508Oq interfaceC2152508Oq) {
        this.g2 = interfaceC2152508Oq;
    }

    public final void setSkipPopupOnece(boolean z) {
        this.v2 = z;
    }

    public final void setTextTrigger(boolean z) {
        this.p = z;
    }

    public final void setCacheBoundRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.C = rectF;
    }

    public final void setCursorPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.C1 = paint;
    }

    public final void setCursorRectCurrent(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.V0 = rectF;
    }

    public final void setEndCursorRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.g1 = rectF;
    }

    public final void setEndCursorRectArea(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.V = rectF;
    }

    public final void setGradientBmpMatrix(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "<set-?>");
        this.B = matrix;
    }

    public final void setPopupWindowType(PopupType popupType) {
        Intrinsics.checkNotNullParameter(popupType, "<set-?>");
        this.u2 = popupType;
    }

    public final void setStartCursorRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.b1 = rectF;
    }

    public final void setStartCursorRectArea(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.U = rectF;
    }

    public final void setTextArea(ArrayList<RectF> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.P1 = arrayList;
    }

    public final void setTextAreaForAll(ArrayList<RectF> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.T1 = arrayList;
    }

    public final void setFingerImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f12212O = bitmap;
        invalidate();
    }

    public final void setupPopupType(PopupType popType) {
        Intrinsics.checkNotNullParameter(popType, "popType");
        this.u2 = popType;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.C2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.G2);
        if (this.p) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0h7G
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i = C1195880h7H.LIZ[this.a.getPopupWindowType().ordinal()];
                    if (i != 1) {
                        if (i == 2 && (!this.a.getTextArea().isEmpty())) {
                            DrawCircleView drawCircleView = this.a;
                            drawCircleView.LJFF(drawCircleView.C2, (RectF) CollectionsKt___CollectionsKt.first((List) drawCircleView.getTextArea()), (RectF) CollectionsKt___CollectionsKt.last((List) this.a.getTextArea()));
                            InterfaceC2152508Oq popupAction = this.a.getPopupAction();
                            if (popupAction != null) {
                                popupAction.show("copy");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (this.a.u.isEmpty() || !this.a.getTextArea().isEmpty()) {
                        return;
                    }
                    DrawCircleView drawCircleView2 = this.a;
                    View view = drawCircleView2.G2;
                    RectF rectF = drawCircleView2.u;
                    drawCircleView2.LJFF(view, rectF, rectF);
                    InterfaceC2152508Oq popupAction2 = this.a.getPopupAction();
                    if (popupAction2 == null) {
                        return;
                    }
                    popupAction2.show("choose_text");
                }
            }, 200L);
        }
    }

    public final int LIZIZ(View view) {
        if (view == null) {
            return 0;
        }
        if (view.getMeasuredHeight() == 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
        }
        return view.getMeasuredHeight();
    }

    public final int LIZJ(View view) {
        if (view == null) {
            return 0;
        }
        if (view.getMeasuredWidth() == 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
        }
        return view.getMeasuredWidth();
    }

    public final RectF LJ(RectF rectF) {
        if (rectF != null && !this.y2) {
            this.u.set(LJII(rectF));
            LIZ();
            LJIIL();
            LJI();
            if (this.v2) {
                this.v2 = false;
            } else {
                LJIIIZ();
            }
            invalidate();
        } else {
            this.u.setEmpty();
        }
        return this.u;
    }

    public final RectF LJII(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (this.L == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        return new RectF(rect.left * r6.getWidth(), rect.top * r6.getHeight(), rect.right * r6.getWidth(), rect.bottom * r6.getHeight());
    }

    public final RectF LJIIIIZZ(RectF rectF) {
        if (rectF == null) {
            return new RectF(0.1f, 0.1f, 0.9f, 0.9f);
        }
        if (this.L == null) {
            return new RectF(0.1f, 0.1f, 0.9f, 0.9f);
        }
        return new RectF(rectF.left / r6.getWidth(), rectF.top / r6.getHeight(), rectF.right / r6.getWidth(), rectF.bottom / r6.getHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawCircleView(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
        Lazy lazy = VSearchBorderConfig.LIZIZ;
        this.d = C901003Xh.LIZ(((C1195890h7I) lazy.getValue()).LIZIZ());
        this.e = C901003Xh.LIZ(((C1195890h7I) lazy.getValue()).LIZIZ());
        this.f = Integer.valueOf(ViewConfiguration.get(context).getScaledTouchSlop());
        this.g = C938603ev.LIZ(32);
        this.h = C938603ev.LIZ(36);
        this.i = C938603ev.LIZ(48);
        this.j = C938603ev.LIZ(24);
        this.k = C938603ev.LIZ(6);
        this.l = C938603ev.LIZ(3);
        this.f12213m = C938603ev.LIZ(26);
        this.f12214t = -1;
        this.u = new RectF();
        this.v = new RectF();
        this.x = ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f08049e, context.getTheme());
        this.y = new PointF(0.0f, 0.0f);
        this.z = new Path();
        this.B = new Matrix();
        this.C = new RectF();
        this.D = ((C1195890h7I) lazy.getValue()).LIZJ();
        this.E = ((C1195890h7I) lazy.getValue()).LIZ();
        this.F = C901003Xh.LIZ(((C1195890h7I) lazy.getValue()).LIZLLL());
        Lazy lazy2 = VSearchCirclePaint.LIZIZ;
        this.G = C901003Xh.LIZ(((C962460b2n) lazy2.getValue()).LIZJ());
        this.H = ((C1991907kQ) VSearchBorderAnimConfig.LIZIZ.getValue()).LIZ();
        this.I = true;
        this.f12211J = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(this.H);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0100000_26(this, 38));
        this.K = valueAnimatorOfFloat;
        this.M = new Path();
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((C962460b2n) lazy2.getValue()).LIZIZ()));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(this.G);
        paint.setAntiAlias(true);
        paint.setShadowLayer(C938603ev.LIZ(9), 0.0f, C938603ev.LIZ(3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14000000"));
        this.N = paint;
        this.P = new PointF(-1.0f, -1.0f);
        Paint paint2 = new Paint();
        paint2.setColor(-65536);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(20.0f);
        this.Q = paint2;
        Paint paint3 = new Paint();
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        this.R = paint3;
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 644));
        this.U = new RectF();
        this.V = new RectF();
        this.L0 = -1;
        this.P0 = -1;
        this.V0 = new RectF();
        this.b1 = new RectF();
        this.g1 = new RectF();
        this.p1 = -1;
        this.u1 = -1;
        this.y1 = (int) C938603ev.LIZ(12);
        Paint paint4 = new Paint();
        paint4.setColor(-16776961);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setAntiAlias(true);
        this.C1 = paint4;
        Paint paint5 = new Paint();
        paint5.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4004498D"));
        paint5.setStyle(Paint.Style.FILL);
        paint5.setAntiAlias(true);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.H1 = paint5;
        Paint paint6 = new Paint();
        paint6.setColor(-65536);
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setAntiAlias(true);
        paint6.setTextSize(C938603ev.LIZ(10));
        this.L1 = paint6;
        this.P1 = new ArrayList<>();
        this.T1 = new ArrayList<>();
        this.p2 = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(956));
        this.u2 = PopupType.NONE;
        setWillNotDraw(false);
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d4422, null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3_i_res_0x7f0ac41d)).setText("复制");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS42S0100000_4(this, 516));
        this.C2 = viewInflate;
        View viewInflate2 = View.inflate(context, R.layout.__res_0x7f0d4422, null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._3_i_res_0x7f0ac41d)).setText("选择文本");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate2, new ACListenerS42S0100000_4(this, 517));
        this.G2 = viewInflate2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.L == null) {
            return;
        }
        canvas.drawPath(this.M, this.N);
        if (this.p && (!this.T1.isEmpty()) && getKeva().getBoolean("v_search_result_textarea_debug", false)) {
            canvas.save();
            for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(this.T1)) {
                int index = indexedValue.getIndex();
                RectF rectF = (RectF) indexedValue.getValue();
                canvas.drawRect(rectF.left, rectF.top, rectF.right, rectF.bottom, this.L1);
                canvas.drawText(String.valueOf(index), rectF.left, rectF.top, this.L1);
            }
            if (!this.P1.isEmpty()) {
                RectF rectF2 = this.U;
                canvas.drawRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, this.C1);
                RectF rectF3 = this.V;
                canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, this.C1);
            }
            canvas.restore();
        }
        if (this.p && (!this.P1.isEmpty())) {
            canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            canvas.drawARGB((int) (128 * this.f12211J), 0, 0, 0);
            Iterator<RectF> it = this.P1.iterator();
            while (it.hasNext()) {
                RectF next = it.next();
                canvas.drawRoundRect(next.left, next.top, next.right, next.bottom, C938603ev.LIZ(3), C938603ev.LIZ(3), this.H1);
            }
            RectF rectF4 = (RectF) CollectionsKt___CollectionsKt.first((List) this.P1);
            if (this.v1 == null) {
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f08741f);
                int i = this.y1;
                this.v1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDecodeResource, i, i, true);
            }
            Bitmap bitmap2 = this.v1;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, rectF4.left - bitmap2.getWidth(), rectF4.bottom - (bitmap2.getWidth() / 2), this.C1);
            }
            RectF rectF5 = (RectF) CollectionsKt___CollectionsKt.last((List) this.P1);
            if (this.x1 == null) {
                Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f087420);
                int i2 = this.y1;
                this.x1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDecodeResource2, i2, i2, true);
            }
            Bitmap bitmap3 = this.x1;
            if (bitmap3 != null) {
                canvas.drawBitmap(bitmap3, rectF5.right, rectF5.bottom - (bitmap3.getWidth() / 2), this.C1);
            }
            canvas.restore();
            return;
        }
        if (!this.x2 && !this.u.isEmpty() && this.w != null) {
            canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            canvas.drawARGB((int) (128 * this.f12211J), 0, 0, 0);
            float f = this.f12211J;
            RectF rectF6 = this.u;
            float f2 = 2;
            float fWidth = rectF6.left + (rectF6.width() / f2);
            RectF rectF7 = this.u;
            canvas.scale(f, f, fWidth, rectF7.top + (rectF7.height() / f2));
            Bitmap bitmap4 = this.w;
            if (bitmap4 != null) {
                RectF rectF8 = this.u;
                float f3 = rectF8.left;
                int i3 = this.E;
                float f4 = f3 - i3;
                float f5 = rectF8.top - i3;
                float f6 = rectF8.right + i3;
                float f7 = rectF8.bottom + i3;
                float f8 = this.F;
                canvas.drawRoundRect(f4, f5, f6, f7, f8, f8, this.R);
                this.B.reset();
                Matrix matrix = this.B;
                RectF rectF9 = this.u;
                float f9 = rectF9.left;
                int i4 = this.D;
                int i5 = this.E;
                matrix.postTranslate((f9 - i4) - i5, (rectF9.top - i4) - i5);
                if (!this.r) {
                    canvas.drawBitmap(bitmap4, this.B, this.Q);
                }
                if (this.b) {
                    Path path = this.z;
                    path.reset();
                    RectF rectF10 = this.u;
                    float f10 = rectF10.left;
                    float f11 = this.l;
                    path.moveTo(f10 - f11, (rectF10.top + this.h) - f11);
                    RectF rectF11 = this.u;
                    float f12 = rectF11.left;
                    float f13 = this.l;
                    path.lineTo(f12 - f13, (rectF11.top + this.f12213m) - f13);
                    RectF rectF12 = this.u;
                    float f14 = rectF12.left;
                    float f15 = this.l;
                    float f16 = rectF12.top;
                    float f17 = this.i;
                    path.arcTo(f14 - f15, f16 - f15, (f14 - f15) + f17, (f16 - (-f15)) + f17, 180.0f, 90.0f, true);
                    RectF rectF13 = this.u;
                    float f18 = rectF13.left + this.h;
                    float f19 = this.l;
                    path.lineTo(f18 - f19, rectF13.top - f19);
                    RectF rectF14 = this.u;
                    float f20 = rectF14.right - this.h;
                    float f21 = this.l;
                    path.moveTo(f20 + f21, rectF14.top - f21);
                    RectF rectF15 = this.u;
                    float f22 = rectF15.right;
                    float f23 = this.l;
                    path.lineTo((f22 + f23) - this.j, rectF15.top - f23);
                    RectF rectF16 = this.u;
                    float f24 = rectF16.right;
                    float f25 = this.i;
                    float f26 = this.l;
                    float f27 = rectF16.top;
                    path.arcTo((f24 - f25) + f26, f27 - f26, f24 + f26, (f27 + f25) - f26, 270.0f, 90.0f, true);
                    RectF rectF17 = this.u;
                    float f28 = rectF17.right;
                    float f29 = this.l;
                    path.lineTo(f28 + f29, (rectF17.top + this.h) - f29);
                    RectF rectF18 = this.u;
                    float f30 = rectF18.right;
                    float f31 = this.l;
                    path.moveTo(f30 + f31, (rectF18.bottom - this.h) + f31);
                    RectF rectF19 = this.u;
                    float f32 = rectF19.right;
                    float f33 = this.l;
                    path.lineTo(f32 + f33, (rectF19.bottom - this.j) + f33);
                    RectF rectF20 = this.u;
                    float f34 = rectF20.right;
                    float f35 = this.i;
                    float f36 = this.l;
                    float f37 = rectF20.bottom;
                    path.arcTo((f34 - f35) + f36, (f37 - f35) + f36, f34 + f36, f37 + f36, 0.0f, 90.0f, true);
                    RectF rectF21 = this.u;
                    float f38 = rectF21.right - this.h;
                    float f39 = this.l;
                    path.lineTo(f38 + f39, rectF21.bottom + f39);
                    RectF rectF22 = this.u;
                    float f40 = rectF22.left + this.h;
                    float f41 = this.l;
                    path.moveTo(f40 - f41, rectF22.bottom + f41);
                    RectF rectF23 = this.u;
                    float f42 = rectF23.left + this.j;
                    float f43 = this.l;
                    path.lineTo(f42 - f43, rectF23.bottom + f43);
                    RectF rectF24 = this.u;
                    float f44 = rectF24.left;
                    float f45 = this.l;
                    float f46 = rectF24.bottom;
                    float f47 = this.i;
                    path.arcTo(f44 - f45, (f46 - f47) + f45, (f44 + f47) - f45, f46 + f45, 90.0f, 90.0f, true);
                    RectF rectF25 = this.u;
                    float f48 = rectF25.left;
                    float f49 = this.l;
                    path.lineTo(f48 - f49, (rectF25.bottom - this.h) - f49);
                    canvas.drawPath(this.z, getStrokePaint());
                }
                canvas.restore();
            }
        }
        if (this.p && this.P1.isEmpty() && this.u.isEmpty() && this.x2) {
            canvas.drawARGB((int) (128 * this.f12211J), 0, 0, 0);
        }
        float f50 = this.P.x;
        if (f50 != -1.0f && (bitmap = this.f12212O) != null) {
            canvas.drawBitmap(bitmap, f50 - (bitmap.getWidth() / 2.0f), this.P.y - (bitmap.getHeight() / 2.0f), (Paint) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0215  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 1185
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.ui.DrawCircleView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public static void LIZLLL(View view, boolean z) {
        if (z) {
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a4b).setVisibility(4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a36).setVisibility(0);
                return;
            }
            return;
        }
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a4b).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a36).setVisibility(4);
    }

    public final void LJFF(View view, RectF rectF, RectF rectF2) {
        boolean z;
        boolean z2;
        boolean z3;
        int iLIZ;
        if (view != null) {
            if (view.getParent() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this, iArr);
            boolean z4 = true;
            int i = iArr[1];
            int height = getHeight() + i;
            float f = i;
            if (((rectF.top + f) - LIZIZ(view)) - ScreenUtils.getStatusBarHeight() >= ((int) C938603ev.LIZ(16))) {
                z = true;
            } else {
                z = false;
            }
            if (rectF.top - LIZIZ(view) >= ((int) C938603ev.LIZ(16))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && z2) {
                LIZLLL(view, true);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(LIZJ(view), LIZIZ(view));
                int iLIZJ = ((int) rectF.left) - ((LIZJ(view) - ((int) rectF.width())) / 2);
                if (iLIZJ < ((int) C938603ev.LIZ(16))) {
                    iLIZJ = (int) C938603ev.LIZ(16);
                }
                if ((getWidth() - iLIZJ) - LIZJ(view) < ((int) C938603ev.LIZ(16))) {
                    iLIZJ = (getWidth() - LIZJ(view)) - ((int) C938603ev.LIZ(16));
                }
                layoutParams.leftMargin = iLIZJ;
                layoutParams.topMargin = (int) ((rectF.top - LIZIZ(view)) - ((int) C938603ev.LIZ(5)));
                setElevation(C938603ev.LIZ(5));
                addView(view, layoutParams);
                return;
            }
            if (rectF2.bottom + f + LIZIZ(view) + C938603ev.LIZ(16) < height) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (rectF2.bottom + f + LIZIZ(view) + C938603ev.LIZ(16) >= this.H2) {
                z4 = false;
            }
            if (z3 && z4) {
                LIZLLL(view, false);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(LIZJ(view), LIZIZ(view));
                int iLIZJ2 = ((int) rectF2.left) - ((LIZJ(view) - ((int) rectF2.width())) / 2);
                if (iLIZJ2 < ((int) C938603ev.LIZ(16))) {
                    iLIZJ2 = (int) C938603ev.LIZ(16);
                }
                if ((getWidth() - iLIZJ2) - LIZJ(view) < ((int) C938603ev.LIZ(16))) {
                    iLIZJ2 = (getWidth() - LIZJ(view)) - ((int) C938603ev.LIZ(16));
                }
                layoutParams2.leftMargin = iLIZJ2;
                layoutParams2.topMargin = ((int) rectF2.bottom) + ((int) C938603ev.LIZ(5));
                setElevation(C938603ev.LIZ(5));
                addView(view, layoutParams2);
                return;
            }
            LIZLLL(view, false);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(LIZJ(view), LIZIZ(view));
            int iLIZJ3 = ((int) rectF.left) - ((LIZJ(view) - ((int) rectF.width())) / 2);
            if (iLIZJ3 < ((int) C938603ev.LIZ(16))) {
                iLIZJ3 = (int) C938603ev.LIZ(16);
            }
            if ((getWidth() - iLIZJ3) - LIZJ(view) < ((int) C938603ev.LIZ(16))) {
                iLIZJ3 = (getWidth() - LIZJ(view)) - ((int) C938603ev.LIZ(16));
            }
            layoutParams3.leftMargin = iLIZJ3;
            if (i - ScreenUtils.getStatusBarHeight() < 0) {
                iLIZ = ((int) C938603ev.LIZ(16)) + ScreenUtils.getStatusBarHeight();
            } else {
                iLIZ = (int) C938603ev.LIZ(16);
            }
            layoutParams3.topMargin = iLIZ;
            setElevation(C938603ev.LIZ(5));
            addView(view, layoutParams3);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.v.isEmpty()) {
            this.v.set(getLeft(), getTop(), getRight(), getBottom());
        }
    }
}
