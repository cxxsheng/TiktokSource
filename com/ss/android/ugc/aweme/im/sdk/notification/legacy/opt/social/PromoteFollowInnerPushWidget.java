package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social;

import X.C0FEA;
import X.C0XNL;
import X.C2245201CnT;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.Group;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS190S0101000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class PromoteFollowInnerPushWidget extends BaseBannerView {
    public static final C2245201CnT Companion = new Object() { // from class: X.1CnT
    };
    public final Function1<View, Unit> followBtnClickListener;
    public final long inflateEndTime;
    public final long inflateStartTime = SystemClock.uptimeMillis();
    public final CircleImageView mAvatarIconIv;
    public final View mAvatarIcons;
    public final CircleImageView mAvatarIv;
    public final View mContentView;
    public SocialNotificationContent mCurrNotificationContent;
    public int mCurrentWidgetType;
    public final DuxTextView mDescriptionFirstTv;
    public final DuxTextView mDescriptionTv;
    public final DuxTextView mNameSecondTv;
    public final DuxTextView mNameTv;
    public DuxTextView mPushActionTv;
    public final View mRootView;

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_PromoteFollowInnerPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_PromoteFollowInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        logInnerPushEvent("show");
    }

    private final void mobFollow() {
        String fromUserId;
        HashMap map = new HashMap();
        map.put("follow_type", "mutual");
        map.put("enter_method", "promote_follow_inner_push");
        SocialNotificationContent socialNotificationContent = this.mCurrNotificationContent;
        if (socialNotificationContent != null && (fromUserId = socialNotificationContent.getFromUserId()) != null) {
            map.put("to_user_id", fromUserId);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushWidget", "mobFollow", "()V", "0");
    }

    public PromoteFollowInnerPushWidget() {
        View mRootView = View.inflate(getContext(), R.layout.__res_0x7f0d1c80, this);
        this.inflateEndTime = SystemClock.uptimeMillis();
        this.mRootView = mRootView;
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.content);
        this.mAvatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.avatar_iv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.bew);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof Group) {
            ((ConstraintHelper) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setReferencedIds(new int[]{R.id.beu, R.id.bet});
        }
        this.mAvatarIcons = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mAvatarIconIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.bet);
        this.mNameTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.si5);
        this.mNameSecondTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.rya);
        this.mDescriptionFirstTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.fxe);
        this.mDescriptionTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.ehv);
        this.mPushActionTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u7_);
        this.followBtnClickListener = new ALambdaS932S0100000_48(this, 231);
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        ViewExtensionFunctionsKt.onDebounceClick(500L, mRootView, new ALambdaS932S0100000_48(this, 229));
        DuxTextView mPushActionTv = this.mPushActionTv;
        Intrinsics.checkNotNullExpressionValue(mPushActionTv, "mPushActionTv");
        ViewExtensionFunctionsKt.onDebounceClick(500L, mPushActionTv, new ALambdaS932S0100000_48(this, 230));
    }

    private final boolean isLanding(String str) {
        return Intrinsics.areEqual(str, "promote_follow_landing");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            logInnerPushEvent("slide_up");
        }
    }

    private final void bindTitle(SocialNotificationContent socialNotificationContent) {
        this.mNameSecondTv.setText(socialNotificationContent.getSecondTitle());
        this.mNameTv.setText(socialNotificationContent.getTitle());
    }

    private final void bindActionText(SocialNotificationContent socialNotificationContent) {
        int i;
        String extButtonText = socialNotificationContent.getExtButtonText();
        this.mPushActionTv.setVisibility(0);
        DuxTextView duxTextView = this.mPushActionTv;
        if (extButtonText == null || extButtonText.length() == 0) {
            if (isLanding(socialNotificationContent.getSpecPushType())) {
                i = R.string.__res_0x7f114920;
            } else {
                i = R.string.__res_0x7f113fec;
            }
            extButtonText = C0FEA.LIZ(i);
        }
        duxTextView.setText(extButtonText);
    }

    private final void bindHeadImage(SocialNotificationContent socialNotificationContent) {
        if (socialNotificationContent.getAvatar() != null) {
            ImFrescoHelper.LIZ(this.mAvatarIv, socialNotificationContent.getAvatar(), "PromoteFollowInnerPushWidget0");
        } else {
            if (socialNotificationContent.getAvatarUrl() == null) {
                return;
            }
            ImFrescoHelper.LIZIZ(this.mAvatarIv, socialNotificationContent.getAvatarUrl(), "PromoteFollowInnerPushWidget1");
        }
    }

    public final void doAction(int i) {
        if (i != 0) {
            if (i == 9) {
                Lazy lazy = SocialInteractionInnerPushManager.LIZ;
                SocialInteractionInnerPushManager.LIZ(this.mCurrNotificationContent, this.mPushActionTv, this.followBtnClickListener);
                logInnerPushEvent("click");
                mobFollow();
                return;
            }
            return;
        }
        BaseBannerView.dismiss$default(this, false, false, new ALambdaS190S0101000_48(this, i, 6), 3, null);
    }

    public final void logInnerPushEvent(String str) {
        InnerPushMessage message;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("chat_type", "non_real_time_follow");
        linkedHashMap.put("inflate_duration", String.valueOf(this.inflateEndTime - this.inflateStartTime));
        InnerPushMobParams innerPushMobParams = new InnerPushMobParams(str, linkedHashMap, "");
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        SocialNotificationContent socialNotificationContent = this.mCurrNotificationContent;
        if (socialNotificationContent != null) {
            message = socialNotificationContent.getMessage();
        } else {
            message = null;
        }
        iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.logInnerPush(innerPushMobParams, message);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(final BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof SocialNotificationContent)) {
            return;
        }
        SocialNotificationContent socialNotificationContent = (SocialNotificationContent) content;
        this.mCurrNotificationContent = socialNotificationContent;
        this.mCurrentWidgetType = isLanding(socialNotificationContent.getSpecPushType()) ? 1 : 0;
        this.mAvatarIcons.setVisibility(8);
        bindHeadImage(socialNotificationContent);
        bindTitle(socialNotificationContent);
        bindDescription(socialNotificationContent);
        bindActionText(socialNotificationContent);
        View view = this.mContentView;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.1CnS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strRelease;
                    View view2 = this.a.mContentView;
                    if (view2 != null) {
                        if (!TextUtils.isEmpty(((SocialNotificationContent) content).getTitle())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(((SocialNotificationContent) content).getTitle());
                            sb.append(' ');
                            CharSequence description = ((SocialNotificationContent) content).getDescription();
                            if (description == null) {
                                description = "";
                            }
                            sb.append((Object) description);
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            strRelease = "收到了一条站内推送";
                        }
                        view2.setContentDescription(strRelease);
                    }
                    View view3 = this.a.mContentView;
                    if (view3 != null) {
                        view3.sendAccessibilityEvent(128);
                    }
                }
            }, 200L);
        }
    }

    private final void bindDescription(SocialNotificationContent socialNotificationContent) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        this.mDescriptionFirstTv.setVisibility(8);
        DuxTextView duxTextView = this.mDescriptionTv;
        ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(0, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            marginLayoutParams2 = marginLayoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams2);
        CharSequence description = socialNotificationContent.getDescription();
        if (description != null && description.length() != 0) {
            this.mDescriptionTv.setVisibility(0);
            this.mDescriptionTv.setText(socialNotificationContent.getDescription());
        } else {
            this.mDescriptionTv.setVisibility(8);
        }
        EmojiViewHelper.checkEmoji(this.mDescriptionTv);
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_PromoteFollowInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PromoteFollowInnerPushWidget promoteFollowInnerPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(promoteFollowInnerPushWidget.com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_PromoteFollowInnerPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, promoteFollowInnerPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.so.PromoteFollowInnerPushWidget", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_PromoteFollowInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
