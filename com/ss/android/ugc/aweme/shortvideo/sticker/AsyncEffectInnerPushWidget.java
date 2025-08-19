package com.ss.android.ugc.aweme.shortvideo.sticker;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.services.social.push.AIGCPushData;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AsyncEffectInnerPushWidget extends BaseBannerView {
    public final TextView actionTv;
    public final SmartImageView avatarIv;
    public final DmtTextView descriptionTv;
    public final View mRootView;
    public final DmtTextView nameTv;
    public final Lazy pushService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS323S0000000_25.get$arr$(448));

    public boolean com_ss_android_ugc_aweme_shortvideo_sticker_AsyncEffectInnerPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_shortvideo_sticker_AsyncEffectInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    private final IInnerPushService getPushService() {
        return (IInnerPushService) this.pushService$delegate.getValue();
    }

    public AsyncEffectInnerPushWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d0271, this);
        this.mRootView = viewInflate;
        this.nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.descriptionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        this.avatarIv = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.actionTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u0);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof AIGCPushData)) {
            return;
        }
        AIGCPushData aIGCPushData = (AIGCPushData) content;
        this.nameTv.setText(aIGCPushData.getTitle());
        this.descriptionTv.setText(aIGCPushData.getSubtitle());
        String cover = aIGCPushData.getCover();
        if (cover != null) {
            IInnerPushService pushService = getPushService();
            SmartImageView avatarIv = this.avatarIv;
            Intrinsics.checkNotNullExpressionValue(avatarIv, "avatarIv");
            pushService.bindAvatarImage(avatarIv, cover);
        }
        TextView textView = this.actionTv;
        String actionText = aIGCPushData.getActionText();
        int i = 0;
        if (actionText == null || actionText.length() == 0) {
            i = 8;
        }
        textView.setVisibility(i);
        textView.setText(aIGCPushData.getActionText());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(content, 3944));
    }

    public static boolean com_ss_android_ugc_aweme_shortvideo_sticker_AsyncEffectInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AsyncEffectInnerPushWidget asyncEffectInnerPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(asyncEffectInnerPushWidget.com_ss_android_ugc_aweme_shortvideo_sticker_AsyncEffectInnerPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, asyncEffectInnerPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.AsyncEffectInnerPushWidget", "com_ss_android_ugc_aweme_shortvideo_sticker_AsyncEffectInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
