package com.bytedance.ies.xelement.picker.view;

import X.HandlerC2294951ElW;
import X.InterfaceC2294981ElZ;
import X.InterfaceC2294991Ela;
import X.InterfaceC2295001Elb;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.picker.view.WheelView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class WheelView extends View {
    public static final String[] V = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};
    public float A;
    public float B;
    public float C;
    public float D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f7828J;
    public int K;
    public int L;
    public float M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public int f7829O;
    public int P;
    public int Q;
    public int R;
    public final float S;
    public boolean T;
    public LocalizeAdapter U;
    public DividerType a;
    public Context b;
    public HandlerC2294951ElW c;
    public GestureDetector d;
    public InterfaceC2295001Elb e;
    public boolean f;
    public boolean g;
    public final ScheduledExecutorService h;
    public ScheduledFuture<?> i;
    public Paint j;
    public Paint k;
    public Paint l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC2294981ElZ f7830m;
    public String n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public Typeface f7831t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float y;
    public boolean z;

    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    public final InterfaceC2294981ElZ getAdapter() {
        return this.f7830m;
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.c;
    }

    public int getInitPosition() {
        return this.E;
    }

    public float getItemHeight() {
        return this.s;
    }

    public float getTotalScrollY() {
        return this.D;
    }

    public int getItemsCount() {
        InterfaceC2294981ElZ interfaceC2294981ElZ = this.f7830m;
        if (interfaceC2294981ElZ != null) {
            return interfaceC2294981ElZ.LIZ();
        }
        return 0;
    }

    public final void LIZ() {
        ScheduledFuture<?> scheduledFuture = this.i;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.i.cancel(true);
            this.i = null;
        }
    }

    public final int getCurrentItem() {
        int i;
        InterfaceC2294981ElZ interfaceC2294981ElZ = this.f7830m;
        if (interfaceC2294981ElZ == null) {
            return 0;
        }
        if (this.z && ((i = this.F) < 0 || i >= interfaceC2294981ElZ.LIZ())) {
            return Math.max(0, Math.min(Math.abs(Math.abs(this.F) - this.f7830m.LIZ()), this.f7830m.LIZ() - 1));
        }
        return Math.max(0, Math.min(this.F, this.f7830m.LIZ() - 1));
    }

    public final void LIZLLL() {
        String str;
        if (this.f7830m == null) {
            return;
        }
        Rect rect = new Rect();
        for (int i = 0; i < this.f7830m.LIZ(); i++) {
            String strLIZIZ = LIZIZ(this.f7830m.getItem(i));
            this.k.getTextBounds(strLIZIZ, 0, strLIZIZ.length(), rect);
            int iWidth = rect.width();
            if (iWidth > this.p) {
                this.p = iWidth;
            }
        }
        LocalizeAdapter localizeAdapter = this.U;
        if (localizeAdapter == null || (str = localizeAdapter.localize().get("wheel_text_bound_text")) == null || str.isEmpty()) {
            str = "Week";
        }
        this.k.getTextBounds(str, 0, 2, rect);
        int iHeight = rect.height() + 2;
        this.q = iHeight;
        float f = this.y * iHeight;
        this.s = f;
        this.I = (int) ((r3 * 2) / 3.141592653589793d);
        this.K = (int) (((int) (f * (this.H - 1))) / 3.141592653589793d);
        this.f7828J = View.MeasureSpec.getSize(this.f7829O);
        float f2 = this.I;
        float f3 = this.s;
        this.A = (f2 - f3) / 2.0f;
        float f4 = (f2 + f3) / 2.0f;
        this.B = f4;
        this.C = (f4 - ((f3 - this.q) / 2.0f)) - this.S;
        if (this.E == -1) {
            if (this.z) {
                this.E = (this.f7830m.LIZ() + 1) / 2;
            } else {
                this.E = 0;
            }
        }
        this.G = this.E;
    }

    public void setAlphaGradient(boolean z) {
        this.T = z;
    }

    public final void setCyclic(boolean z) {
        this.z = z;
    }

    public void setDividerType(DividerType dividerType) {
        this.a = dividerType;
    }

    public void setGravity(int i) {
        this.P = i;
    }

    public void setIsOptions(boolean z) {
        this.f = z;
    }

    public void setLabel(String str) {
        this.n = str;
    }

    public void setLocalizeAdapter(LocalizeAdapter localizeAdapter) {
        this.U = localizeAdapter;
    }

    public final void setOnItemSelectedListener(InterfaceC2295001Elb interfaceC2295001Elb) {
        this.e = interfaceC2295001Elb;
    }

    public void setTotalScrollY(float f) {
        this.D = f;
    }

    public void setDividerColor(int i) {
        this.w = i;
        this.l.setColor(i);
    }

    public void setTextColorCenter(int i) {
        this.v = i;
        this.k.setColor(i);
    }

    public void setTextColorOut(int i) {
        this.u = i;
        this.j.setColor(i);
    }

    public final void setAdapter(InterfaceC2294981ElZ interfaceC2294981ElZ) {
        this.f7830m = interfaceC2294981ElZ;
        LIZLLL();
        invalidate();
    }

    public final void setCurrentIndex(int i) {
        this.F = i;
        this.E = i;
        this.D = 0.0f;
        invalidate();
    }

    public void setDividerWidth(int i) {
        this.x = i;
        this.l.setStrokeWidth(i);
    }

    public void setItemsVisibleCount(int i) {
        if (i % 2 == 0) {
            i++;
        }
        this.H = i + 2;
    }

    public void setTextXOffset(int i) {
        this.r = i;
        if (i != 0) {
            this.k.setTextScaleX(1.0f);
        }
    }

    public final void setTypeface(Typeface typeface) {
        this.f7831t = typeface;
        this.j.setTypeface(typeface);
        this.k.setTypeface(this.f7831t);
    }

    public void setLineSpacingMultiplier(float f) {
        if (f != 0.0f) {
            this.y = f;
            if (f < 1.0f) {
                this.y = 1.0f;
            } else {
                if (f <= 4.0f) {
                    return;
                }
                this.y = 4.0f;
            }
        }
    }

    public static String LIZIZ(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof InterfaceC2294991Ela) {
            return ((InterfaceC2294991Ela) obj).LIZ();
        }
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue >= 0 && iIntValue < 10) {
                return V[iIntValue];
            }
            return String.valueOf(iIntValue);
        }
        return obj.toString();
    }

    public final int LIZJ(int i) {
        if (i < 0) {
            return LIZJ(i + this.f7830m.LIZ());
        }
        if (i <= this.f7830m.LIZ() - 1) {
            return i;
        }
        return LIZJ(i - this.f7830m.LIZ());
    }

    public final void LJFF(ACTION action) {
        LIZ();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f = this.D;
            float f2 = this.s;
            int i = (int) (((f % f2) + f2) % f2);
            this.L = i;
            if (i > f2 / 2.0f) {
                this.L = (int) (f2 - i);
            } else {
                this.L = -i;
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.h;
        final int i2 = this.L;
        this.i = scheduledExecutorService.scheduleWithFixedDelay(new TransmitTimerTask(this, i2) { // from class: X.1ElU
            public CallbackRunnable _d_p;
            public int b = UserPublishActiveness.INVALID_VALUE;
            public int c;
            public final int d;
            public final WheelView e;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public final void LIZ() {
                if (this.b == Integer.MAX_VALUE) {
                    this.b = this.d;
                }
                int i3 = this.b;
                int i4 = (int) (i3 * 0.1f);
                this.c = i4;
                if (i4 == 0) {
                    if (i3 < 0) {
                        this.c = -1;
                    } else {
                        this.c = 1;
                    }
                }
                if (Math.abs(i3) <= 1) {
                    this.e.LIZ();
                    this.e.getHandler().sendEmptyMessage(3000);
                    return;
                }
                WheelView wheelView = this.e;
                wheelView.setTotalScrollY(wheelView.getTotalScrollY() + this.c);
                WheelView wheelView2 = this.e;
                if (!wheelView2.z) {
                    float itemHeight = wheelView2.getItemHeight();
                    float itemsCount = ((this.e.getItemsCount() - 1) - this.e.getInitPosition()) * itemHeight;
                    if (this.e.getTotalScrollY() <= (-this.e.getInitPosition()) * itemHeight || this.e.getTotalScrollY() >= itemsCount) {
                        WheelView wheelView3 = this.e;
                        wheelView3.setTotalScrollY(wheelView3.getTotalScrollY() - this.c);
                        this.e.LIZ();
                        this.e.getHandler().sendEmptyMessage(3000);
                        return;
                    }
                }
                this.e.getHandler().sendEmptyMessage(1000);
                this.b -= this.c;
            }

            {
                this.e = this;
                this.d = i2;
            }
        }, 0L, 10L, TimeUnit.MILLISECONDS);
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            int i = (int) (this.b.getResources().getDisplayMetrics().density * f);
            this.o = i;
            this.j.setTextSize(i);
            this.k.setTextSize(this.o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.picker.view.WheelView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x03e2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 1132
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.picker.view.WheelView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.f7829O = i;
        LIZLLL();
        setMeasuredDimension(this.f7828J, this.I);
    }

    public final void LJ(float f, float f2) {
        int i;
        int iAbs;
        int i2 = this.r;
        int i3 = -1;
        if (i2 > 0) {
            i = 1;
        } else if (i2 < 0) {
            i = -1;
        } else {
            i = 0;
        }
        Paint paint = this.j;
        if (f2 <= 0.0f) {
            i3 = 1;
        }
        paint.setTextSkewX(i * i3 * 0.5f * f);
        if (this.T) {
            iAbs = (int) (((90.0f - Math.abs(f2)) / 90.0f) * 255.0f);
        } else {
            iAbs = 255;
        }
        this.j.setAlpha(iAbs);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = true;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        this.f7831t = Typeface.MONOSPACE;
        this.y = 1.6f;
        this.H = 11;
        this.L = 0;
        this.M = 0.0f;
        this.N = 0L;
        this.P = 17;
        this.Q = 0;
        this.R = 0;
        this.T = false;
        this.o = getResources().getDimensionPixelSize(R.dimen.__res_0x7f07073d);
        float f = getResources().getDisplayMetrics().density;
        if (f < 1.0f) {
            this.S = 2.4f;
        } else if (1.0f <= f && f < 2.0f) {
            this.S = 4.0f;
        } else if (2.0f <= f && f < 3.0f) {
            this.S = 6.0f;
        } else if (f >= 3.0f) {
            this.S = f * 2.5f;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0409a4, R.attr.__res_0x7f0409a5, R.attr.__res_0x7f0409a6, R.attr.__res_0x7f0409a7, R.attr.__res_0x7f0409a8, R.attr.__res_0x7f0409a9, R.attr.__res_0x7f0409aa}, 0, 0);
            this.P = typedArrayObtainStyledAttributes.getInt(2, 17);
            this.u = typedArrayObtainStyledAttributes.getColor(5, -5723992);
            this.v = typedArrayObtainStyledAttributes.getColor(4, -14013910);
            this.w = typedArrayObtainStyledAttributes.getColor(0, -2763307);
            this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 2);
            this.o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, this.o);
            this.y = typedArrayObtainStyledAttributes.getFloat(3, this.y);
            typedArrayObtainStyledAttributes.recycle();
        }
        float f2 = this.y;
        if (f2 < 1.0f) {
            this.y = 1.0f;
        } else if (f2 > 4.0f) {
            this.y = 4.0f;
        }
        this.b = context;
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.1ElW
            public final WheelView r;

            {
                this.r = this;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    int i = message.what;
                    if (i != 1000) {
                        if (i != 2000) {
                            if (i == 3000) {
                                final WheelView wheelView = this.r;
                                if (wheelView.e != null) {
                                    TimonTransmit.android_view_View_postDelayed(wheelView, new Runnable() { // from class: X.1ElY
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            WheelView wheelView2 = wheelView;
                                            wheelView2.e.onItemSelected(wheelView2.getCurrentItem());
                                        }
                                    }, 200L);
                                }
                            }
                        } else {
                            this.r.LJFF(WheelView.ACTION.FLING);
                        }
                    } else {
                        this.r.invalidate();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "WheelView_initLoopView_handler");
        this.c = (HandlerC2294951ElW) transmitHandler;
        GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener(this) { // from class: X.1ElX
            public final WheelView a;

            {
                this.a = this;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
                WheelView wheelView = this.a;
                wheelView.LIZ();
                wheelView.i = wheelView.h.scheduleWithFixedDelay(new TransmitTimerTask(wheelView, f4) { // from class: X.1ElV
                    public CallbackRunnable _d_p;
                    public float b = 2.14748365E9f;
                    public final float c;
                    public final WheelView d;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            LIZ();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }

                    public final void LIZ() {
                        if (this.b == 2.14748365E9f) {
                            float f5 = 2000.0f;
                            if (Math.abs(this.c) > 2000.0f) {
                                if (this.c <= 0.0f) {
                                    f5 = -2000.0f;
                                }
                                this.b = f5;
                            } else {
                                this.b = this.c;
                            }
                        }
                        if (Math.abs(this.b) >= 0.0f && Math.abs(this.b) <= 20.0f) {
                            this.d.LIZ();
                            this.d.getHandler().sendEmptyMessage(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                            return;
                        }
                        int i = (int) (this.b / 100.0f);
                        WheelView wheelView2 = this.d;
                        float f6 = i;
                        wheelView2.setTotalScrollY(wheelView2.getTotalScrollY() - f6);
                        WheelView wheelView3 = this.d;
                        if (!wheelView3.z) {
                            float itemHeight = wheelView3.getItemHeight();
                            float totalScrollY = (-this.d.getInitPosition()) * itemHeight;
                            float itemsCount = ((this.d.getItemsCount() - 1) - this.d.getInitPosition()) * itemHeight;
                            double d = itemHeight * 0.25d;
                            if (this.d.getTotalScrollY() - d < totalScrollY) {
                                totalScrollY = this.d.getTotalScrollY() + f6;
                            } else if (this.d.getTotalScrollY() + d > itemsCount) {
                                itemsCount = this.d.getTotalScrollY() + f6;
                            }
                            if (this.d.getTotalScrollY() <= totalScrollY) {
                                this.b = 40.0f;
                                this.d.setTotalScrollY((int) totalScrollY);
                            } else if (this.d.getTotalScrollY() >= itemsCount) {
                                this.d.setTotalScrollY((int) itemsCount);
                                this.b = -40.0f;
                            }
                        }
                        float f7 = this.b;
                        if (f7 < 0.0f) {
                            this.b = f7 + 20.0f;
                        } else {
                            this.b = f7 - 20.0f;
                        }
                        this.d.getHandler().sendEmptyMessage(1000);
                    }

                    {
                        this.d = wheelView;
                        this.c = f4;
                    }
                }, 0L, 5L, TimeUnit.MILLISECONDS);
                return true;
            }
        });
        this.d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.z = true;
        this.D = 0.0f;
        this.E = -1;
        Paint paint = new Paint();
        this.j = paint;
        paint.setColor(this.u);
        this.j.setAntiAlias(true);
        this.j.setTypeface(this.f7831t);
        this.j.setTextSize(this.o);
        Paint paint2 = new Paint();
        this.k = paint2;
        paint2.setColor(this.v);
        this.k.setAntiAlias(true);
        this.k.setTextScaleX(1.1f);
        this.k.setTypeface(this.f7831t);
        this.k.setTextSize(this.o);
        Paint paint3 = new Paint();
        this.l = paint3;
        paint3.setColor(this.w);
        this.l.setAntiAlias(true);
        setLayerType(1, null);
    }
}
