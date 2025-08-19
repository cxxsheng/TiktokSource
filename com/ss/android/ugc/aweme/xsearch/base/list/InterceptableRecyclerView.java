package com.ss.android.ugc.aweme.xsearch.base.list;

import X.C0XNL;
import X.InterfaceC10860046l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class InterceptableRecyclerView extends RecyclerView {
    public InterfaceC10860046l a;

    public InterceptableRecyclerView() {
        throw null;
    }

    public final InterfaceC10860046l getOnDispatchTouchEventListener() {
        return this.a;
    }

    public final void setOnDispatchTouchEventListener(InterfaceC10860046l interfaceC10860046l) {
        this.a = interfaceC10860046l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        InterfaceC10860046l interfaceC10860046l = this.a;
        if (interfaceC10860046l != null) {
            interfaceC10860046l.onDispatchTouchEvent(ev);
        }
        return zDispatchTouchEvent;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.ba.lis.InterceptableRecyclerView", "com_ss_android_ugc_aweme_xsearch_base_list_InterceptableRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterceptableRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
