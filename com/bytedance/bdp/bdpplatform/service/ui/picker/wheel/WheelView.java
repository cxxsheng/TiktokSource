package com.bytedance.bdp.bdpplatform.service.ui.picker.wheel;

import X.C0XNL;
import X.C2295991EnC;
import X.C2296001EnD;
import X.HandlerC2295981EnB;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.WheelView;
import com.bytedance.bdp.serviceapi.defaults.ui.model.WheelItem;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes46.dex */
public final class WheelView extends View implements IWheelView {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public float f7442J;
    public long K;
    public int L;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f7443O;
    public final float P;
    public boolean Q;
    public boolean R;
    public final ArrayList<String> S;
    public HandlerC2295981EnB a;
    public GestureDetector b;
    public OnWheelViewItemSelectListener c;
    public boolean d;
    public ScheduledFuture<?> e;
    public Paint f;
    public Paint g;
    public Paint h;
    public Paint i;
    public final List<WheelItem> j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7444m;
    public int n;
    public int o;
    public float p;
    public Typeface q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public C2296001EnD f7445t;
    public float u;
    public int v;
    public boolean w;
    public float x;
    public float y;
    public float z;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public View getWheelView() {
        return this;
    }

    public static class StringItem implements WheelItem {
        public final String name;

        @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.WheelItem
        public String getName() {
            return this.name;
        }

        public StringItem(String str, C2295991EnC c2295991EnC) {
            this.name = str;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public final int getSelectedIndex() {
        return this.B;
    }

    public int getItemCount() {
        List<WheelItem> list = this.j;
        if (list != null) {
            return ((ArrayList) list).size();
        }
        return 0;
    }

    public final void LIZ() {
        ScheduledFuture<?> scheduledFuture = this.e;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.e.cancel(true);
            this.e = null;
        }
    }

    public final void LIZLLL() {
        int iCeil;
        int i;
        if (this.j == null) {
            return;
        }
        int i2 = (int) (this.p * (this.E - 1));
        this.F = (int) ((i2 * 2) / 3.141592653589793d);
        this.H = (int) (i2 / 3.141592653589793d);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (this.Q) {
            this.G = View.MeasureSpec.getSize(this.L);
        } else if (layoutParams != null && (i = layoutParams.width) > 0) {
            this.G = i;
        } else {
            this.G = this.l;
            if (this.v < 0) {
                this.v = (int) UIUtils.dip2Px(getContext(), 13.0f);
            }
            this.G += this.v * 2;
            if (!TextUtils.isEmpty(this.k)) {
                int i3 = this.G;
                Paint paint = this.g;
                String str = this.k;
                if (str != null && str.length() > 0) {
                    int length = str.length();
                    paint.getTextWidths(str, new float[length]);
                    iCeil = 0;
                    for (int i4 = 0; i4 < length; i4++) {
                        iCeil += (int) Math.ceil(r5[i4]);
                    }
                } else {
                    iCeil = 0;
                }
                this.G = i3 + iCeil;
            }
        }
        int i5 = this.F;
        float f = this.p;
        this.x = (i5 - f) / 2.0f;
        this.y = (i5 + f) / 2.0f;
        if (this.A == -1) {
            if (this.w) {
                this.A = (((ArrayList) this.j).size() + 1) / 2;
            } else {
                this.A = 0;
            }
        }
        this.D = this.A;
        UIUtils.sp2px(getContext(), 8.0f);
    }

    public final void setGravity(int i) {
        this.M = i;
    }

