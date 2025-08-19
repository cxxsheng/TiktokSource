package com.ss.android.ugc.aweme.tools.infini.aienhance.view;

import X.C20299614Oh;
import X.C2236001CWt;
import X.C2236011CWu;
import X.C2236021CWv;
import X.InterfaceC2236031CWw;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes43.dex */
public final class KSAdjustBar extends View {
    public final TransmitHandler a;
    public boolean b;
    public boolean c;
    public final float d;
    public int e;
    public int f;
    public Integer g;
    public String h;
    public boolean i;
    public int j;
    public BarStyle k;
    public final Line l;

    /* renamed from: m, reason: collision with root package name */
    public final Circle f13170m;
    public final Tips n;
    public float o;
    public int p;
    public VelocityTracker q;
    public int r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13171t;
    public final Lazy u;
    public final C20299614Oh v;
    public boolean w;
    public final int[] x;
    public final float[] y;
    public InterfaceC2236031CWw z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BarStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BarStyle[] $VALUES;
        public static final BarStyle ONE_WAY;
        public static final BarStyle TWO_WAY;
        public static final BarStyle TWO_WAY_COLORFUL;
        public final int index;

        public static EnumEntries<BarStyle> getEntries() {
            return $ENTRIES;
        }

        public final int getIndex() {
            return this.index;
        }

        public static BarStyle[] values() {
            return (BarStyle[]) $VALUES.clone();
        }

        static {
            BarStyle barStyle = new BarStyle("ONE_WAY", 0, 0);
            ONE_WAY = barStyle;
            BarStyle barStyle2 = new BarStyle("TWO_WAY", 1, 1);
            TWO_WAY = barStyle2;
            BarStyle barStyle3 = new BarStyle("TWO_WAY_COLORFUL", 2, 2);
            TWO_WAY_COLORFUL = barStyle3;
            BarStyle[] barStyleArr = {barStyle, barStyle2, barStyle3};
            $VALUES = barStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(barStyleArr);
        }

        public static BarStyle valueOf(String str) {
            return (BarStyle) Enum.valueOf(BarStyle.class, str);
        }

