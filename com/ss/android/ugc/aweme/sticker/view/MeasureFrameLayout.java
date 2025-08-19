package com.ss.android.ugc.aweme.sticker.view;

import X.C0RKH;
import X.C0XNL;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class MeasureFrameLayout extends FrameLayout {
    public static final int f = UnitUtils.dp2px(60.0d);
    public final Lazy a;
    public int b;
    public int c;
    public boolean d;
    public int e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MeasureFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Set<C0RKH> getListeners() {
        return (Set) this.a.getValue();
    }

    public final void LIZIZ() {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this, rect);
        int i = this.b;
        int i2 = rect.bottom;
        if (i < i2) {
            this.b = i2;
            return;
        }
        int i3 = i - i2;
        if (i3 > this.e) {
            this.e = i3;
        }
        int i4 = this.c;
        if (i4 != i3 && i3 > f) {
            this.c = i3;
            if (this.d) {
                Iterator<T> it = getListeners().iterator();
                while (it.hasNext()) {
                    ((C0RKH) it.next()).LIZ(this.c, true);
                }
                return;
            }
            return;
        }
        if (i4 > 0 && i3 < f) {
            this.c = 0;
            if (this.d) {
                Iterator<T> it2 = getListeners().iterator();
                while (it2.hasNext()) {
                    ((C0RKH) it2.next()).LIZ(0, false);
                }
            }
        }
    }

    public final void setKeyboardCallbackEnabled(boolean z) {
        this.d = z;
    }

    public final void LIZ(C0RKH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getListeners().add(listener);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.MeasureFrameLayout", "com_ss_android_ugc_aweme_sticker_view_MeasureFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        LIZIZ();
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MeasureFrameLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(738));
        this.d = true;
        this.e = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0RKF
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LIZIZ();
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
