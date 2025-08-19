package com.ss.android.ugc.aweme.newdetail.component;

import X.C03JQ;
import X.C0XNL;
import X.C943503fi;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EmptyCommentByDeleteDitoView extends BaseDitoView<C943503fi> {
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d295f, this);
        setVisibility(8);
        getDataCenter().LJJJJZ(1, "event_update_ugc_tag").observe(this, new C03JQ(new ALambdaS888S0100000_4(this, 597)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyCommentByDeleteDitoView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.EmptyCommentByDeleteDitoView", "com_ss_android_ugc_aweme_newdetail_component_EmptyCommentByDeleteDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
