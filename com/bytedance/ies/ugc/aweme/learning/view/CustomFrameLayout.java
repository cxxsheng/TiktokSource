package com.bytedance.ies.ugc.aweme.learning.view;

import X.C0XNL;
import X.C1AHP;
import X.C788540Upl;
import X.InterfaceC831440Wcl;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CustomFrameLayout extends FrameLayout {
    public C1AHP a;
    public RecyclerView b;
    public InterfaceC831440Wcl c;
    public final Lazy d;
    public final C788540Upl e;

    private final int getMTouchSlop() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final void setLearningRecyclerView(RecyclerView recyclerView) {
        this.b = recyclerView;
    }

    public final void setTabContainer(InterfaceC831440Wcl xTabContainerListener) {
        Intrinsics.checkNotNullParameter(xTabContainerListener, "xTabContainerListener");
        this.c = xTabContainerListener;
    }

    public final void setViewModel(C1AHP viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC831440Wcl interfaceC831440Wcl = this.c;
        if (interfaceC831440Wcl != null) {
            interfaceC831440Wcl.Rn();
        }
        return super.dispatchTouchEvent(ev);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.v.CustomFrameLayout", "com_bytedance_ies_ugc_aweme_learning_view_CustomFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C1AHP c1ahp;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<MotionEvent> mutableLiveData2;
        C788540Upl c788540Upl = this.e;
        if (c788540Upl != null && (mutableLiveData2 = c788540Upl.a) != null) {
            mutableLiveData2.setValue(motionEvent);
        }
        boolean zOnInterceptTouchEvent = false;
        if (motionEvent != null && motionEvent.getAction() == 1 && (c1ahp = this.a) != null && (mutableLiveData = c1ahp.l) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.computeVerticalScrollOffset() == 0) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.v.CustomFrameLayout", "com_bytedance_ies_ugc_aweme_learning_view_CustomFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomFrameLayout(Context context, AttributeSet attributeSet) {
        C788540Upl c788540Upl;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(context, 82));
        if (context instanceof FragmentActivity) {
            c788540Upl = (C788540Upl) ViewModelProviders.of((FragmentActivity) context).get(C788540Upl.class);
        } else {
            c788540Upl = null;
        }
        this.e = c788540Upl;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View child, View target, int i) {
        C1AHP c1ahp;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean boolValueOf;
        AtomicBoolean atomicBoolean;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!super.onStartNestedScroll(child, target, i) || (c1ahp = this.a) == null || (mutableLiveData = c1ahp.l) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            return false;
        }
        C1AHP c1ahp2 = this.a;
        if (c1ahp2 != null && (atomicBoolean = c1ahp2.k) != null) {
            boolValueOf = Boolean.valueOf(atomicBoolean.get());
        } else {
            boolValueOf = null;
        }
        if (!CommonUtilsKt.LJIILL(boolValueOf)) {
            return false;
        }
        return true;
    }
}
