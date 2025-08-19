package com.ss.android.excitingvideo.view;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RewardVideoLoadingView extends LinearLayout {
    public static final Companion Companion = new Companion();
    public final Lazy a;
    public final Lazy b;

    private final View getDefaultLoadingView() {
        return (View) this.a.getValue();
    }

    private final View getHostLoadingView() {
        return (View) this.b.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.exc.v.RewardVideoLoadingView", "com_ss_android_excitingvideo_view_RewardVideoLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static final class Companion {
        public final View createLoadingView(Context context, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new RewardVideoLoadingView(context, true);
            }
            return new RewardVideoLoadingView(context, false);
        }
    }

    public RewardVideoLoadingView(Context context, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 86));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(context, 258));
        setOrientation(1);
        setGravity(17);
        if (z && getHostLoadingView() != null) {
            View hostLoadingView = getHostLoadingView();
            addView(getHostLoadingView(), (hostLoadingView == null || (layoutParams = hostLoadingView.getLayoutParams()) == null) ? new LinearLayout.LayoutParams(-2, -2) : layoutParams);
            return;
        }
        addView(getDefaultLoadingView());
        TextView textView = new TextView(context);
        textView.setText(context.getResources().getString(R.string.__res_0x7f112c5f));
        textView.setTextColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
        textView.setTextSize(12.0f);
        addView(textView);
    }
}
