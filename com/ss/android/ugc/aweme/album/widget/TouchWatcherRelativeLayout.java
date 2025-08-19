package com.ss.android.ugc.aweme.album.widget;

import X.C0XNL;
import X.InterfaceC10756042l;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TouchWatcherRelativeLayout extends RelativeLayout {
    public final HashSet<InterfaceC10756042l> a;
    public float b;
    public float c;
    public float d;
    public float e;
    public boolean f;
    public int g;
    public int h;
    public final Lazy i;

    private final int getMTouchSlop() {
        return ((Number) this.i.getValue()).intValue();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.TouchWatcherRelativeLayout", "com_ss_android_ugc_aweme_album_widget_TouchWatcherRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float fAbs = Math.abs(ev.getX() - this.b);
                    float y = ev.getY();
                    float fAbs2 = Math.abs(y - this.d);
                    if (!this.f) {
                        if (fAbs2 > getMTouchSlop() || fAbs > getMTouchSlop() || Math.abs(y - this.e) > getMTouchSlop() || Math.abs(y - this.c) > getMTouchSlop()) {
                            z = true;
                        }
                        this.f = z;
                    }
                    this.b = ev.getX();
                    this.d = ev.getY();
                }
            } else {
                if (!this.f) {
                    Rect rect = new Rect();
                    int rawX = (int) ev.getRawX();
                    int rawY = (int) ev.getRawY();
                    Iterator<InterfaceC10756042l> it = this.a.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        InterfaceC10756042l next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        InterfaceC10756042l interfaceC10756042l = next;
                        Integer numLIZIZ = interfaceC10756042l.LIZIZ();
                        if (numLIZIZ != null && numLIZIZ.intValue() > 0) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, numLIZIZ.intValue());
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getGlobalVisibleRect(rect);
                                if (rect.contains(this.g, this.h) || rect.contains(rawX, rawY)) {
                                    interfaceC10756042l.LIZ();
                                }
                            }
                        } else {
                            interfaceC10756042l.LIZ();
                        }
                    }
                }
                this.g = -1;
                this.h = -1;
            }
        } else {
            this.b = ev.getX();
            this.d = ev.getY();
            this.c = ev.getX();
            this.e = ev.getY();
            this.g = (int) ev.getRawX();
            this.h = (int) ev.getRawY();
            this.f = false;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchWatcherRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new HashSet<>();
        this.g = -1;
        this.h = -1;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 100));
    }
}
