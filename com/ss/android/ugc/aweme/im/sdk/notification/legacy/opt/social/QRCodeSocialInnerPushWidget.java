package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social;

import X.C0XNL;
import X.C2245171CnQ;
import Y.ACListenerS84S0100000_48;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class QRCodeSocialInnerPushWidget extends BaseBannerView {
    public static final C2245171CnQ Companion = new Object() { // from class: X.1CnQ
    };
    public EntryLightInteractionConf entryConf;
    public final long inflateEndTime;
    public final long inflateStartTime = SystemClock.uptimeMillis();
    public final CircleImageView mAvatarIv;
    public final View mContentView;
    public SocialNotificationContent mCurrNotificationContent;
    public final DuxTextView mDescriptionFirstTv;
    public final DuxTextView mDescriptionTv;
    public final DuxTextView mNameSecondTv;
    public final DuxTextView mNameTv;
    public DuxTextView mPushActionTv;
    public final View mRootView;

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_QRCodeSocialInnerPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_QRCodeSocialInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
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
        mobInnerPushEvent("show");
    }

    public QRCodeSocialInnerPushWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1c80, this);
        this.inflateEndTime = SystemClock.uptimeMillis();
        this.mRootView = viewInflate;
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.mAvatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.mNameTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.mNameSecondTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rya);
        this.mDescriptionTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        this.mDescriptionFirstTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxe);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7_);
        this.mPushActionTv = duxTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS84S0100000_48(this, 13));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            mobInnerPushEvent("slide_up");
        }
    }

    private final void bindTitle(SocialNotificationContent socialNotificationContent) {
        this.mNameTv.setText(socialNotificationContent.getUserName());
        this.mNameSecondTv.setVisibility(8);
    }

    public final void mobFollowEvent(String str) {
        FollowUserEvent followUserEvent = new FollowUserEvent("follow");
        followUserEvent.LIZJ = "qr_code_detail";
        followUserEvent.LJJLI = "scan_follow_back_push";
        followUserEvent.LJJJLL = str;
        followUserEvent.LLFII = str;
        followUserEvent.post();
    }

    private final void bindHeadImage(SocialNotificationContent socialNotificationContent) {
        if (socialNotificationContent.getAvatar() != null) {
            ImFrescoHelper.LIZ(this.mAvatarIv, socialNotificationContent.getAvatar(), "QRCodeSocialInnerPushWidget");
        } else {
            if (socialNotificationContent.getAvatarUrl() == null) {
                return;
            }
            ImFrescoHelper.LIZIZ(this.mAvatarIv, socialNotificationContent.getAvatarUrl(), "QRCodeSocialInnerPushWidget1");
        }
    }

    public final void mobInnerPushEvent(String str) {
        InnerPushMessage message;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("chat_type", "scan_follow_back_push");
        linkedHashMap.put("enter_from", "qr_code_detail");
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
    public void showBannerContent(BannerInfo content) {
        String fromSecUid;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof SocialNotificationContent)) {
            return;
        }
        SocialNotificationContent socialNotificationContent = (SocialNotificationContent) content;
        this.mCurrNotificationContent = socialNotificationContent;
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        if (socialNotificationContent != null) {
            fromSecUid = socialNotificationContent.getFromSecUid();
        } else {
            fromSecUid = null;
        }
        this.entryConf = lightInteractionService.LJIIIIZZ("qrcode_detail", fromSecUid);
        bindHeadImage(socialNotificationContent);
        bindTitle(socialNotificationContent);
        bindActionText(socialNotificationContent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindActionText(com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent r7) {
        /*
            r6 = this;
            java.lang.String r2 = r7.getPushType()
            r5 = 8
            r4 = 0
            if (r2 == 0) goto L27
            int r1 = r2.hashCode()
            r0 = -2026635240(0xffffffff87340018, float:-1.3541722E-34)
            if (r1 == r0) goto L76
            r0 = -1268958287(0xffffffffb45d3bb1, float:-2.0603945E-7)
            if (r1 == r0) goto L4f
            r0 = 49
            if (r1 == r0) goto L46
            r0 = 55
            if (r1 != r0) goto L27
            java.lang.String r0 = "7"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L58
        L27:
            com.bytedance.dux.text.DuxTextView r0 = r6.mDescriptionFirstTv
            r0.setVisibility(r5)
            com.bytedance.dux.text.DuxTextView r5 = r6.mDescriptionTv
            android.view.ViewGroup$LayoutParams r3 = r5.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            int r2 = r3.topMargin
            int r1 = r3.rightMargin
            int r0 = r3.bottomMargin
            r3.setMargins(r4, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r3)
            return
        L46:
            java.lang.String r0 = "1"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7f
            goto L27
        L4f:
            java.lang.String r0 = "follow"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L58
            goto L27
        L58:
            com.bytedance.dux.text.DuxTextView r1 = r6.mPushActionTv
            r0 = 2131836908(0x7f113fec, float:1.9306996E38)
            java.lang.String r0 = X.C0FEA.LIZ(r0)
            r1.setText(r0)
            com.bytedance.dux.text.DuxTextView r1 = r6.mDescriptionTv
            r0 = 2131838666(0x7f1146ca, float:1.9310562E38)
            java.lang.String r0 = X.C0FEA.LIZ(r0)
            r1.setText(r0)
            com.bytedance.dux.text.DuxTextView r0 = r6.mPushActionTv
            r0.setVisibility(r4)
            goto L27
        L76:
            java.lang.String r0 = "followback"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7f
            goto L27
        L7f:
            com.bytedance.dux.text.DuxTextView r3 = r6.mPushActionTv
            com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService r2 = com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LIZIZ
            com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf r1 = r6.entryConf
            int r0 = r3.getLineHeight()
            java.lang.CharSequence r0 = r2.LJIIIZ(r1, r0)
            r3.setText(r0)
            com.bytedance.dux.text.DuxTextView r1 = r6.mDescriptionTv
            r0 = 2131838665(0x7f1146c9, float:1.931056E38)
            java.lang.String r0 = X.C0FEA.LIZ(r0)
            r1.setText(r0)
            com.bytedance.dux.text.DuxTextView r1 = r6.mPushActionTv
            com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf r0 = r6.entryConf
            if (r0 == 0) goto La7
            r0 = 0
        La3:
            r1.setVisibility(r0)
            goto L27
        La7:
            r0 = 8
            goto La3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.QRCodeSocialInnerPushWidget.bindActionText(com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent):void");
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_QRCodeSocialInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(QRCodeSocialInnerPushWidget qRCodeSocialInnerPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(qRCodeSocialInnerPushWidget.com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_QRCodeSocialInnerPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, qRCodeSocialInnerPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.so.QRCodeSocialInnerPushWidget", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_social_QRCodeSocialInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
