package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop;

import X.C767610Tx6;
import X.C767620Tx7;
import X.C767650TxA;
import X.C769010TzM;
import X.C769020TzN;
import X.C769040TzP;
import X.InterfaceC768990TzK;
import X.InterfaceC769030TzO;
import X.InterfaceC769050TzQ;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropTouchLayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UnifyEditorCropTouchLayer extends FrameLayout {
    public static final float V = UnitUtils.dp2px(48.0d);
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C769040TzP f13597J;
    public final int K;
    public VelocityTracker L;
    public final int M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public int f13598O;
    public long P;
    public long Q;
    public boolean R;
    public final Lazy S;
    public InterfaceC769030TzO T;
    public Rect U;
    public C767650TxA a;
    public Size b;
    public InterfaceC768990TzK c;
    public InterfaceC769050TzQ d;
    public C767610Tx6 e;
    public final RectF f;
    public final RectF g;
    public final RectF h;
    public final RectF i;
    public final RectF j;
    public final float[] k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public C769010TzM f13599m;
    public C769020TzN n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13600t;
    public boolean u;
    public long v;
    public final Lazy w;
    public final RectF x;
    public final RectF y;
    public long z;

    public final InterfaceC769030TzO getActionListener() {
        return this.T;
    }

    public final Rect getAsFullSize() {
        return this.U;
    }

    public final boolean getBlockAll() {
        return this.u;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type BottomLine;
        public static final Type Canvas;
        public static final Type LeftBottom;
        public static final Type LeftLine;
        public static final Type LeftTop;
        public static final Type Other;
        public static final Type RightBottom;
        public static final Type RightLine;
        public static final Type RightTop;
        public static final Type TopLine;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("LeftLine", 0);
            LeftLine = type;
            Type type2 = new Type("RightLine", 1);
            RightLine = type2;
            Type type3 = new Type("TopLine", 2);
            TopLine = type3;
            Type type4 = new Type("BottomLine", 3);
            BottomLine = type4;
            Type type5 = new Type("LeftTop", 4);
            LeftTop = type5;
            Type type6 = new Type("RightTop", 5);
            RightTop = type6;
            Type type7 = new Type("LeftBottom", 6);
            LeftBottom = type7;
            Type type8 = new Type("RightBottom", 7);
            RightBottom = type8;
            Type type9 = new Type("Canvas", 8);
            Canvas = type9;
            Type type10 = new Type("Other", 9);
            Other = type10;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8, type9, type10};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    private final Paint getBlockPaint() {
        return (Paint) this.w.getValue();
    }

    private final float getCornerLength() {
        return ((Number) this.q.getValue()).floatValue();
    }

    private final Paint getCornerPaint() {
        return (Paint) this.r.getValue();
    }

    private final float getCornerTouchScope() {
        return ((Number) this.S.getValue()).floatValue();
    }

    private final Paint getLinePaint() {
        return (Paint) this.s.getValue();
    }

    private final Paint getShadowPaint() {
        return (Paint) this.f13600t.getValue();
    }

    public final boolean LJFF() {
        if (this.a != null && this.b != null && this.c != null) {
            return true;
        }
        return false;
    }

    public final ValueAnimator getAnimator() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final float getCornerWidth() {
        return ((Number) this.p.getValue()).floatValue();
    }

    public final void LJIILJJIL() {
        float cornerLength = getCornerLength();
        float cornerWidth = getCornerWidth();
        float[] fArr = this.k;
        RectF rectF = this.j;
        float f = rectF.left;
        fArr[0] = f;
        float f2 = rectF.top;
        float f3 = cornerWidth / 2;
        fArr[1] = f2 - f3;
        fArr[2] = f;
        fArr[3] = (f2 - f3) + cornerLength;
        fArr[4] = f - f3;
        fArr[5] = f2;
        fArr[6] = (f - f3) + cornerLength;
        fArr[7] = f2;
        float f4 = rectF.right;
        fArr[8] = f4;
        fArr[9] = f2 - f3;
        fArr[10] = f4;
        fArr[11] = (f2 - f3) + cornerLength;
        fArr[12] = f4 + f3;
        fArr[13] = f2;
        fArr[14] = (f4 + f3) - cornerLength;
        fArr[15] = f2;
        fArr[16] = f;
        float f5 = rectF.bottom;
        fArr[17] = f5 + f3;
        fArr[18] = f;
        fArr[19] = (f5 + f3) - cornerLength;
        fArr[20] = f - f3;
        fArr[21] = f5;
        fArr[22] = (f - f3) + cornerLength;
        fArr[23] = f5;
        fArr[24] = f4 + f3;
        fArr[25] = f5;
        fArr[26] = (f4 + f3) - cornerLength;
        fArr[27] = f5;
        fArr[28] = f4;
        fArr[29] = f5 + f3;
        fArr[30] = f4;
        fArr[31] = (f5 + f3) - cornerLength;
        RectF rectF2 = this.x;
        float fWidth = rectF.width();
        float f6 = 3;
        float f7 = f + (fWidth / f6);
        RectF rectF3 = this.j;
        rectF2.set(f7, rectF3.top, rectF3.right - (rectF3.width() / f6), this.j.bottom);
        RectF rectF4 = this.y;
        RectF rectF5 = this.j;
        float f8 = rectF5.left;
        float fHeight = rectF5.top + (rectF5.height() / f6);
        RectF rectF6 = this.j;
        rectF4.set(f8, fHeight, rectF6.right, rectF6.bottom - (rectF6.height() / f6));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C767610Tx6 getData() {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropTouchLayer.getData():X.0Tx6");
    }

    public final void setActionListener(InterfaceC769030TzO interfaceC769030TzO) {
        Intrinsics.checkNotNullParameter(interfaceC769030TzO, "<set-?>");
        this.T = interfaceC769030TzO;
    }

    public final void setAsFullSize(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.U = rect;
    }

    public final void setOnActionEventListener(InterfaceC769050TzQ layoutChangedListener) {
        Intrinsics.checkNotNullParameter(layoutChangedListener, "layoutChangedListener");
        this.d = layoutChangedListener;
    }

    public final void setBlockAll(boolean z) {
        this.u = z;
        if (!z) {
            this.v = System.currentTimeMillis();
        }
        invalidate();
    }

    public static float LJ(MotionEvent motionEvent) {
        return (float) Math.toDegrees(Math.atan2(motionEvent.getY(0) - motionEvent.getY(1), motionEvent.getX(0) - motionEvent.getX(1)));
    }

    public static boolean LJII(float f) {
        float f2 = f % 360.0f;
        if (Math.abs(f2) == 90.0f || Math.abs(f2) == 270.0f) {
            return true;
        }
        return false;
    }

    public static float LIZLLL(MotionEvent motionEvent) {
        float fAbs = Math.abs(motionEvent.getX(0) - motionEvent.getX(1));
        float fAbs2 = Math.abs(motionEvent.getY(0) - motionEvent.getY(1));
        double dSqrt = Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2));
        if (dSqrt < 200.0d) {
            return 200.0f;
        }
        return (float) dSqrt;
    }

    public final void LIZ(float f) {
        InterfaceC768990TzK interfaceC768990TzK;
        C769010TzM c769010TzM = this.f13599m;
        if (c769010TzM != null && (interfaceC768990TzK = this.c) != null) {
            ClipTransformDecoration clipTransformDecorationLIZ = interfaceC768990TzK.LIZ();
            float f2 = c769010TzM.LIZ;
            float f3 = c769010TzM.LIZIZ;
            float f4 = ((f3 - f2) * f) + f2;
            float f5 = c769010TzM.LIZJ;
            float f6 = c769010TzM.LIZLLL;
            float f7 = f5 + ((f6 - f5) * f);
            float f8 = c769010TzM.LJ;
            float f9 = c769010TzM.LJFF;
            float f10 = f8 + ((f9 - f8) * f);
            float f11 = c769010TzM.LJI;
            float f12 = c769010TzM.LJII;
            float f13 = f11 + ((f12 - f11) * f);
            if (f2 != f3 || f5 != f6 || f8 != f9 || f11 != f12) {
                interfaceC768990TzK.LJI(f4, f7, f10, clipTransformDecorationLIZ.getFitScale(), f13);
            }
            LJIIJ(this.i, f4, f7, f10, f13);
        }
        C769020TzN c769020TzN = this.n;
        if (c769020TzN != null) {
            RectF rectF = this.j;
            RectF rectF2 = c769020TzN.LIZ;
            float f14 = rectF2.left;
            RectF rectF3 = c769020TzN.LIZIZ;
            rectF.left = f14 + ((rectF3.left - f14) * f);
            float f15 = rectF2.top;
            rectF.top = f15 + ((rectF3.top - f15) * f);
            float f16 = rectF2.bottom;
            rectF.bottom = f16 + ((rectF3.bottom - f16) * f);
            float f17 = rectF2.right;
            rectF.right = f17 + ((rectF3.right - f17) * f);
            LJIILJJIL();
            invalidate();
        }
        if (f == 1.0f) {
            InterfaceC768990TzK interfaceC768990TzK2 = this.c;
            if (interfaceC768990TzK2 != null) {
                interfaceC768990TzK2.LJFF(getData());
            }
            InterfaceC769050TzQ interfaceC769050TzQ = this.d;
            if (interfaceC769050TzQ != null) {
                interfaceC769050TzQ.LIZIZ(new RectF(this.j));
            }
        }
    }

    public final void LIZIZ(C767620Tx7 ratioItem) {
        float width;
        int height;
        Intrinsics.checkNotNullParameter(ratioItem, "ratioItem");
        if (!LJFF()) {
            return;
        }
        C767610Tx6 c767610Tx6 = this.e;
        if (c767610Tx6 != null) {
            Pair<Integer, Integer> pair = ratioItem.LIZJ;
            Intrinsics.checkNotNullParameter(pair, "<set-?>");
            c767610Tx6.LIZLLL = pair;
        }
        Pair<Integer, Integer> pair2 = ratioItem.LIZJ;
        Pair<Integer, Integer> pair3 = C767620Tx7.LJFF;
        if (Intrinsics.areEqual(pair2, pair3)) {
            InterfaceC769050TzQ interfaceC769050TzQ = this.d;
            if (interfaceC769050TzQ != null) {
                interfaceC769050TzQ.LIZ();
            }
            InterfaceC768990TzK interfaceC768990TzK = this.c;
            Intrinsics.checkNotNull(interfaceC768990TzK);
            ClipTransformDecoration clipTransformDecorationLIZ = interfaceC768990TzK.LIZ();
            C767610Tx6 c767610Tx62 = this.e;
            Intrinsics.checkNotNull(c767610Tx62);
            setCropAreaState(C767610Tx6.LIZ(c767610Tx62, new RectF(0.0f, 0.0f, 1.0f, 1.0f), clipTransformDecorationLIZ.getRotation(), pair3, 17));
            if (LJII(clipTransformDecorationLIZ.getRotation())) {
                Size size = this.b;
                Intrinsics.checkNotNull(size);
                width = size.getHeight();
                Size size2 = this.b;
                Intrinsics.checkNotNull(size2);
                height = size2.getWidth();
            } else {
                Size size3 = this.b;
                Intrinsics.checkNotNull(size3);
                width = size3.getWidth();
                Size size4 = this.b;
                Intrinsics.checkNotNull(size4);
                height = size4.getHeight();
            }
            this.l = width / height;
            return;
        }
        if (Intrinsics.areEqual(pair2, C767620Tx7.LJI)) {
            this.l = 0.0f;
        } else if (Intrinsics.areEqual(pair2, C767620Tx7.LJII)) {
            this.l = this.U.width() / this.U.height();
            LIZJ(this);
        } else {
            this.l = ratioItem.LIZJ.getFirst().intValue() / ratioItem.LIZJ.getSecond().floatValue();
            LIZJ(this);
        }
    }

    public final void setCropAreaState(C767610Tx6 state) {
        float rotation;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!LJFF()) {
            return;
        }
        this.e = state;
        InterfaceC768990TzK interfaceC768990TzK = this.c;
        Intrinsics.checkNotNull(interfaceC768990TzK);
        interfaceC768990TzK.LIZLLL(state.LJ.getFirst().booleanValue(), state.LJ.getSecond().booleanValue());
        RectF rectF = new RectF(this.j);
        Pair<RectF, RectF> pairLJIILIIL = LJIILIIL(state);
        RectF rectF2 = new RectF(pairLJIILIIL.getSecond());
        Triple<Float, Float, Float> tripleLJIIIZ = LJIIIZ(pairLJIILIIL.getFirst(), LJII(state.LIZJ));
        this.n = new C769020TzN(rectF, rectF2);
        InterfaceC768990TzK interfaceC768990TzK2 = this.c;
        Intrinsics.checkNotNull(interfaceC768990TzK2);
        ClipTransformDecoration clipTransformDecorationLIZ = interfaceC768990TzK2.LIZ();
        if (Math.abs(clipTransformDecorationLIZ.getRotation() - state.LIZJ) >= 360.0f) {
            rotation = clipTransformDecorationLIZ.getRotation();
            if (rotation >= state.LIZJ) {
                while (rotation - state.LIZJ > 360.0f) {
                    rotation -= 360;
                }
            } else {
                while (state.LIZJ - rotation > 360.0f) {
                    rotation += 360;
                }
            }
        } else {
            rotation = clipTransformDecorationLIZ.getRotation();
        }
        this.f13599m = new C769010TzM(clipTransformDecorationLIZ.getTransX(), tripleLJIIIZ.getFirst().floatValue(), clipTransformDecorationLIZ.getTransY(), tripleLJIIIZ.getSecond().floatValue(), clipTransformDecorationLIZ.getScale(), tripleLJIIIZ.getThird().floatValue(), rotation, state.LIZJ);
        getAnimator().start();
    }

    public static final void LIZJ(UnifyEditorCropTouchLayer unifyEditorCropTouchLayer) {
        RectF rectF;
        int width;
        int height;
        float fWidth;
        float fHeight;
        InterfaceC769050TzQ interfaceC769050TzQ = unifyEditorCropTouchLayer.d;
        if (interfaceC769050TzQ != null) {
            interfaceC769050TzQ.LIZ();
        }
        RectF rectF2 = new RectF(unifyEditorCropTouchLayer.j);
        if (unifyEditorCropTouchLayer.l > unifyEditorCropTouchLayer.g.width() / unifyEditorCropTouchLayer.g.height()) {
            float fWidth2 = unifyEditorCropTouchLayer.g.width() / unifyEditorCropTouchLayer.l;
            RectF rectF3 = unifyEditorCropTouchLayer.g;
            float f = rectF3.left;
            float fCenterY = rectF3.centerY();
            float f2 = fWidth2 / 2;
            RectF rectF4 = unifyEditorCropTouchLayer.g;
            rectF = new RectF(f, fCenterY - f2, rectF4.right, rectF4.centerY() + f2);
        } else {
            float fHeight2 = unifyEditorCropTouchLayer.g.height() * unifyEditorCropTouchLayer.l;
            float fCenterX = unifyEditorCropTouchLayer.g.centerX();
            float f3 = fHeight2 / 2;
            RectF rectF5 = unifyEditorCropTouchLayer.g;
            rectF = new RectF(fCenterX - f3, rectF5.top, rectF5.centerX() + f3, unifyEditorCropTouchLayer.g.bottom);
        }
        unifyEditorCropTouchLayer.n = new C769020TzN(rectF2, rectF);
        InterfaceC768990TzK interfaceC768990TzK = unifyEditorCropTouchLayer.c;
        Intrinsics.checkNotNull(interfaceC768990TzK);
        ClipTransformDecoration clipTransformDecorationLIZ = interfaceC768990TzK.LIZ();
        boolean zLJII = LJII(clipTransformDecorationLIZ.getRotation());
        Size size = unifyEditorCropTouchLayer.b;
        Intrinsics.checkNotNull(size);
        if (zLJII) {
            width = size.getHeight();
        } else {
            width = size.getWidth();
        }
        float f4 = width;
        if (zLJII) {
            Size size2 = unifyEditorCropTouchLayer.b;
            Intrinsics.checkNotNull(size2);
            height = size2.getWidth();
        } else {
            Size size3 = unifyEditorCropTouchLayer.b;
            Intrinsics.checkNotNull(size3);
            height = size3.getHeight();
        }
        float f5 = height;
        if (f4 / f5 > rectF.width() / rectF.height()) {
            fHeight = rectF.height();
            fWidth = (fHeight / f5) * f4;
        } else {
            fWidth = rectF.width();
            fHeight = f5 * (fWidth / f4);
        }
        float f6 = 2;
        float f7 = fWidth / f6;
        float f8 = fHeight / f6;
        Triple<Float, Float, Float> tripleLJIIIZ = unifyEditorCropTouchLayer.LJIIIZ(new RectF(rectF.centerX() - f7, rectF.centerY() - f8, rectF.centerX() + f7, rectF.centerY() + f8), LJII(clipTransformDecorationLIZ.getRotation()));
        float transX = clipTransformDecorationLIZ.getTransX();
        C767650TxA c767650TxA = unifyEditorCropTouchLayer.a;
        Intrinsics.checkNotNull(c767650TxA);
        c767650TxA.getClass();
        float transY = clipTransformDecorationLIZ.getTransY();
        C767650TxA c767650TxA2 = unifyEditorCropTouchLayer.a;
        Intrinsics.checkNotNull(c767650TxA2);
        unifyEditorCropTouchLayer.f13599m = new C769010TzM(transX, 0.0f, transY, c767650TxA2.LIZ, clipTransformDecorationLIZ.getScale(), tripleLJIIIZ.getThird().floatValue(), clipTransformDecorationLIZ.getRotation(), clipTransformDecorationLIZ.getRotation());
        unifyEditorCropTouchLayer.getAnimator().start();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<android.graphics.RectF, android.graphics.RectF> LJIILIIL(X.C767610Tx6 r12) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropTouchLayer.LJIILIIL(X.0Tx6):kotlin.Pair");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.u) {
            canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
            return;
        }
        if (!LJFF()) {
            return;
        }
        canvas.drawRect(0.0f, 0.0f, this.j.left, this.f.bottom, getShadowPaint());
        canvas.drawRect(this.j.right, 0.0f, getWidth(), this.f.bottom, getShadowPaint());
        RectF rectF = this.j;
        canvas.drawRect(rectF.left, 0.0f, rectF.right, rectF.top, getShadowPaint());
        RectF rectF2 = this.j;
        canvas.drawRect(rectF2.left, rectF2.bottom, rectF2.right, this.f.bottom, getShadowPaint());
        canvas.drawLines(this.k, getCornerPaint());
        getLinePaint().setAlpha(255);
        canvas.drawRect(this.j, getLinePaint());
        long jCurrentTimeMillis = System.currentTimeMillis() - this.Q;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.P;
        if (this.R || jCurrentTimeMillis <= 300) {
            long j = 300;
            if (jCurrentTimeMillis <= j) {
                getLinePaint().setAlpha((int) ((1.0f - (jCurrentTimeMillis / 300)) * 255));
                canvas.drawRect(this.y, getLinePaint());
                canvas.drawRect(this.x, getLinePaint());
            } else if (jCurrentTimeMillis2 <= j) {
                getLinePaint().setAlpha((int) ((jCurrentTimeMillis2 / 300) * 255));
                canvas.drawRect(this.y, getLinePaint());
                canvas.drawRect(this.x, getLinePaint());
            } else {
                getLinePaint().setAlpha(255);
                canvas.drawRect(this.y, getLinePaint());
                canvas.drawRect(this.x, getLinePaint());
            }
        }
        if (System.currentTimeMillis() < this.z) {
            invalidate();
        }
        if (!this.u) {
            long jCurrentTimeMillis3 = System.currentTimeMillis() - this.v;
            if (jCurrentTimeMillis3 < ReportExperiment.MASK_REPORT) {
                getBlockPaint().setAlpha((int) ((1.0f - (jCurrentTimeMillis3 / ReportExperiment.MASK_REPORT)) * 255));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), getBlockPaint());
                invalidate();
            }
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b5  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.08Gp] */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.08Gp] */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.08Gp] */
    /* JADX WARN: Type inference failed for: r7v6, types: [X.08Gp] */
    /* JADX WARN: Type inference failed for: r7v8, types: [X.08Gp] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropTouchLayer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public static boolean LJIIIIZZ(float f, float f2) {
        float f3 = (f - f2) % 360.0f;
        if (Math.abs(f3) == 90.0f || Math.abs(f3) == 270.0f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyEditorCropTouchLayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setWillNotDraw(false);
        this.f = new RectF();
        this.g = new RectF();
        this.h = new RectF();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new float[32];
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 704));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(895));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(893));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 872));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(970));
        this.f13600t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(971));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(680));
        this.x = new RectF();
        this.y = new RectF();
        this.z = Long.MAX_VALUE;
        this.C = -1.0f;
        this.D = -1.0f;
        this.E = -1.0f;
        this.F = Float.MAX_VALUE;
        this.I = true;
        this.K = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.M = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        this.N = -1;
        this.f13598O = -1;
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(894));
        this.T = new InterfaceC769030TzO() { // from class: X.0TzL
            public final RectF LIZ = new RectF();
            public final RectF LIZIZ = new RectF();
            public float LIZJ = 1.0f;

            @Override // X.InterfaceC769030TzO
            public final void LJ(C769040TzP target) {
                Intrinsics.checkNotNullParameter(target, "target");
                InterfaceC769050TzQ interfaceC769050TzQ = this.LIZLLL.d;
                if (interfaceC769050TzQ != null) {
                    interfaceC769050TzQ.LIZ();
                }
                this.LIZLLL.getAnimator().cancel();
                UnifyEditorCropTouchLayer.Type type = target.LIZ;
                if (type == UnifyEditorCropTouchLayer.Type.RightBottom || type == UnifyEditorCropTouchLayer.Type.RightTop || type == UnifyEditorCropTouchLayer.Type.LeftBottom || type == UnifyEditorCropTouchLayer.Type.LeftTop) {
                    RectF rectF = this.LIZ;
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer = this.LIZLLL;
                    RectF rectF2 = unifyEditorCropTouchLayer.j;
                    float f = rectF2.left;
                    float f2 = UnifyEditorCropTouchLayer.V;
                    rectF.right = f + f2;
                    rectF.bottom = rectF2.top + f2;
                    rectF.left = rectF2.right - f2;
                    rectF.top = rectF2.bottom - f2;
                    RectF rectF3 = this.LIZIZ;
                    InterfaceC768990TzK interfaceC768990TzK = unifyEditorCropTouchLayer.c;
                    Intrinsics.checkNotNull(interfaceC768990TzK);
                    ClipTransformDecoration clipTransformDecorationLIZ = interfaceC768990TzK.LIZ();
                    C767650TxA c767650TxA = unifyEditorCropTouchLayer.a;
                    Intrinsics.checkNotNull(c767650TxA);
                    float scale = (c767650TxA.LIZIZ * 10.0f) / clipTransformDecorationLIZ.getScale();
                    float fWidth = unifyEditorCropTouchLayer.j.width() / scale;
                    float fHeight = unifyEditorCropTouchLayer.j.height() / scale;
                    RectF rectF4 = unifyEditorCropTouchLayer.j;
                    rectF3.right = rectF4.left + fWidth;
                    rectF3.bottom = rectF4.top + fHeight;
                    rectF3.left = rectF4.right - fWidth;
                    rectF3.top = rectF4.bottom - fHeight;
                }
                this.LIZLLL.z = System.currentTimeMillis() + 1000;
                this.LIZLLL.P = System.currentTimeMillis();
                UnifyEditorCropTouchLayer unifyEditorCropTouchLayer2 = this.LIZLLL;
                unifyEditorCropTouchLayer2.R = true;
                this.LIZJ = unifyEditorCropTouchLayer2.i.width();
                this.LIZLLL.invalidate();
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0108  */
            @Override // X.InterfaceC769030TzO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C769040TzP r22) {
                /*
                    Method dump skipped, instructions count: 812
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C769000TzL.LIZJ(X.0TzP):void");
            }

            @Override // X.InterfaceC769030TzO
            public final void LIZLLL(UnifyEditorCropTouchLayer layer, C2131608Gp event) {
                Intrinsics.checkNotNullParameter(layer, "layer");
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.InterfaceC769030TzO
            public final void LIZIZ(C769040TzP target, UnifyEditorCropTouchLayer touchLayer) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                if (target.LIZ == UnifyEditorCropTouchLayer.Type.Canvas) {
                    InterfaceC768990TzK interfaceC768990TzK = this.LIZLLL.c;
                    Intrinsics.checkNotNull(interfaceC768990TzK);
                    interfaceC768990TzK.onClick();
                }
            }

            public static final float LJI(UnifyEditorCropTouchLayer unifyEditorCropTouchLayer, C769000TzL c769000TzL, float f) {
                return UnifyEditorCropTouchLayer.LJIIJJI(f, Float.valueOf(c769000TzL.LIZ.bottom), Float.valueOf(c769000TzL.LIZIZ.bottom), Float.valueOf(unifyEditorCropTouchLayer.i.bottom), Float.valueOf(unifyEditorCropTouchLayer.h.bottom));
            }

            public static final float LJII(UnifyEditorCropTouchLayer unifyEditorCropTouchLayer, C769000TzL c769000TzL, float f) {
                return UnifyEditorCropTouchLayer.LJIIJJI(f, Float.valueOf(unifyEditorCropTouchLayer.i.left), Float.valueOf(unifyEditorCropTouchLayer.h.left), Float.valueOf(c769000TzL.LIZ.left), Float.valueOf(c769000TzL.LIZIZ.left));
            }

            public static final float LJIIIIZZ(UnifyEditorCropTouchLayer unifyEditorCropTouchLayer, C769000TzL c769000TzL, float f) {
                return UnifyEditorCropTouchLayer.LJIIJJI(f, Float.valueOf(c769000TzL.LIZ.right), Float.valueOf(c769000TzL.LIZIZ.right), Float.valueOf(unifyEditorCropTouchLayer.i.right), Float.valueOf(unifyEditorCropTouchLayer.h.right));
            }

            public static final float LJIIIZ(UnifyEditorCropTouchLayer unifyEditorCropTouchLayer, C769000TzL c769000TzL, float f) {
                return UnifyEditorCropTouchLayer.LJIIJJI(f, Float.valueOf(unifyEditorCropTouchLayer.i.top), Float.valueOf(unifyEditorCropTouchLayer.h.top), Float.valueOf(c769000TzL.LIZ.top), Float.valueOf(c769000TzL.LIZIZ.top));
            }

            @Override // X.InterfaceC769030TzO
            public final void LJFF(C769040TzP target, UnifyEditorCropTouchLayer touchLayer, float f, float f2, float f3, float f4) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                if (this.LIZLLL.LJFF() && target.LIZ == UnifyEditorCropTouchLayer.Type.Canvas) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer = this.LIZLLL;
                    InterfaceC768990TzK interfaceC768990TzK = unifyEditorCropTouchLayer.c;
                    if (interfaceC768990TzK != null) {
                        ClipTransformDecoration clipTransformDecorationLIZ = interfaceC768990TzK.LIZ();
                        float rotation = clipTransformDecorationLIZ.getRotation();
                        float scale = clipTransformDecorationLIZ.getScale() * (f4 / f3);
                        C767650TxA c767650TxA = unifyEditorCropTouchLayer.a;
                        Intrinsics.checkNotNull(c767650TxA);
                        float f5 = c767650TxA.LIZIZ;
                        float f6 = UnifyEditorCropTouchLayer.V;
                        float fMin = Math.min(scale, f5 * 10.0f);
                        unifyEditorCropTouchLayer.LJIIJ(unifyEditorCropTouchLayer.i, clipTransformDecorationLIZ.getTransX(), clipTransformDecorationLIZ.getTransY(), clipTransformDecorationLIZ.getScale(), clipTransformDecorationLIZ.getRotation());
                        Matrix matrix = new Matrix();
                        matrix.postScale(fMin / clipTransformDecorationLIZ.getScale(), fMin / clipTransformDecorationLIZ.getScale(), unifyEditorCropTouchLayer.g.centerX(), unifyEditorCropTouchLayer.g.centerY());
                        RectF rectF = unifyEditorCropTouchLayer.i;
                        float[] fArr = new float[4];
                        matrix.mapPoints(fArr, new float[]{rectF.left, rectF.top, rectF.right, rectF.bottom});
                        Triple<Float, Float, Float> tripleLJIIIZ = unifyEditorCropTouchLayer.LJIIIZ(new RectF(fArr[0], fArr[1], fArr[2], fArr[3]), UnifyEditorCropTouchLayer.LJII(clipTransformDecorationLIZ.getRotation()));
                        float fFloatValue = tripleLJIIIZ.getFirst().floatValue() + f;
                        float fFloatValue2 = tripleLJIIIZ.getSecond().floatValue() + f2;
                        float fFloatValue3 = tripleLJIIIZ.getThird().floatValue();
                        interfaceC768990TzK.LJI(fFloatValue, fFloatValue2, fFloatValue3, clipTransformDecorationLIZ.getFitScale(), clipTransformDecorationLIZ.getRotation());
                        unifyEditorCropTouchLayer.LJIIJ(unifyEditorCropTouchLayer.i, fFloatValue, fFloatValue2, fFloatValue3, rotation);
                    }
                    float f7 = UnifyEditorCropTouchLayer.V;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTwoFingersAction COST ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    StringBuilderCache.release(sb);
                }
            }

            @Override // X.InterfaceC769030TzO
            public final void LIZ(C769040TzP target, UnifyEditorCropTouchLayer touchLayer, float f, float f2, float f3, float f4) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                if (!this.LIZLLL.LJFF()) {
                    return;
                }
                UnifyEditorCropTouchLayer.Type type = target.LIZ;
                if (type == UnifyEditorCropTouchLayer.Type.Canvas) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer = this.LIZLLL;
                    InterfaceC768990TzK interfaceC768990TzK = unifyEditorCropTouchLayer.c;
                    if (interfaceC768990TzK != null) {
                        ClipTransformDecoration clipTransformDecorationLIZ = interfaceC768990TzK.LIZ();
                        float transX = clipTransformDecorationLIZ.getTransX() + f3;
                        float transY = clipTransformDecorationLIZ.getTransY() + f4;
                        float scale = clipTransformDecorationLIZ.getScale();
                        float rotation = clipTransformDecorationLIZ.getRotation();
                        interfaceC768990TzK.LIZJ(transX, transY);
                        unifyEditorCropTouchLayer.LJIIJ(unifyEditorCropTouchLayer.i, transX, transY, scale, rotation);
                    }
                    float f5 = UnifyEditorCropTouchLayer.V;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSingleFingerAction COST ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    StringBuilderCache.release(sb);
                    return;
                }
                if (type == UnifyEditorCropTouchLayer.Type.RightBottom) {
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer2 = this.LIZLLL;
                    unifyEditorCropTouchLayer2.j.right = LJIIIIZZ(unifyEditorCropTouchLayer2, this, f);
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer3 = this.LIZLLL;
                    unifyEditorCropTouchLayer3.j.bottom = LJI(unifyEditorCropTouchLayer3, this, f2);
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer4 = this.LIZLLL;
                    float f6 = unifyEditorCropTouchLayer4.l;
                    if (f6 != 0.0f) {
                        float fWidth = (unifyEditorCropTouchLayer4.j.width() + (unifyEditorCropTouchLayer4.j.height() * f6)) / 2;
                        RectF rectF = unifyEditorCropTouchLayer4.j;
                        rectF.right = LJIIIIZZ(unifyEditorCropTouchLayer4, this, rectF.left + fWidth);
                        float fWidth2 = unifyEditorCropTouchLayer4.j.width() / f6;
                        RectF rectF2 = unifyEditorCropTouchLayer4.j;
                        rectF2.bottom = LJI(unifyEditorCropTouchLayer4, this, rectF2.top + fWidth2);
                        float fHeight = unifyEditorCropTouchLayer4.j.height() * f6;
                        RectF rectF3 = unifyEditorCropTouchLayer4.j;
                        rectF3.right = LJIIIIZZ(unifyEditorCropTouchLayer4, this, rectF3.left + fHeight);
                    }
                    this.LIZLLL.LJIILJJIL();
                    this.LIZLLL.invalidate();
                    return;
                }
                if (type == UnifyEditorCropTouchLayer.Type.RightTop) {
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer5 = this.LIZLLL;
                    unifyEditorCropTouchLayer5.j.right = LJIIIIZZ(unifyEditorCropTouchLayer5, this, f);
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer6 = this.LIZLLL;
                    unifyEditorCropTouchLayer6.j.top = LJIIIZ(unifyEditorCropTouchLayer6, this, f2);
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer7 = this.LIZLLL;
                    float f7 = unifyEditorCropTouchLayer7.l;
                    if (f7 != 0.0f) {
                        float fWidth3 = (unifyEditorCropTouchLayer7.j.width() + (unifyEditorCropTouchLayer7.j.height() * f7)) / 2;
                        RectF rectF4 = unifyEditorCropTouchLayer7.j;
                        rectF4.right = LJIIIIZZ(unifyEditorCropTouchLayer7, this, rectF4.left + fWidth3);
                        float fWidth4 = unifyEditorCropTouchLayer7.j.width() / f7;
                        RectF rectF5 = unifyEditorCropTouchLayer7.j;
                        rectF5.top = LJIIIZ(unifyEditorCropTouchLayer7, this, rectF5.bottom - fWidth4);
                        float fHeight2 = unifyEditorCropTouchLayer7.j.height() * f7;
                        RectF rectF6 = unifyEditorCropTouchLayer7.j;
                        rectF6.right = LJIIIIZZ(unifyEditorCropTouchLayer7, this, rectF6.left + fHeight2);
                    }
                    this.LIZLLL.LJIILJJIL();
                    this.LIZLLL.invalidate();
                    return;
                }
                if (type == UnifyEditorCropTouchLayer.Type.LeftBottom) {
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer8 = this.LIZLLL;
                    unifyEditorCropTouchLayer8.j.left = LJII(unifyEditorCropTouchLayer8, this, f);
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer9 = this.LIZLLL;
                    unifyEditorCropTouchLayer9.j.bottom = LJI(unifyEditorCropTouchLayer9, this, f2);
                    UnifyEditorCropTouchLayer unifyEditorCropTouchLayer10 = this.LIZLLL;
                    float f8 = unifyEditorCropTouchLayer10.l;
                    if (f8 != 0.0f) {
                        float fWidth5 = (unifyEditorCropTouchLayer10.j.width() + (unifyEditorCropTouchLayer10.j.height() * f8)) / 2;
                        RectF rectF7 = unifyEditorCropTouchLayer10.j;
                        rectF7.left = LJII(unifyEditorCropTouchLayer10, this, rectF7.right - fWidth5);
                        float fWidth6 = unifyEditorCropTouchLayer10.j.width() / f8;
                        RectF rectF8 = unifyEditorCropTouchLayer10.j;
                        rectF8.bottom = LJI(unifyEditorCropTouchLayer10, this, rectF8.top + fWidth6);
                        float fHeight3 = unifyEditorCropTouchLayer10.j.height() * f8;
                        RectF rectF9 = unifyEditorCropTouchLayer10.j;
                        rectF9.left = LJII(unifyEditorCropTouchLayer10, this, rectF9.right - fHeight3);
                    }
                    this.LIZLLL.LJIILJJIL();
                    this.LIZLLL.invalidate();
                    return;
                }
                if (type != UnifyEditorCropTouchLayer.Type.LeftTop) {
                    return;
                }
                UnifyEditorCropTouchLayer unifyEditorCropTouchLayer11 = this.LIZLLL;
                unifyEditorCropTouchLayer11.j.left = LJII(unifyEditorCropTouchLayer11, this, f);
                UnifyEditorCropTouchLayer unifyEditorCropTouchLayer12 = this.LIZLLL;
                unifyEditorCropTouchLayer12.j.top = LJIIIZ(unifyEditorCropTouchLayer12, this, f2);
                UnifyEditorCropTouchLayer unifyEditorCropTouchLayer13 = this.LIZLLL;
                float f9 = unifyEditorCropTouchLayer13.l;
                if (f9 != 0.0f) {
                    float fWidth7 = (unifyEditorCropTouchLayer13.j.width() + (unifyEditorCropTouchLayer13.j.height() * f9)) / 2;
                    RectF rectF10 = unifyEditorCropTouchLayer13.j;
                    rectF10.left = LJII(unifyEditorCropTouchLayer13, this, rectF10.right - fWidth7);
                    float fWidth8 = unifyEditorCropTouchLayer13.j.width() / f9;
                    RectF rectF11 = unifyEditorCropTouchLayer13.j;
                    rectF11.top = LJIIIZ(unifyEditorCropTouchLayer13, this, rectF11.bottom - fWidth8);
                    float fHeight4 = unifyEditorCropTouchLayer13.j.height() * f9;
                    RectF rectF12 = unifyEditorCropTouchLayer13.j;
                    rectF12.left = LJII(unifyEditorCropTouchLayer13, this, rectF12.right - fHeight4);
                }
                this.LIZLLL.LJIILJJIL();
                this.LIZLLL.invalidate();
            }
        };
        this.U = new Rect();
    }

    public final Triple<Float, Float, Float> LJIIIZ(RectF rectF, boolean z) {
        boolean z2;
        float fHeight;
        float fHeight2;
        float f;
        boolean z3 = true;
        if (rectF.width() / rectF.height() > this.g.width() / this.g.height()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Size size = this.b;
        Intrinsics.checkNotNull(size);
        float width = size.getWidth();
        Intrinsics.checkNotNull(this.b);
        if (width / r0.getHeight() <= this.g.width() / this.g.height()) {
            z3 = false;
        }
        if (z2) {
            if (z3) {
                if (z) {
                    fHeight = rectF.height();
                    fHeight2 = this.g.width();
                } else {
                    fHeight = rectF.width();
                    fHeight2 = this.g.width();
                }
            } else {
                if (z) {
                    fHeight = rectF.width();
                    fHeight2 = this.g.height();
                }
                f = 1.0f;
            }
            f = fHeight / fHeight2;
        } else {
            if (z3) {
                if (z) {
                    fHeight = rectF.height();
                    fHeight2 = this.g.width();
                }
                f = 1.0f;
            } else if (z) {
                fHeight = rectF.width();
                fHeight2 = this.g.height();
            } else {
                fHeight = rectF.height();
                fHeight2 = this.g.height();
            }
            f = fHeight / fHeight2;
        }
        C767650TxA c767650TxA = this.a;
        Intrinsics.checkNotNull(c767650TxA);
        float f2 = f * c767650TxA.LIZIZ;
        float fCenterX = (rectF.centerX() - this.g.centerX()) / getWidth();
        C767650TxA c767650TxA2 = this.a;
        Intrinsics.checkNotNull(c767650TxA2);
        c767650TxA2.getClass();
        float fCenterY = (rectF.centerY() - this.g.centerY()) / getHeight();
        C767650TxA c767650TxA3 = this.a;
        Intrinsics.checkNotNull(c767650TxA3);
        return new Triple<>(Float.valueOf(fCenterX + 0.0f), Float.valueOf(fCenterY + c767650TxA3.LIZ), Float.valueOf(f2));
    }

    public static final void LJIIL(UnifyEditorCropTouchLayer unifyEditorCropTouchLayer, float f, float f2, Function0<Unit> function0) {
        if (unifyEditorCropTouchLayer.H) {
            float fAbs = unifyEditorCropTouchLayer.G + Math.abs(f) + Math.abs(f2);
            unifyEditorCropTouchLayer.G = fAbs;
            if (fAbs > unifyEditorCropTouchLayer.K) {
                unifyEditorCropTouchLayer.H = false;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public static boolean LJI(UnifyEditorCropTouchLayer unifyEditorCropTouchLayer, float f, float f2, float f3, float f4) {
        float cornerTouchScope = unifyEditorCropTouchLayer.getCornerTouchScope();
        unifyEditorCropTouchLayer.getClass();
        if (f < f3 + cornerTouchScope && f > f3 - cornerTouchScope && f2 < f4 + cornerTouchScope && f2 > f4 - cornerTouchScope) {
            return true;
        }
        return false;
    }

    public static float LJIIJJI(float f, Float f2, Float f3, Float f4, Float f5) {
        if (f2 != null) {
            f = Math.max(f, f2.floatValue());
        }
        if (f3 != null) {
            f = Math.max(f, f3.floatValue());
        }
        if (f4 != null) {
            f = Math.min(f, f4.floatValue());
        }
        if (f5 != null) {
            return Math.min(f, f5.floatValue());
        }
        return f;
    }

    public final void LJIIJ(RectF rectF, float f, float f2, float f3, float f4) {
        float fHeight;
        float width;
        C767650TxA c767650TxA = this.a;
        Intrinsics.checkNotNull(c767650TxA);
        float f5 = f3 / c767650TxA.LIZIZ;
        Size size = this.b;
        Intrinsics.checkNotNull(size);
        float width2 = size.getWidth();
        Intrinsics.checkNotNull(this.b);
        if (width2 / r0.getHeight() > this.g.width() / this.g.height()) {
            width = f5 * this.g.width();
            Intrinsics.checkNotNull(this.b);
            float width3 = width / r0.getWidth();
            Intrinsics.checkNotNull(this.b);
            fHeight = width3 * r0.getHeight();
        } else {
            fHeight = this.g.height() * f5;
            Intrinsics.checkNotNull(this.b);
            float height = fHeight / r0.getHeight();
            Intrinsics.checkNotNull(this.b);
            width = height * r0.getWidth();
        }
        C767650TxA c767650TxA2 = this.a;
        Intrinsics.checkNotNull(c767650TxA2);
        c767650TxA2.getClass();
        C767650TxA c767650TxA3 = this.a;
        Intrinsics.checkNotNull(c767650TxA3);
        float height2 = (f2 - c767650TxA3.LIZ) * getHeight();
        float fCenterX = this.g.centerX() + ((f - 0.0f) * getWidth());
        float fCenterY = this.g.centerY() + height2;
        Matrix matrix = new Matrix();
        matrix.postRotate(f4, fCenterX, fCenterY);
        float f6 = 2;
        float f7 = width / f6;
        float f8 = fHeight / f6;
        float[] fArr = {fCenterX - f7, fCenterY - f8, fCenterX + f7, fCenterY + f8};
        float[] fArr2 = new float[4];
        matrix.mapPoints(fArr2, fArr);
        rectF.set(Math.min(fArr2[0], fArr2[2]), Math.min(fArr2[1], fArr2[3]), Math.max(fArr2[0], fArr2[2]), Math.max(fArr2[1], fArr2[3]));
    }
}