    public void setLineConfig(C2296001EnD c2296001EnD) {
        setDividerConfig(c2296001EnD);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public final void setOnItemSelectListener(OnWheelViewItemSelectListener onWheelViewItemSelectListener) {
        this.c = onWheelViewItemSelectListener;
    }

    public void setPadding(int i) {
        setTextPadding(i);
    }

    public void setTextSizeAutoFit(boolean z) {
        this.R = z;
    }

    public void setUseWeight(boolean z) {
        this.Q = z;
    }

    public final void setCycleDisable(boolean z) {
        this.w = !z;
    }

    public final void setLabel(String str) {
        this.k = str;
        this.d = true;
    }

    public void setDividerColor(int i) {
        this.f7445t.LIZJ = i;
        this.h.setColor(i);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public final void setItems(String[] strArr) {
        setItems(Arrays.asList(strArr));
    }

    public void setTextColor(int i) {
        this.r = i;
        this.s = i;
        this.f.setColor(i);
        this.g.setColor(i);
    }

    public void setTextPadding(int i) {
        this.v = (int) UIUtils.dip2Px(getContext(), i);
    }

    public void setTextSkewXOffset(int i) {
        if (i != 0) {
            this.g.setTextScaleX(1.0f);
        }
    }

    public final void setTypeface(Typeface typeface) {
        this.q = typeface;
        this.f.setTypeface(typeface);
        this.g.setTypeface(this.q);
    }

    public final void setLineSpaceMultiplier(float f) {
        this.u = f;
        if (f < 1.5f) {
            this.u = 1.5f;
        } else {
            if (f <= 4.0f) {
                return;
            }
            this.u = 4.0f;
        }
    }

    public final void setOffset(int i) {
        if (i >= 1 && i <= 5) {
            int i2 = (i * 2) + 1;
            if (i % 2 != 0) {
                i--;
            }
            setVisibleItemCount(i2 + i);
            return;
        }
        throw new IllegalArgumentException("must between 1 and 5");
    }

    public final void setOutTextSize(float f) {
        if (f > 0.0f) {
            int i = (int) (getContext().getResources().getDisplayMetrics().density * f);
            this.o = i;
            this.f.setTextSize(i);
        }
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            int i = (int) (getContext().getResources().getDisplayMetrics().density * f);
            this.n = i;
            this.g.setTextSize(i);
        }
    }

    public final void setVisibleItemCount(int i) {
        if (i % 2 != 0) {
            if (i != this.E) {
                this.E = i;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("must be odd");
    }

    public static String LIZJ(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof WheelItem) {
            return ((WheelItem) obj).getName();
        }
        if (obj instanceof Integer) {
            return String.format(Locale.getDefault(), "%02d", obj);
        }
        return obj.toString();
    }

    public final int LIZIZ(int i) {
        if (i < 0) {
            return LIZIZ(i + ((ArrayList) this.j).size());
        }
        if (i <= ((ArrayList) this.j).size() - 1) {
            return i;
        }
        return LIZIZ(i - ((ArrayList) this.j).size());
    }

    public final void LJ(int i) {
        LIZ();
        if (i == 2 || i == 3) {
            float f = this.z;
            float f2 = this.p;
            int i2 = (int) (((f % f2) + f2) % f2);
            this.I = i2;
            if (i2 > f2 / 2.0f) {
                this.I = (int) (f2 - i2);
            } else {
                this.I = -i2;
            }
        }
        final int i3 = this.I;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor().scheduleWithFixedDelay(new TransmitTimerTask(this, i3) { // from class: X.1En9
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
                int i4 = this.b;
                int i5 = (int) (i4 * 0.1f);
                this.c = i5;
                if (i5 == 0) {
                    if (i4 < 0) {
                        this.c = -1;
                    } else {
                        this.c = 1;
                    }
                }
                if (Math.abs(i4) <= 1) {
                    this.e.LIZ();
                    sendEmptyMessage(3000);
                    return;
                }
                WheelView wheelView = this.e;
                wheelView.z += this.c;
                if (!wheelView.w) {
                    float f3 = wheelView.p;
                    float f4 = (-wheelView.A) * f3;
                    int itemCount = wheelView.getItemCount() - 1;
                    WheelView wheelView2 = this.e;
                    float f5 = (itemCount - wheelView2.A) * f3;
                    float f6 = wheelView2.z;
                    if (f6 <= f4 || f6 >= f5) {
                        wheelView2.z = f6 - this.c;
                        wheelView2.LIZ();
                        sendEmptyMessage(3000);
                        return;
                    }
                }
                sendEmptyMessage(1000);
                this.b -= this.c;
            }

            {
                this.e = this;
                this.d = i3;
            }
        }, 0L, 10L, TimeUnit.MILLISECONDS);
    }

    public void setDividerConfig(C2296001EnD c2296001EnD) {
        if (c2296001EnD == null) {
            C2296001EnD c2296001EnD2 = this.f7445t;
            c2296001EnD2.LIZ = false;
            c2296001EnD2.LIZ(false);
        } else {
            this.f7445t = c2296001EnD;
            this.h.setColor(c2296001EnD.LIZJ);
            this.h.setStrokeWidth(2.0f);
            this.h.setAlpha(c2296001EnD.LJFF);
            this.i.setColor(c2296001EnD.LIZLLL);
            this.i.setAlpha(c2296001EnD.LJ);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public final void setSelectedIndex(int i) {
        List<WheelItem> list = this.j;
        if (list != null && !((ArrayList) list).isEmpty()) {
            int size = ((ArrayList) this.j).size();
            if (i == 0 || (i > 0 && i < size && i != this.B)) {
                this.B = i;
                this.A = i;
                this.z = 0.0f;
                this.I = 0;
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = this.b.onTouchEvent(motionEvent);
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 2) {
                if (!zOnTouchEvent) {
                    float y = motionEvent.getY();
                    float f = this.H;
                    double dAcos = Math.acos((f - y) / f) * this.H;
                    float f2 = this.p;
                    this.I = (int) (((((int) ((dAcos + (f2 / 2.0f)) / f2)) - (this.E / 2)) * f2) - (((this.z % f2) + f2) % f2));
                    if (System.currentTimeMillis() - this.K > 120) {
                        LJ(3);
                    } else {
                        LJ(1);
                    }
                }
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            } else {
                float rawY = this.f7442J - motionEvent.getRawY();
                this.f7442J = motionEvent.getRawY();
                this.z += rawY;
                if (!this.w) {
                    float f3 = (-this.A) * this.p;
                    float size = (((ArrayList) this.j).size() - 1) - this.A;
                    float f4 = this.p;
                    float f5 = size * f4;
                    float f6 = this.z;
                    double d = f6;
                    double d2 = f4 * 0.25d;
                    if (d - d2 < f3) {
                        f3 = f6 - rawY;
                    } else if (d + d2 > f5) {
                        f5 = f6 - rawY;
                    }
                    if (f6 < f3) {
                        this.z = (int) f3;
                    } else if (f6 > f5) {
                        this.z = (int) f5;
                    }
                }
            }
        } else {
            this.K = System.currentTimeMillis();
            LIZ();
            this.f7442J = motionEvent.getRawY();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        invalidate();
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.se.ui.pic.wheel.whe", "com_bytedance_bdp_bdpplatform_service_ui_picker_wheel_WheelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public final void setItems(List<?> list) {
        ((ArrayList) this.j).clear();
        Rect rect = new Rect();
        for (Object stringItem : list) {
            if (!(stringItem instanceof WheelItem)) {
                if (!(stringItem instanceof CharSequence) && !(stringItem instanceof Number)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("please implements ");
                    sb.append(WheelItem.class.getName());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                stringItem = new StringItem(stringItem.toString(), null);
            }
            ((ArrayList) this.j).add(stringItem);
            String strLIZJ = LIZJ(stringItem);
            this.g.getTextBounds(strLIZJ, 0, strLIZJ.length(), rect);
            int iWidth = rect.width();
            if (iWidth > this.l) {
                this.l = iWidth;
            }
        }
        this.g.getTextBounds(getContext().getString(R.string.__res_0x7f110c82), 0, 2, rect);
        this.f7444m = rect.height() + 2;
        this.p = (int) UIUtils.dip2Px(getContext(), 48.0f);
        LIZLLL();
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WheelView(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.WheelView.<init>(android.content.Context):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x041b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.WheelView.onDraw(android.graphics.Canvas):void");
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public final void setItems(List<?> list, int i) {
        setItems(list);
        setSelectedIndex(i);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.L = i;
        LIZLLL();
        setMeasuredDimension(this.G, this.F);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public final void setItems(String[] strArr, int i) {
        setItems(Arrays.asList(strArr), i);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public final void setItems(String[] strArr, String str) {
        setItems(Arrays.asList(strArr), str);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView
    public final void setItems(List<String> list, String str) {
        int iIndexOf = list.indexOf(str);
        if (iIndexOf == -1) {
            iIndexOf = 0;
        }
        setItems(list, iIndexOf);
    }
}
