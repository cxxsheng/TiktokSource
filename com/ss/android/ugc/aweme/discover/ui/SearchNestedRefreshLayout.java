package com.ss.android.ugc.aweme.discover.ui;

import X.C0XNL;
import X.C1163010gGG;
import X.C866103Jw;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.AISearchBarStateViewModel;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchNestedRefreshLayout extends LinearLayout {
    public int a;
    public float b;
    public float c;
    public final boolean d;
    public final int e;
    public final AISearchBarStateViewModel f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchNestedRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchNestedRefreshLayout", "com_ss_android_ugc_aweme_discover_ui_SearchNestedRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NextLiveData<Integer> nextLiveDataYk1;
        Integer value;
        Integer numValueOf;
        AISearchBarStateViewModel aISearchBarStateViewModel;
        if (!this.d) {
            return super.dispatchTouchEvent(motionEvent);
        }
        AISearchBarStateViewModel aISearchBarStateViewModel2 = this.f;
        if (aISearchBarStateViewModel2 != null && (nextLiveDataYk1 = aISearchBarStateViewModel2.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null && value.intValue() == 1 && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    float x = motionEvent.getX() - this.b;
                    float y = motionEvent.getY() - this.c;
                    if (Math.abs(y) > this.e && Math.abs(y) > Math.abs(x)) {
                        if (y > 0.0f) {
                            if (this.a != 0) {
                                this.a = 0;
                            }
                        } else if (this.a != 1) {
                            this.a = 1;
                        }
                    }
                } else if (numValueOf.intValue() == 3 || numValueOf.intValue() == 1) {
                    int i = this.a;
                    if (i == 0) {
                        AISearchBarStateViewModel aISearchBarStateViewModel3 = this.f;
                        if (aISearchBarStateViewModel3 != null) {
                            aISearchBarStateViewModel3.dl1(0);
                        }
                    } else if (i == 1 && (aISearchBarStateViewModel = this.f) != null) {
                        aISearchBarStateViewModel.dl1(1);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchNestedRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        ComponentActivity componentActivity;
        NextLiveData<Integer> nextLiveDataZk1;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = -1;
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        AISearchBarStateViewModel.Companion companion = AISearchBarStateViewModel.Companion;
        boolean z = context instanceof FragmentActivity;
        FragmentActivity fragmentActivity = z ? (FragmentActivity) context : null;
        companion.getClass();
        AISearchBarStateViewModel aISearchBarStateViewModelLIZ = AISearchBarStateViewModel.Companion.LIZ(fragmentActivity);
        this.f = aISearchBarStateViewModelLIZ;
        this.d = C1163010gGG.LIZ(context);
        if (z && (componentActivity = (ComponentActivity) context) != null && aISearchBarStateViewModelLIZ != null && (nextLiveDataZk1 = aISearchBarStateViewModelLIZ.Zk1()) != null) {
            nextLiveDataZk1.observe(componentActivity, new C866103Jw(new ALambdaS905S0100000_21(this, 80)));
        }
    }
}
