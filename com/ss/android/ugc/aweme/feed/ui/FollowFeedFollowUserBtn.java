package com.ss.android.ugc.aweme.feed.ui;

import X.C08WJ;
import X.C0XNL;
import X.C21620319cc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.FeedFollowModuleLargeFontAdapt;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FollowFeedFollowUserBtn extends FeedFollowUserBtn {
    @Override // com.ss.android.ugc.aweme.feed.ui.FeedFollowUserBtn, X.C08WD
    public int getFollowButtonTextColorRes() {
        return R.color.ConstTextInverse;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.FeedFollowUserBtn, X.C08WD, com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getLayout() {
        return R.layout.__res_0x7f0d11c9;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.FeedFollowUserBtn, X.C08WD, com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.FollowFeedFollowUserBtn", "com_ss_android_ugc_aweme_feed_ui_FollowFeedFollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowFeedFollowUserBtn(Context context, AttributeSet attributeSet) {
        float fDip2Px;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setClickedBgResId(R.drawable.__res_0x7f081fe1);
        setNormalBgResId(R.drawable.__res_0x7f081fde);
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LIZLLL() && ((Boolean) FeedFollowModuleLargeFontAdapt.LIZ.getValue()).booleanValue()) {
            int i = C08WJ.LIZ[c21620319cc.LIZIZ().ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3) {
                    fDip2Px = UIUtils.dip2Px(context, 16.0f);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                fDip2Px = UIUtils.dip2Px(context, 14.0f);
            }
            this.a.setTextSize(0, fDip2Px);
        }
    }
}
