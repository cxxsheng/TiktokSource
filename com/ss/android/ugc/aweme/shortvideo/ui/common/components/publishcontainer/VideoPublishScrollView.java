package com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishcontainer;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;
import androidx.core.view.GestureDetectorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VideoPublishScrollView extends ScrollView {
    public boolean a;
    public GestureDetectorCompat b;

    public final GestureDetectorCompat getGestureDetector() {
        return this.b;
    }

    public final void setForbidScroller(boolean z) {
        this.a = z;
    }

    public final void setGestureDetector(GestureDetectorCompat gestureDetectorCompat) {
        this.b = gestureDetectorCompat;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        GestureDetectorCompat gestureDetectorCompat = this.b;
        boolean z = true;
        if ((gestureDetectorCompat == null || !gestureDetectorCompat.onTouchEvent(ev)) && !super.onInterceptTouchEvent(ev)) {
            z = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.pub22.vid194", "com_ss_android_ugc_aweme_shortvideo_ui_common_components_publishcontainer_VideoPublishScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Object objCreateFailure;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a) {
            zBooleanValue = false;
        } else {
            try {
                objCreateFailure = Boolean.valueOf(super.onTouchEvent(ev));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.pub22.vid194", "com_ss_android_ugc_aweme_shortvideo_ui_common_components_publishcontainer_VideoPublishScrollView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.FALSE;
            }
            zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        if (boolValueOf != null) {
            boolean zBooleanValue2 = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue2, ev, this);
                    return zBooleanValue2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.pub22.vid194", "com_ss_android_ugc_aweme_shortvideo_ui_common_components_publishcontainer_VideoPublishScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPublishScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
