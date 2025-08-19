package com.ss.android.ugc.aweme.xtab.newtab.view;

import X.C0XNL;
import X.C1275350jBS;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.CustomInterceptTouchEventFrameLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabTouchLayoutTopScrollFix;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveChannelTouchEventFrameLayout extends FrameLayout {
    public boolean a;
    public float b;
    public float c;
    public long d;
    public final int e;
    public LiveTabFeedCommonViewModel f;
    public Function1<? super Boolean, Unit> g;
    public Function2<? super Float, ? super Float, Boolean> h;
    public boolean i;
    public float j;

    public final Function1<Boolean, Unit> getCallBack() {
        return this.g;
    }

    public final LiveTabFeedCommonViewModel getLiveChannelCommonVM() {
        return this.f;
    }

    public final float getMagicDy() {
        return this.j;
    }

    public final boolean getNeedIntercept() {
        return this.i;
    }

    public final Function2<Float, Float, Boolean> getScrollPredicate() {
        return this.h;
    }

    public final void setLiveChannelCommonVM(LiveTabFeedCommonViewModel liveTabFeedCommonViewModel) {
        this.f = liveTabFeedCommonViewModel;
    }

    public final void setMagicDy(float f) {
        this.j = f;
    }

    public final void setNeedIntercept(boolean z) {
        this.i = z;
    }

    public final void setCallBack(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.g = function1;
    }

    public final void setScrollPredicate(Function2<? super Float, ? super Float, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.h = function2;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.v.LiveChannelTouchEventFrameLayout", "com_ss_android_ugc_aweme_xtab_newtab_view_LiveChannelTouchEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (((Boolean) LiveTabTouchLayoutTopScrollFix.LIZ.getValue()).booleanValue()) {
            float f = this.j;
            if (f != 0.0f) {
                ev.offsetLocation(0.0f, f);
            }
            if (ev.getY() < this.e && (liveTabFeedCommonViewModel = this.f) != null && (mutableLiveData = liveTabFeedCommonViewModel.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
                return false;
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.onInterceptTouchEvent(ev);
        boolean z = false;
        if (!((Boolean) LiveTabTouchLayoutTopScrollFix.LIZ.getValue()).booleanValue() || ev.getY() >= this.e || (liveTabFeedCommonViewModel = this.f) == null || (mutableLiveData = liveTabFeedCommonViewModel.e) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            this.a = false;
            int action = ev.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2 && this.i) {
                        float x = ev.getX() - this.b;
                        float y = ev.getY() - this.c;
                        float fAbs = Math.abs(x);
                        float f = CustomInterceptTouchEventFrameLayout.a;
                        if (fAbs <= f && Math.abs(y) <= f) {
                            if (System.currentTimeMillis() - this.d > ViewConfiguration.getDoubleTapTimeout()) {
                                this.g.invoke(Boolean.FALSE);
                                this.a = true;
                            }
                        } else if (this.h.invoke(Float.valueOf(x), Float.valueOf(y)).booleanValue()) {
                            this.g.invoke(Boolean.TRUE);
                            this.a = true;
                        }
                    }
                } else if (this.i) {
                    float x2 = ev.getX() - this.b;
                    float y2 = ev.getY() - this.c;
                    float fAbs2 = Math.abs(x2);
                    float f2 = CustomInterceptTouchEventFrameLayout.a;
                    if (fAbs2 < f2 && Math.abs(y2) < f2) {
                        this.g.invoke(Boolean.FALSE);
                        this.a = true;
                    }
                }
            } else {
                this.b = ev.getX();
                this.c = ev.getY();
                this.d = System.currentTimeMillis();
            }
            z = this.a;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.v.LiveChannelTouchEventFrameLayout", "com_ss_android_ugc_aweme_xtab_newtab_view_LiveChannelTouchEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveChannelTouchEventFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = ScreenUtils.getStatusBarHeight();
        this.g = AFLambdaS380S0000000_22.get$arr$(256);
        this.h = (LiveChannelTouchEventFrameLayout$scrollPredicate$1) new Function2<Float, Float, Boolean>() { // from class: com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelTouchEventFrameLayout$scrollPredicate$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2) {
                f.floatValue();
                f2.floatValue();
                return Boolean.FALSE;
            }
        };
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZJ() && C1275350jBS.LIZ("remove_nearby_content_container_bg")) {
            setBackground(null);
        }
    }
}
