package com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide;

import X.C0XNL;
import Y.ACListenerS61S0100000_24;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MuteInnerPushWidget extends BaseBannerView {
    public final DmtTextView mButton;
    public final DmtTextView mDescription;
    public final CircleImageView mIcon;
    public final View mRootView;
    public final DmtTextView mTitle;

    public boolean com_ss_android_ugc_aweme_mute_mutebusiness_ui_muteguide_MuteInnerPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_mute_mutebusiness_ui_muteguide_MuteInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    public final void recordBtmInfo() {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StartNodeInfo startNodeInfo = new StartNodeInfo();
        startNodeInfo.setType("inner_push");
        btmSDK.externalEvoke(startNodeInfo);
    }

    public MuteInnerPushWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d4593, this);
        this.mRootView = viewInflate;
        this.mTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._5fs_res_0x7f0acbe2);
        this.mDescription = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._5fq_res_0x7f0acbe0);
        this.mIcon = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._5fr_res_0x7f0acbe1);
        this.mButton = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._5fp_res_0x7f0acbdf);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        MuteInnerPushManager.INSTANCE.logInnerPush(new InnerPushMobParams("show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("chat_type", "open_silence_mode")), ""));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            MuteInnerPushManager.INSTANCE.logInnerPush(new InnerPushMobParams("slide_up", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("chat_ type", "open_silence_mode")), ""));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof MuteInnerPushContent)) {
            return;
        }
        MuteInnerPushContent muteInnerPushContent = (MuteInnerPushContent) content;
        if (muteInnerPushContent.getTitle().length() > 0) {
            this.mTitle.setText(muteInnerPushContent.getTitle());
        }
        if (muteInnerPushContent.getDescription().length() > 0) {
            this.mDescription.setText(muteInnerPushContent.getDescription());
        }
        if (muteInnerPushContent.getButtonText().length() > 0) {
            this.mButton.setText(muteInnerPushContent.getButtonText());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRootView, new ACListenerS61S0100000_24(this, 117));
    }

    public static boolean com_ss_android_ugc_aweme_mute_mutebusiness_ui_muteguide_MuteInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MuteInnerPushWidget muteInnerPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(muteInnerPushWidget.com_ss_android_ugc_aweme_mute_mutebusiness_ui_muteguide_MuteInnerPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, muteInnerPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mut.mut1.ui.muteguide.MuteInnerPushWidget", "com_ss_android_ugc_aweme_mute_mutebusiness_ui_muteguide_MuteInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
