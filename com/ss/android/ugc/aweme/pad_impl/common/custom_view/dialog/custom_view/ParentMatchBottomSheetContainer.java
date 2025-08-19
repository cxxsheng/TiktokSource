package com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.custom_view;

import X.C0XNL;
import X.C642502Vw;
import X.C642702Vy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ParentMatchBottomSheetContainer extends FrameLayout {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.com.cus5.di.cus5.ParentMatchBottomSheetContainer", "com_ss_android_ugc_aweme_pad_impl_common_custom_view_dialog_custom_view_ParentMatchBottomSheetContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setChildLayout(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup == null) {
            return;
        }
        if (viewGroup.getLayoutParams().width != -1) {
            viewGroup.getLayoutParams().width = -1;
        }
        if (viewGroup.getLayoutParams().height != -1) {
            viewGroup.getLayoutParams().height = -1;
        }
        if (viewGroup.getChildCount() == 1) {
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(new C642702Vy(viewGroup));
            if (objFirstOrNull instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) objFirstOrNull;
            } else {
                viewGroup2 = null;
            }
            setChildLayout(viewGroup2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParentMatchBottomSheetContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup viewGroup;
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(new C642502Vw(this));
            if (objFirstOrNull instanceof ViewGroup) {
                viewGroup = (ViewGroup) objFirstOrNull;
            } else {
                viewGroup = null;
            }
            setChildLayout(viewGroup);
        }
    }
}
