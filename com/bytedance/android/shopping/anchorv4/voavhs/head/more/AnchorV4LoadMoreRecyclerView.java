package com.bytedance.android.shopping.anchorv4.voavhs.head.more;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AnchorV4LoadMoreRecyclerView extends RecyclerView {
    public boolean a;
    public Function0<Unit> b;
    public Float c;

    public final Float getActionDownX() {
        return this.c;
    }

    public final Function0<Unit> getScrollToEndCallback() {
        return this.b;
    }

    public final void setActionDownX(Float f) {
        this.c = f;
    }

    public final void setScrollToEndCallback(Function0<Unit> function0) {
        this.b = function0;
    }

    public final void setScrollState(final boolean z) {
        if (this.a != z) {
            this.a = z;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext()) { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.more.AnchorV4LoadMoreRecyclerView.setScrollState.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return z;
                }
            };
            linearLayoutManager.setOrientation(0);
            setLayoutManager(linearLayoutManager);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 1 && action != 3) {
            if (action == 0) {
                this.c = Float.valueOf(ev.getX());
            }
        } else if (this.a && !Intrinsics.areEqual(this.c, ev.getX()) && (function0 = this.b) != null) {
            function0.invoke();
        }
        return super.dispatchTouchEvent(ev);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.mor.AnchorV4LoadMoreRecyclerView", "com_bytedance_android_shopping_anchorv4_voavhs_head_more_AnchorV4LoadMoreRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4LoadMoreRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
    }
}