        public BarStyle(String str, int i, int i2) {
            this.index = i2;
        }
    }

    public final BarStyle getBarStyle() {
        return this.k;
    }

    public final int getCurValue() {
        return this.j;
    }

    public final boolean getDefaultShow() {
        return this.i;
    }

    public final String getDefaultTips() {
        return this.h;
    }

    public final Integer getDefaultValue() {
        return this.g;
    }

    public final InterfaceC2236031CWw getListener() {
        return this.z;
    }

    public final int getMaxValue() {
        return this.e;
    }

    public final int getMinValue() {
        return this.f;
    }

    public final class Line {
        public final Lazy LIZIZ;
        public final Lazy LJIIIIZZ;
        public float LIZ = DuxUnitExtensionKt.LJ(4);
        public Paint LIZJ = new Paint();
        public Paint LIZLLL = new Paint();
        public Paint LJ = new Paint();
        public final float LJFF = DuxUnitExtensionKt.LIZLLL(2.5f);
        public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(962));
        public final float LJII = DuxUnitExtensionKt.LIZLLL(2.25f);

        public final float LIZJ() {
            return LIZIZ() - LIZLLL();
        }

        public final float LIZ() {
            KSAdjustBar kSAdjustBar = KSAdjustBar.this;
            if (kSAdjustBar.c) {
                float height = kSAdjustBar.getHeight();
                Circle circle = KSAdjustBar.this.f13170m;
                return (height - circle.LIZJ) - circle.LIZIZ;
            }
            return kSAdjustBar.getHeight() / 2.0f;
        }

        public final float LIZIZ() {
            float f;
            float f2;
            KSAdjustBar kSAdjustBar = KSAdjustBar.this;
            if (kSAdjustBar.c) {
                float width = (kSAdjustBar.getWidth() - KSAdjustBar.this.getPaddingEnd()) - DuxUnitExtensionKt.LJ(10);
                Circle circle = KSAdjustBar.this.f13170m;
                f = width - circle.LIZ;
                f2 = circle.LIZIZ;
            } else {
                float width2 = kSAdjustBar.getWidth() - KSAdjustBar.this.getPaddingEnd();
                Circle circle2 = KSAdjustBar.this.f13170m;
                f = width2 - circle2.LIZ;
                f2 = circle2.LIZIZ;
            }
            return f - f2;
        }

        public final float LIZLLL() {
            float f;
            float f2;
            KSAdjustBar kSAdjustBar = KSAdjustBar.this;
            if (kSAdjustBar.c) {
                float paddingStart = kSAdjustBar.getPaddingStart() + DuxUnitExtensionKt.LJ(10);
                Circle circle = KSAdjustBar.this.f13170m;
                f = paddingStart + circle.LIZ;
                f2 = circle.LIZIZ;
            } else {
                float paddingStart2 = kSAdjustBar.getPaddingStart();
                Circle circle2 = KSAdjustBar.this.f13170m;
                f = paddingStart2 + circle2.LIZ;
                f2 = circle2.LIZIZ;
            }
            return f + f2;
        }

        public Line() {
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(KSAdjustBar.this, 284));
            this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(KSAdjustBar.this, 815));
        }
    }

    private final int getMagnetSkip() {
        return ((Number) this.f13171t.getValue()).intValue();
    }

    private final int getMaximumVelocity() {
        return ((Number) this.s.getValue()).intValue();
    }

    private final Vibrator getVibrator() {
        return (Vibrator) this.u.getValue();
    }

    public final class Circle {
        public final float LIZ = DuxUnitExtensionKt.LJ(3);
        public float LIZIZ = DuxUnitExtensionKt.LJ(8);
        public float LIZJ = DuxUnitExtensionKt.LJ(3);
        public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(961));
        public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(960));
        public final Lazy LJFF;

        public final float LIZ() {
            float fLIZLLL = KSAdjustBar.this.l.LIZLLL();
            KSAdjustBar kSAdjustBar = KSAdjustBar.this;
            return fLIZLLL + (((kSAdjustBar.j - kSAdjustBar.getMinValue()) / (KSAdjustBar.this.getMaxValue() - KSAdjustBar.this.getMinValue())) * KSAdjustBar.this.l.LIZJ());
        }

        public Circle() {
            this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(KSAdjustBar.this, 814));
        }
    }

    public final void setListener(InterfaceC2236031CWw interfaceC2236031CWw) {
        this.z = interfaceC2236031CWw;
    }

    public final void setCurValue(int i) {
        this.j = i;
        invalidate();
    }

    public final void setDefaultShow(boolean z) {
        this.i = z;
        invalidate();
    }

    public final void setDefaultTips(String str) {
        this.h = str;
        invalidate();
    }

    public final void setDefaultValue(Integer num) {
        this.g = num;
        invalidate();
    }

    public final void setMaxValue(int i) {
        this.e = i;
        invalidate();
    }

    public final void setMinValue(int i) {
        this.f = i;
        invalidate();
    }

    public final int LIZ(float f) {
        float fMax = Math.max(Math.min((f - this.l.LIZLLL()) / this.l.LIZJ(), 1.0f), 0.0f);
        int i = this.e;
        return MathKt__MathJVMKt.roundToInt((fMax * (i - r1)) + this.f);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo == null) {
            return;
        }
        accessibilityNodeInfo.setClassName(SeekBar.class.getName());
        accessibilityNodeInfo.setContentDescription("强度");
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, this.f, this.e, this.j));
    }

    public final class Tips {
        public final Lazy LJI;
        public float LIZ = DuxUnitExtensionKt.LJ(16);
        public final float LIZIZ = DuxUnitExtensionKt.LJ(3);
        public final float LIZJ = DuxUnitExtensionKt.LJ(24);
        public final float LIZLLL = DuxUnitExtensionKt.LJ(36);
        public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(963));
        public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 549));
        public final Rect LJII = new Rect();
        public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));

        public Tips() {
            this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(KSAdjustBar.this, 816));
        }
    }

    public final void setBarStyle(BarStyle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.k = value;
        int i = C2236021CWv.LIZ[value.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                this.w = false;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            this.w = true;
            Line line = this.l;
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#56FFFFFF"));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(this.l.LIZ);
            line.getClass();
            line.LIZJ = paint;
            Line line2 = this.l;
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55"));
            paint2.setStrokeWidth(this.l.LIZ);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            line2.getClass();
            line2.LIZLLL = paint2;
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Line line = this.l;
        line.getClass();
        KSAdjustBar kSAdjustBar = KSAdjustBar.this;
        if (!kSAdjustBar.w) {
            kSAdjustBar.w = true;
            float fLIZLLL = kSAdjustBar.l.LIZLLL();
            float fLIZJ = KSAdjustBar.this.l.LIZJ();
            KSAdjustBar.this.getClass();
            float f = fLIZLLL - (fLIZJ * 0.0f);
            float fLIZIZ = KSAdjustBar.this.l.LIZIZ();
            float fLIZJ2 = KSAdjustBar.this.l.LIZJ();
            KSAdjustBar.this.getClass();
            Line line2 = KSAdjustBar.this.l;
            Paint paint = new Paint();
            KSAdjustBar kSAdjustBar2 = KSAdjustBar.this;
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(line.LIZ);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setShader(new LinearGradient(f, kSAdjustBar2.getHeight() / 2.0f, fLIZIZ + (fLIZJ2 * 0.0f), kSAdjustBar2.getHeight() / 2.0f, kSAdjustBar2.x, kSAdjustBar2.y, Shader.TileMode.CLAMP));
            line2.LJ = paint;
        }
        int i = C2236011CWu.LIZ[KSAdjustBar.this.getBarStyle().ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                canvas.drawLine(line.LIZLLL(), line.LIZ(), line.LIZIZ(), line.LIZ(), line.LJ);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            canvas.drawLine(line.LIZLLL(), line.LIZ(), line.LIZIZ(), line.LIZ(), (Paint) line.LIZIZ.getValue());
            canvas.drawLine(line.LIZLLL(), line.LIZ(), line.LIZIZ(), line.LIZ(), line.LIZJ);
            if (KSAdjustBar.this.getBarStyle() == BarStyle.ONE_WAY) {
                width = line.LIZLLL();
            } else {
                width = KSAdjustBar.this.getWidth() / 2.0f;
            }
            canvas.drawLine(width, line.LIZ(), KSAdjustBar.this.f13170m.LIZ(), line.LIZ(), line.LIZLLL);
        }
        if (KSAdjustBar.this.getDefaultValue() != null) {
            float fLIZLLL2 = KSAdjustBar.this.l.LIZLLL() + (((r6.intValue() - r10.getMinValue()) / (r10.getMaxValue() - r10.getMinValue())) * line.LIZJ());
            canvas.drawCircle(fLIZLLL2, line.LIZ(), line.LJFF, (Paint) line.LJI.getValue());
            canvas.drawCircle(fLIZLLL2, line.LIZ(), line.LJII, (Paint) line.LJIIIIZZ.getValue());
        }
        Circle circle = this.f13170m;
        circle.getClass();
        int i2 = C2236001CWt.LIZ[KSAdjustBar.this.getBarStyle().ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                canvas.drawCircle(circle.LIZ(), KSAdjustBar.this.l.LIZ(), KSAdjustBar.this.f13170m.LIZIZ, (Paint) circle.LJ.getValue());
                canvas.drawCircle(circle.LIZ(), KSAdjustBar.this.l.LIZ(), KSAdjustBar.this.f13170m.LIZIZ, (Paint) circle.LJFF.getValue());
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            canvas.drawCircle(circle.LIZ(), KSAdjustBar.this.l.LIZ(), KSAdjustBar.this.f13170m.LIZIZ, (Paint) circle.LIZLLL.getValue());
            canvas.drawCircle(circle.LIZ(), KSAdjustBar.this.l.LIZ(), KSAdjustBar.this.f13170m.LIZIZ, (Paint) circle.LJ.getValue());
        }
        Tips tips = this.n;
        tips.getClass();
        if (KSAdjustBar.this.c) {
            ((Paint) tips.LJIIIIZZ.getValue()).setAlpha(255);
            String strValueOf = String.valueOf(KSAdjustBar.this.j);
            ((Paint) tips.LJIIIIZZ.getValue()).getTextBounds(strValueOf, 0, strValueOf.length(), tips.LJII);
            Paint.FontMetrics fontMetrics = ((Paint) tips.LJIIIIZZ.getValue()).getFontMetrics();
            float f2 = fontMetrics.bottom;
            float f3 = 2;
            float f4 = ((f2 - fontMetrics.top) / f3) - f2;
            float fLIZ = ((KSAdjustBar.this.f13170m.LIZ() - (tips.LIZLLL / f3)) + (KSAdjustBar.this.f13170m.LIZ() + (tips.LIZLLL / f3))) / 2.0f;
            float f5 = tips.LIZIZ;
            canvas.drawText(strValueOf, fLIZ, ((f5 + (tips.LIZJ + f5)) / 2.0f) + f4, (Paint) tips.LJIIIIZZ.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.view.KSAdjustBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int defaultSize;
        if (this.c) {
            Circle circle = this.f13170m;
            float f = circle.LIZJ + (circle.LIZIZ * 2);
            Tips tips = this.n;
            defaultSize = (int) Math.ceil(f + tips.LIZ + tips.LIZJ + tips.LIZIZ);
        } else {
            defaultSize = View.getDefaultSize(getSuggestedMinimumHeight(), i2);
        }
        setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i), defaultSize);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KSAdjustBar(Context context, AttributeSet attributeSet) {
        BarStyle barStyle;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "KSAdjustBar_<init>_handler");
        this.a = transmitHandler;
        this.d = DuxUnitExtensionKt.LJ(10);
        this.e = 100;
        this.g = 50;
        this.i = true;
        this.j = 50;
        this.k = BarStyle.ONE_WAY;
        Line line = new Line();
        this.l = line;
        Circle circle = new Circle();
        this.f13170m = circle;
        Tips tips = new Tips();
        this.n = tips;
        this.o = -1.0f;
        this.p = -1;
        this.r = -1;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 285));
        this.f13171t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 817));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 818));
        this.v = new C20299614Oh(0);
        this.x = new int[]{-1, -1};
        this.y = new float[]{0.0f, 1.0f};
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040110, R.attr.__res_0x7f04034e, R.attr.__res_0x7f040352, R.attr.__res_0x7f04076f, R.attr.__res_0x7f040dcd, R.attr.__res_0x7f040dce});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.c = typedArrayObtainStyledAttributes.getBoolean(5, false);
            tips.LIZ = typedArrayObtainStyledAttributes.getDimension(4, DuxUnitExtensionKt.LJ(16));
            line.LIZ = typedArrayObtainStyledAttributes.getDimension(3, DuxUnitExtensionKt.LJ(4));
            circle.LIZIZ = typedArrayObtainStyledAttributes.getDimension(2, DuxUnitExtensionKt.LJ(8));
            circle.LIZJ = typedArrayObtainStyledAttributes.getDimension(1, DuxUnitExtensionKt.LJ(3));
            int i = typedArrayObtainStyledAttributes.getInt(0, 0);
            BarStyle[] barStyleArrValues = BarStyle.values();
            int length = barStyleArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    barStyle = barStyleArrValues[i2];
                    if (barStyle.getIndex() == i) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    barStyle = BarStyle.ONE_WAY;
                    break;
                }
            }
            setBarStyle(barStyle);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
