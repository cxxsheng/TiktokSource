package com.ss.android.ugc.aweme.ug_common.lottie;

import X.C0XNL;
import X.C1133210fUC;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RemoteLottieView extends LottieAnimationView {
    public RemoteLottieView() {
        throw null;
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug_.lot.RemoteLottieView", "com_ss_android_ugc_aweme_ug_common_lottie_RemoteLottieView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLottieView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void LIZJ(RemoteLottieView remoteLottieView, String bizType, C1133210fUC c1133210fUC, Function1 function1) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        if (c1133210fUC != null && c1133210fUC.LIZ()) {
            Context context = remoteLottieView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1133210fUC.getClass();
            String str = c1133210fUC.LIZ;
            if (str == null) {
                str = "";
            }
            LottieFileManager lottieFileManager = new LottieFileManager(bizType, str, c1133210fUC.LIZIZ());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1133210fUC.LIZIZ());
            sb.append('_');
            sb.append("data.json");
            lottieFileManager.LIZIZ(context, remoteLottieView, "data.json", StringBuilderCache.release(sb), function1);
            return;
        }
        function1.invoke(Boolean.FALSE);
    }
}
