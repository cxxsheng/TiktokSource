package com.ss.android.ugc.aweme.playlet.pocket;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.ViewConfigurationCompat;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ab.SlideExpOpt;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class InterceptMoveFrameLayout extends FrameLayout {
    public SeriesViewModel a;
    public VerticalViewPager b;
    public final int c;
    public boolean d;
    public boolean e;
    public int f;
    public float g;
    public float h;
    public boolean i;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.InterceptMoveFrameLayout", "com_ss_android_ugc_aweme_playlet_pocket_InterceptMoveFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        VerticalViewPager verticalViewPager;
        Integer numValueOf;
        boolean z;
        MutableLiveData<Integer> mutableLiveData;
        if (this.i && (verticalViewPager = this.b) != null && verticalViewPager.B4) {
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                if (numValueOf.intValue() == 0) {
                    this.g = motionEvent.getX();
                    this.h = motionEvent.getY();
                    this.e = false;
                    this.d = false;
                } else if (numValueOf.intValue() == 2) {
                    if (this.e) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    float fAbs = Math.abs(motionEvent.getY() - this.h);
                    if (fAbs > Math.abs(motionEvent.getX() - this.g) * 1.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (fAbs > this.c && z) {
                        this.d = true;
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, "倒计时结束后即可滑动", null, null, 0, true, null, false, 204, null);
                        SeriesViewModel seriesViewModel = this.a;
                        if (seriesViewModel != null && (mutableLiveData = seriesViewModel.V1) != null) {
                            int i = this.f + 1;
                            this.f = i;
                            mutableLiveData.setValue(Integer.valueOf(i));
                        }
                        this.e = true;
                    }
                } else if (numValueOf.intValue() == 1) {
                    this.e = false;
                    if (this.d) {
                        this.d = false;
                        return true;
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterceptMoveFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int scaledVerticalScrollFactor = (int) (ViewConfigurationCompat.getScaledVerticalScrollFactor(ViewConfiguration.get(context), context) * SlideExpOpt.LIZ().LJ());
        this.c = scaledVerticalScrollFactor;
        Math.max(1, (int) (scaledVerticalScrollFactor * SlideExpOpt.LIZ().LJFF()));
    }
}
