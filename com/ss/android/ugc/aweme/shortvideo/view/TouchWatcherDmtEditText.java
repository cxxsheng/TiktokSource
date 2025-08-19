package com.ss.android.ugc.aweme.shortvideo.view;

import X.C0XNL;
import X.InterfaceC759520Tk3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class TouchWatcherDmtEditText extends DmtEditText {
    public final HashSet<InterfaceC759520Tk3> e;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public final Lazy k;

    private final int getMTouchSlop() {
        return ((Number) this.k.getValue()).intValue();
    }

    public final void LIZIZ(InterfaceC759520Tk3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.add(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchWatcherDmtEditText(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new HashSet<>();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 306));
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float fAbs = Math.abs(ev.getX() - this.f);
                    float y = ev.getY();
                    float fAbs2 = Math.abs(y - this.h);
                    if (!this.j) {
                        if (fAbs2 > getMTouchSlop() || fAbs > getMTouchSlop() || Math.abs(y - this.i) > getMTouchSlop() || Math.abs(y - this.g) > getMTouchSlop()) {
                            z = true;
                        }
                        this.j = z;
                    }
                    this.f = ev.getX();
                    this.h = ev.getY();
                }
            } else if (!this.j) {
                Iterator<InterfaceC759520Tk3> it = this.e.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        } else {
            this.f = ev.getX();
            this.h = ev.getY();
            this.g = ev.getX();
            this.i = ev.getY();
            this.j = false;
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.v.TouchWatcherDmtEditText", "com_ss_android_ugc_aweme_shortvideo_view_TouchWatcherDmtEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchWatcherDmtEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new HashSet<>();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 306));
    }
}
