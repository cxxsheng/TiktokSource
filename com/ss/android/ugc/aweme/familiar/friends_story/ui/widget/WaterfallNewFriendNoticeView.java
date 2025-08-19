package com.ss.android.ugc.aweme.familiar.friends_story.ui.widget;

import X.C0XNL;
import X.C118D;
import X.C119X;
import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class WaterfallNewFriendNoticeView extends NewFriendNoticeView {
    @Override // com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView
    public final void LIZLLL() {
        DuxAvatar avatarView = getAvatarView();
        if (avatarView != null) {
            avatarView.setAvatar(R.drawable.__res_0x7f081cf2);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView
    public final void LJ() {
        DuxAvatar avatarView = getAvatarView();
        if (avatarView != null) {
            avatarView.setAvatar(R.drawable.__res_0x7f081cf4);
        }
    }

    private final void setTextStyleForWaterfall(DuxTextView duxTextView) {
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
        duxTextView.setTextSpec(DuxTextView.TextSpec.P1S);
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.ui.w.WaterfallNewFriendNoticeView", "com_ss_android_ugc_aweme_familiar_friends_story_ui_widget_WaterfallNewFriendNoticeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView
    public final void LIZ(boolean z) {
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C118D c118d = this.f;
        if (c118d != null && !c118d.LIZIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (!C119X.LIZ() || !z)) {
            DuxAvatar avatarView = getAvatarView();
            if (avatarView != null) {
                NewFriendNoticeView.LIZJ(avatarView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInput), 6.0d, 4.0d, 4.0d, 4.0d, DuxAvatar.AvatarSize.DP_16);
            }
            DuxTextView textView = getTextView();
            if (textView != null) {
                setTextStyleForWaterfall(textView);
            }
            ViewGroup containerView = getContainerView();
            if (containerView != null) {
                containerView.setPadding(0, 0, UnitUtils.dp2px(10.0d), 0);
            }
        } else {
            DuxAvatar avatarView2 = getAvatarView();
            if (avatarView2 != null) {
                NewFriendNoticeView.LIZJ(avatarView2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInput), 8.0d, 8.0d, 6.0d, 8.0d, DuxAvatar.AvatarSize.DP_24);
            }
            DuxTextView textView2 = getTextView();
            if (textView2 != null) {
                setTextStyleForWaterfall(textView2);
            }
            ViewGroup containerView2 = getContainerView();
            if (containerView2 != null) {
                containerView2.setPadding(0, 0, UnitUtils.dp2px(12.0d), 0);
            }
        }
        DuxImageView iconView = getIconView();
        if (iconView != null) {
            iconView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(iconView.getContext(), R.color.TextPrimary), PorterDuff.Mode.SRC_IN);
            ViewGroup.LayoutParams layoutParams = iconView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart(UnitUtils.dp2px(10.0d));
                marginLayoutParams.setMarginEnd(UnitUtils.dp2px(4.0d));
                marginLayoutParams.bottomMargin = UnitUtils.dp2px(6.0d);
                marginLayoutParams.topMargin = UnitUtils.dp2px(6.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iconView, marginLayoutParams);
            }
        }
        setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081d1f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaterfallNewFriendNoticeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
