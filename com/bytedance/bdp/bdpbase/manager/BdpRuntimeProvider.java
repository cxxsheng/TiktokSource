package com.bytedance.bdp.bdpbase.manager;

import X.C01Z6;
import X.C0IYR;
import X.C0IYX;
import X.C0IZ4;
import X.C0J0Y;
import X.C0J13;
import X.C0J8S;
import X.C0JST;
import X.C0JTB;
import X.C1154080g1r;
import X.C1170800gSp;
import X.C11G1;
import X.C11G2;
import X.C11G3;
import X.C11G4;
import X.C11G5;
import X.C11G6;
import X.C11G7;
import X.C11G8;
import X.C11G9;
import X.C11GQ;
import X.C11GR;
import X.C11GW;
import X.C11KY;
import X.C11L2;
import X.C11SH;
import X.C1217310hfq;
import X.C1220480hkx;
import X.C1255110ieo;
import X.C1255120iep;
import X.C1256090igO;
import X.C1265740ivx;
import X.C1266910ixq;
import X.C1275820jCD;
import X.C1284470jQA;
import X.C12FW;
import X.C12K9;
import X.C13QE;
import X.C1409040mf5;
import X.C1522030pbK;
import X.C1523350pdS;
import X.C1527860pkj;
import X.C1529690png;
import X.C1546620qEz;
import X.C1563900qgr;
import X.C1570350qrG;
import X.C1769560w2Z;
import X.C1777060wEf;
import X.C1777860wFx;
import X.C1781850wMO;
import X.C1785250wRs;
import X.C1792340wdJ;
import X.C1792660wdp;
import X.C1795910wj4;
import X.C1796520wk3;
import X.C1800900wr7;
import X.C1800910wr8;
import X.C1801190wra;
import X.C1801310wrm;
import X.C1803160wul;
import X.C1807460x1h;
import X.C1808300x33;
import X.C1809890x5c;
import X.C1809910x5e;
import X.C1810590x6k;
import X.C1810800x75;
import X.C1827510xY2;
import X.C1905060zZ7;
import X.C19512211Fl;
import X.C19512311Fm;
import X.C19512411Fn;
import X.C19512511Fo;
import X.C19512611Fp;
import X.C19512711Fq;
import X.C19512811Fr;
import X.C19512911Fs;
import X.C19513011Ft;
import X.C19513111Fu;
import X.C19513211Fv;
import X.C19513311Fw;
import X.C19513511Fy;
import X.C19513611Fz;
import X.C19518911Ia;
import X.C19520111Im;
import X.C19522611Jl;
import X.C19522711Jm;
import X.C19527711Lk;
import X.C19571011ar;
import X.C19577811bx;
import X.C19581211cV;
import X.C19778112Js;
import X.C19824712ag;
import X.C19836512ca;
import X.C19859912gM;
import X.C19860012gN;
import X.C19HW;
import X.C1A0O;
import X.C1C8V;
import X.C1C8W;
import X.C1C94;
import X.C1E76;
import X.C1HK0;
import X.C1HK1;
import X.C1HMJ;
import X.C21441318oq;
import X.C21709119qw;
import X.C2223341BtJ;
import X.C2229531C7w;
import X.C2229741C8r;
import X.C2250451Cvw;
import X.C2296621EoD;
import X.C2304001F0h;
import X.C2320571Flk;
import X.C2320591Flm;
import X.C2357811HBg;
import X.C2358711HEs;
import X.C436790Gxm;
import X.C445860HTp;
import X.C445870HTq;
import X.C453710Hjy;
import X.C453740Hk1;
import X.C457170HpY;
import X.C459440HtD;
import X.C460550Hv0;
import X.C472870IZm;
import X.C474260Ic1;
import X.C474330Ic8;
import X.C475490Ie0;
import X.C480930Imm;
import X.C481250InI;
import X.C482890Ipw;
import X.C483130IqK;
import X.C486450Ivg;
import X.C486710Iw6;
import X.C488360Iyl;
import X.C489250J0m;
import X.C490080J3r;
import X.C490590J5q;
import X.C492290JCe;
import X.C493400JGl;
import X.C560110LrC;
import X.C5736025j;
import X.C779930Ubs;
import X.C803850VYm;
import X.C966980bA5;
import com.android.ttcjpaysdk.demo.api.ICJDemoRouter;
import com.byted.mgl.merge.plug.rtc.bytertc.MglRtcServiceImpl;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.BdpOpenSchemaTimelineManageService;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectService;
import com.byted.mgl.merge.service.api.facialverify.BdpFacialVerifyService;
import com.byted.mgl.merge.service.api.host.BdpGameAccountService;
import com.byted.mgl.merge.service.api.host.BdpGameVideoService;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.byted.mgl.merge.service.api.im.BdpImGroupService;
import com.byted.mgl.merge.service.api.imageupload.BdpAppImageUploadService;
import com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService;
import com.byted.mgl.merge.service.api.location.BdpHostMapNativeService;
import com.byted.mgl.merge.service.api.location.BdpMapService;
import com.byted.mgl.merge.service.api.location.LocatorService;
import com.byted.mgl.merge.service.api.pay.BdpGamePayService;
import com.byted.mgl.merge.service.api.platform.IGamePrefetchService;
import com.byted.mgl.merge.service.api.platform.IGetAbConfigService;
import com.byted.mgl.merge.service.api.platform.IHostDowngradingOptService;
import com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService;
import com.byted.mgl.merge.service.api.platform.IOpenMainService;
import com.byted.mgl.merge.service.api.platform.IPreloadGameService;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.byted.mgl.merge.service.api.rtc.IMglRtcService;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.byted.mgl.merge.service.api.shortcut.BdpShortcutService;
import com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService;
import com.byted.mgl.merge.service.api.timeline.IGameTimelineService;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.byted.mgl.merge.service.api.ui.IBdpHostMiniGameViewService;
import com.byted.mgl.minigame.merge.service.impl.internal.MiniGameInvCallerServiceImpl;
import com.bytedance.aweme.open.commonbasic.BdpMgModuleService;
import com.bytedance.aweme.open.commonbasic.IMiniGameModuleService;
import com.bytedance.aweme.open.commonbasic.IModuleService;
import com.bytedance.bdp.app.interactgame.biz.hostmethod.BdpInteractHostMethodServiceImpl;
import com.bytedance.bdp.app.live.BdpLiveService;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.appdownloader.downloader.BdpDownloaderService;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.bdpservice.anchor.BdpAnchorService;
import com.bytedance.bdp.app.miniapp.bdpservice.assets.BdpAssetsService;
import com.bytedance.bdp.app.miniapp.bdpservice.assets.BdpAssetsServiceImpl;
import com.bytedance.bdp.app.miniapp.bdpservice.bottom.bar.BdpBottomBarService;
import com.bytedance.bdp.app.miniapp.bdpservice.livecast.BdpMiniAppLiveCastService;
import com.bytedance.bdp.app.miniapp.bdpservice.sonic.BdpSonicInitService;
import com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusApiServiceImpl;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl;
import com.bytedance.bdp.app.miniapp.pkg.service.IBdpUnityGamePkgManagerService;
import com.bytedance.bdp.app.miniapp.se.live.BdpLiveMountService;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService;
import com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService;
import com.bytedance.bdp.app.onecard.card.BdpOneCardService;
import com.bytedance.bdp.app.onecard.host.BdpOneCardHostService;
import com.bytedance.bdp.app.onecard.view.OneCardViewService;
import com.bytedance.bdp.appbase.api.BdpOpenApiUrlService;
import com.bytedance.bdp.appbase.api.impl.BdpOpenApiUrlServiceImpl;
import com.bytedance.bdp.appbase.base.abtest.BdpAbTestService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolService;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoService;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpAppLogService;
import com.bytedance.bdp.appbase.base.log.BdpAppLogServiceImpl;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.base.network.BdpAppNetServiceImpl;
import com.bytedance.bdp.appbase.base.schema.BdpSchemaEncodeServiceImpl;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.appbase.change.BdpBreakingChangeService;
import com.bytedance.bdp.appbase.history.BdpAppHistoryService;
import com.bytedance.bdp.appbase.media.BdpMediaService;
import com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService;
import com.bytedance.bdp.appbase.service.protocol.permission.BdpApiPermissionService;
import com.bytedance.bdp.appbase.settings.BdpAppSettingsService;
import com.bytedance.bdp.appbase.settingservice.IBdpSettingService;
import com.bytedance.bdp.appbase.snapshot.BdpSnapshotServiceImpl;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.bdpbase.context.BdpAppContextService;
import com.bytedance.bdp.bdpbase.core.BdpBaseHostSettingsService;
import com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService;
import com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.core.IBdpApp;
import com.bytedance.bdp.bdpbase.service.BdpServiceImplInfo;
import com.bytedance.bdp.bdpbase.service.BdpServiceInfo;
import com.bytedance.bdp.bdpbase.service.hostapp.BdpHostAppInfoService;
import com.bytedance.bdp.bdpbase.service.init.BdpGlobalInitializerService;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.bdpbase.service.schema.BdpSchemaEncodeService;
import com.bytedance.bdp.bdpplatform.service.permission.BdpPermissionServiceImpl;
import com.bytedance.bdp.bdpplatform.service.saas.BdpSaasServiceDefaultImpl;
import com.bytedance.bdp.service.plug.bpea.service.BdpBpeaServiceImpl;
import com.bytedance.bdp.service.plug.dynamic_container.service.BdpDynamicContainerServicePlugImpl;
import com.bytedance.bdp.service.plug.log.alog.BdpLogServiceImpl;
import com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService;
import com.bytedance.bdp.serviceapi.defaults.annie.BdpLynxConfigService;
import com.bytedance.bdp.serviceapi.defaults.autotest.BdpAutoTestService;
import com.bytedance.bdp.serviceapi.defaults.cloudSync.BdpCloudSyncService;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.defaults.event.BdpTrackerObserverService;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService;
import com.bytedance.bdp.serviceapi.defaults.log.AppCommonService;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.defaults.map.BdpLocateService;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpEnsureService;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpHybridMonitorService;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitorService;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.page.MiniAppPageService;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService;
import com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService;
import com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.defaults.timeline.BdpTimelineService;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostFlavorUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.backuppage.BdpBackupPageService;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.activity.BdpHostTopActivityService;
import com.bytedance.bdp.serviceapi.hostimpl.ad.BdpAdService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAudioService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaClipboardService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaContentProviderService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService;
import com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService;
import com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService;
import com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService;
import com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService;
import com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService;
import com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService;
import com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.largemode.BdpLargeModeService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService;
import com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService;
import com.bytedance.bdp.serviceapi.hostimpl.location.BdpHostLocationService;
import com.bytedance.bdp.serviceapi.hostimpl.monitor.BdpHostMonitorService;
import com.bytedance.bdp.serviceapi.hostimpl.oat.BdpHostOatVerifyService;
import com.bytedance.bdp.serviceapi.hostimpl.paas.BdpPaasService;
import com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService;
import com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService;
import com.bytedance.bdp.serviceapi.hostimpl.scene.BdpSceneService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService;
import com.bytedance.bdp.serviceapi.hostimpl.social.BdpBrandService;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowAdapterABService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpQrScanService;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService;
import com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService;
import com.bytedance.caijing.sdk.biz.ccm.api.host.CJCcmHostApiService;
import com.bytedance.caijing.sdk.biz.googleiap.api.CJIAPService;
import com.bytedance.caijing.sdk.biz.outerpay.api.CJOuterPayApiService;
import com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService;
import com.bytedance.caijing.sdk.biz.pay.api.CJCommonApiService;
import com.bytedance.caijing.sdk.biz.pay.api.CJPayApiService;
import com.bytedance.caijing.sdk.biz.redpacket.api.CJRedPacketApiService;
import com.bytedance.caijing.sdk.infra.base.api.abtest.ABTestService;
import com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService;
import com.bytedance.caijing.sdk.infra.base.api.adreward.AdRewardService;
import com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService;
import com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService;
import com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService;
import com.bytedance.caijing.sdk.infra.base.api.cloudunionpay.CloudUnionPayService;
import com.bytedance.caijing.sdk.infra.base.api.container.CJHostJSBMethodsService;
import com.bytedance.caijing.sdk.infra.base.api.container.ContainerService;
import com.bytedance.caijing.sdk.infra.base.api.container.IBulletService;
import com.bytedance.caijing.sdk.infra.base.api.container.ICJPayAnnieService;
import com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardService;
import com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalEventService;
import com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalLynxService;
import com.bytedance.caijing.sdk.infra.base.api.container.openplatform.ICJBidJSBBlock;
import com.bytedance.caijing.sdk.infra.base.api.container.ttpay_container.ITTPayAnnieContainer;
import com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.ICJDeviceHelper;
import com.bytedance.caijing.sdk.infra.base.api.face.FaceService;
import com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService;
import com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService;
import com.bytedance.caijing.sdk.infra.base.api.hybridkit.HybridKitHostService;
import com.bytedance.caijing.sdk.infra.base.api.hybridkit.HybridKitPluginService;
import com.bytedance.caijing.sdk.infra.base.api.kvstore.CJKVStoreService;
import com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService;
import com.bytedance.caijing.sdk.infra.base.api.location.CJLocationService;
import com.bytedance.caijing.sdk.infra.base.api.lottie.CJLottieService;
import com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService;
import com.bytedance.caijing.sdk.infra.base.api.msm.MSMService;
import com.bytedance.caijing.sdk.infra.base.api.network.CJNetworkService;
import com.bytedance.caijing.sdk.infra.base.api.ohr.OHRService;
import com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService;
import com.bytedance.caijing.sdk.infra.base.api.permissions.PermissionsService;
import com.bytedance.caijing.sdk.infra.base.api.phone.PhoneCarrierService;
import com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInCloudUnionPayService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInHybridKitService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInSaasService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInWXPayService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PluginPayWithoutLoginService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PluginService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.IFaceCheckBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.IWxPayBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.event.ICJReporter;
import com.bytedance.caijing.sdk.infra.base.api.plugin.gecko.IPluginGecko;
import com.bytedance.caijing.sdk.infra.base.api.plugin.settings.IPluginSettingsHelper;
import com.bytedance.caijing.sdk.infra.base.api.plugin.settings.IPluginSettingsService;
import com.bytedance.caijing.sdk.infra.base.api.preload.CJBizPreloadService;
import com.bytedance.caijing.sdk.infra.base.api.push.CJHostPushService;
import com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterMonitorService;
import com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterService;
import com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService;
import com.bytedance.caijing.sdk.infra.base.api.shake.ICJShakeMotionService;
import com.bytedance.caijing.sdk.infra.base.api.task.CJThreadService;
import com.bytedance.caijing.sdk.infra.base.api.tfcc.TFCCService;
import com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService;
import com.bytedance.caijing.sdk.infra.base.api.ui.ICJHostUIService;
import com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJPluginAbilityService;
import com.bytedance.caijing.sdk.infra.base.impl.abtest.ABTestServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.alipay.AliPayServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.alog.ALogServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.applog.AppLogServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.bpea.BpeaServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.CJPayAnnieServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.container.hybrid_monitor.CJPayHybridMonitor;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.TTPayAnnieContainerImpl;
import com.bytedance.caijing.sdk.infra.base.impl.fresco.FrescoGifServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.gecko.GeckoServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.imagex.ImageXServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.lottie.CJLottieServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.monitor.MonitorServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.msm.MSMServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.okhttp.OKHttpServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.permissions.PermissionsServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.sec.CJSecServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.task.CJThreadServiceDefaultImpl;
import com.bytedance.caijing.sdk.infra.base.impl.tfcc.TFCCServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl;
import com.bytedance.caijing.sdk.infra.base.impl.wxpay.WXPayServiceImpl;
import com.bytedance.minigame.BdpUnityGamePkgManagerService;
import com.bytedance.minigame.BdpUnityGameSdkServiceImpl;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletService;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletServiceImpl;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.im.BdpImService;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.MgModuleServiceImpl;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameNew;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService;
import com.bytedance.minigame.merge.appbase.api.impl.BdpHostMapNativeServiceImpl;
import com.bytedance.minigame.merge.appbase.base.info.BdpInfraGameServiceImpl;
import com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService;
import com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineService;
import com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutConfigService;
import com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutConfigServiceImpl;
import com.bytedance.minigame.merge.service.plug.maplocate.amap.BdpMapServiceImpl;
import com.bytedance.minigame.webglgame.BdpWebGLServiceImpl;
import com.bytedance.sdk.bdlynx.base.depend.BDLynxConfigService;
import com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcHostService;
import com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcService;
import com.bytedance.ttcjpaysdk.code.common.securitylock.api.CJSecurityLockService;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonInnerService;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonInnerServiceImpl;
import com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonService;
import com.bytedance.ttcjpaysdk.code.fkm.api.CJFkmHostService;
import com.bytedance.ttcjpaysdk.code.fkm.api.CJFkmService;
import com.bytedance.ttcjpaysdk.code.skm.api.CJSkmService;
import com.bytedance.ttcjpaysdk.code.skm.api.depend.ICJSkmHostService;
import com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXService;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.ad.service.BdpPangolinAdDependService;
import com.minigame.merge.miniapp.fold.service.IMglFoldScreenService;
import com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService;
import com.minigame.merge.miniapp.game.live.IBdpLiveAuthService;
import com.minigame.merge.miniapp.lynx.BdpGameBulletService;
import com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService;
import com.minigame.merge.miniapp.scene.BdpMiniGameSceneService;
import com.minigame.merge.miniapp.titlemenu.BdpMenuService;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJCodeCommonHostServiceImpl;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJHostRouterServiceImpl;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJHostServiceImpl;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJLocalTestServiceImpl;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJSkmHostServiceImpl;
import com.ss.android.ugc.aweme.miniapp.ad.BdpAdDependServiceImpl;
import com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl;
import com.ss.android.ugc.aweme.miniapp.ad.BdpPangleAdServiceImpl;
import com.ss.android.ugc.aweme.miniapp.ad.BdpSplashAdServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.BdpCustomAnchorServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.aweme.BdpAwemeCustomServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.collect.BdpCustomCollectServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.device.BdpDeviceServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.download.BdpDownloaderServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.ipc.BdpRealCustomHostSupportServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.launch.BdpCustomPlatformServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.live.BdpLiveMountServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.liveplayer.BdpCustomLivePlayerServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.BdpLynxModalServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.media.BdpCustomMediaServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.menu.BdpCustomMenuServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpMiniAppLiveCastServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.ModuleServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.sonic.BdpSonicInitServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.startegy.BdpHostQRDecodeServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpCustomVideoServiceImpl;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpVideoProcessServiceImpl;
import com.ss.android.ugc.aweme.miniapp.im.BdpAuthPrivateMsgImpl;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.developmode.c;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.file.BdpDocumentServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.hostapp.BdpHostAppInfoServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.image.BdpCustomImageServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.network.BdpNetworkServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.router.a;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.im.BdpCustomImServiceImpl;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.miniapp.BdpCustomMiniAppServiceImpl;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.BdpShareServiceImpl;
import com.ss.android.ugc.aweme.minigame.merge.views.BdpHostMiniGameViewServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme.BdpAwemeServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.interaction.BdpInteractionGameServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.shortcut.BdpShortcutServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.HostDowngradingOptServiceImpl;
import com.tt.miniapp.MiniAppNew;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.ad.service.AppCommonServiceImpl;
import com.tt.miniapp.ad.service.BdpFlowAdService;
import com.tt.miniapp.backuppage.BdpBackupPageServiceImpl;
import com.tt.miniapp.business.permission.BdpApiPermissionServiceImpl;
import com.tt.miniapp.business.ui.ICanvasRenderEngineTypeService;
import com.tt.miniapp.business.ui.ICanvasRenderEngineTypeServiceImpl;
import com.tt.miniapp.change.BdpBreakingChangeServiceImpl;
import com.tt.miniapp.component.nativeview.camera.BdpQrScanServiceImpl;
import com.tt.miniapp.component.nativeview.canvas.BdpCanvasEnvService;
import com.tt.miniapp.game.BdpAppXMiniGameViewServiceImpl;
import com.tt.miniapp.game.IBdpAppXMiniGameViewService;
import com.tt.miniapp.game.IBdpMiniGameViewService;
import com.tt.miniapp.page.service.MiniAppPageServiceImpl;
import com.tt.miniapp.process.bdpipc.BdpIpcServiceImpl;
import com.tt.miniapp.process.bdpipc.host.BdpMainIpcImplDiService;
import com.tt.miniapp.process.bdpipc.host.BdpMainIpcImplDiServiceImpl;
import com.tt.miniapp.reader.IBdpReaderService;
import com.tt.miniapp.report.preload.PreloadTimelineImpl;
import com.tt.miniapp.service.bgaudio.BgAudioService;
import com.tt.miniapp.service.bgaudio.BgAudioServiceImpl;
import com.tt.miniapp.service.hostevent.HostEventMiniAppService;
import com.tt.miniapp.service.hostevent.HostEventMiniAppServiceImpl;
import com.tt.miniapp.service.hostevent.HostEventService;
import com.tt.miniapp.service.hostevent.HostEventServiceImpl;
import com.tt.miniapp.service.netconfig.AppbrandNetConfigServiceImpl;
import com.tt.miniapp.service.phoneNumber.BdpPhoneNumberService;
import com.tt.miniapp.settings.data.BdpSettingServiceImpl;
import com.tt.miniapp.trust.BdpTrustHelperService;
import com.tt.miniapp.trust.BdpTrustHelperServiceImpl;
import com.tt.miniapp.trust.BdpTrustService;
import com.tt.miniapp.trust.BdpTrustServiceImpl;
import com.tt.miniapp.window.service.BdpWindowSizeUpdateServiceImpl;
import com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService;
import com.tt.miniapphost.ad.flow.host.BdpFlowAdServiceImpl;
import com.tt.miniapphost.ad.mannor.BdpMannorAdService;
import com.tt.miniapphost.ad.splash.BdpSplashAdService;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.cardhost.BdpMiniAppCardServiceImpl;
import com.tt.miniapphost.hostmethod.BdpHostMethodServiceImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes35.dex */
public class BdpRuntimeProvider implements IBdpHostRuntimeProvider {
    public final Set<String> serviceImplInfoNotExistSet = Collections.synchronizedSet(new HashSet());

