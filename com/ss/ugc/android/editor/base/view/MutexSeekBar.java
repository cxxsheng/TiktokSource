package com.ss.ugc.android.editor.base.view;

import X.C0SVC;
import X.C0SVE;
import X.C0SW2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import com.ss.ugc.android.editor.base.view.MutexSeekBar;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MutexSeekBar extends View {
    public static final float F = C0SW2.LIZ(1.5f);
    public static final float G = C0SW2.LIZ(3.0f);
    public static final float H = C0SW2.LIZ(20.0f);
    public static final float I;

    /* renamed from: J, reason: collision with root package name */
    public static final float f14133J;
    public static final float K;
    public static final float L;
    public static final float M;
    public static final float N;

    /* renamed from: O, reason: collision with root package name */
    public static final int f14134O;
    public static final int P;
    public int A;
    public boolean B;
    public boolean C;
    public Position D;
    public final C0SVC E;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public int i;
    public int j;
    public int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f14135m;
    public final RectF n;
    public final Region o;
    public final Region p;
    public TouchArea q;
    public TouchArea r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float f14136t;
    public float u;
    public boolean v;
    public boolean w;
    public final int x;
    public final int y;
    public int z;

    public final void setOnIndicatorChangedListener(C0SVE l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TouchArea {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TouchArea[] $VALUES;
        public static final TouchArea LEFT_INDICATOR;
        public static final TouchArea OTHER;
        public static final TouchArea RIGHT_INDICATOR;

        public static EnumEntries<TouchArea> getEntries() {
            return $ENTRIES;
        }

        public static TouchArea[] values() {
            return (TouchArea[]) $VALUES.clone();
        }

        static {
            TouchArea touchArea = new TouchArea("LEFT_INDICATOR", 0);
            LEFT_INDICATOR = touchArea;
            TouchArea touchArea2 = new TouchArea("RIGHT_INDICATOR", 1);
            RIGHT_INDICATOR = touchArea2;
            TouchArea touchArea3 = new TouchArea("OTHER", 2);
            OTHER = touchArea3;
            TouchArea[] touchAreaArr = {touchArea, touchArea2, touchArea3};
            $VALUES = touchAreaArr;
            $ENTRIES = EnumEntriesKt.enumEntries(touchAreaArr);
        }

        public static TouchArea valueOf(String str) {
            return (TouchArea) Enum.valueOf(TouchArea.class, str);
        }

        public TouchArea(String str, int i) {
        }
    }

    static {
        float fLIZ = C0SW2.LIZ(20.0f);
        I = fLIZ;
        float fLIZ2 = C0SW2.LIZ(16.0f);
        f14133J = fLIZ2;
        K = C0SW2.LIZ(1.0f);
        L = C0SW2.LIZ(1.5f);
        float fLIZ3 = C0SW2.LIZ(6.5f);
        M = fLIZ3;
        N = C0SW2.LIZ(2.0f);
        f14134O = C0SW2.LIZ(200.0f);
        P = (int) (C0SW2.LIZ(30.0f) + (fLIZ3 * 2) + fLIZ2 + fLIZ);
    }

    public final void setEnableLeftIndicator(boolean z) {
        this.B = z;
        if (!z) {
            this.z = 0;
        }
        postInvalidate();
    }

    public final void setEnableRightIndicator(boolean z) {
        this.C = z;
        if (!z) {
            this.A = 0;
        }
        postInvalidate();
    }

    public final void setProcessTextPosition(Position position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.D = position;
        postInvalidate();
    }

    public final void setDesireTouchArea(TouchArea touchArea) {
        Intrinsics.checkNotNullParameter(touchArea, "touchArea");
        TouchArea touchArea2 = TouchArea.LEFT_INDICATOR;
        if (touchArea == touchArea2 && this.A == this.y) {
            this.q = TouchArea.RIGHT_INDICATOR;
        } else if (touchArea == TouchArea.RIGHT_INDICATOR && this.z == this.y) {
            this.q = touchArea2;
        } else {
            this.q = touchArea;
        }
        this.r = touchArea;
        postInvalidate();
    }

    private final void setUp(Context context) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061497);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = -7829368;
        }
        this.i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setStrokeWidth(N);
        this.b.setStyle(Paint.Style.FILL_AND_STROKE);
        this.b.setColor(this.j);
        this.b.setStrokeCap(Paint.Cap.ROUND);
        this.b.setStrokeJoin(Paint.Join.ROUND);
        this.d.setStyle(Paint.Style.FILL_AND_STROKE);
        this.d.setColor(this.j);
        Paint paint = this.d;
        float f = K;
        paint.setStrokeWidth(f);
        this.d.setStrokeCap(Paint.Cap.ROUND);
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setColor(this.l);
        Paint paint2 = this.f;
        float f2 = L;
        paint2.setStrokeWidth(f2);
        this.f.setStrokeCap(Paint.Cap.ROUND);
        this.c.setStyle(Paint.Style.FILL_AND_STROKE);
        this.c.setColor(this.k);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.c.setStrokeJoin(Paint.Join.ROUND);
        this.e.setStyle(Paint.Style.FILL_AND_STROKE);
        this.e.setColor(this.k);
        this.e.setStrokeWidth(f);
        this.e.setStrokeCap(Paint.Cap.ROUND);
        this.g.setStyle(Paint.Style.STROKE);
        this.g.setColor(this.l);
        this.g.setStrokeWidth(f2);
        this.g.setStrokeCap(Paint.Cap.ROUND);
        this.h.setTextSize(C0SW2.LIZ(12.0f));
        this.h.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x016e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r24) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.base.view.MutexSeekBar.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if (r2 != 3) goto L13;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.base.view.MutexSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        int size2;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824) {
            size = View.MeasureSpec.getSize(i);
        } else {
            size = f14134O;
        }
        if (mode2 == 1073741824) {
            size2 = View.MeasureSpec.getSize(i2);
        } else {
            size2 = P;
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0SVC] */
    public MutexSeekBar(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        this.g = new Paint(1);
        this.h = new Paint(1);
        this.i = -7829368;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fe6646");
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5e76ee");
        this.l = -1;
        this.f14135m = new RectF();
        this.n = new RectF();
        this.o = new Region();
        this.p = new Region();
        TouchArea touchArea = TouchArea.OTHER;
        this.q = touchArea;
        this.r = touchArea;
        this.v = true;
        this.w = true;
        this.x = 1;
        this.y = 100;
        this.B = true;
        this.C = true;
        this.D = Position.UP;
        this.E = new Runnable() { // from class: X.0SVC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutexSeekBar mutexSeekBar = this.a;
                mutexSeekBar.v = false;
                mutexSeekBar.w = false;
                mutexSeekBar.invalidate();
            }
        };
        setUp(context);
    }

    public final void LIZ(float f, float f2, float f3, float f4, float f5, Canvas canvas) {
        float f6;
        canvas.drawCircle(f, f3, M, this.f);
        RectF rectF = this.f14135m;
        float f7 = H;
        float f8 = 2;
        float f9 = f2 - 1;
        rectF.set((f - (f7 / f8)) + f5, f9, (f7 / f8) + f + f5, I + f9);
        String strValueOf = String.valueOf(this.z);
        if (this.v) {
            float fMeasureText = this.h.measureText(strValueOf);
            if (this.D == Position.UP) {
                f6 = f4 + this.h.getFontMetrics().descent;
            } else {
                f6 = f4 - this.h.getFontMetrics().descent;
            }
            canvas.drawText(strValueOf, f - (fMeasureText / 2.0f), f6, this.h);
        }
    }

    public final void LIZIZ(float f, float f2, float f3, float f4, float f5, Canvas canvas) {
        float f6;
        canvas.drawCircle(f, f3, M, this.g);
        RectF rectF = this.n;
        float f7 = H;
        float f8 = 2;
        float f9 = f2 - 1;
        rectF.set((f - (f7 / f8)) + f5, f9, (f7 / f8) + f + f5, I + f9);
        String strValueOf = String.valueOf(this.A);
        if (this.w) {
            float fMeasureText = this.h.measureText(strValueOf);
            if (this.D == Position.UP) {
                f6 = f4 + this.h.getFontMetrics().descent;
            } else {
                f6 = f4 - this.h.getFontMetrics().descent;
            }
            canvas.drawText(strValueOf, f - (fMeasureText / 2.0f), f6, this.h);
        }
    }
}
