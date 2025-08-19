package com.ss.android.ugc.aweme.pad_impl.channel.widget;

import X.C0XNL;
import X.C2353741Gy9;
import X.C2353761GyB;
import X.C2353771GyC;
import X.C2353781GyD;
import X.C2353791GyE;
import X.InterfaceC2353801GyF;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.OverScrollRecyclerView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class OverScrollRecyclerView extends RecyclerView implements View.OnTouchListener {
    public InterfaceC2353801GyF a;
    public C2353771GyC b;
    public C2353761GyB c;
    public C2353741Gy9 d;
    public final C2353791GyE e;
    public final OverScrollRecyclerView f;
    public boolean g;
    public int h;
    public int i;

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, this);
        this.f.setOverScrollMode(2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, null);
        this.f.setOverScrollMode(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.w.OverScrollRecyclerView", "com_ss_android_ugc_aweme_pad_impl_channel_widget_OverScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            this.h = (int) ev.getX();
            this.i = (int) ev.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (actionMasked == 2) {
            if (Math.abs(((int) ev.getX()) - this.h) < Math.abs(((int) ev.getY()) - this.i)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OverScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        InterfaceC2353801GyF interfaceC2353801GyF;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.g) {
            return false;
        }
        int action = event.getAction();
        if (action != 1) {
            if (action != 2 || (interfaceC2353801GyF = this.a) == null) {
                return false;
            }
            return interfaceC2353801GyF.LIZ(event);
        }
        InterfaceC2353801GyF interfaceC2353801GyF2 = this.a;
        if (interfaceC2353801GyF2 == null) {
            return false;
        }
        return interfaceC2353801GyF2.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1GyC, X.1GyF] */
    public OverScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new C2353791GyE();
        this.f = this;
        this.g = true;
        this.d = new C2353741Gy9(this);
        this.c = new C2353761GyB(this);
        ?? r0 = new InterfaceC2353801GyF() { // from class: X.1GyC
            public final C2353781GyD a = new C2353781GyD();

            @Override // X.InterfaceC2353801GyF
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC2353801GyF
            public final boolean LIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                OverScrollRecyclerView overScrollRecyclerView = this.b;
                if (!overScrollRecyclerView.LJIJJLI(overScrollRecyclerView.f, this.a, event)) {
                    return false;
                }
                if (((!this.b.f.canScrollHorizontally(-1)) && this.a.LIZJ) || ((!this.b.f.canScrollHorizontally(1)) && !this.a.LIZJ)) {
                    this.b.getParent().requestDisallowInterceptTouchEvent(true);
                    this.b.e.LIZ = event.getPointerId(0);
                    OverScrollRecyclerView overScrollRecyclerView2 = this.b;
                    C2353791GyE c2353791GyE = overScrollRecyclerView2.e;
                    C2353781GyD c2353781GyD = this.a;
                    c2353791GyE.LIZIZ = c2353781GyD.LIZ;
                    c2353791GyE.LIZJ = c2353781GyD.LIZJ;
                    overScrollRecyclerView2.a = overScrollRecyclerView2.c;
                    C2353761GyB c2353761GyB = this.b.c;
                    if (c2353761GyB != null) {
                        c2353761GyB.LIZ(event);
                        return true;
                    }
                }
                return false;
            }
        };
        this.b = r0;
        this.a = r0;
    }

    public final boolean LJIJJLI(OverScrollRecyclerView overScrollRecyclerView, C2353781GyD c2353781GyD, MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent.getHistorySize() == 0) {
            return false;
        }
        float y = motionEvent.getY(0) - motionEvent.getHistoricalY(0, 0);
        float x = motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0);
        if (Math.abs(x) < Math.abs(y)) {
            if (this.a instanceof C2353771GyC) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            return false;
        }
        c2353781GyD.LIZ = overScrollRecyclerView.getTranslationX();
        c2353781GyD.LIZIZ = x;
        if (x > 0.0f) {
            z = true;
        }
        c2353781GyD.LIZJ = z;
        return true;
    }
}
