package com.ss.android.ugc.aweme.ad.download.push;

import X.C0XNL;
import X.C1554270qRK;
import X.C1554520qRj;
import X.C1555220qSr;
import X.C19818112Zc;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.settings.DownloadManagementConfig;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class DownloadInnerPushView extends BaseBannerView {
    public DownloadInnerPushContent content;
    public final View mRootView = View.inflate(getContext(), R.layout.__res_0x7f0d0bd9, this);
    public final CircleImageView avatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gdk);
    public final DmtTextView nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gdi);
    public final DmtTextView descriptionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gd5);
    public final DmtTextView actionText = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u8s);

    public boolean com_ss_android_ugc_aweme_ad_download_push_DownloadInnerPushView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_ad_download_push_DownloadInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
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
        mobDownloadPushShow();
    }

    public final void jumpToDownloadManager() throws JSONException {
        String str = (String) DownloadManagementConfig.LIZ.getValue();
        recordBtmInfo(str);
        jumpWebUrl(str);
    }

    private final void mobDownloadPushShow() {
        DownloadInnerPushContent downloadInnerPushContent = this.content;
        if (downloadInnerPushContent != null) {
            int type = downloadInnerPushContent.getType();
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 4) {
                            if (type == 5) {
                                C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", "othershow", String.valueOf(downloadInnerPushContent.getCid()), downloadInnerPushContent.getLogExtra(), null, null);
                                c19818112ZcLIZ.LJII("order_install_retouch");
                                c19818112ZcLIZ.LJIIIZ();
                                return;
                            }
                            return;
                        }
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("ad_log_extra", downloadInnerPushContent.getLogExtra());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("install_reTouch_pushSend", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "mobDownloadPushShow", "()V", "0");
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("ad_log_extra", downloadInnerPushContent.getLogExtra());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("download_reTouch_pushSend", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "mobDownloadPushShow", "()V", "0");
        }
    }

    public final void mobDownloadPushClick() {
        DownloadInnerPushContent downloadInnerPushContent = this.content;
        if (downloadInnerPushContent != null) {
            int type = downloadInnerPushContent.getType();
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 4) {
                            if (type == 5) {
                                C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", "otherclick", String.valueOf(downloadInnerPushContent.getCid()), downloadInnerPushContent.getLogExtra(), null, null);
                                c19818112ZcLIZ.LJII("order_install_retouch");
                                c19818112ZcLIZ.LJIIIZ();
                                return;
                            }
                            return;
                        }
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("ad_log_extra", downloadInnerPushContent.getLogExtra());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("install_reTouch_pushClick", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "mobDownloadPushClick", "()V", "0");
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("ad_log_extra", downloadInnerPushContent.getLogExtra());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("download_reTouch_pushClick", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "mobDownloadPushClick", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        mobDownloadPushDismiss(z);
    }

    private final void recordBtmInfo(String str) throws JSONException {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StartNodeInfo startNodeInfo = new StartNodeInfo();
        startNodeInfo.setType("inner_push");
        if (str != null) {
            startNodeInfo.getExtraInfo().putOpt("schema", str);
        }
        btmSDK.externalEvoke(startNodeInfo);
    }

    public final void continueDownload(DownloadInnerPushContent downloadInnerPushContent) throws JSONException {
        String downloadUrl = downloadInnerPushContent.getDownloadUrl();
        recordBtmInfo(downloadUrl);
        AppDownloadServiceDelegate.LJIIL().LJIIJ().action(downloadUrl, downloadInnerPushContent.getCid(), 2);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(final BannerInfo bannerInfo) {
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        if (!(bannerInfo instanceof DownloadInnerPushContent)) {
            return;
        }
        DownloadInnerPushContent downloadInnerPushContent = (DownloadInnerPushContent) bannerInfo;
        this.content = downloadInnerPushContent;
        this.nameTv.setText(downloadInnerPushContent.getTitle());
        this.descriptionTv.setText(downloadInnerPushContent.getDes());
        this.actionText.setText(downloadInnerPushContent.getActionText());
        String imageUrl = downloadInnerPushContent.getImageUrl();
        if (imageUrl != null) {
            FrescoHelper.bindImage((RemoteImageView) this.avatarIv, imageUrl);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRootView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView.showBannerContent.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) throws JSONException {
                String simpleName;
                switch (((DownloadInnerPushContent) bannerInfo).getType()) {
                    case 1:
                        this.jumpToDownloadManager();
                        break;
                    case 2:
                        this.jumpToDownloadManager();
                        break;
                    case 3:
                        this.continueDownload((DownloadInnerPushContent) bannerInfo);
                        break;
                    case 4:
                        this.continueDownload((DownloadInnerPushContent) bannerInfo);
                        break;
                    case 5:
                        this.continueDownload((DownloadInnerPushContent) bannerInfo);
                        break;
                    case 6:
                        this.jumpToDownloadManager();
                        break;
                    case 7:
                        this.continueDownload((DownloadInnerPushContent) bannerInfo);
                        break;
                }
                BaseBannerView.dismiss$default(this, false, false, AFLambdaS302S0000000_6.get$arr$(319), 3, null);
                this.mobDownloadPushClick();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.pus.DownloadInnerPushView$showBannerContent$2", "com_ss_android_ugc_aweme_ad_download_push_DownloadInnerPushView$showBannerContent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    private final void jumpWebUrl(String str) {
        String string;
        String logExtra;
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJJIFFI(str);
        c1554270qRK.LIZ.LIZIZ.LIZJ = true;
        c1554270qRK.LJJ(true);
        DownloadInnerPushContent downloadInnerPushContent = this.content;
        String str2 = "";
        if (downloadInnerPushContent == null || (string = Long.valueOf(downloadInnerPushContent.getCid()).toString()) == null) {
            string = "";
        }
        c1554270qRK.LJII(string);
        DownloadInnerPushContent downloadInnerPushContent2 = this.content;
        if (downloadInnerPushContent2 != null && (logExtra = downloadInnerPushContent2.getLogExtra()) != null) {
            str2 = logExtra;
        }
        c1554270qRK.LJIILL(str2);
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iAdRouterTaskFactoryService.LIZIZ(c1554520qRj, context).execute();
    }

    private final void mobDownloadPushDismiss(boolean z) {
        DownloadInnerPushContent downloadInnerPushContent = this.content;
        if (downloadInnerPushContent != null) {
            int type = downloadInnerPushContent.getType();
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 4) {
                            if (type == 5) {
                                C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", "othershow_over", String.valueOf(downloadInnerPushContent.getCid()), downloadInnerPushContent.getLogExtra(), null, null);
                                c19818112ZcLIZ.LJII("order_install_retouch");
                                c19818112ZcLIZ.LJIIIZ();
                                return;
                            }
                            return;
                        }
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("ad_log_extra", downloadInnerPushContent.getLogExtra());
                eventMapBuilderNewBuilder.appendParam("isByUser", Boolean.valueOf(z));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("install_reTouch_pushDismiss", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "mobDownloadPushDismiss", "(Z)V", "0");
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("ad_log_extra", downloadInnerPushContent.getLogExtra());
            eventMapBuilderNewBuilder2.appendParam("isByUser", Boolean.valueOf(z));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("download_reTouch_pushDismiss", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushView", "mobDownloadPushDismiss", "(Z)V", "0");
        }
    }

    public static boolean com_ss_android_ugc_aweme_ad_download_push_DownloadInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DownloadInnerPushView downloadInnerPushView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(downloadInnerPushView.com_ss_android_ugc_aweme_ad_download_push_DownloadInnerPushView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, downloadInnerPushView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.pus.DownloadInnerPushView", "com_ss_android_ugc_aweme_ad_download_push_DownloadInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
