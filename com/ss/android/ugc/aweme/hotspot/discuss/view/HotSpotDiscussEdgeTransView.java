package com.ss.android.ugc.aweme.hotspot.discuss.view;

import X.C0XNL;
import X.C1655106Ti;
import Y.AObjectS141S0100000_1;
import android.app.Activity;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.ui.EdgeTransparentView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotDiscussEdgeTransView extends EdgeTransparentView {
    public final C1655106Ti l;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.ui.EdgeTransparentView
    public final void LIZ() {
        boolean z;
        Integer num = (Integer) this.l.b.getValue();
        if (num != null && num.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.b = 3;
            this.c = UnitUtils.dp2px(30.0d);
            Paint paint = this.a;
            if (paint != null) {
                paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.c, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                return;
            }
            return;
        }
        this.b = 1;
        this.c = UnitUtils.dp2px(78.0d);
        Paint paint2 = this.a;
        if (paint2 == null) {
            return;
        }
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.c, new int[]{-1, -1, 0}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP));
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.EdgeTransparentView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.dis5.v.HotSpotDiscussEdgeTransView", "com_ss_android_ugc_aweme_hotspot_discuss_view_HotSpotDiscussEdgeTransView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotDiscussEdgeTransView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1655106Ti c1655106Ti = (C1655106Ti) ViewModelProviders.of((FragmentActivity) activity).get(C1655106Ti.class);
        this.l = c1655106Ti;
        MutableLiveData mutableLiveData = c1655106Ti.b;
        Activity activity2 = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData.observe((ComponentActivity) activity2, new AObjectS141S0100000_1(this, 49));
    }
}
