package com.ss.android.ugc.aweme.following.ui.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FollowingCleanFollowUserBtn extends FollowUserBtn {
    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, X.C08WC
    public final int LIZ(TextView textView) {
        return UnitUtils.dp2px(80.0d);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.FollowingCleanFollowUserBtn", "com_ss_android_ugc_aweme_following_ui_view_FollowingCleanFollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) {
        super.LJIIIZ(i, i2);
        if (i != 1 && i != 2) {
            return;
        }
        this.a.setText(getResources().getText(R.string.__res_0x7f11b5cf));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowingCleanFollowUserBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.LayoutParams buttonLayoutParams = getButtonLayoutParams();
        buttonLayoutParams.height = UnitUtils.dp2px(28.0d);
        buttonLayoutParams.width = UnitUtils.dp2px(80.0d);
        setButtonLayoutParams(buttonLayoutParams);
    }
}
