package com.bytedance.android.shopping.anchorv4.voavhs.headgausee;

import X.C0XNL;
import X.C334020CwP;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class HeadGaussRecyclerView extends RecyclerView {
    public AnchorV4VM a;
    public final Lazy b;

    public final AnchorV4VM getAnchorV4VM() {
        return this.a;
    }

    private final C334020CwP getCurrentAdapter() {
        return (C334020CwP) this.b.getValue();
    }

    public final void LJIJJLI() {
        setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        setAdapter(getCurrentAdapter());
    }

    public final void setAnchorV4VM(AnchorV4VM anchorV4VM) {
        this.a = anchorV4VM;
    }

    public final void setGaussItem(List<String> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        getCurrentAdapter().b = items;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.headgausee.HeadGaussRecyclerView", "com_bytedance_android_shopping_anchorv4_voavhs_headgausee_HeadGaussRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeadGaussRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadGaussRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 48));
    }
}
