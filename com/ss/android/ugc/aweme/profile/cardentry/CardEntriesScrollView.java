package com.ss.android.ugc.aweme.profile.cardentry;

import X.C0XNL;
import X.C19412510qO;
import X.HandlerC1222420ho5;
import X.InterfaceC1222430ho6;
import X.InterfaceC19415410qr;
import X.InterfaceC19416310r0;
import X.ViewOnLayoutChangeListenerC2214808fH;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollBar;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class CardEntriesScrollView extends HorizontalScrollView {
    public static InterfaceC1222430ho6 q;
    public static final HandlerC1222420ho5 r;
    public InterfaceC19415410qr a;
    public InterfaceC19416310r0 b;
    public final C19412510qO c;
    public float d;
    public float e;
    public int f;
    public final int g;
    public CardEntriesScrollBar h;
    public final ViewOnLayoutChangeListenerC2214808fH i;
    public boolean j;
    public boolean k;
    public final GradientDrawable l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11791m;
    public boolean n;
    public boolean o;
    public boolean p;

    public final boolean getShowLeftFuzzyEdge() {
        return this.j;
    }

    public final boolean getShowRightFuzzyEdge() {
        return this.k;
    }

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10qo
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                CardEntriesScrollView cardEntriesScrollView = this.a;
                InterfaceC19415410qr interfaceC19415410qr = cardEntriesScrollView.a;
                if (interfaceC19415410qr != null) {
                    interfaceC19415410qr.LIZ(cardEntriesScrollView.c.LIZ());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacksAndMessages2(r, null);
    }

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0ho5
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                InterfaceC1222430ho6 interfaceC1222430ho6;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 0 && (interfaceC1222430ho6 = CardEntriesScrollView.q) != null) {
                        interfaceC1222430ho6.onScrollStop();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CardEntriesScrollView_<clinit>_cardScrollStateHandler");
        r = (HandlerC1222420ho5) transmitHandler;
    }

    private final float getProgress() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0) != null) {
            double scrollX = (getScrollX() * 1.0d) / (((r0.getWidth() - getMeasuredWidth()) + getPaddingLeft()) + getPaddingRight());
            if (scrollX > 1.0d) {
                return 1.0f;
            }
            if (scrollX >= 0.0d && !Double.isInfinite(scrollX) && !Double.isNaN(scrollX)) {
                return (float) scrollX;
            }
        }
        return 0.0f;
    }

    public final void setOnScrollChangeListener(InterfaceC19415410qr interfaceC19415410qr) {
        this.a = interfaceC19415410qr;
    }

    public final void setOnScrollChangeStateListener(InterfaceC1222430ho6 interfaceC1222430ho6) {
        q = interfaceC1222430ho6;
    }

    public final void setShowLeftFuzzyEdge(boolean z) {
        this.j = z;
    }

    public final void setShowRightFuzzyEdge(boolean z) {
        this.k = z;
    }

    public final void setOnScrollChangeListener(InterfaceC19416310r0 l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.b = l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!ProfileNestedScrollOptExp.LIZ()) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void setScrollBar(CardEntriesScrollBar cardEntriesScrollBar) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
            return;
        }
        this.h = cardEntriesScrollBar;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.removeOnLayoutChangeListener(this.i);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.addOnLayoutChangeListener(this.i);
        requestLayout();
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDrawForeground(canvas);
        if (this.j) {
            int scrollX = getScrollX() + getPaddingStart();
            this.l.setBounds(scrollX, 0, this.f11791m + scrollX, getHeight());
            this.l.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            this.l.draw(canvas);
        }
        if (this.k) {
            this.l.setBounds(((getWidth() - getPaddingEnd()) + getScrollX()) - this.f11791m, 0, (getWidth() - getPaddingEnd()) + getScrollX(), getHeight());
            this.l.setOrientation(GradientDrawable.Orientation.RIGHT_LEFT);
            this.l.draw(canvas);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ProfileNestedScrollOptExp.LIZ()) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        } else {
            int action = ev.getAction() & 255;
            if (action != 1 && action != 3) {
                if (action == 0) {
                    this.d = ev.getY();
                    this.e = ev.getX();
                    this.f = getScrollX();
                    this.o = true;
                }
                super.onInterceptTouchEvent(ev);
                if (this.p) {
                    zOnInterceptTouchEvent = false;
                } else {
                    zOnInterceptTouchEvent = true;
                }
            } else {
                this.n = false;
                this.p = false;
                this.o = false;
            }
            if (!this.n) {
                if (!this.p) {
                    if (action == 2) {
                        float y = ev.getY();
                        float x = ev.getX();
                        float fAbs = Math.abs(y - this.d);
                        float fAbs2 = Math.abs(x - this.e);
                        float f = this.g;
                        if (fAbs2 > f && fAbs2 * 0.5d > fAbs) {
                            if (getScrollX() == 0 && this.f == 0 && x - this.e > 0.0f) {
                                this.n = false;
                                this.o = false;
                                this.p = true;
                            } else {
                                this.n = true;
                                this.o = false;
                            }
                        } else if (fAbs > f) {
                            this.p = true;
                            this.o = false;
                        } else {
                            this.o = true;
                        }
                    }
                    super.onInterceptTouchEvent(ev);
                    if (this.p) {
                    }
                }
                zOnInterceptTouchEvent = false;
            }
            zOnInterceptTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.CardEntriesScrollView", "com_ss_android_ugc_aweme_profile_cardentry_CardEntriesScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    @Override // android.widget.HorizontalScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.08fH] */
    public CardEntriesScrollView(Context context, AttributeSet attrs) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.c = new C19412510qO(this);
        this.g = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.i = new View.OnLayoutChangeListener() { // from class: X.08fH
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (v.getMeasuredWidth() > (this.a.getMeasuredWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight()) {
                    CardEntriesScrollBar cardEntriesScrollBar = this.a.h;
                    if (cardEntriesScrollBar != null) {
                        cardEntriesScrollBar.setupScrollBar(new C2214708fG());
                    }
                    CardEntriesScrollBar cardEntriesScrollBar2 = this.a.h;
                    if (cardEntriesScrollBar2 != null) {
                        cardEntriesScrollBar2.setVisibility(0);
                    }
                    final CardEntriesScrollView cardEntriesScrollView = this.a;
                    CardEntriesScrollBar cardEntriesScrollBar3 = cardEntriesScrollView.h;
                    if (cardEntriesScrollBar3 != null) {
                        TimonTransmit.android_view_View_post(cardEntriesScrollBar3, new Runnable() { // from class: X.08fI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                CardEntriesScrollBar cardEntriesScrollBar4 = cardEntriesScrollView.h;
                                if (cardEntriesScrollBar4 != null) {
                                    cardEntriesScrollBar4.requestLayout();
                                }
                            }
                        });
                    }
                    this.a.removeOnLayoutChangeListener(this);
                    return;
                }
                CardEntriesScrollBar cardEntriesScrollBar4 = this.a.h;
                if (cardEntriesScrollBar4 != null) {
                    cardEntriesScrollBar4.setVisibility(8);
                }
            }
        };
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (ProfileDarkBgExp.LIZJ) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060004);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary);
        }
        gradientDrawable.setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 0)});
        gradientDrawable.setGradientType(0);
        this.l = gradientDrawable;
        this.f11791m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        InterfaceC19415410qr interfaceC19415410qr = this.a;
        if (interfaceC19415410qr != null) {
            interfaceC19415410qr.LIZ(this.c.LIZ());
        }
        InterfaceC1222430ho6 interfaceC1222430ho6 = q;
        if (interfaceC1222430ho6 != null) {
            interfaceC1222430ho6.onScrolling();
            HandlerC1222420ho5 handlerC1222420ho5 = r;
            QmiHandler.removeCallbacksAndMessages2(handlerC1222420ho5, null);
            handlerC1222420ho5.sendEmptyMessageDelayed(0, 200L);
        }
        InterfaceC19416310r0 interfaceC19416310r0 = this.b;
        if (interfaceC19416310r0 != null) {
            interfaceC19416310r0.onScroll(i);
        }
        CardEntriesScrollBar cardEntriesScrollBar = this.h;
        if (cardEntriesScrollBar != null) {
            cardEntriesScrollBar.setProgress(getProgress());
        }
    }
}
