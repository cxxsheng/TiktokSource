package com.ss.android.ugc.aweme.search.ai.module;

import X.C08KW;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DispatchTouchEventFrameLayout extends FrameLayout {
    public C08KW a;
    public final ArrayList<C08KW> b;
    public boolean c;

    public final boolean getShouldBanClick() {
        return this.c;
    }

    public final void setShouldBanClick(boolean z) {
        this.c = z;
    }

    public final void setOnDispatchTouchEventListener(C08KW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.mod.dis30", "com_ss_android_ugc_aweme_search_ai_module_DispatchTouchEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean zDispatchTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.c) {
            return true;
        }
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            try {
                C08KW c08kw = this.a;
                if (c08kw != null) {
                    c08kw.onDispatchTouchEvent(ev);
                }
                Iterator<C08KW> it = this.b.iterator();
                while (it.hasNext()) {
                    C08KW next = it.next();
                    if (next != null) {
                        next.onDispatchTouchEvent(ev);
                    }
                }
            } catch (IllegalArgumentException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.mod.dis30", "dis2toe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return zDispatchTouchEvent;
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
            zDispatchTouchEvent = false;
        }
        return zDispatchTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DispatchTouchEventFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList<>();
    }
}
