package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social;

import X.C0FEA;
import X.C0XNL;
import X.C555440Ljf;
import Y.ACListenerS40S0100000_2;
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
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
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
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class MultiAccountSocialInnerPushWidget extends BaseBannerView {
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

    private final boolean isNormalType(int i) {
        return i == 0;
    }

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_MultiAccountSocialInnerPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_MultiAccountSocialInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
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

    public MultiAccountSocialInnerPushWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1c80, this);
        this.inflateEndTime = SystemClock.uptimeMillis();
        this.mRootView = viewInflate;
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.mAvatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bew);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof Group) {
            ((ConstraintHelper) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setReferencedIds(new int[]{R.id.beu, R.id.bet});
        }
        this.mAvatarIcons = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mAvatarIconIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bet);
        this.mNameTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.mNameSecondTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rya);
        this.mDescriptionFirstTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxe);
        this.mDescriptionTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        this.mPushActionTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7_);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 2853));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            logInnerPushEvent("slide_up");
        }
    }

    private final void bindTitle(SocialNotificationContent socialNotificationContent) {
        this.mNameTv.setText(socialNotificationContent.getTitle());
    }

    private final void bindActionText(SocialNotificationContent socialNotificationContent) {
        String extButtonText = socialNotificationContent.getExtButtonText();
        if (extButtonText == null || extButtonText.length() == 0) {
            extButtonText = C0FEA.LIZ(R.string.__res_0x7f114b7a);
        }
        this.mPushActionTv.setVisibility(0);
        this.mPushActionTv.setText(extButtonText);
    }

    private final void bindAvatarIcon(int i) {
        C555440Ljf c555440Ljf = new C555440Ljf(this.mAvatarIconIv);
        c555440Ljf.LIZ.LJ = i;
        c555440Ljf.LIZ("cause_MultiAccountSocialInnerPushWidget");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        this.mAvatarIcons.setVisibility(0);
    }

    public final void doAction(int i) {
        if (i == 11) {
            BaseBannerView.dismiss$default(this, false, false, new ALambdaS879S0100000_48(this, 315), 3, null);
        }
    }

    public final void logInnerPushEvent(String str) {
        InnerPushMessage message;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("chat_type", "multi_account_interaction_push");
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
        this.mCurrentWidgetType = socialNotificationContent.getType();
        this.mAvatarIcons.setVisibility(8);
        bindHeadImage(socialNotificationContent);
        bindTitle(socialNotificationContent);
        bindDescription(socialNotificationContent);
        bindActionText(socialNotificationContent);
        View view = this.mContentView;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.1CnU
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
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        String extContent = socialNotificationContent.getExtContent();
        if (extContent != null && extContent.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        if (z) {
            this.mDescriptionFirstTv.setVisibility(8);
            DuxTextView duxTextView = this.mDescriptionTv;
            ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.setMargins(0, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                marginLayoutParams3 = marginLayoutParams2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams3);
        } else {
            this.mDescriptionFirstTv.setVisibility(0);
            this.mDescriptionFirstTv.setText(socialNotificationContent.getExtContent());
            DuxTextView duxTextView2 = this.mDescriptionTv;
            ViewGroup.LayoutParams layoutParams2 = duxTextView2.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.setMargins((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 4.0f), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                marginLayoutParams3 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, marginLayoutParams3);
        }
        String multiAccountDescription = socialNotificationContent.getMultiAccountDescription();
        if (multiAccountDescription != null && multiAccountDescription.length() != 0) {
            this.mDescriptionTv.setVisibility(0);
            this.mDescriptionTv.setText(socialNotificationContent.getMultiAccountDescription());
        } else {
            this.mDescriptionTv.setVisibility(8);
        }
        if (socialNotificationContent.getType() == 9 || socialNotificationContent.getType() == 6 || socialNotificationContent.getType() == 12 || socialNotificationContent.getType() == 7) {
            EmojiViewHelper.checkEmoji(this.mDescriptionTv);
        }
    }

    private final void bindHeadImage(SocialNotificationContent socialNotificationContent) {
        if (isNormalType(socialNotificationContent.getType())) {
            if (socialNotificationContent.getAvatar() != null) {
                ImFrescoHelper.LIZ(this.mAvatarIv, socialNotificationContent.getAvatar(), "MultiAccountSocialInnerPushWidget");
                return;
            } else {
                if (socialNotificationContent.getAvatarUrl() == null) {
                    return;
                }
                ImFrescoHelper.LIZIZ(this.mAvatarIv, socialNotificationContent.getAvatarUrl(), "MultiAccountSocialInnerPushWidget1");
                return;
            }
        }
        if (socialNotificationContent.getType() == 7) {
            ImFrescoHelper.LIZIZ(this.mAvatarIv, socialNotificationContent.getAvatarUrl(), "MultiAccountSocialInnerPushWidget2");
            bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_comment);
            return;
        }
        if (socialNotificationContent.getType() != 8 && socialNotificationContent.getType() != 16) {
            if (socialNotificationContent.getType() == 9) {
                ImFrescoHelper.LIZIZ(this.mAvatarIv, socialNotificationContent.getAvatarUrl(), "MultiAccountSocialInnerPushWidget4");
                bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_at);
                return;
            } else {
                if (socialNotificationContent.getType() != 100) {
                    return;
                }
                ImFrescoHelper.LIZIZ(this.mAvatarIv, socialNotificationContent.getAvatarUrl(), "MultiAccountSocialInnerPushWidget5");
                this.mAvatarIcons.setVisibility(8);
                return;
            }
        }
        ImFrescoHelper.LIZIZ(this.mAvatarIv, socialNotificationContent.getAvatarUrl(), "MultiAccountSocialInnerPushWidget3");
        bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_like);
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_MultiAccountSocialInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MultiAccountSocialInnerPushWidget multiAccountSocialInnerPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(multiAccountSocialInnerPushWidget.com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_MultiAccountSocialInnerPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, multiAccountSocialInnerPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.so.MultiAccountSocialInnerPushWidget", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_MultiAccountSocialInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
