package com.bytedance.ies.xelement.pickview.view;

import X.C0XNL;
import X.HandlerC2294871ElO;
import X.InterfaceC2294861ElN;
import X.InterfaceC2294911ElS;
import X.InterfaceC2294921ElT;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.pickview.LynxPickerViewColumn;
import com.bytedance.ies.xelement.pickview.view.WheelView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes46.dex */
public final class WheelView extends View {
    public static final String[] L0 = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};
    public float A;
    public boolean B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int G;
    public int H;
    public final TransmitHandler H0;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f7832J;
    public int K;
    public int L;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public float f7833O;
    public long P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public final float U;
    public boolean V;
    public LocalizeAdapter W;
    public DividerType a;
    public Context b;
    public HandlerC2294871ElO c;
    public GestureDetector d;
    public InterfaceC2294861ElN e;
    public boolean f;
    public final boolean g;
    public final ScheduledExecutorService h;
    public ScheduledFuture<?> i;
    public Paint j;
    public Paint k;
    public Paint l;

    /* renamed from: m, reason: collision with root package name */
    public Paint f7834m;
    public InterfaceC2294911ElS n;
    public String o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float f7835t;
    public float u;
    public Typeface v;
    public int w;
    public int x;
    public int y;
    public int z;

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

    public final InterfaceC2294911ElS getAdapter() {
        return this.n;
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.c;
    }

    public int getInitPosition() {
        return this.G;
    }

    public float getItemHeight() {
        return this.f7835t;
    }

    public float getTotalScrollY() {
        return this.F;
    }

    public int getItemDefaultOrUserHeight() {
        float f = this.u;
        if (f > 0.0f) {
            return (int) f;
        }
        return (int) this.f7835t;
    }

    public int getItemsCount() {
        InterfaceC2294911ElS interfaceC2294911ElS = this.n;
        if (interfaceC2294911ElS != null) {
            return interfaceC2294911ElS.LIZ();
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
        InterfaceC2294911ElS interfaceC2294911ElS = this.n;
        if (interfaceC2294911ElS == null) {
            return 0;
        }
        if (this.B && ((i = this.H) < 0 || i >= interfaceC2294911ElS.LIZ())) {
            return Math.max(0, Math.min(Math.abs(Math.abs(this.H) - this.n.LIZ()), this.n.LIZ() - 1));
        }
        return Math.max(0, Math.min(this.H, this.n.LIZ() - 1));
    }

    public final void LIZLLL() {
        String str;
        if (this.n == null) {
            return;
        }
        Rect rect = new Rect();
        for (int i = 0; i < this.n.LIZ(); i++) {
            String strLIZIZ = LIZIZ(this.n.getItem(i));
            this.k.getTextBounds(strLIZIZ, 0, strLIZIZ.length(), rect);
            int iWidth = rect.width();
            if (iWidth > this.q) {
                this.q = iWidth;
            }
        }
        LocalizeAdapter localizeAdapter = this.W;
        if (localizeAdapter == null || (str = localizeAdapter.localize().get("wheel_text_bound_text")) == null || str.isEmpty()) {
            str = "Week";
        }
        this.k.getTextBounds(str, 0, 2, rect);
        int iHeight = rect.height() + 2;
        this.r = iHeight;
        this.f7835t = this.A * iHeight;
        float f = this.u;
        if (f > 0.0f) {
            this.f7835t = f;
        }
        int i2 = (int) (this.f7835t * (this.f7832J - 1));
        this.K = (int) ((i2 * 2) / 3.141592653589793d);
        this.M = (int) (i2 / 3.141592653589793d);
        this.L = View.MeasureSpec.getSize(this.Q);
        float f2 = this.K;
        float f3 = this.f7835t;
        this.C = (f2 - f3) / 2.0f;
        float f4 = (f2 + f3) / 2.0f;
        this.D = f4;
        this.E = (f4 - ((f3 - this.r) / 2.0f)) - this.U;
        if (this.G == -1) {
            if (this.B) {
                this.G = (this.n.LIZ() + 1) / 2;
            } else {
                this.G = 0;
            }
        }
        this.I = this.G;
    }

    public void setAlphaGradient(boolean z) {
        this.V = z;
    }

    public final void setCyclic(boolean z) {
        this.B = z;
    }

    public void setDividerType(DividerType dividerType) {
        this.a = dividerType;
    }

    public void setGravity(int i) {
        this.R = i;
    }

    public void setIsOptions(boolean z) {
        this.f = z;
    }

    public void setLabel(String str) {
        this.o = str;
    }

    public void setLocalizeAdapter(LocalizeAdapter localizeAdapter) {
        this.W = localizeAdapter;
    }

    public final void setOnItemSelectedListener(InterfaceC2294861ElN interfaceC2294861ElN) {
        this.e = interfaceC2294861ElN;
    }

    public void setTotalScrollY(float f) {
        this.F = f;
    }

    public void setUserItemHeight(int i) {
        this.u = i;
    }

    public void setDividerColor(int i) {
        this.y = i;
        this.l.setColor(i);
    }

    public void setTextColorCenter(int i) {
        this.x = i;
        this.k.setColor(i);
    }

    public void setTextColorOut(int i) {
        this.w = i;
        this.j.setColor(i);
    }

    public final void setCenterWeight(String str) {
        if (str.contains("bold")) {
            this.k.setFakeBoldText(true);
        }
    }

    public final void setCurrentIndex(int i) {
        this.H = i;
        this.G = i;
        this.F = 0.0f;
        invalidate();
    }

    public void setDividerWidth(int i) {
        this.z = i;
        this.l.setStrokeWidth(i);
    }

    public void setTextXOffset(int i) {
        this.s = i;
        if (i != 0) {
            this.k.setTextScaleX(1.0f);
        }
    }

    public final void setTypeface(Typeface typeface) {
        this.v = typeface;
        this.j.setTypeface(typeface);
        this.k.setTypeface(this.v);
    }

    public void setItemsVisibleCount(int i) {
        if (i % 2 == 0) {
            i++;
        }
        int i2 = i + 2;
        if (this.f7832J != i2) {
            this.f7832J = i2;
            LIZLLL();
            invalidate();
        }
    }

    public void setLineSpacingMultiplier(float f) {
        if (f != 0.0f) {
            this.A = f;
            if (f < 1.0f) {
                this.A = 1.0f;
            } else {
                if (f <= 4.0f) {
                    return;
                }
                this.A = 4.0f;
            }
        }
    }

    public void setMaskColor(int i) {
        if (this.f7834m == null) {
            this.f7834m = new Paint();
        }
        this.f7834m.setColor(i);
    }

    public final void setTextSizePx(int i) {
        if (i > 0.0f) {
            this.p = i;
            this.j.setTextSize(i);
            this.k.setTextSize(this.p);
        }
    }

    public static String LIZIZ(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof InterfaceC2294921ElT) {
            return ((InterfaceC2294921ElT) obj).LIZ();
        }
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue >= 0 && iIntValue < 10) {
                return L0[iIntValue];
            }
            return String.valueOf(iIntValue);
        }
        return obj.toString();
    }

    public final int LIZJ(int i) {
        if (i < 0) {
            return LIZJ(i + this.n.LIZ());
        }
        if (i <= this.n.LIZ() - 1) {
            return i;
        }
        return LIZJ(i - this.n.LIZ());
    }

    public final void LJFF(ACTION action) {
        LIZ();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f = this.F;
            float f2 = this.f7835t;
            int i = (int) (((f % f2) + f2) % f2);
            this.N = i;
            if (i > f2 / 2.0f) {
                this.N = (int) (f2 - i);
            } else {
                this.N = -i;
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.h;
        final int i2 = this.N;
        this.i = scheduledExecutorService.scheduleWithFixedDelay(new TransmitTimerTask(this, i2) { // from class: X.1ElP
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
                if (!wheelView2.B) {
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

    public final void setAdapter(InterfaceC2294911ElS interfaceC2294911ElS) {
        this.n = interfaceC2294911ElS;
        int iLIZ = interfaceC2294911ElS.LIZ();
        if (iLIZ == 0) {
            setCurrentIndex(0);
        } else {
            int i = this.H;
            int i2 = iLIZ - 1;
            if (i > i2) {
                setCurrentIndex(i2);
            } else if (i < 0) {
                setCurrentIndex(0);
            }
        }
        LIZLLL();
        invalidate();
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            int i = (int) (this.b.getResources().getDisplayMetrics().density * f);
            this.p = i;
            this.j.setTextSize(i);
            this.k.setTextSize(this.p);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.n != null) {
            boolean zOnTouchEvent = this.d.onTouchEvent(motionEvent);
            float f = (-this.G) * this.f7835t;
            float fLIZ = ((this.n.LIZ() - 1) - this.G) * this.f7835t;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 2) {
                    if (!zOnTouchEvent) {
                        float y = motionEvent.getY();
                        float f2 = this.M;
                        double dAcos = Math.acos((f2 - y) / f2) * this.M;
                        float f3 = this.f7835t;
                        this.N = (int) (((((int) ((dAcos + (f3 / 2.0f)) / f3)) - (this.f7832J / 2)) * f3) - (((this.F % f3) + f3) % f3));
                        if (System.currentTimeMillis() - this.P > 120) {
                            LJFF(ACTION.DAGGLE);
                        } else {
                            LJFF(ACTION.CLICK);
                        }
                    }
                } else {
                    float rawY = this.f7833O - motionEvent.getRawY();
                    this.f7833O = motionEvent.getRawY();
                    float f4 = this.F + rawY;
                    this.F = f4;
                    if (!this.B) {
                        float f5 = this.f7835t * 0.25f;
                        if ((f4 - f5 < f && rawY < 0.0f) || (f5 + f4 > fLIZ && rawY > 0.0f)) {
                            this.F = f4 - rawY;
                        }
                        z = true;
                    }
                }
            } else {
                this.P = System.currentTimeMillis();
                LIZ();
                this.f7833O = motionEvent.getRawY();
            }
            if (motionEvent.getAction() != 0) {
                invalidate();
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic5.v.whe", "com_bytedance_ies_xelement_pickview_view_WheelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public WheelView(Context context) {
        super(context, null);
        this.g = true;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        this.v = Typeface.MONOSPACE;
        this.A = 1.6f;
        this.f7832J = 0;
        this.N = 0;
        this.f7833O = 0.0f;
        this.P = 0L;
        this.R = 17;
        this.S = 0;
        this.T = 0;
        this.V = false;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WheelView_<init>_mHandler");
        this.H0 = transmitHandler;
        this.p = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070743);
        float f = getResources().getDisplayMetrics().density;
        if (f < 1.0f) {
            this.U = 2.4f;
        } else if (1.0f <= f && f < 2.0f) {
            this.U = 4.0f;
        } else if (2.0f <= f && f < 3.0f) {
            this.U = 6.0f;
        } else if (f >= 3.0f) {
            this.U = f * 2.5f;
        }
        this.R = 17;
        this.w = ViewCompat.MEASURED_STATE_MASK;
        this.x = ViewCompat.MEASURED_STATE_MASK;
        this.y = ViewCompat.MEASURED_STATE_MASK;
        this.z = 2;
        this.u = context.getResources().getDimension(R.dimen.__res_0x7f070742);
        float f2 = this.A;
        if (f2 < 1.0f) {
            this.A = 1.0f;
        } else if (f2 > 4.0f) {
            this.A = 4.0f;
        }
        this.b = context;
        TransmitHandler transmitHandler2 = new TransmitHandler(this) { // from class: X.1ElO
            public final WheelView r;

            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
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
                                    wheelView.H0.postDelayed(new Runnable() { // from class: X.1ElK
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            LynxPickerViewColumn.m547createView$lambda1(((C2294821ElJ) wheelView.e).LIZ, wheelView.getCurrentItem());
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
        QmiHandler.setName2(transmitHandler2, "WheelView_initLoopView_handler");
        this.c = (HandlerC2294871ElO) transmitHandler2;
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener(this) { // from class: X.1ElR
            public final WheelView a;

            {
                this.a = this;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
                WheelView wheelView = this.a;
                wheelView.LIZ();
                wheelView.i = wheelView.h.scheduleWithFixedDelay(new TransmitTimerTask(wheelView, f4) { // from class: X.1ElQ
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
                        if (!wheelView3.B) {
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
        };
        TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler3, "WheelView_initLoopView");
        GestureDetector gestureDetector = new GestureDetector(context, simpleOnGestureListener, transmitHandler3);
        this.d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.B = true;
        this.F = 0.0f;
        this.G = -1;
        Paint paint = new Paint();
        this.j = paint;
        paint.setColor(this.w);
        this.j.setAntiAlias(true);
        this.j.setTypeface(this.v);
        this.j.setTextSize(this.p);
        Paint paint2 = new Paint();
        this.k = paint2;
        paint2.setColor(this.x);
        this.k.setAntiAlias(true);
        this.k.setTextScaleX(1.1f);
        this.k.setTypeface(this.v);
        this.k.setTextSize(this.p);
        Paint paint3 = new Paint();
        this.l = paint3;
        paint3.setColor(this.y);
        this.l.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.f7834m = paint4;
        paint4.setColor(UserPublishActiveness.INVALID_VALUE);
        setLayerType(1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x03e2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 1168
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.pickview.view.WheelView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.Q = i;
        LIZLLL();
        setMeasuredDimension(this.L, this.K);
    }

    public final void LJ(float f, float f2) {
        int i;
        int iAbs;
        int i2 = this.s;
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
        if (this.V) {
            iAbs = (int) (((90.0f - Math.abs(f2)) / 90.0f) * 255.0f);
        } else {
            iAbs = 255;
        }
        this.j.setAlpha(iAbs);
    }
}
