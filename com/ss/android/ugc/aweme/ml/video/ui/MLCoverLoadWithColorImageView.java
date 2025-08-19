package com.ss.android.ugc.aweme.ml.video.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class MLCoverLoadWithColorImageView extends FrameLayout {
    public final SmartImageView getRealImageView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MLCoverLoadWithColorImageView(Context context) {
        this(context, null);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.ui.MLCoverLoadWithColorImageView", "com_ss_android_ugc_aweme_ml_video_ui_MLCoverLoadWithColorImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLCoverLoadWithColorImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        smartImageView.setId(R.id.cover);
        SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView.<init>()");
        smartImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        smartImageView.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, -1));
        addView(smartImageView);
    }
}
