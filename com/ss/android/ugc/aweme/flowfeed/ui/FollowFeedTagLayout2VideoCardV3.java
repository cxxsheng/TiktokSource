package com.ss.android.ugc.aweme.flowfeed.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FollowFeedTagLayout2VideoCardV3 extends FollowFeedTagLayout2 {

    public static final class a {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d1184;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2, X.C16L2, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ui.FollowFeedTagLayout2VideoCardV3", "com_ss_android_ugc_aweme_flowfeed_ui_FollowFeedTagLayout2VideoCardV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowFeedTagLayout2VideoCardV3(Context context, AttributeSet attributes) {
        super(context, attributes);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2
    public final void LIZJ(SpannableStringBuilder spannableStringBuilder, String str) throws Resources.NotFoundException {
        if (getContext() == null) {
            return;
        }
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f081f5e);
        drawable.setBounds(0, 0, (int) UIUtils.dip2Px(getContext(), 0.5f), (int) UIUtils.dip2Px(getContext(), 9.0f));
        Intrinsics.checkNotNull(drawable);
        CenterVerticalWithMarginImageSpan centerVerticalWithMarginImageSpan = new CenterVerticalWithMarginImageSpan(drawable, 4, 4);
        spannableStringBuilder.append(" ");
        spannableStringBuilder.setSpan(centerVerticalWithMarginImageSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
        spannableStringBuilder.append((CharSequence) str);
    }
}
