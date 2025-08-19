package com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecUserHorizontalBigAvatarImageWithVerify extends AvatarImageWithVerify {
    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public int getVerifyIconSize() {
        return (int) UIUtils.dip2Px(getContext(), 24.0f);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public final FrameLayout.LayoutParams LIZIZ(int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = 8388693;
        layoutParams.setMarginEnd((int) UIUtils.dip2Px(getContext(), 5.0f));
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), 5.0f);
        return layoutParams;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.hor1.w.RecUserHorizontalBigAvatarImageWithVerify", "com_ss_android_ugc_aweme_recuser_core_item_view_horizontal_widget_RecUserHorizontalBigAvatarImageWithVerify_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecUserHorizontalBigAvatarImageWithVerify(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