    @Override // com.bytedance.bdp.bdpbase.manager.IBdpRuntimeProvider
    public List<Class<? extends IBdpApp>> getBdpApps() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0IYX.class);
        arrayList.add(C1C8W.class);
        arrayList.add(MiniGameNew.class);
        arrayList.add(C482890Ipw.class);
        arrayList.add(MiniAppNew.class);
        return arrayList;
    }

    @Override // com.bytedance.bdp.bdpbase.manager.IBdpRuntimeProvider
    public BdpServiceImplInfo getBdpServiceImplInfo(String str) {
        switch (str.hashCode()) {
            case -2088943538:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService")) {
                    return new BdpServiceImplInfo(BdpCustomMiniAppServiceImpl.class, 10000, new BdpCustomMiniAppServiceImpl());
                }
                return null;
            case -2059156462:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.event.BdpEventService")) {
                    return new BdpServiceImplInfo(C19824712ag.class, 0, new C19824712ag());
                }
                return null;
            case -2055652084:
                if (str.equals("com.minigame.merge.miniapp.scene.BdpMiniGameSceneService")) {
                    return new BdpServiceImplInfo(C11G5.class, 10000, new C11G5());
                }
                return null;
            case -2048972124:
                if (str.equals("com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService")) {
                    return new BdpServiceImplInfo(C2229741C8r.class, -10, new C2229741C8r());
                }
                return null;
            case -2045803438:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.log.BdpLogService")) {
                    return new BdpServiceImplInfo(BdpLogServiceImpl.class, -9, new BdpLogServiceImpl());
                }
                return null;
            case -2003270924:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService")) {
                    return new BdpServiceImplInfo(BdpPermissionServiceImpl.class, -10, new BdpPermissionServiceImpl());
                }
                return null;
            case -1984133430:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.map.BdpLocateService")) {
                    return new BdpServiceImplInfo(C19513111Fu.class, 10000, new C19513111Fu());
                }
                return null;
            case -1974707836:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.location.CJLocationService")) {
                    return new BdpServiceImplInfo(C11SH.class, 10000, new C11SH());
                }
                return null;
            case -1949185637:
                if (str.equals("com.bytedance.bdp.bdpbase.core.BdpBaseHostSettingsService")) {
                    return new BdpServiceImplInfo(C475490Ie0.class, -10, new C475490Ie0());
                }
                return null;
            case -1942727061:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.alog.ALogService")) {
                    return new BdpServiceImplInfo(ALogServiceImpl.class, 10000, new ALogServiceImpl());
                }
                return null;
            case -1934503178:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService")) {
                    return new BdpServiceImplInfo(a.class, 0, new a());
                }
                return null;
            case -1862751611:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.ContainerService")) {
                    return new BdpServiceImplInfo(C1409040mf5.class, 10000, new C1409040mf5());
                }
                return null;
            case -1856512042:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService")) {
                    return new BdpServiceImplInfo(C19512711Fq.class, -10, new C19512711Fq());
                }
                return null;
            case -1848588879:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService")) {
                    return new BdpServiceImplInfo(C13QE.class, 10000, new C13QE());
                }
                return null;
            case -1835597658:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletService")) {
                    return new BdpServiceImplInfo(BdpBulletServiceImpl.class, 10000, new BdpBulletServiceImpl());
                }
                return null;
            case -1826240051:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService")) {
                    return new BdpServiceImplInfo(TTNetServiceImpl.class, 10000, new TTNetServiceImpl());
                }
                return null;
            case -1822613871:
                if (str.equals("com.tt.miniapp.process.bdpipc.host.BdpMainIpcImplDiService")) {
                    return new BdpServiceImplInfo(BdpMainIpcImplDiServiceImpl.class, -10, new BdpMainIpcImplDiServiceImpl());
                }
                return null;
            case -1814449193:
                if (str.equals("com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService")) {
                    return new BdpServiceImplInfo(C2320571Flk.class, 0, new C2320571Flk());
                }
                return null;
            case -1814273336:
                if (str.equals("com.byted.mgl.merge.service.api.timeline.IGameTimelineService")) {
                    return new BdpServiceImplInfo(C0IZ4.class, 9999, new C0IZ4());
                }
                return null;
            case -1796228926:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.ad.BdpAdService")) {
                    return new BdpServiceImplInfo(C11G3.class, -10, new C11G3());
                }
                return null;
            case -1785885440:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService")) {
                    return new BdpServiceImplInfo(C1275820jCD.class, 10000, new C1275820jCD());
                }
                return null;
            case -1767232771:
                if (str.equals("com.tt.miniapp.ad.service.AdEventService")) {
                    return new BdpServiceImplInfo(AdEventServiceImpl.class, -9, new AdEventServiceImpl());
                }
                return null;
            case -1753397581:
                if (str.equals("com.tt.miniapp.business.ui.ICanvasRenderEngineTypeService")) {
                    return new BdpServiceImplInfo(ICanvasRenderEngineTypeServiceImpl.class, -10, new ICanvasRenderEngineTypeServiceImpl());
                }
                return null;
            case -1751900284:
                if (str.equals("com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService")) {
                    return new BdpServiceImplInfo(C1800900wr7.class, 0, new C1800900wr7());
                }
                return null;
            case -1739351701:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService")) {
                    return new BdpServiceImplInfo(PitayaServiceImpl.class, 10000, new PitayaServiceImpl());
                }
                return null;
            case -1728640900:
                if (str.equals("com.byted.mgl.merge.service.api.im.BdpImGroupService")) {
                    return new BdpServiceImplInfo(C1808300x33.class, 10000, new C1808300x33());
                }
                return null;
            case -1688439022:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitorService")) {
                    return new BdpServiceImplInfo(C1284470jQA.class, -9, new C1284470jQA());
                }
                return null;
            case -1679189026:
                if (str.equals("com.bytedance.bdp.bdpbase.service.init.BdpGlobalInitializerService")) {
                    return new BdpServiceImplInfo(C19513611Fz.class, -10, new C19513611Fz());
                }
                return null;
            case -1641310287:
                if (str.equals("com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService")) {
                    return new BdpServiceImplInfo(FeatureCenterServiceImpl.class, -10, new FeatureCenterServiceImpl());
                }
                return null;
            case -1638035882:
                if (str.equals("com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService")) {
                    return new BdpServiceImplInfo(C493400JGl.class, -10, new C493400JGl());
                }
                return null;
            case -1633160552:
                if (str.equals("com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService")) {
                    return new BdpServiceImplInfo(BdpPangleAdServiceImpl.class, 10000, new BdpPangleAdServiceImpl());
                }
                return null;
            case -1619798754:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.facialverify.BdpFacialVerifyService")) {
                    return new BdpServiceImplInfo(C445870HTq.class, 10000, new C445870HTq());
                }
                return null;
            case -1589549080:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService")) {
                    return new BdpServiceImplInfo(BdpCustomVideoServiceImpl.class, 10000, new BdpCustomVideoServiceImpl());
                }
                return null;
            case -1542873886:
                if (str.equals("com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService")) {
                    return new BdpServiceImplInfo(C21709119qw.class, -9, new C21709119qw());
                }
                return null;
            case -1531476183:
                if (str.equals("com.bytedance.bdp.appbase.media.BdpMediaService")) {
                    return new BdpServiceImplInfo(BdpCustomMediaServiceImpl.class, 0, new BdpCustomMediaServiceImpl());
                }
                return null;
            case -1511898756:
                if (str.equals("com.bytedance.bdp.appbase.base.network.BdpAppNetService")) {
                    return new BdpServiceImplInfo(BdpAppNetServiceImpl.class, -10, new BdpAppNetServiceImpl());
                }
                return null;
            case -1486048608:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.monitor.BdpEnsureService")) {
                    return new BdpServiceImplInfo(C1265740ivx.class, -9, new C1265740ivx());
                }
                return null;
            case -1471823351:
                if (str.equals("com.byted.mgl.merge.service.api.pay.BdpGamePayService")) {
                    return new BdpServiceImplInfo(C19860012gN.class, 0, new C19860012gN());
                }
                return null;
            case -1458841338:
                if (str.equals("com.byted.mgl.merge.service.api.platform.IOpenMainService")) {
                    return new BdpServiceImplInfo(C1256090igO.class, 10000, new C1256090igO());
                }
                return null;
            case -1455652553:
                if (str.equals("com.bytedance.minigame.merge.appbase.sc.IBdpScGameService")) {
                    return new BdpServiceImplInfo(C01Z6.class, 10000, new C01Z6());
                }
                return null;
            case -1453493955:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.shake.ICJShakeMotionService")) {
                    return new BdpServiceImplInfo(C2250451Cvw.class, 10000, new C2250451Cvw());
                }
                return null;
            case -1444398595:
                if (str.equals("com.byted.mgl.merge.service.api.location.BdpHostMapNativeService")) {
                    return new BdpServiceImplInfo(BdpHostMapNativeServiceImpl.class, -10, new BdpHostMapNativeServiceImpl());
                }
                return null;
            case -1436116405:
                if (str.equals("com.tt.miniapp.game.IBdpMiniGameViewService")) {
                    return new BdpServiceImplInfo(C483130IqK.class, -10, new C483130IqK());
                }
                return null;
            case -1435615764:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaContentProviderService")) {
                    return new BdpServiceImplInfo(C453740Hk1.class, -9, new C453740Hk1());
                }
                return null;
            case -1397600537:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService")) {
                    return new BdpServiceImplInfo(C1801190wra.class, -9, new C1801190wra());
                }
                return null;
            case -1387269076:
                if (str.equals("com.byted.mgl.merge.service.api.optimize.cpu.IMglOptimizeCpuService")) {
                    return new BdpServiceImplInfo(C1170800gSp.class, 10000, new C1170800gSp());
                }
                return null;
            case -1384532226:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper")) {
                    return new BdpServiceImplInfo(CJPayHybridMonitor.class, 10000, new CJPayHybridMonitor());
                }
                return null;
            case -1374624584:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.ttpay_container.ITTPayAnnieContainer")) {
                    return new BdpServiceImplInfo(TTPayAnnieContainerImpl.class, 10000, new TTPayAnnieContainerImpl());
                }
                return null;
            case -1351057662:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.kvstore.CJKVStoreService")) {
                    return new BdpServiceImplInfo(C11GQ.class, -10, new C11GQ());
                }
                return null;
            case -1348389419:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.ohr.OHRService")) {
                    return new BdpServiceImplInfo(C1217310hfq.class, 10000, new C1217310hfq());
                }
                return null;
            case -1327468727:
                if (str.equals("com.byted.mgl.merge.service.api.collect.BdpGameCollectService")) {
                    return new BdpServiceImplInfo(C2296621EoD.class, 10000, new C2296621EoD());
                }
                return null;
            case -1284575765:
                if (str.equals("com.byted.mgl.merge.service.api.shortcut.BdpShortcutService")) {
                    return new BdpServiceImplInfo(BdpShortcutServiceImpl.class, 10000, new BdpShortcutServiceImpl());
                }
                return null;
            case -1270242432:
                if (str.equals("com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXService")) {
                    return new BdpServiceImplInfo(ImageXServiceImpl.class, 10000, new ImageXServiceImpl());
                }
                return null;
            case -1244448208:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.autotest.BdpAutoTestService")) {
                    return new BdpServiceImplInfo(C19512911Fs.class, -10, new C19512911Fs());
                }
                return null;
            case -1214709135:
                if (str.equals("com.bytedance.bdp.app.miniapp.bdpservice.livecast.BdpMiniAppLiveCastService")) {
                    return new BdpServiceImplInfo(BdpMiniAppLiveCastServiceImpl.class, 10000, new BdpMiniAppLiveCastServiceImpl());
                }
                return null;
            case -1209990589:
                if (str.equals("com.bytedance.bdp.app.miniapp.bdpservice.bottom.bar.BdpBottomBarService")) {
                    return new BdpServiceImplInfo(C0J13.class, -10, new C0J13());
                }
                return null;
            case -1176453836:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService")) {
                    return new BdpServiceImplInfo(C19778112Js.class, -9, new C19778112Js());
                }
                return null;
            case -1150526624:
                if (str.equals("com.byted.mgl.merge.service.api.platform.IGamePrefetchService")) {
                    return new BdpServiceImplInfo(C0JTB.class, -10, new C0JTB());
                }
                return null;
            case -1129939156:
                if (str.equals("com.bytedance.bdp.appbase.service.protocol.permission.BdpApiPermissionService")) {
                    return new BdpServiceImplInfo(BdpApiPermissionServiceImpl.class, -10, new BdpApiPermissionServiceImpl());
                }
                return null;
            case -1114881932:
                if (str.equals("com.tt.miniapp.game.IBdpAppXMiniGameViewService")) {
                    return new BdpServiceImplInfo(BdpAppXMiniGameViewServiceImpl.class, -10, new BdpAppXMiniGameViewServiceImpl());
                }
                return null;
            case -1084571333:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.IBulletService")) {
                    return new BdpServiceImplInfo(BulletServiceImpl.class, -9, new BulletServiceImpl());
                }
                return null;
            case -1028214360:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService")) {
                    return new BdpServiceImplInfo(c.class, 0, new c());
                }
                return null;
            case -1004380659:
                if (str.equals("com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService")) {
                    return new BdpServiceImplInfo(RegulusApiServiceImpl.class, -10, new RegulusApiServiceImpl());
                }
                return null;
            case -990307024:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService")) {
                    return new BdpServiceImplInfo(C453710Hjy.class, -9, new C453710Hjy());
                }
                return null;
            case -980898732:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService")) {
                    return new BdpServiceImplInfo(C803850VYm.class, 10000, new C803850VYm());
                }
                return null;
            case -978046321:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.core.di.CJPluginAbilityService")) {
                    return new BdpServiceImplInfo(C11GW.class, 0, new C11GW());
                }
                return null;
            case -970483242:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService")) {
                    return new BdpServiceImplInfo(BdpHostMethodServiceImpl.class, -1, new BdpHostMethodServiceImpl());
                }
                return null;
            case -963228472:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService")) {
                    return new BdpServiceImplInfo(C19859912gM.class, 0, new C19859912gM());
                }
                return null;
            case -925456527:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService")) {
                    return new BdpServiceImplInfo(C1800910wr8.class, 0, new C1800910wr8());
                }
                return null;
            case -921691310:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.network.CJNetworkService")) {
                    return new BdpServiceImplInfo(C12FW.class, 10000, new C12FW());
                }
                return null;
            case -902973848:
                if (str.equals("com.bytedance.bdp.appbase.api.BdpOpenApiUrlService")) {
                    return new BdpServiceImplInfo(BdpOpenApiUrlServiceImpl.class, -10, new BdpOpenApiUrlServiceImpl());
                }
                return null;
            case -894204767:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.ICJPayAnnieService")) {
                    return new BdpServiceImplInfo(CJPayAnnieServiceImpl.class, 10000, new CJPayAnnieServiceImpl());
                }
                return null;
            case -799357772:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService")) {
                    return new BdpServiceImplInfo(BdpBpeaServiceImpl.class, -9, new BdpBpeaServiceImpl());
                }
                return null;
            case -747043285:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService")) {
                    return new BdpServiceImplInfo(OKHttpServiceImpl.class, 10000, new OKHttpServiceImpl());
                }
                return null;
            case -743128512:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorService")) {
                    return new BdpServiceImplInfo(C0J8S.class, 10000, new C0J8S());
                }
                return null;
            case -742731253:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.face.FaceService")) {
                    return new BdpServiceImplInfo(C19581211cV.class, 10000, new C19581211cV());
                }
                return null;
            case -727297147:
                if (str.equals("com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService")) {
                    return new BdpServiceImplInfo(BdpLocalSettingsService.BdpLocalSettingsServiceDefImpl.class, -10, new BdpLocalSettingsService.BdpLocalSettingsServiceDefImpl());
                }
                return null;
            case -700911927:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService")) {
                    return new BdpServiceImplInfo(C481250InI.class, -10, new C481250InI());
                }
                return null;
            case -676487402:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalLynxService")) {
                    return new BdpServiceImplInfo(C1E76.class, 10000, new C1E76());
                }
                return null;
            case -672015198:
                if (str.equals("com.tt.miniapp.trust.BdpTrustHelperService")) {
                    return new BdpServiceImplInfo(BdpTrustHelperServiceImpl.class, -10, new BdpTrustHelperServiceImpl());
                }
                return null;
            case -651734229:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService")) {
                    return new BdpServiceImplInfo(AppLogServiceImpl.class, 10000, new AppLogServiceImpl());
                }
                return null;
            case -646474040:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService")) {
                    return new BdpServiceImplInfo(C12K9.class, 10000, new C12K9());
                }
                return null;
            case -644824937:
                if (str.equals("com.byted.mgl.merge.service.api.share.BdpShareService")) {
                    return new BdpServiceImplInfo(BdpShareServiceImpl.class, 10000, new BdpShareServiceImpl());
                }
                return null;
            case -642135243:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService")) {
                    return new BdpServiceImplInfo(GeckoServiceImpl.class, 10000, new GeckoServiceImpl());
                }
                return null;
            case -604997790:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService")) {
                    return new BdpServiceImplInfo(C2320591Flm.class, 0, new C2320591Flm());
                }
                return null;
            case -602667722:
                if (str.equals("com.tt.miniapphost.ad.splash.BdpSplashAdService")) {
                    return new BdpServiceImplInfo(BdpSplashAdServiceImpl.class, 10000, new BdpSplashAdServiceImpl());
                }
                return null;
            case -575288976:
                if (str.equals("com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService")) {
                    return new BdpServiceImplInfo(C480930Imm.class, 10000, new C480930Imm());
                }
                return null;
            case -572366345:
                if (str.equals("com.tt.miniapp.ad.service.BdpAdDependService")) {
                    return new BdpServiceImplInfo(BdpAdDependServiceImpl.class, 0, new BdpAdDependServiceImpl());
                }
                return null;
            case -548206996:
                if (str.equals("com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService")) {
                    return new BdpServiceImplInfo(BdpInteractionGameServiceImpl.class, 10000, new BdpInteractionGameServiceImpl());
                }
                return null;
            case -529037899:
                if (str.equals("com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService")) {
                    return new BdpServiceImplInfo(BdpWebGLServiceImpl.class, -10, new BdpWebGLServiceImpl());
                }
                return null;
            case -521829248:
                if (str.equals("com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService")) {
                    return new BdpServiceImplInfo(BdpInfraGameServiceImpl.class, -10, new BdpInfraGameServiceImpl());
                }
                return null;
            case -502376516:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.CJHostJSBMethodsService")) {
                    return new BdpServiceImplInfo(C1546620qEz.class, 10000, new C1546620qEz());
                }
                return null;
            case -496085916:
                if (str.equals("com.bytedance.bdp.bdpbase.core.BdpPluginService")) {
                    return new BdpServiceImplInfo(C2320571Flk.class, 0, new C2320571Flk());
                }
                return null;
            case -486434656:
                if (str.equals("com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService")) {
                    return new BdpServiceImplInfo(C1810590x6k.class, 10000, new C1810590x6k());
                }
                return null;
            case -482233463:
                if (str.equals("com.bytedance.bdp.appbase.base.utils.BdpAppKVService")) {
                    return new BdpServiceImplInfo(C1785250wRs.class, -10, new C1785250wRs());
                }
                return null;
            case -451595714:
                if (str.equals("com.byted.mgl.merge.service.api.ui.IBdpHostMiniGameViewService")) {
                    return new BdpServiceImplInfo(BdpHostMiniGameViewServiceImpl.class, 10000, new BdpHostMiniGameViewServiceImpl());
                }
                return null;
            case -423114980:
                if (str.equals("com.byted.mgl.merge.service.api.imageupload.BdpAppImageUploadService")) {
                    return new BdpServiceImplInfo(C21441318oq.class, 10000, new C21441318oq());
                }
                return null;
            case -351056640:
                if (str.equals("com.bytedance.bdp.app.live.BdpLiveService")) {
                    return new BdpServiceImplInfo(C1796520wk3.class, -10, new C1796520wk3());
                }
                return null;
            case -347602395:
                if (str.equals("com.bytedance.bdp.app.miniapp.bdpservice.anchor.BdpAnchorService")) {
                    return new BdpServiceImplInfo(BdpCustomAnchorServiceImpl.class, 10000, new BdpCustomAnchorServiceImpl());
                }
                return null;
            case -346624301:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService")) {
                    return new BdpServiceImplInfo(MonitorServiceImpl.class, 10000, new MonitorServiceImpl());
                }
                return null;
            case -312984993:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.task.CJThreadService")) {
                    return new BdpServiceImplInfo(CJThreadServiceDefaultImpl.class, -9, new CJThreadServiceDefaultImpl());
                }
                return null;
            case -288905978:
                if (str.equals("com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitService")) {
                    return new BdpServiceImplInfo(C1570350qrG.class, -10, new C1570350qrG());
                }
                return null;
            case -277657752:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService")) {
                    return new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl.class, 10000, new com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl());
                }
                return null;
            case -264240060:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.lottie.CJLottieService")) {
                    return new BdpServiceImplInfo(CJLottieServiceImpl.class, 10000, new CJLottieServiceImpl());
                }
                return null;
            case -262428074:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.log.AppCommonService")) {
                    return new BdpServiceImplInfo(AppCommonServiceImpl.class, -10, new AppCommonServiceImpl());
                }
                return null;
            case -251375776:
                if (str.equals("com.byted.mgl.merge.service.api.host.BdpGameAccountService")) {
                    return new BdpServiceImplInfo(C1HK0.class, 0, new C1HK0());
                }
                return null;
            case -239057522:
                if (str.equals("com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService")) {
                    return new BdpServiceImplInfo(CJCodeCommonHostServiceImpl.class, 10000, new CJCodeCommonHostServiceImpl());
                }
                return null;
            case -237267491:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService")) {
                    return new BdpServiceImplInfo(C11G2.class, -10, new C11G2());
                }
                return null;
            case -233001799:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService")) {
                    return new BdpServiceImplInfo(WXPayServiceImpl.class, 10000, new WXPayServiceImpl());
                }
                return null;
            case -190653788:
                if (str.equals("com.minigame.merge.miniapp.game.live.IBdpLiveAuthService")) {
                    return new BdpServiceImplInfo(C19520111Im.class, 10000, new C19520111Im());
                }
                return null;
            case -172912510:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.paas.BdpPaasService")) {
                    return new BdpServiceImplInfo(C11G6.class, 10000, new C11G6());
                }
                return null;
            case -156274619:
                if (str.equals("com.bytedance.bdp.appbase.base.info.BdpAppInfoService")) {
                    return new BdpServiceImplInfo(C486710Iw6.class, -10, new C486710Iw6());
                }
                return null;
            case -131500837:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService")) {
                    return new BdpServiceImplInfo(FrescoGifServiceImpl.class, 10000, new FrescoGifServiceImpl());
                }
                return null;
            case -104427220:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService")) {
                    return new BdpServiceImplInfo(C11G7.class, 0, new C11G7());
                }
                return null;
            case -102829629:
                if (str.equals("com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService")) {
                    return new BdpServiceImplInfo(com.bytedance.minigame.merge.appbase.api.impl.BdpOpenApiUrlServiceImpl.class, -10, new com.bytedance.minigame.merge.appbase.api.impl.BdpOpenApiUrlServiceImpl());
                }
                return null;
            case -100403318:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService")) {
                    return new BdpServiceImplInfo(C474260Ic1.class, -10, new C474260Ic1());
                }
                return null;
            case -96253051:
                if (str.equals("com.bytedance.bdp.bdpbase.service.schema.BdpSchemaEncodeService")) {
                    return new BdpServiceImplInfo(BdpSchemaEncodeServiceImpl.class, -10, new BdpSchemaEncodeServiceImpl());
                }
                return null;
            case -87217409:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.permissions.PermissionsService")) {
                    return new BdpServiceImplInfo(PermissionsServiceImpl.class, 10000, new PermissionsServiceImpl());
                }
                return null;
            case -63914752:
                if (str.equals("com.bytedance.bdp.appbase.settings.BdpAppSettingsService")) {
                    return new BdpServiceImplInfo(C492290JCe.class, -10, new C492290JCe());
                }
                return null;
            case -56862063:
                if (str.equals("com.minigame.merge.miniapp.titlemenu.BdpMenuService")) {
                    return new BdpServiceImplInfo(C489250J0m.class, 10000, new C489250J0m());
                }
                return null;
            case -56854923:
                if (str.equals("com.tt.miniapp.ad.service.BdpFlowAdService")) {
                    return new BdpServiceImplInfo(BdpFlowAdServiceImpl.class, -9, new BdpFlowAdServiceImpl());
                }
                return null;
            case -22590943:
                if (str.equals("com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService")) {
                    return new BdpServiceImplInfo(BdpVideoProcessServiceImpl.class, 10000, new BdpVideoProcessServiceImpl());
                }
                return null;
            case -21076572:
                if (str.equals("com.bytedance.bdp.app.onecard.card.BdpOneCardService")) {
                    return new BdpServiceImplInfo(C1C8V.class, -9, new C1C8V());
                }
                return null;
            case -5045496:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService")) {
                    return new BdpServiceImplInfo(BdpCustomCollectServiceImpl.class, 10000, new BdpCustomCollectServiceImpl());
                }
                return null;
            case -3271158:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService")) {
                    return new BdpServiceImplInfo(BdpSnapshotServiceImpl.class, -10, new BdpSnapshotServiceImpl());
                }
                return null;
            case 14246841:
                if (str.equals("com.bytedance.aweme.open.commonbasic.BdpMgModuleService")) {
                    return new BdpServiceImplInfo(MgModuleServiceImpl.class, -10, new MgModuleServiceImpl());
                }
                return null;
            case 14436997:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService")) {
                    return new BdpServiceImplInfo(C19512511Fo.class, -10, new C19512511Fo());
                }
                return null;
            case 20221018:
                if (str.equals("com.bytedance.bdp.appbase.history.BdpAppHistoryService")) {
                    return new BdpServiceImplInfo(C2229531C7w.class, -10, new C2229531C7w());
                }
                return null;
            case 33668582:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService")) {
                    return new BdpServiceImplInfo(C19577811bx.class, -9, new C19577811bx());
                }
                return null;
            case 40258517:
                if (str.equals("com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService")) {
                    return new BdpServiceImplInfo(C19520111Im.class, 10000, new C19520111Im());
                }
                return null;
            case 49993741:
                if (str.equals("com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService")) {
                    return new BdpServiceImplInfo(C1809910x5e.class, 10000, new C1809910x5e());
                }
                return null;
            case 51056839:
                if (str.equals("com.bytedance.bdp.appbase.settingservice.IBdpSettingService")) {
                    return new BdpServiceImplInfo(BdpSettingServiceImpl.class, -10, new BdpSettingServiceImpl());
                }
                return null;
            case 64199575:
                if (str.equals("com.byted.mgl.merge.service.api.aweme.BdpAwemeService")) {
                    return new BdpServiceImplInfo(BdpAwemeServiceImpl.class, 0, new BdpAwemeServiceImpl());
                }
                return null;
            case 79978850:
                if (str.equals("com.bytedance.minigame.merge.app.miniapp.bdpservice.im.BdpImService")) {
                    return new BdpServiceImplInfo(BdpCustomImServiceImpl.class, 10000, new BdpCustomImServiceImpl());
                }
                return null;
            case 85272312:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService")) {
                    return new BdpServiceImplInfo(C2304001F0h.class, 10000, new C2304001F0h());
                }
                return null;
            case 116811006:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService")) {
                    return new BdpServiceImplInfo(C436790Gxm.class, -10, new C436790Gxm());
                }
                return null;
            case 122592381:
                if (str.equals("com.tt.miniapp.service.hostevent.HostEventService")) {
                    return new BdpServiceImplInfo(HostEventServiceImpl.class, -10, new HostEventServiceImpl());
                }
                return null;
            case 128798440:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService")) {
                    return new BdpServiceImplInfo(C1HK1.class, 0, new C1HK1());
                }
                return null;
            case 137068161:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService")) {
                    return new BdpServiceImplInfo(BdpLynxModalServiceImpl.class, 10000, new BdpLynxModalServiceImpl());
                }
                return null;
            case 144232288:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAudioService")) {
                    return new BdpServiceImplInfo(C1777060wEf.class, -9, new C1777060wEf());
                }
                return null;
            case 156667390:
                if (str.equals("com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonInnerService")) {
                    return new BdpServiceImplInfo(CJCodeCommonInnerServiceImpl.class, -10, new CJCodeCommonInnerServiceImpl());
                }
                return null;
            case 178666756:
                if (str.equals("com.tt.miniapp.titlemenu.BdpMenuService")) {
                    return new BdpServiceImplInfo(BdpCustomMenuServiceImpl.class, 10000, new BdpCustomMenuServiceImpl());
                }
                return null;
            case 181097468:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService")) {
                    return new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp_impl.bdp.service.shortcut.BdpShortcutServiceImpl.class, 10000, new com.ss.android.ugc.aweme.miniapp_impl.bdp.service.shortcut.BdpShortcutServiceImpl());
                }
                return null;
            case 220657234:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.cloudSync.BdpCloudSyncService")) {
                    return new BdpServiceImplInfo(C472870IZm.class, -10, new C472870IZm());
                }
                return null;
            case 223578076:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService")) {
                    return new BdpServiceImplInfo(BdpDeviceServiceImpl.class, 10000, new BdpDeviceServiceImpl());
                }
                return null;
            case 291300205:
                if (str.equals("com.byted.mgl.merge.service.api.host.IMglHostAppService")) {
                    return new BdpServiceImplInfo(C1809890x5c.class, 0, new C1809890x5c());
                }
                return null;
            case 307222426:
                if (str.equals("com.byted.mgl.merge.service.api.location.LocatorService")) {
                    return new BdpServiceImplInfo(C19513211Fv.class, 10000, new C19513211Fv());
                }
                return null;
            case 330417301:
                if (str.equals("com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService")) {
                    return new BdpServiceImplInfo(C490080J3r.class, -9, new C490080J3r());
                }
                return null;
            case 341937902:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.monitor.BdpHybridMonitorService")) {
                    return new BdpServiceImplInfo(C11G8.class, -10, new C11G8());
                }
                return null;
            case 351251096:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService")) {
                    return new BdpServiceImplInfo(BdpHostQRDecodeServiceImpl.class, 10000, new BdpHostQRDecodeServiceImpl());
                }
                return null;
            case 367711304:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.social.BdpBrandService")) {
                    return new BdpServiceImplInfo(C11L2.class, 0, new C11L2());
                }
                return null;
            case 411721536:
                if (str.equals("com.byted.mgl.merge.service.api.platform.IHostDowngradingOptService")) {
                    return new BdpServiceImplInfo(HostDowngradingOptServiceImpl.class, 10000, new HostDowngradingOptServiceImpl());
                }
                return null;
            case 431366760:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService")) {
                    return new BdpServiceImplInfo(BdpAwemeCustomServiceImpl.class, 10000, new BdpAwemeCustomServiceImpl());
                }
                return null;
            case 437416318:
                if (str.equals("com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService")) {
                    return new BdpServiceImplInfo(C19522611Jl.class, 10000, new C19522611Jl());
                }
                return null;
            case 440728843:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.tfcc.TFCCService")) {
                    return new BdpServiceImplInfo(TFCCServiceImpl.class, 10000, new TFCCServiceImpl());
                }
                return null;
            case 445663591:
                if (str.equals("com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService")) {
                    return new BdpServiceImplInfo(C490590J5q.class, -10, new C490590J5q());
                }
                return null;
            case 451121139:
                if (str.equals("com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService")) {
                    return new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.class, 10000, new com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl());
                }
                return null;
            case 471705088:
                if (str.equals("com.tt.miniapp.process.bdpipc.BdpHostSupportService")) {
                    return new BdpServiceImplInfo(BdpRealCustomHostSupportServiceImpl.class, 10000, new BdpRealCustomHostSupportServiceImpl());
                }
                return null;
            case 480571458:
                if (str.equals("com.bytedance.caijing.sdk.biz.ccm.api.host.CJCcmHostApiService")) {
                    return new BdpServiceImplInfo(C1522030pbK.class, 10000, new C1522030pbK());
                }
                return null;
            case 492752392:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService")) {
                    return new BdpServiceImplInfo(BdpSaasServiceDefaultImpl.class, -10, new BdpSaasServiceDefaultImpl());
                }
                return null;
            case 519517206:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.location.BdpHostLocationService")) {
                    return new BdpServiceImplInfo(C1A0O.class, 10000, new C1A0O());
                }
                return null;
            case 527110416:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService")) {
                    return new BdpServiceImplInfo(C5736025j.class, 10000, new C5736025j());
                }
                return null;
            case 531299706:
                if (str.equals("com.byted.mgl.merge.service.api.privacy.IMglPrivacyService")) {
                    return new BdpServiceImplInfo(C1792660wdp.class, 10000, new C1792660wdp());
                }
                return null;
            case 547393227:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.adreward.AdRewardService")) {
                    return new BdpServiceImplInfo(C19527711Lk.class, 10000, new C19527711Lk());
                }
                return null;
            case 549260779:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService")) {
                    return new BdpServiceImplInfo(BpeaServiceImpl.class, 10000, new BpeaServiceImpl());
                }
                return null;
            case 553786943:
                if (str.equals("com.tt.miniapp.service.bgaudio.BgAudioService")) {
                    return new BdpServiceImplInfo(BgAudioServiceImpl.class, -10, new BgAudioServiceImpl());
                }
                return null;
            case 568051267:
                if (str.equals("com.tt.miniapp.service.hostevent.HostEventMiniAppService")) {
                    return new BdpServiceImplInfo(HostEventMiniAppServiceImpl.class, -10, new HostEventMiniAppServiceImpl());
                }
                return null;
            case 576719588:
                if (str.equals("com.bytedance.sdk.bdlynx.base.depend.BDLynxConfigService")) {
                    return new BdpServiceImplInfo(C19513011Ft.class, -10, new C19513011Ft());
                }
                return null;
            case 584168586:
                if (str.equals("com.minigame.merge.miniapp.ad.service.BdpAdDependService")) {
                    return new BdpServiceImplInfo(C19HW.class, 0, new C19HW());
                }
                return null;
            case 593704248:
                if (str.equals("com.minigame.merge.miniapp.lynx.BdpGameBulletService")) {
                    return new BdpServiceImplInfo(C1563900qgr.class, 10000, new C1563900qgr());
                }
                return null;
            case 615343135:
                if (str.equals("com.bytedance.bdp.appbase.base.log.BdpAppLogService")) {
                    return new BdpServiceImplInfo(BdpAppLogServiceImpl.class, -10, new BdpAppLogServiceImpl());
                }
                return null;
            case 625516744:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.scene.BdpSceneService")) {
                    return new BdpServiceImplInfo(C19512411Fn.class, -10, new C19512411Fn());
                }
                return null;
            case 643763493:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService")) {
                    return new BdpServiceImplInfo(C1777860wFx.class, -9, new C1777860wFx());
                }
                return null;
            case 662007485:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService")) {
                    return new BdpServiceImplInfo(C1255110ieo.class, 10000, new C1255110ieo());
                }
                return null;
            case 672739420:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.ui.backuppage.BdpBackupPageService")) {
                    return new BdpServiceImplInfo(BdpBackupPageServiceImpl.class, -10, new BdpBackupPageServiceImpl());
                }
                return null;
            case 686550866:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.map.BdpMapService")) {
                    return new BdpServiceImplInfo(C1795910wj4.class, 0, new C1795910wj4());
                }
                return null;
            case 687162927:
                if (str.equals("com.bytedance.aweme.open.commonbasic.IMiniGameModuleService")) {
                    return new BdpServiceImplInfo(C19512211Fl.class, 10000, new C19512211Fl());
                }
                return null;
            case 699293982:
                if (str.equals("com.bytedance.bdp.bdpbase.event.PreloadTimelineService")) {
                    return new BdpServiceImplInfo(PreloadTimelineImpl.class, 10000, new PreloadTimelineImpl());
                }
                return null;
            case 784035447:
                if (str.equals("com.bytedance.bdp.appbase.base.bdptask.BdpPoolService")) {
                    return new BdpServiceImplInfo(C2357811HBg.class, -10, new C2357811HBg());
                }
                return null;
            case 785087776:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaClipboardService")) {
                    return new BdpServiceImplInfo(C1801310wrm.class, -9, new C1801310wrm());
                }
                return null;
            case 790462239:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService")) {
                    return new BdpServiceImplInfo(BdpDynamicContainerServicePlugImpl.class, -9, new BdpDynamicContainerServicePlugImpl());
                }
                return null;
            case 811369697:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService")) {
                    return new BdpServiceImplInfo(C11G4.class, 0, new C11G4());
                }
                return null;
            case 829154950:
                if (str.equals("com.bytedance.bdp.appbase.change.BdpBreakingChangeService")) {
                    return new BdpServiceImplInfo(BdpBreakingChangeServiceImpl.class, -10, new BdpBreakingChangeServiceImpl());
                }
                return null;
            case 838347888:
                if (str.equals("com.tt.miniapp.trust.BdpTrustService")) {
                    return new BdpServiceImplInfo(BdpTrustServiceImpl.class, -10, new BdpTrustServiceImpl());
                }
                return null;
            case 867635925:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.activity.BdpHostTopActivityService")) {
                    return new BdpServiceImplInfo(C19512811Fr.class, 10000, new C19512811Fr());
                }
                return null;
            case 886219317:
                if (str.equals("com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService")) {
                    return new BdpServiceImplInfo(BdpAppHistoryServiceImpl.class, -10, new BdpAppHistoryServiceImpl());
                }
                return null;
            case 903196577:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.env.CJHostService")) {
                    return new BdpServiceImplInfo(CJHostServiceImpl.class, 10000, new CJHostServiceImpl());
                }
                return null;
            case 954761646:
                if (str.equals("com.bytedance.minigame.merge.appbase.media.BdpMediaService")) {
                    return new BdpServiceImplInfo(C1781850wMO.class, 0, new C1781850wMO());
                }
                return null;
            case 964489832:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.largemode.BdpLargeModeService")) {
                    return new BdpServiceImplInfo(C11KY.class, 0, new C11KY());
                }
                return null;
            case 993153295:
                if (str.equals("com.bytedance.ttcjpaysdk.code.skm.api.depend.ICJSkmHostService")) {
                    return new BdpServiceImplInfo(CJSkmHostServiceImpl.class, 10000, new CJSkmHostServiceImpl());
                }
                return null;
            case 1000599982:
                if (str.equals("com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService")) {
                    return new BdpServiceImplInfo(SecurityCheckServiceImpl.class, -10, new SecurityCheckServiceImpl());
                }
                return null;
            case 1004016530:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService")) {
                    return new BdpServiceImplInfo(BdpNetworkServiceImpl.class, 0, new BdpNetworkServiceImpl());
                }
                return null;
            case 1025887070:
                if (str.equals("com.bytedance.bdp.appbase.base.abtest.BdpAbTestService")) {
                    return new BdpServiceImplInfo(C19512611Fp.class, -10, new C19512611Fp());
                }
                return null;
            case 1032112226:
                if (str.equals("com.bytedance.ttcjpaysdk.code.fkm.api.CJFkmHostService")) {
                    return new BdpServiceImplInfo(C11GR.class, 10000, new C11GR());
                }
                return null;
            case 1036140263:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.phone.PhoneCarrierService")) {
                    return new BdpServiceImplInfo(C2358711HEs.class, 10000, new C2358711HEs());
                }
                return null;
            case 1039638703:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService")) {
                    return new BdpServiceImplInfo(C0IYR.class, 10000, new C0IYR());
                }
                return null;
            case 1047779631:
                if (str.equals("com.bytedance.bdp.app.miniapp.se.live.BdpLiveMountService")) {
                    return new BdpServiceImplInfo(BdpLiveMountServiceImpl.class, 10000, new BdpLiveMountServiceImpl());
                }
                return null;
            case 1055275172:
                if (str.equals("com.bytedance.bdp.appbase.base.ipc.BdpIpcService")) {
                    return new BdpServiceImplInfo(BdpIpcServiceImpl.class, -1, new BdpIpcServiceImpl());
                }
                return null;
            case 1057733719:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.oat.BdpHostOatVerifyService")) {
                    return new BdpServiceImplInfo(C459440HtD.class, 10000, new C459440HtD());
                }
                return null;
            case 1116255124:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService")) {
                    return new BdpServiceImplInfo(CJLocalTestServiceImpl.class, -10, new CJLocalTestServiceImpl());
                }
                return null;
            case 1137986056:
                if (str.equals("com.byted.mgl.merge.service.api.rtc.IMglRtcService")) {
                    return new BdpServiceImplInfo(MglRtcServiceImpl.class, -9, new MglRtcServiceImpl());
                }
                return null;
            case 1155067193:
                if (str.equals("com.tt.miniapp.annie.BdpAnnieContainerService")) {
                    return new BdpServiceImplInfo(C490080J3r.class, -9, new C490080J3r());
                }
                return null;
            case 1185706302:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.event.BdpTrackerObserverService")) {
                    return new BdpServiceImplInfo(C486450Ivg.class, -9, new C486450Ivg());
                }
                return null;
            case 1196560397:
                if (str.equals("com.byted.mgl.merge.service.api.facialverify.BdpFacialVerifyService")) {
                    return new BdpServiceImplInfo(C445860HTp.class, 10000, new C445860HTp());
                }
                return null;
            case 1200230488:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.page.MiniAppPageService")) {
                    return new BdpServiceImplInfo(MiniAppPageServiceImpl.class, -10, new MiniAppPageServiceImpl());
                }
                return null;
            case 1208572988:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterService")) {
                    return new BdpServiceImplInfo(CJHostRouterServiceImpl.class, 10000, new CJHostRouterServiceImpl());
                }
                return null;
            case 1229266130:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationService")) {
                    return new BdpServiceImplInfo(C1905060zZ7.class, -9, new C1905060zZ7());
                }
                return null;
            case 1235806107:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService")) {
                    return new BdpServiceImplInfo(BdpCustomImageServiceImpl.class, 0, new BdpCustomImageServiceImpl());
                }
                return null;
            case 1261611372:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService")) {
                    return new BdpServiceImplInfo(BdpCustomPlatformServiceImpl.class, 10000, new BdpCustomPlatformServiceImpl());
                }
                return null;
            case 1261950991:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.env.ICJDeviceHelper")) {
                    return new BdpServiceImplInfo(C19513511Fy.class, 10000, new C19513511Fy());
                }
                return null;
            case 1279447960:
                if (str.equals("com.bytedance.aweme.open.commonbasic.IModuleService")) {
                    return new BdpServiceImplInfo(ModuleServiceImpl.class, 10000, new ModuleServiceImpl());
                }
                return null;
            case 1284682377:
                if (str.equals("com.bytedance.bdp.app.miniapp.bdpservice.assets.BdpAssetsService")) {
                    return new BdpServiceImplInfo(BdpAssetsServiceImpl.class, -10, new BdpAssetsServiceImpl());
                }
                return null;
            case 1284991360:
                if (str.equals("com.bytedance.bdp.app.miniapp.business.security.SensitiveService")) {
                    return new BdpServiceImplInfo(SensitiveServiceImpl.class, -10, new SensitiveServiceImpl());
                }
                return null;
            case 1294255092:
                if (str.equals("com.bytedance.bdp.app.onecard.host.BdpOneCardHostService")) {
                    return new BdpServiceImplInfo(C779930Ubs.class, -10, new C779930Ubs());
                }
                return null;
            case 1306437124:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.ui.BdpHostFlavorUIService")) {
                    return new BdpServiceImplInfo(C11G9.class, 10000, new C11G9());
                }
                return null;
            case 1307156236:
                if (str.equals("com.byted.mgl.merge.service.api.location.BdpMapService")) {
                    return new BdpServiceImplInfo(BdpMapServiceImpl.class, -9, new BdpMapServiceImpl());
                }
                return null;
            case 1317712488:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService")) {
                    return new BdpServiceImplInfo(C1266910ixq.class, -9, new C1266910ixq());
                }
                return null;
            case 1342951787:
                if (str.equals("com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService")) {
                    return new BdpServiceImplInfo(C1810800x75.class, 10000, new C1810800x75());
                }
                return null;
            case 1344470383:
                if (str.equals("com.bytedance.bdp.bdpbase.service.hostapp.BdpHostAppInfoService")) {
                    return new BdpServiceImplInfo(BdpHostAppInfoServiceImpl.class, 10000, new BdpHostAppInfoServiceImpl());
                }
                return null;
            case 1357305012:
                if (str.equals("com.tt.miniapp.component.nativeview.canvas.BdpCanvasEnvService")) {
                    return new BdpServiceImplInfo(C1792340wdJ.class, -9, new C1792340wdJ());
                }
                return null;
            case 1383245430:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowAdapterABService")) {
                    return new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp_impl.a.class, 10000, new com.ss.android.ugc.aweme.miniapp_impl.a());
                }
                return null;
            case 1389415691:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService")) {
                    return new BdpServiceImplInfo(AliPayServiceImpl.class, 10000, new AliPayServiceImpl());
                }
                return null;
            case 1427569295:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService")) {
                    return new BdpServiceImplInfo(C1769560w2Z.class, -9, new C1769560w2Z());
                }
                return null;
            case 1436686603:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.abtest.ABTestService")) {
                    return new BdpServiceImplInfo(ABTestServiceImpl.class, 10000, new ABTestServiceImpl());
                }
                return null;
            case 1443168843:
                if (str.equals("com.minigame.merge.miniapp.fold.service.IMglFoldScreenService")) {
                    return new BdpServiceImplInfo(C0J0Y.class, -10, new C0J0Y());
                }
                return null;
            case 1456415523:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService")) {
                    return new BdpServiceImplInfo(MiniGameInvCallerServiceImpl.class, -10, new MiniGameInvCallerServiceImpl());
                }
                return null;
            case 1493224747:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.cloudunionpay.CloudUnionPayService")) {
                    return new BdpServiceImplInfo(C460550Hv0.class, 10000, new C460550Hv0());
                }
                return null;
            case 1494770130:
                if (str.equals("com.bytedance.bdp.app.miniapp.appdownloader.downloader.BdpDownloaderService")) {
                    return new BdpServiceImplInfo(BdpDownloaderServiceImpl.class, -9, new BdpDownloaderServiceImpl());
                }
                return null;
            case 1508577578:
                if (str.equals("com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService")) {
                    return new BdpServiceImplInfo(C19518911Ia.class, 10000, new C19518911Ia());
                }
                return null;
            case 1521110656:
                if (str.equals("com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcHostService")) {
                    return new BdpServiceImplInfo(C11G1.class, 10000, new C11G1());
                }
                return null;
            case 1523905371:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutConfigService")) {
                    return new BdpServiceImplInfo(ShortcutConfigServiceImpl.class, -10, new ShortcutConfigServiceImpl());
                }
                return null;
            case 1531546076:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.push.CJHostPushService")) {
                    return new BdpServiceImplInfo(C19522711Jm.class, 10000, new C19522711Jm());
                }
                return null;
            case 1548581742:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService")) {
                    return new BdpServiceImplInfo(C474330Ic8.class, -10, new C474330Ic8());
                }
                return null;
            case 1571853635:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalEventService")) {
                    return new BdpServiceImplInfo(C1154080g1r.class, 10000, new C1154080g1r());
                }
                return null;
            case 1575325358:
                if (str.equals("com.bytedance.bdp.app.onecard.view.OneCardViewService")) {
                    return new BdpServiceImplInfo(C19836512ca.class, -10, new C19836512ca());
                }
                return null;
            case 1589552657:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService")) {
                    return new BdpServiceImplInfo(BdpDocumentServiceImpl.class, 10000, new BdpDocumentServiceImpl());
                }
                return null;
            case 1612459563:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpHostMapNativeService")) {
                    return new BdpServiceImplInfo(C1803160wul.class, -10, new C1803160wul());
                }
                return null;
            case 1612833026:
                if (str.equals("com.bytedance.bdp.app.interactgame.bdpservice.InteractHostSupportService")) {
                    return new BdpServiceImplInfo(C19513311Fw.class, -10, new C19513311Fw());
                }
                return null;
            case 1630880478:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService")) {
                    return new BdpServiceImplInfo(BdpAuthPrivateMsgImpl.class, 10000, new BdpAuthPrivateMsgImpl());
                }
                return null;
            case 1646625263:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo")) {
                    return new BdpServiceImplInfo(C1523350pdS.class, 10000, new C1523350pdS());
                }
                return null;
            case 1648927785:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.video.BdpQrScanService")) {
                    return new BdpServiceImplInfo(BdpQrScanServiceImpl.class, -10, new BdpQrScanServiceImpl());
                }
                return null;
            case 1654358478:
                if (str.equals("com.bytedance.bdp.app.miniapp.pkg.service.IBdpUnityGamePkgManagerService")) {
                    return new BdpServiceImplInfo(BdpUnityGamePkgManagerService.class, -10, new BdpUnityGamePkgManagerService());
                }
                return null;
            case 1660302839:
                if (str.equals("com.tt.miniapp.lynx.BdpBulletService")) {
                    return new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.BdpBulletServiceImpl.class, 10000, new com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.BdpBulletServiceImpl());
                }
                return null;
            case 1663751062:
                if (str.equals("com.tt.miniapphost.ad.mannor.BdpMannorAdService")) {
                    return new BdpServiceImplInfo(BdpMannorAdServiceImpl.class, 10000, new BdpMannorAdServiceImpl());
                }
                return null;
            case 1664114467:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService")) {
                    return new BdpServiceImplInfo(BdpUnityGameSdkServiceImpl.class, -10, new BdpUnityGameSdkServiceImpl());
                }
                return null;
            case 1666320908:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService")) {
                    return new BdpServiceImplInfo(CJSecServiceImpl.class, 10000, new CJSecServiceImpl());
                }
                return null;
            case 1676776233:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService")) {
                    return new BdpServiceImplInfo(C0JST.class, -10, new C0JST());
                }
                return null;
            case 1700117605:
                if (str.equals("com.byted.mgl.merge.service.api.router.BdpRouterService")) {
                    return new BdpServiceImplInfo(C1HMJ.class, 0, new C1HMJ());
                }
                return null;
            case 1715669192:
                if (str.equals("com.byted.mgl.merge.service.api.platform.IGetAbConfigService")) {
                    return new BdpServiceImplInfo(C966980bA5.class, 10000, new C966980bA5());
                }
                return null;
            case 1734419238:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService")) {
                    return new BdpServiceImplInfo(C1C94.class, -10, new C1C94());
                }
                return null;
            case 1738939206:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardService")) {
                    return new BdpServiceImplInfo(C1527860pkj.class, 10000, new C1527860pkj());
                }
                return null;
            case 1764729576:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService")) {
                    return new BdpServiceImplInfo(C1827510xY2.class, -9, new C1827510xY2());
                }
                return null;
            case 1767598951:
                if (str.equals("com.tt.miniapp.reader.IBdpReaderService")) {
                    return new BdpServiceImplInfo(C2223341BtJ.class, -9, new C2223341BtJ());
                }
                return null;
            case 1778178569:
                if (str.equals("com.tt.miniapp.service.netconfig.AppbrandNetConfigService")) {
                    return new BdpServiceImplInfo(AppbrandNetConfigServiceImpl.class, -10, new AppbrandNetConfigServiceImpl());
                }
                return null;
            case 1811419982:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService")) {
                    return new BdpServiceImplInfo(BdpCustomLivePlayerServiceImpl.class, 10000, new BdpCustomLivePlayerServiceImpl());
                }
                return null;
            case 1817702694:
                if (str.equals("com.byted.mgl.merge.service.api.platform.IPreloadGameService")) {
                    return new BdpServiceImplInfo(C19571011ar.class, 10000, new C19571011ar());
                }
                return null;
            case 1839516602:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService")) {
                    return new BdpServiceImplInfo(BdpWindowSizeUpdateServiceImpl.class, -9, new BdpWindowSizeUpdateServiceImpl());
                }
                return null;
            case 1846703874:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.annie.BdpLynxConfigService")) {
                    return new BdpServiceImplInfo(C1529690png.class, -9, new C1529690png());
                }
                return null;
            case 1849694402:
                if (str.equals("com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineService")) {
                    return new BdpServiceImplInfo(C488360Iyl.class, 10000, new C488360Iyl());
                }
                return null;
            case 1874147154:
                if (str.equals("com.byted.mgl.merge.service.api.host.BdpGameVideoService")) {
                    return new BdpServiceImplInfo(C1807460x1h.class, 10000, new C1807460x1h());
                }
                return null;
            case 1895174135:
                if (str.equals("com.bytedance.bdp.bdpbase.context.BdpAppContextService")) {
                    return new BdpServiceImplInfo(C19512311Fm.class, -10, new C19512311Fm());
                }
                return null;
            case 1942374168:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService")) {
                    return new BdpServiceImplInfo(BdpMiniAppCardServiceImpl.class, 10000, new BdpMiniAppCardServiceImpl());
                }
                return null;
            case 1946595769:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.msm.MSMService")) {
                    return new BdpServiceImplInfo(MSMServiceImpl.class, 10000, new MSMServiceImpl());
                }
                return null;
            case 1987141819:
                if (str.equals("com.byted.mgl.merge.service.api.aweme.BdpOpenSchemaTimelineManageService")) {
                    return new BdpServiceImplInfo(BdpOpenSchemaTimelineManageService.class, 10000, new BdpOpenSchemaTimelineManageService());
                }
                return null;
            case 2009466940:
                if (str.equals("com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService")) {
                    return new BdpServiceImplInfo(C457170HpY.class, -10, new C457170HpY());
                }
                return null;
            case 2056141972:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterMonitorService")) {
                    return new BdpServiceImplInfo(C1255120iep.class, 10000, new C1255120iep());
                }
                return null;
            case 2063317087:
                if (str.equals("com.bytedance.bdp.app.miniapp.bdpservice.sonic.BdpSonicInitService")) {
                    return new BdpServiceImplInfo(BdpSonicInitServiceImpl.class, 10000, new BdpSonicInitServiceImpl());
                }
                return null;
            case 2085979904:
                if (str.equals("com.bytedance.bdp.appbase.strategy.BdpAppStrategyService")) {
                    return new BdpServiceImplInfo(BdpHostStrategyServiceImpl.class, 0, new BdpHostStrategyServiceImpl());
                }
                return null;
            case 2099047231:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.ui.ICJHostUIService")) {
                    return new BdpServiceImplInfo(C1220480hkx.class, 10000, new C1220480hkx());
                }
                return null;
            case 2119859759:
                if (str.equals("com.bytedance.caijing.sdk.infra.base.api.preload.CJBizPreloadService")) {
                    return new BdpServiceImplInfo(C560110LrC.class, 10000, new C560110LrC());
                }
                return null;
            case 2144144448:
                if (str.equals("com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService")) {
                    return new BdpServiceImplInfo(BdpInteractHostMethodServiceImpl.class, -1, new BdpInteractHostMethodServiceImpl());
                }
                return null;
            default:
                return null;
        }
    }

    @Override // com.bytedance.bdp.bdpbase.manager.IBdpHostRuntimeProvider
    public Map<String, String> getPluginRuntimeProvider() {
        HashMap map = new HashMap();
        map.put("com.ss.android.ugc.aweme.cjplugin", "com.ss.android.ugc.aweme.cjplugin.CJPluginProvider");
        map.put("com.ss.android.ugc.aweme.miniapp", "com.ss.android.ugc.aweme.miniapp.MiniAppPluginProvider");
        return map;
    }

    @Override // com.bytedance.bdp.bdpbase.manager.IBdpRuntimeProvider
    public Map<String, BdpServiceImplInfo> getServiceClassMap() {
        HashMap map = new HashMap();
        map.put("com.byted.mgl.merge.service.api.aweme.BdpAwemeService", new BdpServiceImplInfo(BdpAwemeServiceImpl.class, 0));
        map.put("com.byted.mgl.merge.service.api.aweme.BdpOpenSchemaTimelineManageService", new BdpServiceImplInfo(BdpOpenSchemaTimelineManageService.class, 10000));
        map.put("com.byted.mgl.merge.service.api.collect.BdpGameCollectService", new BdpServiceImplInfo(C2296621EoD.class, 10000));
        map.put("com.byted.mgl.merge.service.api.facialverify.BdpFacialVerifyService", new BdpServiceImplInfo(C445860HTp.class, 10000));
        map.put("com.byted.mgl.merge.service.api.host.BdpGameAccountService", new BdpServiceImplInfo(C1HK0.class, 0));
        map.put("com.byted.mgl.merge.service.api.host.BdpGameVideoService", new BdpServiceImplInfo(C1807460x1h.class, 10000));
        map.put("com.byted.mgl.merge.service.api.host.IMglHostAppService", new BdpServiceImplInfo(C1809890x5c.class, 0));
        map.put("com.byted.mgl.merge.service.api.im.BdpImGroupService", new BdpServiceImplInfo(C1808300x33.class, 10000));
        map.put("com.byted.mgl.merge.service.api.imageupload.BdpAppImageUploadService", new BdpServiceImplInfo(C21441318oq.class, 10000));
        map.put("com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService", new BdpServiceImplInfo(C1810800x75.class, 10000));
        map.put("com.byted.mgl.merge.service.api.location.BdpHostMapNativeService", new BdpServiceImplInfo(BdpHostMapNativeServiceImpl.class, -10));
        map.put("com.byted.mgl.merge.service.api.location.BdpMapService", new BdpServiceImplInfo(BdpMapServiceImpl.class, -9));
        map.put("com.byted.mgl.merge.service.api.location.LocatorService", new BdpServiceImplInfo(C19513211Fv.class, 10000));
        map.put("com.byted.mgl.merge.service.api.optimize.cpu.IMglOptimizeCpuService", new BdpServiceImplInfo(C1170800gSp.class, 10000));
        map.put("com.byted.mgl.merge.service.api.pay.BdpGamePayService", new BdpServiceImplInfo(C19860012gN.class, 0));
        map.put("com.byted.mgl.merge.service.api.platform.IGamePrefetchService", new BdpServiceImplInfo(C0JTB.class, -10));
        map.put("com.byted.mgl.merge.service.api.platform.IGetAbConfigService", new BdpServiceImplInfo(C966980bA5.class, 10000));
        map.put("com.byted.mgl.merge.service.api.platform.IHostDowngradingOptService", new BdpServiceImplInfo(HostDowngradingOptServiceImpl.class, 10000));
        map.put("com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService", new BdpServiceImplInfo(C1810590x6k.class, 10000));
        map.put("com.byted.mgl.merge.service.api.platform.IOpenMainService", new BdpServiceImplInfo(C1256090igO.class, 10000));
        map.put("com.byted.mgl.merge.service.api.platform.IPreloadGameService", new BdpServiceImplInfo(C19571011ar.class, 10000));
        map.put("com.byted.mgl.merge.service.api.privacy.IMglPrivacyService", new BdpServiceImplInfo(C1792660wdp.class, 10000));
        map.put("com.byted.mgl.merge.service.api.router.BdpRouterService", new BdpServiceImplInfo(C1HMJ.class, 0));
        map.put("com.byted.mgl.merge.service.api.rtc.IMglRtcService", new BdpServiceImplInfo(MglRtcServiceImpl.class, -9));
        map.put("com.byted.mgl.merge.service.api.share.BdpShareService", new BdpServiceImplInfo(BdpShareServiceImpl.class, 10000));
        map.put("com.byted.mgl.merge.service.api.shortcut.BdpShortcutService", new BdpServiceImplInfo(BdpShortcutServiceImpl.class, 10000));
        map.put("com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService", new BdpServiceImplInfo(C480930Imm.class, 10000));
        map.put("com.byted.mgl.merge.service.api.timeline.IGameTimelineService", new BdpServiceImplInfo(C0IZ4.class, 9999));
        map.put("com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService", new BdpServiceImplInfo(C1800900wr7.class, 0));
        map.put("com.byted.mgl.merge.service.api.ui.IBdpHostMiniGameViewService", new BdpServiceImplInfo(BdpHostMiniGameViewServiceImpl.class, 10000));
        map.put("com.bytedance.aweme.open.commonbasic.BdpMgModuleService", new BdpServiceImplInfo(MgModuleServiceImpl.class, -10));
        map.put("com.bytedance.aweme.open.commonbasic.IMiniGameModuleService", new BdpServiceImplInfo(C19512211Fl.class, 10000));
        map.put("com.bytedance.aweme.open.commonbasic.IModuleService", new BdpServiceImplInfo(ModuleServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.app.interactgame.bdpservice.InteractHostSupportService", new BdpServiceImplInfo(C19513311Fw.class, -10));
        map.put("com.bytedance.bdp.app.live.BdpLiveService", new BdpServiceImplInfo(C1796520wk3.class, -10));
        map.put("com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService", new BdpServiceImplInfo(C490080J3r.class, -9));
        map.put("com.bytedance.bdp.app.miniapp.appdownloader.downloader.BdpDownloaderService", new BdpServiceImplInfo(BdpDownloaderServiceImpl.class, -9));
        map.put("com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService", new BdpServiceImplInfo(C490590J5q.class, -10));
        map.put("com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService", new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.BdpCustomMiniAppServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.app.miniapp.bdpservice.anchor.BdpAnchorService", new BdpServiceImplInfo(BdpCustomAnchorServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.app.miniapp.bdpservice.assets.BdpAssetsService", new BdpServiceImplInfo(BdpAssetsServiceImpl.class, -10));
        map.put("com.bytedance.bdp.app.miniapp.bdpservice.bottom.bar.BdpBottomBarService", new BdpServiceImplInfo(C0J13.class, -10));
        map.put("com.bytedance.bdp.app.miniapp.bdpservice.livecast.BdpMiniAppLiveCastService", new BdpServiceImplInfo(BdpMiniAppLiveCastServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.app.miniapp.bdpservice.sonic.BdpSonicInitService", new BdpServiceImplInfo(BdpSonicInitServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService", new BdpServiceImplInfo(RegulusApiServiceImpl.class, -10));
        map.put("com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService", new BdpServiceImplInfo(SecurityCheckServiceImpl.class, -10));
        map.put("com.bytedance.bdp.app.miniapp.business.security.SensitiveService", new BdpServiceImplInfo(SensitiveServiceImpl.class, -10));
        map.put("com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService", new BdpServiceImplInfo(FeatureCenterServiceImpl.class, -10));
        map.put("com.bytedance.bdp.app.miniapp.pkg.service.IBdpUnityGamePkgManagerService", new BdpServiceImplInfo(BdpUnityGamePkgManagerService.class, -10));
        map.put("com.bytedance.bdp.app.miniapp.se.live.BdpLiveMountService", new BdpServiceImplInfo(BdpLiveMountServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService", new BdpServiceImplInfo(BdpVideoProcessServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService", new BdpServiceImplInfo(C21709119qw.class, -9));
        map.put("com.bytedance.bdp.app.onecard.card.BdpOneCardService", new BdpServiceImplInfo(C1C8V.class, -9));
        map.put("com.bytedance.bdp.app.onecard.host.BdpOneCardHostService", new BdpServiceImplInfo(C779930Ubs.class, -10));
        map.put("com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService", new BdpServiceImplInfo(C2229741C8r.class, -10));
        map.put("com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitService", new BdpServiceImplInfo(C1570350qrG.class, -10));
        map.put("com.bytedance.bdp.app.onecard.view.OneCardViewService", new BdpServiceImplInfo(C19836512ca.class, -10));
        map.put("com.bytedance.bdp.appbase.api.BdpOpenApiUrlService", new BdpServiceImplInfo(BdpOpenApiUrlServiceImpl.class, -10));
        map.put("com.bytedance.bdp.appbase.base.abtest.BdpAbTestService", new BdpServiceImplInfo(C19512611Fp.class, -10));
        map.put("com.bytedance.bdp.appbase.base.bdptask.BdpPoolService", new BdpServiceImplInfo(C2357811HBg.class, -10));
        map.put("com.bytedance.bdp.appbase.base.info.BdpAppInfoService", new BdpServiceImplInfo(C486710Iw6.class, -10));
        map.put("com.bytedance.bdp.appbase.base.ipc.BdpIpcService", new BdpServiceImplInfo(BdpIpcServiceImpl.class, -1));
        map.put("com.bytedance.bdp.appbase.base.log.BdpAppLogService", new BdpServiceImplInfo(BdpAppLogServiceImpl.class, -10));
        map.put("com.bytedance.bdp.appbase.base.network.BdpAppNetService", new BdpServiceImplInfo(BdpAppNetServiceImpl.class, -10));
        map.put("com.bytedance.bdp.appbase.base.utils.BdpAppKVService", new BdpServiceImplInfo(C1785250wRs.class, -10));
        map.put("com.bytedance.bdp.appbase.change.BdpBreakingChangeService", new BdpServiceImplInfo(BdpBreakingChangeServiceImpl.class, -10));
        map.put("com.bytedance.bdp.appbase.history.BdpAppHistoryService", new BdpServiceImplInfo(C2229531C7w.class, -10));
        map.put("com.bytedance.bdp.appbase.media.BdpMediaService", new BdpServiceImplInfo(BdpCustomMediaServiceImpl.class, 0));
        map.put("com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService", new BdpServiceImplInfo(C19778112Js.class, -9));
        map.put("com.bytedance.bdp.appbase.service.protocol.permission.BdpApiPermissionService", new BdpServiceImplInfo(BdpApiPermissionServiceImpl.class, -10));
        map.put("com.bytedance.bdp.appbase.settings.BdpAppSettingsService", new BdpServiceImplInfo(C492290JCe.class, -10));
        map.put("com.bytedance.bdp.appbase.settingservice.IBdpSettingService", new BdpServiceImplInfo(BdpSettingServiceImpl.class, -10));
        map.put("com.bytedance.bdp.appbase.strategy.BdpAppStrategyService", new BdpServiceImplInfo(BdpHostStrategyServiceImpl.class, 0));
        map.put("com.bytedance.bdp.bdpbase.context.BdpAppContextService", new BdpServiceImplInfo(C19512311Fm.class, -10));
        map.put("com.bytedance.bdp.bdpbase.core.BdpBaseHostSettingsService", new BdpServiceImplInfo(C475490Ie0.class, -10));
        map.put("com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService", new BdpServiceImplInfo(BdpLocalSettingsService.BdpLocalSettingsServiceDefImpl.class, -10));
        map.put("com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService", new BdpServiceImplInfo(C2320571Flk.class, 0));
        map.put("com.bytedance.bdp.bdpbase.core.BdpPluginService", new BdpServiceImplInfo(C2320571Flk.class, 0));
        map.put("com.bytedance.bdp.bdpbase.event.PreloadTimelineService", new BdpServiceImplInfo(PreloadTimelineImpl.class, 10000));
        map.put("com.bytedance.bdp.bdpbase.service.hostapp.BdpHostAppInfoService", new BdpServiceImplInfo(BdpHostAppInfoServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.bdpbase.service.init.BdpGlobalInitializerService", new BdpServiceImplInfo(C19513611Fz.class, -10));
        map.put("com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService", new BdpServiceImplInfo(BdpInteractionGameServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.bdpbase.service.schema.BdpSchemaEncodeService", new BdpServiceImplInfo(BdpSchemaEncodeServiceImpl.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService", new BdpServiceImplInfo(C457170HpY.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.annie.BdpLynxConfigService", new BdpServiceImplInfo(C1529690png.class, -9));
        map.put("com.bytedance.bdp.serviceapi.defaults.autotest.BdpAutoTestService", new BdpServiceImplInfo(C19512911Fs.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.cloudSync.BdpCloudSyncService", new BdpServiceImplInfo(C472870IZm.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService", new BdpServiceImplInfo(C19577811bx.class, -9));
        map.put("com.bytedance.bdp.serviceapi.defaults.event.BdpEventService", new BdpServiceImplInfo(C19824712ag.class, 0));
        map.put("com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService", new BdpServiceImplInfo(C474330Ic8.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.event.BdpTrackerObserverService", new BdpServiceImplInfo(C486450Ivg.class, -9));
        map.put("com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService", new BdpServiceImplInfo(C19512711Fq.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService", new BdpServiceImplInfo(C0JST.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.log.AppCommonService", new BdpServiceImplInfo(AppCommonServiceImpl.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.log.BdpLogService", new BdpServiceImplInfo(BdpLogServiceImpl.class, -9));
        map.put("com.bytedance.bdp.serviceapi.defaults.map.BdpLocateService", new BdpServiceImplInfo(C19513111Fu.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.defaults.map.BdpMapService", new BdpServiceImplInfo(C1795910wj4.class, 0));
        map.put("com.bytedance.bdp.serviceapi.defaults.monitor.BdpEnsureService", new BdpServiceImplInfo(C1265740ivx.class, -9));
        map.put("com.bytedance.bdp.serviceapi.defaults.monitor.BdpHybridMonitorService", new BdpServiceImplInfo(C11G8.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitorService", new BdpServiceImplInfo(C1284470jQA.class, -9));
        map.put("com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService", new BdpServiceImplInfo(C1266910ixq.class, -9));
        map.put("com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService", new BdpServiceImplInfo(BdpNetworkServiceImpl.class, 0));
        map.put("com.bytedance.bdp.serviceapi.defaults.page.MiniAppPageService", new BdpServiceImplInfo(MiniAppPageServiceImpl.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService", new BdpServiceImplInfo(BdpPermissionServiceImpl.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService", new BdpServiceImplInfo(BdpCustomPlatformServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService", new BdpServiceImplInfo(MiniGameInvCallerServiceImpl.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService", new BdpServiceImplInfo(BdpSnapshotServiceImpl.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService", new BdpServiceImplInfo(C11G2.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService", new BdpServiceImplInfo(C436790Gxm.class, -10));
        map.put("com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService", new BdpServiceImplInfo(C1800910wr8.class, 0));
        map.put("com.bytedance.bdp.serviceapi.defaults.ui.BdpHostFlavorUIService", new BdpServiceImplInfo(C11G9.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.defaults.ui.backuppage.BdpBackupPageService", new BdpServiceImplInfo(BdpBackupPageServiceImpl.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService", new BdpServiceImplInfo(C1HK1.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.activity.BdpHostTopActivityService", new BdpServiceImplInfo(C19512811Fr.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.ad.BdpAdService", new BdpServiceImplInfo(C11G3.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService", new BdpServiceImplInfo(BdpAwemeCustomServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.aweme.lynxmodal.BdpLynxModalService", new BdpServiceImplInfo(BdpLynxModalServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService", new BdpServiceImplInfo(C1801190wra.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAudioService", new BdpServiceImplInfo(C1777060wEf.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService", new BdpServiceImplInfo(C1769560w2Z.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaClipboardService", new BdpServiceImplInfo(C1801310wrm.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaContentProviderService", new BdpServiceImplInfo(C453740Hk1.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService", new BdpServiceImplInfo(C453710Hjy.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService", new BdpServiceImplInfo(C1777860wFx.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService", new BdpServiceImplInfo(BdpBpeaServiceImpl.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService", new BdpServiceImplInfo(C1C94.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService", new BdpServiceImplInfo(BdpMiniAppCardServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService", new BdpServiceImplInfo(BdpCustomCollectServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.cpu.BdpCpuSetService", new BdpServiceImplInfo(C1275820jCD.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService", new BdpServiceImplInfo(c.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.device.BdpDeviceService", new BdpServiceImplInfo(BdpDeviceServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService", new BdpServiceImplInfo(C12K9.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService", new BdpServiceImplInfo(C19512511Fo.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService", new BdpServiceImplInfo(BdpDynamicContainerServicePlugImpl.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.facialverify.BdpFacialVerifyService", new BdpServiceImplInfo(C445870HTq.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService", new BdpServiceImplInfo(C481250InI.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService", new BdpServiceImplInfo(BdpDocumentServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService", new BdpServiceImplInfo(BdpHostMethodServiceImpl.class, -1));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService", new BdpServiceImplInfo(BdpInteractHostMethodServiceImpl.class, -1));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.im.BdpAuthPrivateMsgService", new BdpServiceImplInfo(BdpAuthPrivateMsgImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService", new BdpServiceImplInfo(BdpHostQRDecodeServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService", new BdpServiceImplInfo(C11G4.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService", new BdpServiceImplInfo(C11G7.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService", new BdpServiceImplInfo(C474260Ic1.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.largemode.BdpLargeModeService", new BdpServiceImplInfo(C11KY.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService", new BdpServiceImplInfo(BdpCustomLivePlayerServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService", new BdpServiceImplInfo(C2320591Flm.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.location.BdpHostLocationService", new BdpServiceImplInfo(C1A0O.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.oat.BdpHostOatVerifyService", new BdpServiceImplInfo(C459440HtD.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.paas.BdpPaasService", new BdpServiceImplInfo(C11G6.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService", new BdpServiceImplInfo(C19859912gM.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService", new BdpServiceImplInfo(a.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService", new BdpServiceImplInfo(C1827510xY2.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService", new BdpServiceImplInfo(BdpSaasServiceDefaultImpl.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.scene.BdpSceneService", new BdpServiceImplInfo(C19512411Fn.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService", new BdpServiceImplInfo(C5736025j.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncService", new BdpServiceImplInfo(C0IYR.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService", new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService", new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp_impl.bdp.service.shortcut.BdpShortcutServiceImpl.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.social.BdpBrandService", new BdpServiceImplInfo(C11L2.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService", new BdpServiceImplInfo(C1255110ieo.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationService", new BdpServiceImplInfo(C1905060zZ7.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpHostMapNativeService", new BdpServiceImplInfo(C1803160wul.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService", new BdpServiceImplInfo(BdpCustomImageServiceImpl.class, 0));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowAdapterABService", new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp_impl.a.class, 10000));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService", new BdpServiceImplInfo(BdpWindowSizeUpdateServiceImpl.class, -9));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.video.BdpQrScanService", new BdpServiceImplInfo(BdpQrScanServiceImpl.class, -10));
        map.put("com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService", new BdpServiceImplInfo(BdpCustomVideoServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.biz.ccm.api.host.CJCcmHostApiService", new BdpServiceImplInfo(C1522030pbK.class, 10000));
        map.put("com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService", new BdpServiceImplInfo(C19522611Jl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.abtest.ABTestService", new BdpServiceImplInfo(ABTestServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.account.CJAccountService", new BdpServiceImplInfo(C803850VYm.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.adreward.AdRewardService", new BdpServiceImplInfo(C19527711Lk.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.alipay.AliPayService", new BdpServiceImplInfo(AliPayServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.alog.ALogService", new BdpServiceImplInfo(ALogServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService", new BdpServiceImplInfo(AppLogServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService", new BdpServiceImplInfo(BpeaServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService", new BdpServiceImplInfo(C2304001F0h.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.cloudunionpay.CloudUnionPayService", new BdpServiceImplInfo(C460550Hv0.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.CJHostJSBMethodsService", new BdpServiceImplInfo(C1546620qEz.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.ContainerService", new BdpServiceImplInfo(C1409040mf5.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.IBulletService", new BdpServiceImplInfo(BulletServiceImpl.class, -9));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.ICJPayAnnieService", new BdpServiceImplInfo(CJPayAnnieServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo", new BdpServiceImplInfo(C1523350pdS.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardService", new BdpServiceImplInfo(C1527860pkj.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalEventService", new BdpServiceImplInfo(C1154080g1r.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalLynxService", new BdpServiceImplInfo(C1E76.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.ttpay_container.ITTPayAnnieContainer", new BdpServiceImplInfo(TTPayAnnieContainerImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper", new BdpServiceImplInfo(CJPayHybridMonitor.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.env.CJHostService", new BdpServiceImplInfo(CJHostServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.env.ICJDeviceHelper", new BdpServiceImplInfo(C19513511Fy.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.face.FaceService", new BdpServiceImplInfo(C19581211cV.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService", new BdpServiceImplInfo(FrescoGifServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.gecko.GeckoService", new BdpServiceImplInfo(GeckoServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.kvstore.CJKVStoreService", new BdpServiceImplInfo(C11GQ.class, -10));
        map.put("com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService", new BdpServiceImplInfo(CJLocalTestServiceImpl.class, -10));
        map.put("com.bytedance.caijing.sdk.infra.base.api.location.CJLocationService", new BdpServiceImplInfo(C11SH.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.lottie.CJLottieService", new BdpServiceImplInfo(CJLottieServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService", new BdpServiceImplInfo(MonitorServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.msm.MSMService", new BdpServiceImplInfo(MSMServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.network.CJNetworkService", new BdpServiceImplInfo(C12FW.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.ohr.OHRService", new BdpServiceImplInfo(C1217310hfq.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.okhttp.OKHttpService", new BdpServiceImplInfo(OKHttpServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.permissions.PermissionsService", new BdpServiceImplInfo(PermissionsServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.phone.PhoneCarrierService", new BdpServiceImplInfo(C2358711HEs.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService", new BdpServiceImplInfo(PitayaServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.preload.CJBizPreloadService", new BdpServiceImplInfo(C560110LrC.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.push.CJHostPushService", new BdpServiceImplInfo(C19522711Jm.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterMonitorService", new BdpServiceImplInfo(C1255120iep.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterService", new BdpServiceImplInfo(CJHostRouterServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService", new BdpServiceImplInfo(CJSecServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.shake.ICJShakeMotionService", new BdpServiceImplInfo(C2250451Cvw.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.task.CJThreadService", new BdpServiceImplInfo(CJThreadServiceDefaultImpl.class, -9));
        map.put("com.bytedance.caijing.sdk.infra.base.api.tfcc.TFCCService", new BdpServiceImplInfo(TFCCServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService", new BdpServiceImplInfo(TTNetServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.ui.ICJHostUIService", new BdpServiceImplInfo(C1220480hkx.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService", new BdpServiceImplInfo(WXPayServiceImpl.class, 10000));
        map.put("com.bytedance.caijing.sdk.infra.base.core.di.CJPluginAbilityService", new BdpServiceImplInfo(C11GW.class, 0));
        map.put("com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService", new BdpServiceImplInfo(BdpCustomMiniAppServiceImpl.class, 10000));
        map.put("com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorService", new BdpServiceImplInfo(C0J8S.class, 10000));
        map.put("com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet.BdpBulletService", new BdpServiceImplInfo(BdpBulletServiceImpl.class, 10000));
        map.put("com.bytedance.minigame.merge.app.miniapp.bdpservice.im.BdpImService", new BdpServiceImplInfo(BdpCustomImServiceImpl.class, 10000));
        map.put("com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService", new BdpServiceImplInfo(C19520111Im.class, 10000));
        map.put("com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService", new BdpServiceImplInfo(com.bytedance.minigame.merge.appbase.api.impl.BdpOpenApiUrlServiceImpl.class, -10));
        map.put("com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService", new BdpServiceImplInfo(BdpInfraGameServiceImpl.class, -10));
        map.put("com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService", new BdpServiceImplInfo(BdpAppHistoryServiceImpl.class, -10));
        map.put("com.bytedance.minigame.merge.appbase.media.BdpMediaService", new BdpServiceImplInfo(C1781850wMO.class, 0));
        map.put("com.bytedance.minigame.merge.appbase.sc.IBdpScGameService", new BdpServiceImplInfo(C01Z6.class, 10000));
        map.put("com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineService", new BdpServiceImplInfo(C488360Iyl.class, 10000));
        map.put("com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService", new BdpServiceImplInfo(C13QE.class, 10000));
        map.put("com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutConfigService", new BdpServiceImplInfo(ShortcutConfigServiceImpl.class, -10));
        map.put("com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService", new BdpServiceImplInfo(BdpUnityGameSdkServiceImpl.class, -10));
        map.put("com.bytedance.sdk.bdlynx.base.depend.BDLynxConfigService", new BdpServiceImplInfo(C19513011Ft.class, -10));
        map.put("com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcHostService", new BdpServiceImplInfo(C11G1.class, 10000));
        map.put("com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonHostService", new BdpServiceImplInfo(CJCodeCommonHostServiceImpl.class, 10000));
        map.put("com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonInnerService", new BdpServiceImplInfo(CJCodeCommonInnerServiceImpl.class, -10));
        map.put("com.bytedance.ttcjpaysdk.code.fkm.api.CJFkmHostService", new BdpServiceImplInfo(C11GR.class, 10000));
        map.put("com.bytedance.ttcjpaysdk.code.skm.api.depend.ICJSkmHostService", new BdpServiceImplInfo(CJSkmHostServiceImpl.class, 10000));
        map.put("com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXService", new BdpServiceImplInfo(ImageXServiceImpl.class, 10000));
        map.put("com.minigame.merge.miniapp.ad.service.BdpAdDependService", new BdpServiceImplInfo(C19HW.class, 0));
        map.put("com.minigame.merge.miniapp.fold.service.IMglFoldScreenService", new BdpServiceImplInfo(C0J0Y.class, -10));
        map.put("com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService", new BdpServiceImplInfo(C19518911Ia.class, 10000));
        map.put("com.minigame.merge.miniapp.game.live.IBdpLiveAuthService", new BdpServiceImplInfo(C19520111Im.class, 10000));
        map.put("com.minigame.merge.miniapp.lynx.BdpGameBulletService", new BdpServiceImplInfo(C1563900qgr.class, 10000));
        map.put("com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService", new BdpServiceImplInfo(C1809910x5e.class, 10000));
        map.put("com.minigame.merge.miniapp.scene.BdpMiniGameSceneService", new BdpServiceImplInfo(C11G5.class, 10000));
        map.put("com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService", new BdpServiceImplInfo(C493400JGl.class, -10));
        map.put("com.minigame.merge.miniapp.titlemenu.BdpMenuService", new BdpServiceImplInfo(C489250J0m.class, 10000));
        map.put("com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService", new BdpServiceImplInfo(BdpWebGLServiceImpl.class, -10));
        map.put("com.tt.miniapp.ad.service.AdEventService", new BdpServiceImplInfo(AdEventServiceImpl.class, -9));
        map.put("com.tt.miniapp.ad.service.BdpAdDependService", new BdpServiceImplInfo(BdpAdDependServiceImpl.class, 0));
        map.put("com.tt.miniapp.ad.service.BdpFlowAdService", new BdpServiceImplInfo(BdpFlowAdServiceImpl.class, -9));
        map.put("com.tt.miniapp.annie.BdpAnnieContainerService", new BdpServiceImplInfo(C490080J3r.class, -9));
        map.put("com.tt.miniapp.business.ui.ICanvasRenderEngineTypeService", new BdpServiceImplInfo(ICanvasRenderEngineTypeServiceImpl.class, -10));
        map.put("com.tt.miniapp.component.nativeview.canvas.BdpCanvasEnvService", new BdpServiceImplInfo(C1792340wdJ.class, -9));
        map.put("com.tt.miniapp.game.IBdpAppXMiniGameViewService", new BdpServiceImplInfo(BdpAppXMiniGameViewServiceImpl.class, -10));
        map.put("com.tt.miniapp.game.IBdpMiniGameViewService", new BdpServiceImplInfo(C483130IqK.class, -10));
        map.put("com.tt.miniapp.lynx.BdpBulletService", new BdpServiceImplInfo(com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.BdpBulletServiceImpl.class, 10000));
        map.put("com.tt.miniapp.process.bdpipc.BdpHostSupportService", new BdpServiceImplInfo(BdpRealCustomHostSupportServiceImpl.class, 10000));
        map.put("com.tt.miniapp.process.bdpipc.host.BdpMainIpcImplDiService", new BdpServiceImplInfo(BdpMainIpcImplDiServiceImpl.class, -10));
        map.put("com.tt.miniapp.reader.IBdpReaderService", new BdpServiceImplInfo(C2223341BtJ.class, -9));
        map.put("com.tt.miniapp.service.bgaudio.BgAudioService", new BdpServiceImplInfo(BgAudioServiceImpl.class, -10));
        map.put("com.tt.miniapp.service.hostevent.HostEventMiniAppService", new BdpServiceImplInfo(HostEventMiniAppServiceImpl.class, -10));
        map.put("com.tt.miniapp.service.hostevent.HostEventService", new BdpServiceImplInfo(HostEventServiceImpl.class, -10));
        map.put("com.tt.miniapp.service.netconfig.AppbrandNetConfigService", new BdpServiceImplInfo(AppbrandNetConfigServiceImpl.class, -10));
        map.put("com.tt.miniapp.titlemenu.BdpMenuService", new BdpServiceImplInfo(BdpCustomMenuServiceImpl.class, 10000));
        map.put("com.tt.miniapp.trust.BdpTrustHelperService", new BdpServiceImplInfo(BdpTrustHelperServiceImpl.class, -10));
        map.put("com.tt.miniapp.trust.BdpTrustService", new BdpServiceImplInfo(BdpTrustServiceImpl.class, -10));
        map.put("com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService", new BdpServiceImplInfo(BdpPangleAdServiceImpl.class, 10000));
        map.put("com.tt.miniapphost.ad.mannor.BdpMannorAdService", new BdpServiceImplInfo(BdpMannorAdServiceImpl.class, 10000));
        map.put("com.tt.miniapphost.ad.splash.BdpSplashAdService", new BdpServiceImplInfo(BdpSplashAdServiceImpl.class, 10000));
        return map;
    }

    @Override // com.bytedance.bdp.bdpbase.manager.IBdpRuntimeProvider
    public List<BdpServiceInfo> getServiceList() {
        ArrayList arrayList = new ArrayList();
        BdpServiceInfo bdpServiceInfo = new BdpServiceInfo(ICJDemoRouter.class);
        bdpServiceInfo.setDesc("标准支付API");
        arrayList.add(bdpServiceInfo);
        BdpServiceInfo bdpServiceInfo2 = new BdpServiceInfo(BdpAwemeService.class);
        bdpServiceInfo2.setDesc("抖音特有相关服务，如判断用户是否已关注抖音号，打开抖音个人主页，加入群聊，是否支持授权等");
        arrayList.add(bdpServiceInfo2);
        BdpServiceInfo bdpServiceInfo3 = new BdpServiceInfo(BdpGameCollectService.class);
        bdpServiceInfo3.setDesc("获取收藏自定义文案和处理收藏结果");
        arrayList.add(bdpServiceInfo3);
        BdpServiceInfo bdpServiceInfo4 = new BdpServiceInfo(BdpFacialVerifyService.class);
        bdpServiceInfo4.setDesc("依赖宿主侧的ailab活体人脸检测");
        arrayList.add(bdpServiceInfo4);
        BdpServiceInfo bdpServiceInfo5 = new BdpServiceInfo(BdpGameAccountService.class);
        bdpServiceInfo5.setDesc("这是一个宿主账户相关接口，包含登录、账户信息、手机号绑定等接口");
        arrayList.add(bdpServiceInfo5);
        BdpServiceInfo bdpServiceInfo6 = new BdpServiceInfo(BdpGameVideoService.class);
        bdpServiceInfo6.setDesc("提供依赖宿主的VESDK音视频编辑器用于视频特效处理，音视频轨合成，查询是否支持某个功能");
        arrayList.add(bdpServiceInfo6);
        BdpServiceInfo bdpServiceInfo7 = new BdpServiceInfo(IMglHostAppService.class);
        bdpServiceInfo7.setDesc("获取宿主应用信息，宿主Application对象，小游戏插件包名，基础配置");
        arrayList.add(bdpServiceInfo7);
        BdpServiceInfo bdpServiceInfo8 = new BdpServiceInfo(BdpImGroupService.class);
        bdpServiceInfo8.setDesc("no desc info");
        arrayList.add(bdpServiceInfo8);
        BdpServiceInfo bdpServiceInfo9 = new BdpServiceInfo(BdpAppImageUploadService.class);
        bdpServiceInfo9.setDesc("图片上传服务接口");
        arrayList.add(bdpServiceInfo9);
        BdpServiceInfo bdpServiceInfo10 = new BdpServiceInfo(BdpGameLivePlayerService.class);
        bdpServiceInfo10.setDesc("直播相关服务，包括dns优选、直播组件实例、是否支持native直播播放器");
        arrayList.add(bdpServiceInfo10);
        BdpServiceInfo bdpServiceInfo11 = new BdpServiceInfo(BdpHostMapNativeService.class);
        bdpServiceInfo11.setDesc("地图位置能力的service");
        arrayList.add(bdpServiceInfo11);
        BdpServiceInfo bdpServiceInfo12 = new BdpServiceInfo(BdpMapService.class);
        bdpServiceInfo12.setDesc("暴露给业务方使用的地理位置服务，包括地图服务和定位服务");
        arrayList.add(bdpServiceInfo12);
        BdpServiceInfo bdpServiceInfo13 = new BdpServiceInfo(LocatorService.class);
        bdpServiceInfo13.setDesc("获取定位服务类");
        arrayList.add(bdpServiceInfo13);
        BdpServiceInfo bdpServiceInfo14 = new BdpServiceInfo(BdpGamePayService.class);
        bdpServiceInfo14.setDesc("支付服务，支付宝支付");
        arrayList.add(bdpServiceInfo14);
        BdpServiceInfo bdpServiceInfo15 = new BdpServiceInfo(IGamePrefetchService.class);
        bdpServiceInfo15.setDesc("小游戏预请求能力");
        arrayList.add(bdpServiceInfo15);
        BdpServiceInfo bdpServiceInfo16 = new BdpServiceInfo(IGetAbConfigService.class);
        bdpServiceInfo16.setDesc("获取ab开关");
        arrayList.add(bdpServiceInfo16);
        BdpServiceInfo bdpServiceInfo17 = new BdpServiceInfo(IHostDowngradingOptService.class);
        bdpServiceInfo17.setDesc("进入小游戏宿主降级优化");
        arrayList.add(bdpServiceInfo17);
        BdpServiceInfo bdpServiceInfo18 = new BdpServiceInfo(IHostPreloadMiniAppService.class);
        bdpServiceInfo18.setDesc("宿主预加载小程序&小游戏等能力");
        arrayList.add(bdpServiceInfo18);
        BdpServiceInfo bdpServiceInfo19 = new BdpServiceInfo(IOpenMainService.class);
        bdpServiceInfo19.setDesc("拉起MainActivity");
        arrayList.add(bdpServiceInfo19);
        BdpServiceInfo bdpServiceInfo20 = new BdpServiceInfo(IPreloadGameService.class);
        bdpServiceInfo20.setDesc("创建小游戏进程，准备小游戏jsc环境");
        arrayList.add(bdpServiceInfo20);
        BdpServiceInfo bdpServiceInfo21 = new BdpServiceInfo(BdpRouterService.class);
        bdpServiceInfo21.setDesc("这是一个打开宿主相关页面的接口合集");
        arrayList.add(bdpServiceInfo21);
        BdpServiceInfo bdpServiceInfo22 = new BdpServiceInfo(IMglRtcService.class);
        bdpServiceInfo22.setDesc("提供依赖宿主RTC SDK能力，包括创建RTC引擎、加入房间、操作音视频等功能");
        arrayList.add(bdpServiceInfo22);
        BdpServiceInfo bdpServiceInfo23 = new BdpServiceInfo(BdpShareService.class);
        bdpServiceInfo23.setDesc("这是使用宿主相关分享能力接口合集");
        arrayList.add(bdpServiceInfo23);
        BdpServiceInfo bdpServiceInfo24 = new BdpServiceInfo(BdpShortcutService.class);
        bdpServiceInfo24.setDesc("UG侧提供的桌面快捷方式相关能力");
        arrayList.add(bdpServiceInfo24);
        BdpServiceInfo bdpServiceInfo25 = new BdpServiceInfo(BdpStarkMergeService.class);
        bdpServiceInfo25.setDesc("sc专属");
        arrayList.add(bdpServiceInfo25);
        BdpServiceInfo bdpServiceInfo26 = new BdpServiceInfo(IGameTimelineService.class);
        bdpServiceInfo26.setDesc("获取GameTimeline相关值");
        arrayList.add(bdpServiceInfo26);
        BdpServiceInfo bdpServiceInfo27 = new BdpServiceInfo(BdpGameHostBaseUIService.class);
        bdpServiceInfo27.setDesc("提供的一些基本的UI相关的方法，方便直接使用，避免多次重复开发");
        arrayList.add(bdpServiceInfo27);
        BdpServiceInfo bdpServiceInfo28 = new BdpServiceInfo(IBdpHostMiniGameViewService.class);
        bdpServiceInfo28.setDesc("在主进程/小游戏/小程序进程中运行View模式小游戏；在minigame-code中实现");
        arrayList.add(bdpServiceInfo28);
        BdpServiceInfo bdpServiceInfo29 = new BdpServiceInfo(BdpMgModuleService.class);
        bdpServiceInfo29.setDesc("用于模块注入分层分宿主实现");
        arrayList.add(bdpServiceInfo29);
        BdpServiceInfo bdpServiceInfo30 = new BdpServiceInfo(IMiniGameModuleService.class);
        bdpServiceInfo30.setDesc("no desc info");
        arrayList.add(bdpServiceInfo30);
        BdpServiceInfo bdpServiceInfo31 = new BdpServiceInfo(IModuleService.class);
        bdpServiceInfo31.setDesc("用于模块注入分层分宿主实现");
        arrayList.add(bdpServiceInfo31);
        BdpServiceInfo bdpServiceInfo32 = new BdpServiceInfo(BdpLiveService.class);
        bdpServiceInfo32.setDesc("提供直播麦克风/相机控制逻辑");
        arrayList.add(bdpServiceInfo32);
        BdpServiceInfo bdpServiceInfo33 = new BdpServiceInfo(BdpAnnieContainerService.class);
        bdpServiceInfo33.setDesc("no desc info");
        arrayList.add(bdpServiceInfo33);
        BdpServiceInfo bdpServiceInfo34 = new BdpServiceInfo(BdpDownloaderService.class);
        bdpServiceInfo34.setDesc("no desc info");
        arrayList.add(bdpServiceInfo34);
        BdpServiceInfo bdpServiceInfo35 = new BdpServiceInfo(BdpMiniAppModuleService.class);
        bdpServiceInfo35.setDesc("用于注入小程序 EE、SE 模块差异的 BdpService，不对外提供使用，仅支持 SE、EE 模块注入实现");
        arrayList.add(bdpServiceInfo35);
        BdpServiceInfo bdpServiceInfo36 = new BdpServiceInfo(BdpMiniAppService.class);
        bdpServiceInfo36.setDesc("主要用于宿主扩展配置");
        arrayList.add(bdpServiceInfo36);
        BdpServiceInfo bdpServiceInfo37 = new BdpServiceInfo(BdpAnchorService.class);
        bdpServiceInfo37.setDesc("短视频中添加小程序分享链接作为锚点，目前抖音在用");
        arrayList.add(bdpServiceInfo37);
        BdpServiceInfo bdpServiceInfo38 = new BdpServiceInfo(BdpAssetsService.class);
        bdpServiceInfo38.setDesc("小程序SDK访问assets文件，目前抖音在使用，抖音上面小程序SDK代码在宿主，一些js文件在小程序插件");
        arrayList.add(bdpServiceInfo38);
        BdpServiceInfo bdpServiceInfo39 = new BdpServiceInfo(BdpBottomBarService.class);
        bdpServiceInfo39.setDesc("由头条feed流进入的小程序（仅小程序）可以显示小程序底bar，用户可以评论小程序展示的内容，目前仅头条支持");
        arrayList.add(bdpServiceInfo39);
        BdpServiceInfo bdpServiceInfo40 = new BdpServiceInfo(BdpMiniAppLiveCastService.class);
        bdpServiceInfo40.setDesc("直播投屏相关功能供宿主使用");
        arrayList.add(bdpServiceInfo40);
        BdpServiceInfo bdpServiceInfo41 = new BdpServiceInfo(BdpSonicInitService.class);
        bdpServiceInfo41.setDesc("在不同宿主上差异化注册Sonic能力，注意注册顺序https://bytedance.feishu.cn/docs/doccnCLsD20xnYMxLR9ok0PuSfc#");
        arrayList.add(bdpServiceInfo41);
        BdpServiceInfo bdpServiceInfo42 = new BdpServiceInfo(IRegulusApiService.class);
        bdpServiceInfo42.setDesc("no desc info");
        arrayList.add(bdpServiceInfo42);
        BdpServiceInfo bdpServiceInfo43 = new BdpServiceInfo(SecurityCheckService.class);
        bdpServiceInfo43.setDesc("no desc info");
        arrayList.add(bdpServiceInfo43);
        BdpServiceInfo bdpServiceInfo44 = new BdpServiceInfo(SensitiveService.class);
        bdpServiceInfo44.setDesc("no desc info");
        arrayList.add(bdpServiceInfo44);
        BdpServiceInfo bdpServiceInfo45 = new BdpServiceInfo(FeatureCenterService.class);
        bdpServiceInfo45.setDesc("no desc info");
        arrayList.add(bdpServiceInfo45);
        BdpServiceInfo bdpServiceInfo46 = new BdpServiceInfo(IBdpUnityGamePkgManagerService.class);
        bdpServiceInfo46.setDesc("SC小游戏Bdp服务");
        arrayList.add(bdpServiceInfo46);
        BdpServiceInfo bdpServiceInfo47 = new BdpServiceInfo(BdpLiveMountService.class);
        bdpServiceInfo47.setDesc("提供直播挂载的能力");
        arrayList.add(bdpServiceInfo47);
        BdpServiceInfo bdpServiceInfo48 = new BdpServiceInfo(BdpVideoProcessService.class);
        bdpServiceInfo48.setDesc("提供视频发布/挂载的能力");
        arrayList.add(bdpServiceInfo48);
        BdpServiceInfo bdpServiceInfo49 = new BdpServiceInfo(BdpTTWebSupportService.class);
        bdpServiceInfo49.setDesc("no desc info");
        arrayList.add(bdpServiceInfo49);
        BdpServiceInfo bdpServiceInfo50 = new BdpServiceInfo(BdpOneCardService.class);
        bdpServiceInfo50.setDesc("no desc info");
        arrayList.add(bdpServiceInfo50);
        BdpServiceInfo bdpServiceInfo51 = new BdpServiceInfo(BdpOneCardHostService.class);
        bdpServiceInfo51.setDesc("no desc info");
        arrayList.add(bdpServiceInfo51);
        BdpServiceInfo bdpServiceInfo52 = new BdpServiceInfo(OneCardViewService.class);
        bdpServiceInfo52.setDesc("");
        arrayList.add(bdpServiceInfo52);
        BdpServiceInfo bdpServiceInfo53 = new BdpServiceInfo(BdpOpenApiUrlService.class);
        bdpServiceInfo53.setDesc("内部能力依赖的域名或url");
        arrayList.add(bdpServiceInfo53);
        BdpServiceInfo bdpServiceInfo54 = new BdpServiceInfo(BdpAbTestService.class);
        bdpServiceInfo54.setDesc("BDP层级的AB实验开关接口定义");
        arrayList.add(bdpServiceInfo54);
        BdpServiceInfo bdpServiceInfo55 = new BdpServiceInfo(BdpPoolService.class);
        bdpServiceInfo55.setDesc("管理各个任务的执行和调度");
        arrayList.add(bdpServiceInfo55);
        BdpServiceInfo bdpServiceInfo56 = new BdpServiceInfo(BdpAppInfoService.class);
        bdpServiceInfo56.setDesc("暴露给上层业务的获取DID的接口,会处理一些跨进程获取信息的情况。");
        arrayList.add(bdpServiceInfo56);
        BdpServiceInfo bdpServiceInfo57 = new BdpServiceInfo(BdpIpcService.class);
        bdpServiceInfo57.setDesc("提供进程间通信的基础能力的服务");
        arrayList.add(bdpServiceInfo57);
        BdpServiceInfo bdpServiceInfo58 = new BdpServiceInfo(BdpAppLogService.class);
        bdpServiceInfo58.setDesc("打印日志接口。");
        arrayList.add(bdpServiceInfo58);
        BdpServiceInfo bdpServiceInfo59 = new BdpServiceInfo(BdpAppNetService.class);
        bdpServiceInfo59.setDesc("发送网络请求，业务方应该使用此类发送网络请求。");
        arrayList.add(bdpServiceInfo59);
        BdpServiceInfo bdpServiceInfo60 = new BdpServiceInfo(BdpAppKVService.class);
        bdpServiceInfo60.setDesc("暴露给业务方使用的KV存储接口。");
        arrayList.add(bdpServiceInfo60);
        BdpServiceInfo bdpServiceInfo61 = new BdpServiceInfo(BdpBreakingChangeService.class);
        bdpServiceInfo61.setDesc("no desc info");
        arrayList.add(bdpServiceInfo61);
        BdpServiceInfo bdpServiceInfo62 = new BdpServiceInfo(BdpAppHistoryService.class);
        bdpServiceInfo62.setDesc("获取最近使用的小程序信息");
        arrayList.add(bdpServiceInfo62);
        BdpServiceInfo bdpServiceInfo63 = new BdpServiceInfo(BdpMediaService.class);
        bdpServiceInfo63.setDesc("提供背景音控制逻辑");
        arrayList.add(bdpServiceInfo63);
        BdpServiceInfo bdpServiceInfo64 = new BdpServiceInfo(BdpDownloadService.class);
        bdpServiceInfo64.setDesc("下载应用相关接口，目前游戏站、微端和拉端等业务在使用");
        arrayList.add(bdpServiceInfo64);
        BdpServiceInfo bdpServiceInfo65 = new BdpServiceInfo(BdpApiPermissionService.class);
        bdpServiceInfo65.setDesc("no desc info");
        arrayList.add(bdpServiceInfo65);
        BdpServiceInfo bdpServiceInfo66 = new BdpServiceInfo(BdpAppSettingsService.class);
        bdpServiceInfo66.setDesc("BDP appbase层的settings接口");
        arrayList.add(bdpServiceInfo66);
        BdpServiceInfo bdpServiceInfo67 = new BdpServiceInfo(IBdpSettingService.class);
        bdpServiceInfo67.setDesc("在bdp包中获取settings的接口，有需求新增方法即可。");
        arrayList.add(bdpServiceInfo67);
        BdpServiceInfo bdpServiceInfo68 = new BdpServiceInfo(BdpAppStrategyService.class);
        bdpServiceInfo68.setDesc("bdp-appbase层的端智能服务接口");
        arrayList.add(bdpServiceInfo68);
        BdpServiceInfo bdpServiceInfo69 = new BdpServiceInfo(BdpAppContextService.class);
        bdpServiceInfo69.setDesc("获取AppContext");
        arrayList.add(bdpServiceInfo69);
        BdpServiceInfo bdpServiceInfo70 = new BdpServiceInfo(BdpBaseHostSettingsService.class);
        bdpServiceInfo70.setDesc("用于在bdp-base模块取到宿主侧Settings");
        arrayList.add(bdpServiceInfo70);
        BdpServiceInfo bdpServiceInfo71 = new BdpServiceInfo(BdpLocalSettingsService.class);
        bdpServiceInfo71.setDesc("获取设置中的开关，通过SP实现");
        arrayList.add(bdpServiceInfo71);
        BdpServiceInfo bdpServiceInfo72 = new BdpServiceInfo(BdpPluginAdapterService.class);
        bdpServiceInfo72.setDesc("no desc info");
        arrayList.add(bdpServiceInfo72);
        BdpServiceInfo bdpServiceInfo73 = new BdpServiceInfo(BdpPluginService.class);
        bdpServiceInfo73.setDesc("对MIRA插件的常用操作进行封装");
        arrayList.add(bdpServiceInfo73);
        BdpServiceInfo bdpServiceInfo74 = new BdpServiceInfo(BdpHostAppInfoService.class);
        bdpServiceInfo74.setDesc("no desc info");
        arrayList.add(bdpServiceInfo74);
        BdpServiceInfo bdpServiceInfo75 = new BdpServiceInfo(BdpGlobalInitializerService.class);
        bdpServiceInfo75.setDesc("提供全局初始化方法");
        arrayList.add(bdpServiceInfo75);
        BdpServiceInfo bdpServiceInfo76 = new BdpServiceInfo(BdpBaseGameService.class);
        bdpServiceInfo76.setDesc("互动容器游戏判断服务");
        arrayList.add(bdpServiceInfo76);
        BdpServiceInfo bdpServiceInfo77 = new BdpServiceInfo(BdpSchemaEncodeService.class);
        bdpServiceInfo77.setDesc("no desc info");
        arrayList.add(bdpServiceInfo77);
        BdpServiceInfo bdpServiceInfo78 = new BdpServiceInfo(BdpAndroidComponentService.class);
        bdpServiceInfo78.setDesc("Android 四大组件相关 Service, 特定机型问题，可以通过调用宿主的方案来修复止损，比如 startActivity, registerReceiver 异常之类的情况");
        arrayList.add(bdpServiceInfo78);
        BdpServiceInfo bdpServiceInfo79 = new BdpServiceInfo(BdpLynxConfigService.class);
        bdpServiceInfo79.setDesc("获取纯lynx小程序config的service");
        arrayList.add(bdpServiceInfo79);
        BdpServiceInfo bdpServiceInfo80 = new BdpServiceInfo(BdpAutoTestService.class);
        bdpServiceInfo80.setDesc("BDP 自动化测试");
        arrayList.add(bdpServiceInfo80);
        BdpServiceInfo bdpServiceInfo81 = new BdpServiceInfo(BdpCloudSyncService.class);
        bdpServiceInfo81.setDesc("获取云控请求/推送结果");
        arrayList.add(bdpServiceInfo81);
        BdpServiceInfo bdpServiceInfo82 = new BdpServiceInfo(BdpDownloadFileService.class);
        bdpServiceInfo82.setDesc("提供下载文件能力");
        arrayList.add(bdpServiceInfo82);
        BdpServiceInfo bdpServiceInfo83 = new BdpServiceInfo(BdpEventService.class);
        bdpServiceInfo83.setDesc("通过宿主的埋点能力进行埋点");
        arrayList.add(bdpServiceInfo83);
        BdpServiceInfo bdpServiceInfo84 = new BdpServiceInfo(BdpPageTimelineService.class);
        bdpServiceInfo84.setDesc("启动链路主进程埋点事件");
        arrayList.add(bdpServiceInfo84);
        BdpServiceInfo bdpServiceInfo85 = new BdpServiceInfo(BdpTrackerObserverService.class);
        bdpServiceInfo85.setDesc("提供给宿主开启埋点监测的能力");
        arrayList.add(bdpServiceInfo85);
        BdpServiceInfo bdpServiceInfo86 = new BdpServiceInfo(BdpI18nService.class);
        bdpServiceInfo86.setDesc("国际化相关的服务");
        arrayList.add(bdpServiceInfo86);
        BdpServiceInfo bdpServiceInfo87 = new BdpServiceInfo(BdpKeyboardHeightProviderService.class);
        bdpServiceInfo87.setDesc("供给bdp相关模块获取KeyboardHeightProvider");
        arrayList.add(bdpServiceInfo87);
        BdpServiceInfo bdpServiceInfo88 = new BdpServiceInfo(AppCommonService.class);
        bdpServiceInfo88.setDesc("获取小程序运行时全局信息");
        arrayList.add(bdpServiceInfo88);
        BdpServiceInfo bdpServiceInfo89 = new BdpServiceInfo(BdpLogService.class);
        bdpServiceInfo89.setDesc("日志输出和上报服务");
        arrayList.add(bdpServiceInfo89);
        BdpServiceInfo bdpServiceInfo90 = new BdpServiceInfo(BdpLocateService.class);
        bdpServiceInfo90.setDesc("暴露给业务方使用的定位服务");
        arrayList.add(bdpServiceInfo90);
        BdpServiceInfo bdpServiceInfo91 = new BdpServiceInfo(com.bytedance.bdp.serviceapi.defaults.map.BdpMapService.class);
        bdpServiceInfo91.setDesc("暴露给业务方使用的地图服务");
        arrayList.add(bdpServiceInfo91);
        BdpServiceInfo bdpServiceInfo92 = new BdpServiceInfo(BdpEnsureService.class);
        bdpServiceInfo92.setDesc("自定义错误相关，https://site.bytedance.net/docs/115/150/14119/");
        arrayList.add(bdpServiceInfo92);
        BdpServiceInfo bdpServiceInfo93 = new BdpServiceInfo(BdpHybridMonitorService.class);
        bdpServiceInfo93.setDesc("针对依赖BDP的第三方SDK的兼容");
        arrayList.add(bdpServiceInfo93);
        BdpServiceInfo bdpServiceInfo94 = new BdpServiceInfo(BdpMonitorService.class);
        bdpServiceInfo94.setDesc("监控服务,字节内部宿主一般对接端监控");
        arrayList.add(bdpServiceInfo94);
        BdpServiceInfo bdpServiceInfo95 = new BdpServiceInfo(BdpNpthService.class);
        bdpServiceInfo95.setDesc("异常监控库NPTH相关，https://site.bytedance.net/docs/115/150/2412/");
        arrayList.add(bdpServiceInfo95);
        BdpServiceInfo bdpServiceInfo96 = new BdpServiceInfo(BdpNetworkService.class);
        bdpServiceInfo96.setDesc("BDP 底层网络请求接口，不建议上层业务使用。");
        arrayList.add(bdpServiceInfo96);
        BdpServiceInfo bdpServiceInfo97 = new BdpServiceInfo(MiniAppPageService.class);
        bdpServiceInfo97.setDesc("小程序页面内容服务类，页面url,page等信息");
        arrayList.add(bdpServiceInfo97);
        BdpServiceInfo bdpServiceInfo98 = new BdpServiceInfo(BdpPermissionService.class);
        bdpServiceInfo98.setDesc("权限状态判断和权限申请");
        arrayList.add(bdpServiceInfo98);
        BdpServiceInfo bdpServiceInfo99 = new BdpServiceInfo(BdpPlatformService.class);
        bdpServiceInfo99.setDesc("BDP开启/预加载上层应用的相关方法，例如通过schema打开小程序，例如监听生命周期的变化等");
        arrayList.add(bdpServiceInfo99);
        BdpServiceInfo bdpServiceInfo100 = new BdpServiceInfo(AMglInvCallerService.class);
        bdpServiceInfo100.setDesc("仅用于小游戏内模块间通信，外部无需感知");
        arrayList.add(bdpServiceInfo100);
        BdpServiceInfo bdpServiceInfo101 = new BdpServiceInfo(BdpSnapshotService.class);
        bdpServiceInfo101.setDesc("页面和view截图");
        arrayList.add(bdpServiceInfo101);
        BdpServiceInfo bdpServiceInfo102 = new BdpServiceInfo(BdpKVStorageService.class);
        bdpServiceInfo102.setDesc("宿主KV存储能力，字节内部一般接KEVA");
        arrayList.add(bdpServiceInfo102);
        BdpServiceInfo bdpServiceInfo103 = new BdpServiceInfo(BdpThreadService.class);
        bdpServiceInfo103.setDesc("这是由宿主实现的执行任务的线程池，线程池执行的Runnable任务不可以被拒绝。");
        arrayList.add(bdpServiceInfo103);
        BdpServiceInfo bdpServiceInfo104 = new BdpServiceInfo(BdpTimelineService.class);
        bdpServiceInfo104.setDesc("BizPathTimeline");
        arrayList.add(bdpServiceInfo104);
        BdpServiceInfo bdpServiceInfo105 = new BdpServiceInfo(BdpHostBaseUIService.class);
        bdpServiceInfo105.setDesc("提供的一些基本的UI相关的方法，方便直接使用，避免多次重复开发");
        arrayList.add(bdpServiceInfo105);
        BdpServiceInfo bdpServiceInfo106 = new BdpServiceInfo(BdpHostFlavorUIService.class);
        bdpServiceInfo106.setDesc("提供的一些创建宿主特色的UI视图的方法，方便直接使用，避免多次重复开发");
        arrayList.add(bdpServiceInfo106);
        BdpServiceInfo bdpServiceInfo107 = new BdpServiceInfo(BdpBackupPageService.class);
        bdpServiceInfo107.setDesc("开发者跑路风险管控方案兜底页");
        arrayList.add(bdpServiceInfo107);
        BdpServiceInfo bdpServiceInfo108 = new BdpServiceInfo(BdpAccountService.class);
        bdpServiceInfo108.setDesc("这是一个宿主账户相关接口，包含登录、账户信息、手机号绑定等接口");
        arrayList.add(bdpServiceInfo108);
        BdpServiceInfo bdpServiceInfo109 = new BdpServiceInfo(BdpHostTopActivityService.class);
        bdpServiceInfo109.setDesc("这是一个获取宿主栈顶页面Activity的接口");
        arrayList.add(bdpServiceInfo109);
        BdpServiceInfo bdpServiceInfo110 = new BdpServiceInfo(BdpAdService.class);
        bdpServiceInfo110.setDesc("Lynx小程序依赖的下载、打开落地页和第三方检测能力");
        arrayList.add(bdpServiceInfo110);
        BdpServiceInfo bdpServiceInfo111 = new BdpServiceInfo(com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.class);
        bdpServiceInfo111.setDesc("抖音特有相关服务，如判断用户是否已关注抖音号，打开抖音个人主页，加入群聊，是否支持授权等");
        arrayList.add(bdpServiceInfo111);
        BdpServiceInfo bdpServiceInfo112 = new BdpServiceInfo(BdpLynxModalService.class);
        bdpServiceInfo112.setDesc("抖音lynx modal相关服务，拉起lynx自建收银台等");
        arrayList.add(bdpServiceInfo112);
        BdpServiceInfo bdpServiceInfo113 = new BdpServiceInfo(BdpBpeaAppJumpService.class);
        bdpServiceInfo113.setDesc("需要接入BPEA的方法可见: https://bytedance.feishu.cn/docx/PxvYd6exioJEdYxE2ZEcMS8On4c自测证书降级: https://bytedance.feishu.cn/wiki/wikcnTUZhZiNyOG7JK8svoSXIGdBPEA平台手册: https://bytedance.feishu.cn/wiki/wikcnAqEw32HinOGE0kRfCtEGBh#若有未封装方法可自行封装");
        arrayList.add(bdpServiceInfo113);
        BdpServiceInfo bdpServiceInfo114 = new BdpServiceInfo(BdpBpeaAudioService.class);
        bdpServiceInfo114.setDesc("需要接入BPEA的方法可见: https://bytedance.feishu.cn/wiki/wikcn6WSpMTdbD5VXqJlYfF2IFf?wiki=自测证书降级: https://bytedance.feishu.cn/wiki/wikcnTUZhZiNyOG7JK8svoSXIGdBPEA平台手册: https://bytedance.feishu.cn/wiki/wikcnAqEw32HinOGE0kRfCtEGBh#若有未封装方法可自行封装");
        arrayList.add(bdpServiceInfo114);
        BdpServiceInfo bdpServiceInfo115 = new BdpServiceInfo(BdpBpeaCameraService.class);
        bdpServiceInfo115.setDesc("需要接入BPEA的方法可见: https://bytedance.feishu.cn/wiki/wikcnPdw9VmmizgpD5aBSi5vVSb?wiki=自测证书降级: https://bytedance.feishu.cn/wiki/wikcnTUZhZiNyOG7JK8svoSXIGdBPEA平台手册: https://bytedance.feishu.cn/wiki/wikcnAqEw32HinOGE0kRfCtEGBh#若有未封装方法可自行封装");
        arrayList.add(bdpServiceInfo115);
        BdpServiceInfo bdpServiceInfo116 = new BdpServiceInfo(BdpBpeaClipboardService.class);
        bdpServiceInfo116.setDesc("需要接入BPEA的方法可见: https://bytedance.feishu.cn/wiki/wikcn3icopMFuBuM5eeISrK6mFc?wiki=自测证书降级: https://bytedance.feishu.cn/wiki/wikcnTUZhZiNyOG7JK8svoSXIGdBPEA平台手册: https://bytedance.feishu.cn/wiki/wikcnAqEw32HinOGE0kRfCtEGBh#若有未封装方法可自行封装");
        arrayList.add(bdpServiceInfo116);
        BdpServiceInfo bdpServiceInfo117 = new BdpServiceInfo(BdpBpeaContentProviderService.class);
        bdpServiceInfo117.setDesc("需要接入BPEA的方法可见: https://bytedance.feishu.cn/wiki/wikcn58jam0CEs6XQ8aA1Em2TDc自测证书降级: https://bytedance.feishu.cn/wiki/wikcnTUZhZiNyOG7JK8svoSXIGdBPEA平台手册: https://bytedance.feishu.cn/wiki/wikcnAqEw32HinOGE0kRfCtEGBh#若有未封装方法可自行封装");
        arrayList.add(bdpServiceInfo117);
        BdpServiceInfo bdpServiceInfo118 = new BdpServiceInfo(BdpBpeaDeviceInfoService.class);
        bdpServiceInfo118.setDesc("需要接入BPEA的方法可见: https://bytedance.feishu.cn/wiki/wikcna4CfrqDg1bH4bCiqaU4oQQ?wiki=自测证书降级: https://bytedance.feishu.cn/wiki/wikcnTUZhZiNyOG7JK8svoSXIGdBPEA平台手册: https://bytedance.feishu.cn/wiki/wikcnAqEw32HinOGE0kRfCtEGBh#若有未封装方法可自行封装");
        arrayList.add(bdpServiceInfo118);
        BdpServiceInfo bdpServiceInfo119 = new BdpServiceInfo(BdpBpeaPermissionService.class);
        bdpServiceInfo119.setDesc("需要接入BPEA的方法可见: https://bytedance.feishu.cn/wiki/wikcnAqDt8tqj1Yxnu3NRVcMTCe?wiki=自测证书降级: https://bytedance.feishu.cn/wiki/wikcnTUZhZiNyOG7JK8svoSXIGdBPEA平台手册: https://bytedance.feishu.cn/wiki/wikcnAqEw32HinOGE0kRfCtEGBh#若有未封装方法可自行封装");
        arrayList.add(bdpServiceInfo119);
        BdpServiceInfo bdpServiceInfo120 = new BdpServiceInfo(BdpBpeaService.class);
        bdpServiceInfo120.setDesc("需要接入BPEA的权限可见:https://bytedance.feishu.cn/wiki/wikcnjmK6Vs3rdlC4SfJbrsr6wd自测证书降级: https://bytedance.feishu.cn/wiki/wikcnTUZhZiNyOG7JK8svoSXIGdBPEA平台手册: https://bytedance.feishu.cn/wiki/wikcnAqEw32HinOGE0kRfCtEGBh#证书申请平台: https://dpt.bytedance.net/timon/sensitive-behavior/api-cert?appId=1128&platform=2若有未封装方法可自行封装");
        arrayList.add(bdpServiceInfo120);
        BdpServiceInfo bdpServiceInfo121 = new BdpServiceInfo(BdpBusinessMethodService.class);
        bdpServiceInfo121.setDesc("宿主业务方法通用接口，用于宿主侧业务注册实现方法，供基础库调用，配合 JSAPI - tt.callBusinessMethod 使用");
        arrayList.add(bdpServiceInfo121);
        BdpServiceInfo bdpServiceInfo122 = new BdpServiceInfo(BdpMiniAppCardService.class);
        bdpServiceInfo122.setDesc("小程序卡片能力接口（例如直播间悬浮挂件），包括获取卡片实例，通知卡片，由于宿主的其他组件只能引用 bdp-service-api 层，主进程的卡片管理会放在这个 service 的实现类中");
        arrayList.add(bdpServiceInfo122);
        BdpServiceInfo bdpServiceInfo123 = new BdpServiceInfo(BdpCollectService.class);
        bdpServiceInfo123.setDesc("获取收藏自定义文案和处理收藏结果");
        arrayList.add(bdpServiceInfo123);
        BdpServiceInfo bdpServiceInfo124 = new BdpServiceInfo(BdpCpuSetService.class);
        bdpServiceInfo124.setDesc("存放所有需要宿主实现的 CPU 调度能力");
        arrayList.add(bdpServiceInfo124);
        BdpServiceInfo bdpServiceInfo125 = new BdpServiceInfo(BdpDevelopModeService.class);
        bdpServiceInfo125.setDesc("");
        arrayList.add(bdpServiceInfo125);
        BdpServiceInfo bdpServiceInfo126 = new BdpServiceInfo(BdpDeviceService.class);
        bdpServiceInfo126.setDesc("设备监听音频等方法，");
        arrayList.add(bdpServiceInfo126);
        BdpServiceInfo bdpServiceInfo127 = new BdpServiceInfo(BdpDevToolService.class);
        bdpServiceInfo127.setDesc("提供宿主侧接入的一些调试工具能力");
        arrayList.add(bdpServiceInfo127);
        BdpServiceInfo bdpServiceInfo128 = new BdpServiceInfo(BdpLocalTestDevToolService.class);
        bdpServiceInfo128.setDesc("仅宿主local_test下才有实现");
        arrayList.add(bdpServiceInfo128);
        BdpServiceInfo bdpServiceInfo129 = new BdpServiceInfo(BdpDynamicContainerService.class);
        bdpServiceInfo129.setDesc("no desc info");
        arrayList.add(bdpServiceInfo129);
        BdpServiceInfo bdpServiceInfo130 = new BdpServiceInfo(com.bytedance.bdp.serviceapi.hostimpl.facialverify.BdpFacialVerifyService.class);
        bdpServiceInfo130.setDesc("依赖宿主侧的ailab活体人脸检测");
        arrayList.add(bdpServiceInfo130);
        BdpServiceInfo bdpServiceInfo131 = new BdpServiceInfo(IBdpScreenshotFeedbackService.class);
        bdpServiceInfo131.setDesc("调起上传审批凭证页面服务");
        arrayList.add(bdpServiceInfo131);
        BdpServiceInfo bdpServiceInfo132 = new BdpServiceInfo(BdpDocumentService.class);
        bdpServiceInfo132.setDesc("文件相关的服务");
        arrayList.add(bdpServiceInfo132);
        BdpServiceInfo bdpServiceInfo133 = new BdpServiceInfo(BdpHostMethodService.class);
        bdpServiceInfo133.setDesc("监听宿主事件和调用宿主方法");
        arrayList.add(bdpServiceInfo133);
        BdpServiceInfo bdpServiceInfo134 = new BdpServiceInfo(BdpAuthPrivateMsgService.class);
        bdpServiceInfo134.setDesc("主动私信授权能力");
        arrayList.add(bdpServiceInfo134);
        BdpServiceInfo bdpServiceInfo135 = new BdpServiceInfo(BdpQRDecodeService.class);
        bdpServiceInfo135.setDesc("提供依赖宿主的VESDK用于图片二维码解码");
        arrayList.add(bdpServiceInfo135);
        BdpServiceInfo bdpServiceInfo136 = new BdpServiceInfo(BdpContextService.class);
        bdpServiceInfo136.setDesc("这是一个获取宿主Application 级别实例上下文接口");
        arrayList.add(bdpServiceInfo136);
        BdpServiceInfo bdpServiceInfo137 = new BdpServiceInfo(BdpInfoService.class);
        bdpServiceInfo137.setDesc("从此服务可以获取基础宿主信息");
        arrayList.add(bdpServiceInfo137);
        BdpServiceInfo bdpServiceInfo138 = new BdpServiceInfo(BdpVersionInfoService.class);
        bdpServiceInfo138.setDesc("提供小程序版本信息");
        arrayList.add(bdpServiceInfo138);
        BdpServiceInfo bdpServiceInfo139 = new BdpServiceInfo(BdpLargeModeService.class);
        bdpServiceInfo139.setDesc("宿主大字模式配置");
        arrayList.add(bdpServiceInfo139);
        BdpServiceInfo bdpServiceInfo140 = new BdpServiceInfo(BdpLivePlayerService.class);
        bdpServiceInfo140.setDesc("直播相关服务，包括dns优选、直播组件实例、是否支持native直播播放器");
        arrayList.add(bdpServiceInfo140);
        BdpServiceInfo bdpServiceInfo141 = new BdpServiceInfo(BdpLoaderService.class);
        bdpServiceInfo141.setDesc("通过宿主加载指定的so包");
        arrayList.add(bdpServiceInfo141);
        BdpServiceInfo bdpServiceInfo142 = new BdpServiceInfo(BdpHostLocationService.class);
        bdpServiceInfo142.setDesc("获取宿主位置信息");
        arrayList.add(bdpServiceInfo142);
        BdpServiceInfo bdpServiceInfo143 = new BdpServiceInfo(BdpHostMonitorService.class);
        bdpServiceInfo143.setDesc("调用宿主端监控的方法");
        arrayList.add(bdpServiceInfo143);
        BdpServiceInfo bdpServiceInfo144 = new BdpServiceInfo(BdpHostOatVerifyService.class);
        bdpServiceInfo144.setDesc("oat 文件校验接口，用于判断宿主是否需要校验 oat 文件，以及获取校验结果，目前仅抖音需要使用和实现，详细方案: https://bytedance.feishu.cn/docx/RTEsdW3s8omAedxLIzGcXxrxnAf");
        arrayList.add(bdpServiceInfo144);
        BdpServiceInfo bdpServiceInfo145 = new BdpServiceInfo(BdpPaasService.class);
        bdpServiceInfo145.setDesc("no desc info");
        arrayList.add(bdpServiceInfo145);
        BdpServiceInfo bdpServiceInfo146 = new BdpServiceInfo(BdpPayService.class);
        bdpServiceInfo146.setDesc("支付服务，支付宝支付");
        arrayList.add(bdpServiceInfo146);
        BdpServiceInfo bdpServiceInfo147 = new BdpServiceInfo(com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService.class);
        bdpServiceInfo147.setDesc("这是一个打开宿主相关页面的接口合集");
        arrayList.add(bdpServiceInfo147);
        BdpServiceInfo bdpServiceInfo148 = new BdpServiceInfo(BdpRtcService.class);
        bdpServiceInfo148.setDesc("no desc info");
        arrayList.add(bdpServiceInfo148);
        BdpServiceInfo bdpServiceInfo149 = new BdpServiceInfo(BdpSaasService.class);
        bdpServiceInfo149.setDesc("no desc info");
        arrayList.add(bdpServiceInfo149);
        BdpServiceInfo bdpServiceInfo150 = new BdpServiceInfo(BdpSceneService.class);
        bdpServiceInfo150.setDesc("根据schema带的launchFrom，转换成对应宿主的启动场景值");
        arrayList.add(bdpServiceInfo150);
        BdpServiceInfo bdpServiceInfo151 = new BdpServiceInfo(BdpHostSettingService.class);
        bdpServiceInfo151.setDesc("宿主侧Settings 云控配置服务，字节内部一般接Settings");
        arrayList.add(bdpServiceInfo151);
        BdpServiceInfo bdpServiceInfo152 = new BdpServiceInfo(BdpHostSyncService.class);
        bdpServiceInfo152.setDesc("BDP云控");
        arrayList.add(bdpServiceInfo152);
        BdpServiceInfo bdpServiceInfo153 = new BdpServiceInfo(com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService.class);
        bdpServiceInfo153.setDesc("这是使用宿主相关分享能力接口合集");
        arrayList.add(bdpServiceInfo153);
        BdpServiceInfo bdpServiceInfo154 = new BdpServiceInfo(com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService.class);
        bdpServiceInfo154.setDesc("UG侧提供的桌面快捷方式相关能力");
        arrayList.add(bdpServiceInfo154);
        BdpServiceInfo bdpServiceInfo155 = new BdpServiceInfo(BdpBrandService.class);
        bdpServiceInfo155.setDesc("社交品牌名替换服务");
        arrayList.add(bdpServiceInfo155);
        BdpServiceInfo bdpServiceInfo156 = new BdpServiceInfo(BdpUGRouteService.class);
        bdpServiceInfo156.setDesc("https://bytedance.larkoffice.com/wiki/MKnbweLTSim1LAkOWZMcDj4fnrg");
        arrayList.add(bdpServiceInfo156);
        BdpServiceInfo bdpServiceInfo157 = new BdpServiceInfo(BdpAnimationService.class);
        bdpServiceInfo157.setDesc("load After Effects animation");
        arrayList.add(bdpServiceInfo157);
        BdpServiceInfo bdpServiceInfo158 = new BdpServiceInfo(com.bytedance.bdp.serviceapi.hostimpl.ui.BdpHostMapNativeService.class);
        bdpServiceInfo158.setDesc("地图位置能力的service");
        arrayList.add(bdpServiceInfo158);
        BdpServiceInfo bdpServiceInfo159 = new BdpServiceInfo(BdpImageService.class);
        bdpServiceInfo159.setDesc("图片加载服务，用于加载图片，以及图片预览");
        arrayList.add(bdpServiceInfo159);
        BdpServiceInfo bdpServiceInfo160 = new BdpServiceInfo(BdpWindowAdapterABService.class);
        bdpServiceInfo160.setDesc("view尺寸变更监听服务");
        arrayList.add(bdpServiceInfo160);
        BdpServiceInfo bdpServiceInfo161 = new BdpServiceInfo(BdpWindowSizeUpdateService.class);
        bdpServiceInfo161.setDesc("view尺寸变更监听服务");
        arrayList.add(bdpServiceInfo161);
        BdpServiceInfo bdpServiceInfo162 = new BdpServiceInfo(BdpQrScanService.class);
        bdpServiceInfo162.setDesc("提供依赖宿主的VESDK PicScanner用于扫描条码");
        arrayList.add(bdpServiceInfo162);
        BdpServiceInfo bdpServiceInfo163 = new BdpServiceInfo(BdpVideoService.class);
        bdpServiceInfo163.setDesc("提供依赖宿主的VESDK音视频编辑器用于视频特效处理，音视频轨合成，查询是否支持某个功能");
        arrayList.add(bdpServiceInfo163);
        BdpServiceInfo bdpServiceInfo164 = new BdpServiceInfo(CJCcmApiService.class);
        bdpServiceInfo164.setDesc("no desc info");
        arrayList.add(bdpServiceInfo164);
        BdpServiceInfo bdpServiceInfo165 = new BdpServiceInfo(CJCcmHostApiService.class);
        bdpServiceInfo165.setDesc("no desc info");
        arrayList.add(bdpServiceInfo165);
        BdpServiceInfo bdpServiceInfo166 = new BdpServiceInfo(CJIAPService.class);
        bdpServiceInfo166.setDesc("no desc info");
        arrayList.add(bdpServiceInfo166);
        BdpServiceInfo bdpServiceInfo167 = new BdpServiceInfo(CJOuterPayApiService.class);
        bdpServiceInfo167.setDesc("这是一个获取宿主主要信息接口");
        arrayList.add(bdpServiceInfo167);
        BdpServiceInfo bdpServiceInfo168 = new BdpServiceInfo(CJOuterPayHostService.class);
        bdpServiceInfo168.setDesc("no desc info");
        arrayList.add(bdpServiceInfo168);
        BdpServiceInfo bdpServiceInfo169 = new BdpServiceInfo(CJCommonApiService.class);
        bdpServiceInfo169.setDesc("标准API");
        arrayList.add(bdpServiceInfo169);
        BdpServiceInfo bdpServiceInfo170 = new BdpServiceInfo(CJPayApiService.class);
        bdpServiceInfo170.setDesc("标准支付API");
        arrayList.add(bdpServiceInfo170);
        BdpServiceInfo bdpServiceInfo171 = new BdpServiceInfo(CJRedPacketApiService.class);
        bdpServiceInfo171.setDesc("标准支付API");
        arrayList.add(bdpServiceInfo171);
        BdpServiceInfo bdpServiceInfo172 = new BdpServiceInfo(ABTestService.class);
        bdpServiceInfo172.setDesc("no desc info");
        arrayList.add(bdpServiceInfo172);
        BdpServiceInfo bdpServiceInfo173 = new BdpServiceInfo(CJAccountService.class);
        bdpServiceInfo173.setDesc("no desc info");
        arrayList.add(bdpServiceInfo173);
        BdpServiceInfo bdpServiceInfo174 = new BdpServiceInfo(AdRewardService.class);
        bdpServiceInfo174.setDesc("no desc info");
        arrayList.add(bdpServiceInfo174);
        BdpServiceInfo bdpServiceInfo175 = new BdpServiceInfo(AliPayService.class);
        bdpServiceInfo175.setDesc("no desc info");
        arrayList.add(bdpServiceInfo175);
        BdpServiceInfo bdpServiceInfo176 = new BdpServiceInfo(ALogService.class);
        bdpServiceInfo176.setDesc("no desc info");
        arrayList.add(bdpServiceInfo176);
        BdpServiceInfo bdpServiceInfo177 = new BdpServiceInfo(AppLogService.class);
        bdpServiceInfo177.setDesc("no desc info");
        arrayList.add(bdpServiceInfo177);
        BdpServiceInfo bdpServiceInfo178 = new BdpServiceInfo(BpeaService.class);
        bdpServiceInfo178.setDesc("no desc info");
        arrayList.add(bdpServiceInfo178);
        BdpServiceInfo bdpServiceInfo179 = new BdpServiceInfo(CJBtmService.class);
        bdpServiceInfo179.setDesc("no desc info");
        arrayList.add(bdpServiceInfo179);
        BdpServiceInfo bdpServiceInfo180 = new BdpServiceInfo(CloudUnionPayService.class);
        bdpServiceInfo180.setDesc("no desc info");
        arrayList.add(bdpServiceInfo180);
        BdpServiceInfo bdpServiceInfo181 = new BdpServiceInfo(CJHostJSBMethodsService.class);
        bdpServiceInfo181.setDesc("no desc info");
        arrayList.add(bdpServiceInfo181);
        BdpServiceInfo bdpServiceInfo182 = new BdpServiceInfo(ContainerService.class);
        bdpServiceInfo182.setDesc("no desc info");
        arrayList.add(bdpServiceInfo182);
        BdpServiceInfo bdpServiceInfo183 = new BdpServiceInfo(IBulletService.class);
        bdpServiceInfo183.setDesc("no desc info");
        arrayList.add(bdpServiceInfo183);
        BdpServiceInfo bdpServiceInfo184 = new BdpServiceInfo(ICJPayAnnieService.class);
        bdpServiceInfo184.setDesc("财经 X Annie扩展能力");
        arrayList.add(bdpServiceInfo184);
        BdpServiceInfo bdpServiceInfo185 = new BdpServiceInfo(IHostContainerInfo.class);
        bdpServiceInfo185.setDesc("容器相关能力");
        arrayList.add(bdpServiceInfo185);
        BdpServiceInfo bdpServiceInfo186 = new BdpServiceInfo(ICJAnnieCardService.class);
        bdpServiceInfo186.setDesc("统一容器-卡片能力");
        arrayList.add(bdpServiceInfo186);
        BdpServiceInfo bdpServiceInfo187 = new BdpServiceInfo(CJExternalEventService.class);
        bdpServiceInfo187.setDesc("no desc info");
        arrayList.add(bdpServiceInfo187);
        BdpServiceInfo bdpServiceInfo188 = new BdpServiceInfo(CJExternalLynxService.class);
        bdpServiceInfo188.setDesc("no desc info");
        arrayList.add(bdpServiceInfo188);
        BdpServiceInfo bdpServiceInfo189 = new BdpServiceInfo(ICJBidJSBBlock.class);
        bdpServiceInfo189.setDesc("财经拦截鉴权能力");
        arrayList.add(bdpServiceInfo189);
        BdpServiceInfo bdpServiceInfo190 = new BdpServiceInfo(ITTPayAnnieContainer.class);
        bdpServiceInfo190.setDesc("财经新bid X Annie扩展能力");
        arrayList.add(bdpServiceInfo190);
        BdpServiceInfo bdpServiceInfo191 = new BdpServiceInfo(ICJPayWebViewMonitorHelper.class);
        bdpServiceInfo191.setDesc("容器监控能力");
        arrayList.add(bdpServiceInfo191);
        BdpServiceInfo bdpServiceInfo192 = new BdpServiceInfo(CJHostService.class);
        bdpServiceInfo192.setDesc("这是一个获取宿主主要信息接口");
        arrayList.add(bdpServiceInfo192);
        BdpServiceInfo bdpServiceInfo193 = new BdpServiceInfo(ICJDeviceHelper.class);
        bdpServiceInfo193.setDesc("no desc info");
        arrayList.add(bdpServiceInfo193);
        BdpServiceInfo bdpServiceInfo194 = new BdpServiceInfo(FaceService.class);
        bdpServiceInfo194.setDesc("宿主实现活体");
        arrayList.add(bdpServiceInfo194);
        BdpServiceInfo bdpServiceInfo195 = new BdpServiceInfo(FrescoGifService.class);
        bdpServiceInfo195.setDesc("no desc info");
        arrayList.add(bdpServiceInfo195);
        BdpServiceInfo bdpServiceInfo196 = new BdpServiceInfo(GeckoService.class);
        bdpServiceInfo196.setDesc("no desc info");
        arrayList.add(bdpServiceInfo196);
        BdpServiceInfo bdpServiceInfo197 = new BdpServiceInfo(HybridKitHostService.class);
        bdpServiceInfo197.setDesc("no desc info");
        arrayList.add(bdpServiceInfo197);
        BdpServiceInfo bdpServiceInfo198 = new BdpServiceInfo(HybridKitPluginService.class);
        bdpServiceInfo198.setDesc("no desc info");
        arrayList.add(bdpServiceInfo198);
        BdpServiceInfo bdpServiceInfo199 = new BdpServiceInfo(CJKVStoreService.class);
        bdpServiceInfo199.setDesc("no desc info");
        arrayList.add(bdpServiceInfo199);
        BdpServiceInfo bdpServiceInfo200 = new BdpServiceInfo(CJLocalTestService.class);
        bdpServiceInfo200.setDesc("no desc info");
        arrayList.add(bdpServiceInfo200);
        BdpServiceInfo bdpServiceInfo201 = new BdpServiceInfo(CJLocationService.class);
        bdpServiceInfo201.setDesc("no desc info");
        arrayList.add(bdpServiceInfo201);
        BdpServiceInfo bdpServiceInfo202 = new BdpServiceInfo(CJLottieService.class);
        bdpServiceInfo202.setDesc("no desc info");
        arrayList.add(bdpServiceInfo202);
        BdpServiceInfo bdpServiceInfo203 = new BdpServiceInfo(MonitorService.class);
        bdpServiceInfo203.setDesc("no desc info");
        arrayList.add(bdpServiceInfo203);
        BdpServiceInfo bdpServiceInfo204 = new BdpServiceInfo(MSMService.class);
        bdpServiceInfo204.setDesc("no desc info");
        arrayList.add(bdpServiceInfo204);
        BdpServiceInfo bdpServiceInfo205 = new BdpServiceInfo(CJNetworkService.class);
        bdpServiceInfo205.setDesc("no desc info");
        arrayList.add(bdpServiceInfo205);
        BdpServiceInfo bdpServiceInfo206 = new BdpServiceInfo(OHRService.class);
        bdpServiceInfo206.setDesc("no desc info");
        arrayList.add(bdpServiceInfo206);
        BdpServiceInfo bdpServiceInfo207 = new BdpServiceInfo(OKHttpService.class);
        bdpServiceInfo207.setDesc("no desc info");
        arrayList.add(bdpServiceInfo207);
        BdpServiceInfo bdpServiceInfo208 = new BdpServiceInfo(PermissionsService.class);
        bdpServiceInfo208.setDesc("no desc info");
        arrayList.add(bdpServiceInfo208);
        BdpServiceInfo bdpServiceInfo209 = new BdpServiceInfo(PhoneCarrierService.class);
        bdpServiceInfo209.setDesc("no desc info");
        arrayList.add(bdpServiceInfo209);
        BdpServiceInfo bdpServiceInfo210 = new BdpServiceInfo(PitayaService.class);
        bdpServiceInfo210.setDesc("no desc info");
        arrayList.add(bdpServiceInfo210);
        BdpServiceInfo bdpServiceInfo211 = new BdpServiceInfo(PlugInCloudUnionPayService.class);
        bdpServiceInfo211.setDesc("no desc info");
        arrayList.add(bdpServiceInfo211);
        BdpServiceInfo bdpServiceInfo212 = new BdpServiceInfo(PlugInHybridKitService.class);
        bdpServiceInfo212.setDesc("no desc info");
        arrayList.add(bdpServiceInfo212);
        BdpServiceInfo bdpServiceInfo213 = new BdpServiceInfo(PlugInSaasService.class);
        bdpServiceInfo213.setDesc("no desc info");
        arrayList.add(bdpServiceInfo213);
        BdpServiceInfo bdpServiceInfo214 = new BdpServiceInfo(PlugInWXPayService.class);
        bdpServiceInfo214.setDesc("no desc info");
        arrayList.add(bdpServiceInfo214);
        BdpServiceInfo bdpServiceInfo215 = new BdpServiceInfo(PluginPayWithoutLoginService.class);
        bdpServiceInfo215.setDesc("no desc info");
        arrayList.add(bdpServiceInfo215);
        BdpServiceInfo bdpServiceInfo216 = new BdpServiceInfo(PluginService.class);
        bdpServiceInfo216.setDesc("no desc info");
        arrayList.add(bdpServiceInfo216);
        BdpServiceInfo bdpServiceInfo217 = new BdpServiceInfo(PlugInContainerService.class);
        bdpServiceInfo217.setDesc("no desc info");
        arrayList.add(bdpServiceInfo217);
        BdpServiceInfo bdpServiceInfo218 = new BdpServiceInfo(IFaceCheckBizExtension.class);
        bdpServiceInfo218.setDesc("no desc info");
        arrayList.add(bdpServiceInfo218);
        BdpServiceInfo bdpServiceInfo219 = new BdpServiceInfo(IWxPayBizExtension.class);
        bdpServiceInfo219.setDesc("no desc info");
        arrayList.add(bdpServiceInfo219);
        BdpServiceInfo bdpServiceInfo220 = new BdpServiceInfo(ICJReporter.class);
        bdpServiceInfo220.setDesc("no desc info");
        arrayList.add(bdpServiceInfo220);
        BdpServiceInfo bdpServiceInfo221 = new BdpServiceInfo(IPluginGecko.class);
        bdpServiceInfo221.setDesc("no desc info");
        arrayList.add(bdpServiceInfo221);
        BdpServiceInfo bdpServiceInfo222 = new BdpServiceInfo(IPluginSettingsHelper.class);
        bdpServiceInfo222.setDesc("no desc info");
        arrayList.add(bdpServiceInfo222);
        BdpServiceInfo bdpServiceInfo223 = new BdpServiceInfo(IPluginSettingsService.class);
        bdpServiceInfo223.setDesc("no desc info");
        arrayList.add(bdpServiceInfo223);
        BdpServiceInfo bdpServiceInfo224 = new BdpServiceInfo(CJBizPreloadService.class);
        bdpServiceInfo224.setDesc("预加载能力");
        arrayList.add(bdpServiceInfo224);
        BdpServiceInfo bdpServiceInfo225 = new BdpServiceInfo(CJHostPushService.class);
        bdpServiceInfo225.setDesc("no desc info");
        arrayList.add(bdpServiceInfo225);
        BdpServiceInfo bdpServiceInfo226 = new BdpServiceInfo(CJHostRouterMonitorService.class);
        bdpServiceInfo226.setDesc("no desc info");
        arrayList.add(bdpServiceInfo226);
        BdpServiceInfo bdpServiceInfo227 = new BdpServiceInfo(CJHostRouterService.class);
        bdpServiceInfo227.setDesc("no desc info");
        arrayList.add(bdpServiceInfo227);
        BdpServiceInfo bdpServiceInfo228 = new BdpServiceInfo(CJSecService.class);
        bdpServiceInfo228.setDesc("no desc info");
        arrayList.add(bdpServiceInfo228);
        BdpServiceInfo bdpServiceInfo229 = new BdpServiceInfo(ICJShakeMotionService.class);
        bdpServiceInfo229.setDesc("no desc info");
        arrayList.add(bdpServiceInfo229);
        BdpServiceInfo bdpServiceInfo230 = new BdpServiceInfo(CJThreadService.class);
        bdpServiceInfo230.setDesc("这是由宿主实现的执行任务的线程池，线程池执行的Runnable任务不可以被拒绝。");
        arrayList.add(bdpServiceInfo230);
        BdpServiceInfo bdpServiceInfo231 = new BdpServiceInfo(TFCCService.class);
        bdpServiceInfo231.setDesc("no desc info");
        arrayList.add(bdpServiceInfo231);
        BdpServiceInfo bdpServiceInfo232 = new BdpServiceInfo(ICJTripService.class);
        bdpServiceInfo232.setDesc("no desc info");
        arrayList.add(bdpServiceInfo232);
        BdpServiceInfo bdpServiceInfo233 = new BdpServiceInfo(TTNetService.class);
        bdpServiceInfo233.setDesc("no desc info");
        arrayList.add(bdpServiceInfo233);
        BdpServiceInfo bdpServiceInfo234 = new BdpServiceInfo(ICJHostUIService.class);
        bdpServiceInfo234.setDesc("no desc info");
        arrayList.add(bdpServiceInfo234);
        BdpServiceInfo bdpServiceInfo235 = new BdpServiceInfo(WXPayService.class);
        bdpServiceInfo235.setDesc("no desc info");
        arrayList.add(bdpServiceInfo235);
        BdpServiceInfo bdpServiceInfo236 = new BdpServiceInfo(CJPluginAbilityService.class);
        bdpServiceInfo236.setDesc("no desc info");
        arrayList.add(bdpServiceInfo236);
        BdpServiceInfo bdpServiceInfo237 = new BdpServiceInfo(com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.class);
        bdpServiceInfo237.setDesc("小程序特有的方法");
        arrayList.add(bdpServiceInfo237);
        BdpServiceInfo bdpServiceInfo238 = new BdpServiceInfo(com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorService.class);
        bdpServiceInfo238.setDesc("短视频中添加小程序分享链接作为锚点，目前抖音在用");
        arrayList.add(bdpServiceInfo238);
        BdpServiceInfo bdpServiceInfo239 = new BdpServiceInfo(BdpBulletService.class);
        bdpServiceInfo239.setDesc("no desc info");
        arrayList.add(bdpServiceInfo239);
        BdpServiceInfo bdpServiceInfo240 = new BdpServiceInfo(BdpImService.class);
        bdpServiceInfo240.setDesc("为 SC 小游戏提供 IM 显示应用内 Push 的能力");
        arrayList.add(bdpServiceInfo240);
        BdpServiceInfo bdpServiceInfo241 = new BdpServiceInfo(IBdpLiveSDKService.class);
        bdpServiceInfo241.setDesc("小游戏推流开播依赖宿主侧直播能力，小游戏内通过这个Service调用宿主直播能力");
        arrayList.add(bdpServiceInfo241);
        BdpServiceInfo bdpServiceInfo242 = new BdpServiceInfo(com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService.class);
        bdpServiceInfo242.setDesc("内部能力依赖的域名或url");
        arrayList.add(bdpServiceInfo242);
        BdpServiceInfo bdpServiceInfo243 = new BdpServiceInfo(IBdpInfraGameService.class);
        bdpServiceInfo243.setDesc("提供给infra组件访问小游戏能力的服务");
        arrayList.add(bdpServiceInfo243);
        BdpServiceInfo bdpServiceInfo244 = new BdpServiceInfo(com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService.class);
        bdpServiceInfo244.setDesc("获取最近使用的小程序信息");
        arrayList.add(bdpServiceInfo244);
        BdpServiceInfo bdpServiceInfo245 = new BdpServiceInfo(com.bytedance.minigame.merge.appbase.media.BdpMediaService.class);
        bdpServiceInfo245.setDesc("提供背景音控制逻辑");
        arrayList.add(bdpServiceInfo245);
        BdpServiceInfo bdpServiceInfo246 = new BdpServiceInfo(IBdpScGameService.class);
        bdpServiceInfo246.setDesc("SC小游戏Bdp服务");
        arrayList.add(bdpServiceInfo246);
        BdpServiceInfo bdpServiceInfo247 = new BdpServiceInfo(IMglGameEngineService.class);
        bdpServiceInfo247.setDesc("创建游戏引擎实例，使用Helium或者Sonic；在宿主侧实现可以自定义引擎接入");
        arrayList.add(bdpServiceInfo247);
        BdpServiceInfo bdpServiceInfo248 = new BdpServiceInfo(BdpInteractionSdkService.class);
        bdpServiceInfo248.setDesc("小游戏与互动容器相关");
        arrayList.add(bdpServiceInfo248);
        BdpServiceInfo bdpServiceInfo249 = new BdpServiceInfo(ShortcutConfigService.class);
        bdpServiceInfo249.setDesc("获取微端隐私说明地址");
        arrayList.add(bdpServiceInfo249);
        BdpServiceInfo bdpServiceInfo250 = new BdpServiceInfo(BdpUnityGameSdkService.class);
        bdpServiceInfo250.setDesc("sdk内部，提供获取unity小游戏实现的接口");
        arrayList.add(bdpServiceInfo250);
        BdpServiceInfo bdpServiceInfo251 = new BdpServiceInfo(BDLynxConfigService.class);
        bdpServiceInfo251.setDesc("no desc info");
        arrayList.add(bdpServiceInfo251);
        BdpServiceInfo bdpServiceInfo252 = new BdpServiceInfo(CJCodeNfcHostService.class);
        bdpServiceInfo252.setDesc("NFC支付宿主服务接口");
        arrayList.add(bdpServiceInfo252);
        BdpServiceInfo bdpServiceInfo253 = new BdpServiceInfo(CJCodeNfcService.class);
        bdpServiceInfo253.setDesc("NFC支付服务接口");
        arrayList.add(bdpServiceInfo253);
        BdpServiceInfo bdpServiceInfo254 = new BdpServiceInfo(CJSecurityLockService.class);
        bdpServiceInfo254.setDesc("no desc info");
        arrayList.add(bdpServiceInfo254);
        BdpServiceInfo bdpServiceInfo255 = new BdpServiceInfo(CJCodeCommonHostService.class);
        bdpServiceInfo255.setDesc("no desc info");
        arrayList.add(bdpServiceInfo255);
        BdpServiceInfo bdpServiceInfo256 = new BdpServiceInfo(CJCodeCommonInnerService.class);
        bdpServiceInfo256.setDesc("码支付统一能力服务层");
        arrayList.add(bdpServiceInfo256);
        BdpServiceInfo bdpServiceInfo257 = new BdpServiceInfo(CJCodeCommonService.class);
        bdpServiceInfo257.setDesc("码支付统一能力服务层");
        arrayList.add(bdpServiceInfo257);
        BdpServiceInfo bdpServiceInfo258 = new BdpServiceInfo(CJFkmHostService.class);
        bdpServiceInfo258.setDesc("no desc info");
        arrayList.add(bdpServiceInfo258);
        BdpServiceInfo bdpServiceInfo259 = new BdpServiceInfo(CJFkmService.class);
        bdpServiceInfo259.setDesc("no desc info");
        arrayList.add(bdpServiceInfo259);
        BdpServiceInfo bdpServiceInfo260 = new BdpServiceInfo(CJSkmService.class);
        bdpServiceInfo260.setDesc("收款码接口服务层");
        arrayList.add(bdpServiceInfo260);
        BdpServiceInfo bdpServiceInfo261 = new BdpServiceInfo(ICJSkmHostService.class);
        bdpServiceInfo261.setDesc("no desc info");
        arrayList.add(bdpServiceInfo261);
        BdpServiceInfo bdpServiceInfo262 = new BdpServiceInfo(ImageXService.class);
        bdpServiceInfo262.setDesc("no desc info");
        arrayList.add(bdpServiceInfo262);
        BdpServiceInfo bdpServiceInfo263 = new BdpServiceInfo(BdpAdDependService.class);
        bdpServiceInfo263.setDesc("广告和商业化依赖的宿主能力");
        arrayList.add(bdpServiceInfo263);
        BdpServiceInfo bdpServiceInfo264 = new BdpServiceInfo(BdpPangolinAdDependService.class);
        bdpServiceInfo264.setDesc("广告和商业化依赖的宿主能力");
        arrayList.add(bdpServiceInfo264);
        BdpServiceInfo bdpServiceInfo265 = new BdpServiceInfo(IMglFoldScreenService.class);
        bdpServiceInfo265.setDesc("折叠屏适配实现类");
        arrayList.add(bdpServiceInfo265);
        BdpServiceInfo bdpServiceInfo266 = new BdpServiceInfo(BdpMiniGameDependService.class);
        bdpServiceInfo266.setDesc("no desc info");
        arrayList.add(bdpServiceInfo266);
        BdpServiceInfo bdpServiceInfo267 = new BdpServiceInfo(IBdpLiveAuthService.class);
        bdpServiceInfo267.setDesc("小游戏开播前需先认证，游戏通过本接口拉起宿主实名认证相关逻辑");
        arrayList.add(bdpServiceInfo267);
        BdpServiceInfo bdpServiceInfo268 = new BdpServiceInfo(BdpGameBulletService.class);
        bdpServiceInfo268.setDesc("提供初始化 bullet 环境等能力");
        arrayList.add(bdpServiceInfo268);
        BdpServiceInfo bdpServiceInfo269 = new BdpServiceInfo(BdpHostSupportService.class);
        bdpServiceInfo269.setDesc("这边存放所有需要宿主实现的 IPC 能力");
        arrayList.add(bdpServiceInfo269);
        BdpServiceInfo bdpServiceInfo270 = new BdpServiceInfo(BdpMiniGameSceneService.class);
        bdpServiceInfo270.setDesc("根据schema带的launchFrom，转换成对应宿主的启动场景值");
        arrayList.add(bdpServiceInfo270);
        BdpServiceInfo bdpServiceInfo271 = new BdpServiceInfo(BdpMenuService.class);
        bdpServiceInfo271.setDesc("宿主可以定制更多菜单");
        arrayList.add(bdpServiceInfo271);
        BdpServiceInfo bdpServiceInfo272 = new BdpServiceInfo(IBdpWebGLService.class);
        bdpServiceInfo272.setDesc("WebGL小游戏Bdp服务");
        arrayList.add(bdpServiceInfo272);
        BdpServiceInfo bdpServiceInfo273 = new BdpServiceInfo(AdEventService.class);
        bdpServiceInfo273.setDesc("广告埋点上报服务接口");
        arrayList.add(bdpServiceInfo273);
        BdpServiceInfo bdpServiceInfo274 = new BdpServiceInfo(com.tt.miniapp.ad.service.BdpAdDependService.class);
        bdpServiceInfo274.setDesc("广告和商业化依赖的宿主能力");
        arrayList.add(bdpServiceInfo274);
        BdpServiceInfo bdpServiceInfo275 = new BdpServiceInfo(BdpFlowAdService.class);
        bdpServiceInfo275.setDesc("信息流广告相关能力");
        arrayList.add(bdpServiceInfo275);
        BdpServiceInfo bdpServiceInfo276 = new BdpServiceInfo(com.tt.miniapp.annie.BdpAnnieContainerService.class);
        bdpServiceInfo276.setDesc("no desc info");
        arrayList.add(bdpServiceInfo276);
        BdpServiceInfo bdpServiceInfo277 = new BdpServiceInfo(ICanvasRenderEngineTypeService.class);
        bdpServiceInfo277.setDesc("获取 Canvas 渲染引擎类型, Sonic or Krypton");
        arrayList.add(bdpServiceInfo277);
        BdpServiceInfo bdpServiceInfo278 = new BdpServiceInfo(BdpCanvasEnvService.class);
        bdpServiceInfo278.setDesc("no desc info");
        arrayList.add(bdpServiceInfo278);
        BdpServiceInfo bdpServiceInfo279 = new BdpServiceInfo(IBdpAppXMiniGameViewService.class);
        bdpServiceInfo279.setDesc("在小程序进程中运行View模式小游戏；封装小游戏侧调用方法");
        arrayList.add(bdpServiceInfo279);
        BdpServiceInfo bdpServiceInfo280 = new BdpServiceInfo(IBdpMiniGameViewService.class);
        bdpServiceInfo280.setDesc("在小游戏/小程序进程中运行View模式小游戏");
        arrayList.add(bdpServiceInfo280);
        BdpServiceInfo bdpServiceInfo281 = new BdpServiceInfo(com.tt.miniapp.lynx.BdpBulletService.class);
        bdpServiceInfo281.setDesc("提供初始化 bullet 环境等能力");
        arrayList.add(bdpServiceInfo281);
        BdpServiceInfo bdpServiceInfo282 = new BdpServiceInfo(com.tt.miniapp.process.bdpipc.BdpHostSupportService.class);
        bdpServiceInfo282.setDesc("这边存放所有需要宿主实现的 IPC 能力");
        arrayList.add(bdpServiceInfo282);
        BdpServiceInfo bdpServiceInfo283 = new BdpServiceInfo(BdpMainIpcImplDiService.class);
        bdpServiceInfo283.setDesc("no desc info");
        arrayList.add(bdpServiceInfo283);
        BdpServiceInfo bdpServiceInfo284 = new BdpServiceInfo(IBdpReaderService.class);
        bdpServiceInfo284.setDesc("");
        arrayList.add(bdpServiceInfo284);
        BdpServiceInfo bdpServiceInfo285 = new BdpServiceInfo(BgAudioService.class);
        bdpServiceInfo285.setDesc("提供背景音控制逻辑");
        arrayList.add(bdpServiceInfo285);
        BdpServiceInfo bdpServiceInfo286 = new BdpServiceInfo(HostEventMiniAppService.class);
        bdpServiceInfo286.setDesc("对Miniapp的事件进行分发");
        arrayList.add(bdpServiceInfo286);
        BdpServiceInfo bdpServiceInfo287 = new BdpServiceInfo(HostEventService.class);
        bdpServiceInfo287.setDesc("对宿主进程的事件进行监听分发管理等");
        arrayList.add(bdpServiceInfo287);
        BdpServiceInfo bdpServiceInfo288 = new BdpServiceInfo(BdpPhoneNumberService.class);
        bdpServiceInfo288.setDesc("获取用户手机号列表");
        arrayList.add(bdpServiceInfo288);
        BdpServiceInfo bdpServiceInfo289 = new BdpServiceInfo(com.tt.miniapp.titlemenu.BdpMenuService.class);
        bdpServiceInfo289.setDesc("宿主可以定制更多菜单");
        arrayList.add(bdpServiceInfo289);
        BdpServiceInfo bdpServiceInfo290 = new BdpServiceInfo(BdpTrustHelperService.class);
        bdpServiceInfo290.setDesc("信任隔离服务工具类");
        arrayList.add(bdpServiceInfo290);
        BdpServiceInfo bdpServiceInfo291 = new BdpServiceInfo(BdpTrustService.class);
        bdpServiceInfo291.setDesc("信任隔离服务，用于处理信任隔离相关ui");
        arrayList.add(bdpServiceInfo291);
        BdpServiceInfo bdpServiceInfo292 = new BdpServiceInfo(BdpPangleAdService.class);
        bdpServiceInfo292.setDesc("穿山甲banner广告相关初始化逻辑");
        arrayList.add(bdpServiceInfo292);
        BdpServiceInfo bdpServiceInfo293 = new BdpServiceInfo(BdpMannorAdService.class);
        bdpServiceInfo293.setDesc("Mannor广告相关初始化逻辑");
        arrayList.add(bdpServiceInfo293);
        BdpServiceInfo bdpServiceInfo294 = new BdpServiceInfo(BdpSplashAdService.class);
        bdpServiceInfo294.setDesc("开屏广告相关初始化逻辑");
        arrayList.add(bdpServiceInfo294);
        return arrayList;
    }

    public BdpServiceImplInfo getBdpServiceImplInfoWithCache(String str) {
        if (this.serviceImplInfoNotExistSet.contains(str)) {
            return null;
        }
        BdpServiceImplInfo bdpServiceImplInfo = getBdpServiceImplInfo(str);
        if (bdpServiceImplInfo == null) {
            this.serviceImplInfoNotExistSet.add(str);
        }
        return bdpServiceImplInfo;
    }
}
