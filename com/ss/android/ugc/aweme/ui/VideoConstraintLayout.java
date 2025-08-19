package com.ss.android.ugc.aweme.ui;

import X.C0XNL;
import X.C1684000toZ;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.DVideoGestureContainer;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoConstraintLayout extends DVideoGestureContainer {
    public RelatedVideoViewModel e;

    public final void setGestureDetector(GestureDetector gestureDetector) {
        Intrinsics.checkNotNullParameter(gestureDetector, "gestureDetector");
    }

    public final void setGestureListener(C1684000toZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.DVideoGestureContainer, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.VideoConstraintLayout", "com_ss_android_ugc_aweme_ui_VideoConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.DVideoGestureContainer, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Activity activity;
        ViewGroup viewGroup;
        Activity activity2;
        ViewGroup viewGroup2;
        QArchLiveData<MotionEvent> qArchLiveData;
        Intrinsics.checkNotNullParameter(ev, "ev");
        RelatedVideoViewModel relatedVideoViewModel = this.e;
        if (relatedVideoViewModel != null && (qArchLiveData = relatedVideoViewModel.f13694m) != null) {
            qArchLiveData.postValue(ev);
        }
        int action = ev.getAction();
        if (action != 2 && action != 0) {
            if (action == 1 || action == 3) {
                Context context = getContext();
                if ((context instanceof FragmentActivity) && (activity2 = (Activity) context) != null && (viewGroup2 = (ViewGroup) activity2.findViewById(R.id.b6w)) != null) {
                    viewGroup2.requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            Context context2 = getContext();
            if ((context2 instanceof FragmentActivity) && (activity = (Activity) context2) != null && (viewGroup = (ViewGroup) activity.findViewById(R.id.b6w)) != null) {
                viewGroup.requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS558S0200000_33(this, context, 92));
    }
}
