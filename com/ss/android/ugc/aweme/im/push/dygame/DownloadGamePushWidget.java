package com.ss.android.ugc.aweme.im.push.dygame;

import X.C0XNL;
import Y.ACListenerS42S0100000_4;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DownloadGamePushWidget extends BaseBannerView {
    public DownloadGamePushContent downloadContent;
    public final RemoteRoundImageView icon;
    public final View root;
    public final TextView title;
    public final TextView tvContent;
    public final TextView tvDownload;

    public boolean com_ss_android_ugc_aweme_im_push_dygame_DownloadGamePushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_push_dygame_DownloadGamePushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    public final void mobPushClick() {
        InnerPushMessage innerPushMessage;
        InnerPushMobParams innerPushMobParams = new InnerPushMobParams("click", new LinkedHashMap(), "");
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        DownloadGamePushContent downloadGamePushContent = this.downloadContent;
        if (downloadGamePushContent != null) {
            innerPushMessage = downloadGamePushContent.getInnerPushMessage();
        } else {
            innerPushMessage = null;
        }
        iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.logInnerPush(innerPushMobParams, innerPushMessage);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        InnerPushMessage innerPushMessage;
        InnerPushMobParams innerPushMobParams = new InnerPushMobParams("show", new LinkedHashMap(), "");
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        DownloadGamePushContent downloadGamePushContent = this.downloadContent;
        if (downloadGamePushContent != null) {
            innerPushMessage = downloadGamePushContent.getInnerPushMessage();
        } else {
            innerPushMessage = null;
        }
        iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.logInnerPush(innerPushMobParams, innerPushMessage);
    }

    public final void recordBtmInfo() {
        InnerPushMessage innerPushMessage;
        DownloadGamePushContent downloadGamePushContent = this.downloadContent;
        if (downloadGamePushContent != null && (innerPushMessage = downloadGamePushContent.getInnerPushMessage()) != null && innerPushMessage.getOpenUrl() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType("inner_push");
            startNodeInfo.getExtraInfo().putOpt("schema", innerPushMessage.getOpenUrl());
            btmSDK.externalEvoke(startNodeInfo);
        }
    }

    public DownloadGamePushWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d2272, this);
        this.root = viewInflate;
        this.icon = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ned);
        this.title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._22h_res_0x7f0abc89);
        this.tvContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._22e_res_0x7f0abc86);
        this.tvDownload = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16l_res_0x7f0ab6e0);
        if (viewInflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS42S0100000_4(this, 355));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        InnerPushMessage innerPushMessage;
        if (z) {
            InnerPushMobParams innerPushMobParams = new InnerPushMobParams("slide_up", new LinkedHashMap(), "");
            IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            DownloadGamePushContent downloadGamePushContent = this.downloadContent;
            if (downloadGamePushContent != null) {
                innerPushMessage = downloadGamePushContent.getInnerPushMessage();
            } else {
                innerPushMessage = null;
            }
            iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.logInnerPush(innerPushMobParams, innerPushMessage);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof DownloadGamePushContent)) {
            return;
        }
        DownloadGamePushContent downloadGamePushContent = (DownloadGamePushContent) content;
        this.downloadContent = downloadGamePushContent;
        RemoteRoundImageView remoteRoundImageView = this.icon;
        if (remoteRoundImageView != null) {
            FrescoHelper.bindImage((RemoteImageView) remoteRoundImageView, downloadGamePushContent.getGameIcon());
        }
        TextView textView = this.title;
        if (textView != null) {
            textView.setText(downloadGamePushContent.getTitle());
        }
        TextView textView2 = this.tvContent;
        if (textView2 != null) {
            textView2.setText(downloadGamePushContent.getDesc());
        }
    }

    public static boolean com_ss_android_ugc_aweme_im_push_dygame_DownloadGamePushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DownloadGamePushWidget downloadGamePushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(downloadGamePushWidget.com_ss_android_ugc_aweme_im_push_dygame_DownloadGamePushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, downloadGamePushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pus.dyg3.DownloadGamePushWidget", "com_ss_android_ugc_aweme_im_push_dygame_DownloadGamePushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
