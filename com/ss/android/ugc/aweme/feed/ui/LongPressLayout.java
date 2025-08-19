package com.ss.android.ugc.aweme.feed.ui;

import X.C0E4J;
import X.C1254720ieB;
import X.C1261570ipE;
import X.InterfaceC1312030k8c;
import X.InterfaceC1674930tZw;
import X.RunnableC1672230tVa;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.ACListenerS258S0000000_2;
import Y.ACListenerS70S0100000_33;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes28.dex */
public class LongPressLayout extends View {
    public static int z;
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final int g;
    public int h;
    public final Set<View.OnTouchListener> i;
    public InterfaceC1312030k8c j;
    public View.OnTouchListener k;
    public View.OnTouchListener l;

    /* renamed from: m, reason: collision with root package name */
    public View.OnTouchListener f10098m;
    public long n;
    public View.OnClickListener o;
    public View.OnClickListener p;
    public InterfaceC1674930tZw q;
    public boolean r;
    public OnLongPressInterceptListener s;

    /* renamed from: t, reason: collision with root package name */
    public OnLongPressInterceptListener f10099t;
    public OnLongPressInterceptListener u;
    public OnLongPressInterceptListener v;
    public boolean w;
    public boolean x;
    public final RunnableC1672230tVa y;

    public void setInLongPressMode(boolean z2) {
    }

    public void setScrollMode(boolean z2) {
    }

    public OnLongPressInterceptListener getInterceptListener() {
        return this.f10099t;
    }

    public InterfaceC1312030k8c getListener() {
        return this.j;
    }

    public int getTimeInterval() {
        return this.h;
    }

    public InterfaceC1674930tZw getmOnAccessibilityEventListener() {
        return this.q;
    }

    public Float getLastX() {
        return Float.valueOf(this.a);
    }

    public Float getLastY() {
        return Float.valueOf(this.b);
    }

    public static void setDynamicThreshold(int i) {
        z = i;
    }

    public void setEnableLongClick(boolean z2) {
        this.x = z2;
    }

    public void setHighPriorityLongPressIntercept(OnLongPressInterceptListener onLongPressInterceptListener) {
        this.u = onLongPressInterceptListener;
    }

    public void setInterceptListener(OnLongPressInterceptListener onLongPressInterceptListener) {
        this.f10099t = onLongPressInterceptListener;
    }

    public void setListener(InterfaceC1312030k8c interfaceC1312030k8c) {
        this.j = interfaceC1312030k8c;
    }

    public void setLiveBlankRegionListener(View.OnTouchListener onTouchListener) {
        this.l = onTouchListener;
    }

    public void setLongPressEnable(boolean z2) {
        this.w = z2;
    }

    public void setOnLongPressFastSpeedListener(OnLongPressInterceptListener onLongPressInterceptListener) {
        this.s = onLongPressInterceptListener;
    }

    public void setOnLongPressSeekBarListener(OnLongPressInterceptListener onLongPressInterceptListener) {
        this.v = onLongPressInterceptListener;
    }

    public void setOnUpListener(View.OnTouchListener onTouchListener) {
        this.f10098m = onTouchListener;
    }

    public void setTapListener(View.OnTouchListener onTouchListener) {
        this.k = onTouchListener;
    }

    public void setTimeInterval(int i) {
        this.h = i;
    }

    public void setmOnAccessibilityEventListener(InterfaceC1674930tZw interfaceC1674930tZw) {
        this.q = interfaceC1674930tZw;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        InterfaceC1674930tZw interfaceC1674930tZw = this.q;
        if (interfaceC1674930tZw != null) {
            interfaceC1674930tZw.onAccessibilityEvent(accessibilityEvent);
        }
    }

    public void setDisabilityOnClickListener(View.OnClickListener onClickListener) {
        this.p = onClickListener;
        LIZ(new ACListenerS70S0100000_33(this, 7), this);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (this.p == null) {
            LIZ(onClickListener, this);
        }
        this.o = onClickListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.LongPressLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public LongPressLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void LIZ(View.OnClickListener onClickListener, View view) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(view, onClickListener);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(view, onClickListener);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(onClickListener);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tVa] */
    public LongPressLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.g = -1;
        this.h = LivePhotoEditExperiments.DEFAULT;
        this.i = new HashSet();
        this.r = false;
        this.w = true;
        this.x = true;
        this.y = new Runnable() { // from class: X.0tVa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LongPressLayout longPressLayout = this.a;
                if (longPressLayout.x && longPressLayout.j != null) {
                    ViewParent parent = longPressLayout.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    LongPressLayout longPressLayout2 = this.a;
                    OnLongPressInterceptListener onLongPressInterceptListener = longPressLayout2.u;
                    if (onLongPressInterceptListener != null && onLongPressInterceptListener.onLongPressIntercept(longPressLayout2.a, longPressLayout2.b)) {
                        return;
                    }
                    LongPressLayout longPressLayout3 = this.a;
                    OnLongPressInterceptListener onLongPressInterceptListener2 = longPressLayout3.f10099t;
                    if (onLongPressInterceptListener2 != null && !onLongPressInterceptListener2.onLongPressIntercept(longPressLayout3.a, longPressLayout3.b)) {
                        return;
                    }
                    LongPressLayout longPressLayout4 = this.a;
                    OnLongPressInterceptListener onLongPressInterceptListener3 = longPressLayout4.s;
                    if (onLongPressInterceptListener3 != null && onLongPressInterceptListener3.onLongPressIntercept(longPressLayout4.a, longPressLayout4.b)) {
                        return;
                    }
                    LongPressLayout longPressLayout5 = this.a;
                    OnLongPressInterceptListener onLongPressInterceptListener4 = longPressLayout5.v;
                    if (onLongPressInterceptListener4 != null && onLongPressInterceptListener4.onLongPressIntercept(longPressLayout5.c, longPressLayout5.d)) {
                        return;
                    }
                    LongPressLayout longPressLayout6 = this.a;
                    if (longPressLayout6.w) {
                        longPressLayout6.j.LIZ(longPressLayout6.a, longPressLayout6.b);
                    }
                }
            }
        };
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS258S0000000_2(7));
    }
}
