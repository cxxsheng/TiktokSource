package com.bytedance.gamecp.cloudgame_impl.float_view;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameDefaultFloatContainer extends ICloudGameFloatLayout {
    public View k;

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public Integer getFloatViewHeight() {
        View view = this.k;
        if (view != null) {
            return Integer.valueOf(view.getHeight());
        }
        return null;
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public ViewGroup.LayoutParams getFloatViewLayoutParam() {
        View view = this.k;
        if (view != null) {
            return view.getLayoutParams();
        }
        return null;
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public Integer getFloatViewWidth() {
        View view = this.k;
        if (view != null) {
            return Integer.valueOf(view.getWidth());
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameDefaultFloatContainer(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public final void LJI(boolean z) {
        View view = this.k;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIIJJI(view, !z);
        }
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout, com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.CloudGameDefaultFloatContainer", "com_bytedance_gamecp_cloudgame_impl_float_view_CloudGameDefaultFloatContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public final void LJIIIIZZ(GameOrientation gameOrientation, View view) {
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(view, this, gameOrientation, 25));
    }
}
