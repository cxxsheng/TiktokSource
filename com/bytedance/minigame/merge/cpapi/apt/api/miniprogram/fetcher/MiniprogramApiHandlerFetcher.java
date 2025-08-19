package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.fetcher;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.info.MiniprogramApiInfoHolder;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.CheckSessionApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetAnonymousIdSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetLocalPhoneNumberApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetLocalPhoneNumberTokenApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetPhoneNumberApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.GetUserInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.account.LoginApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.CreateBannerAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.CreateVideoAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateBannerAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateGamePanelApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateInterstitialAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.OperateVideoAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.ShowECommerceAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.UpdateBannerAdApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.adInteration.OperateGridGamePanel;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.PageTimelineApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportAnalyticsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportAppLogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportGameTimelineApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportJsRuntimeErrorApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportMetricsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportTimeLinePointsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.SendUmengEventV1ApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.SetAnalyticsConfigSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.analysis.SystemLogApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.appnavigate.NavigateBackMiniProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.asyncupdate.ApplyUpdateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.calendar.ApiAddCalendarHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.canvas.CreateCanvasEnvSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.canvas.CreateHeliumCameraEnvSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.CompassApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.EnableAccelerometerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetBatteryInfoTwinApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetClipboardDataApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetConnectedWifiApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetCpuInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetGpuInfoSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetMemInfoSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetNetworkTypeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetScreenBrightnessApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetSystemVolumeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetThermalInfoSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.GetWifiListApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ListenWifiListStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.OperateGyroscopeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScanCodeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetClipboardDataApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetKeepScreenOnApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetScreenBrightnessApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetSystemVolumeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.VibrateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extconfig.GetExtConfigTwinApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extra.ApiCanLaunchAppHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extra.ApiCheckAppInstallHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extra.ApiLaunchAppDirectlyHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.extra.LaunchAppHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.IsInUserFavoritesSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.RemoveFromFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.SortFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.ApiGetFileInfoHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.ApiGetSavedFileInfoHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.ApiGetSavedFileListHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.ApiRemoveSavedFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiAccessHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiAppendFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiCopyFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiMkDirHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiProtocolPathToAbsPathHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiReadDirHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiReadFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiReadZipEntryHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiRenameHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiRmDirHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiSaveFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiStatHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiTruncateHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiUnLinkHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiUnZipHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem.ApiWriteFileHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiCheckFollowStateHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiCreateFollowButtonHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiFollowOfficialAccountHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiOperateFollowButtonHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp.CreateDxppTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp.GetDxppTaskStatusApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp.OperateDxppTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.goldcoin.GetGoldCoinConfirmResultApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.DealUserRelationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.OpenCustomerServiceApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.OpenUserProfileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.method.AddHostEventListenerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.method.CallHostMethodApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.method.CallHostMethodSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.host.method.RemoveHostEventListenerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.im.JoinChatGroupApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.info.GetAppInfoSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.info.GetAppbrandSettingsSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.info.GetPerformanceTimingSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.info.GetRenderEnvSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.GetGeneralInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.GetRecentAppListApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.GetUseDurationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.PreloadMiniProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.RemoveRecentAppsApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.SentryReportApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.ShowErrorPageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.CloseModalWebviewApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.OpenModalWebviewApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.innerability.modalwebview.OperateModalWebviewStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle.ApiExitMiniProgramHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle.ApiGetHostLaunchQueryHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle.OnBeforeCloseReturnSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.live.GetRoomInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.location.ChooseLocationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.location.GetLocationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.CreateAudioInstanceApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.DestroyAudioInstanceApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.GetAudioStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.OperateAudioApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.audio.SetAudioStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.doc.OpenDocumentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.Base64ToTempFilePathTwinApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.ChooseImageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.CompressImageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.GetImageInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.PrefetchImagesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.PreviewImageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.image.SaveImageToAlbumApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.recorder.OperateRecorderApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.ChooseVideoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.OperatePreloadVideoTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.SaveVideoToAlbumApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateDownloadTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateRequestTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateSocketTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateUploadTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateDownloadTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateRequestTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateSocketTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.OperateUploadTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeCheckGroupInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeCreateGroupInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeJoinGroupApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.CheckFollowAwemeStateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.FollowDesignateAwemeUserApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.NavigateToVideoViewApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.OpenAwemeUserProfileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.OpenCardProfileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.ShowDouyinOpenAuthApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.ShowEncourageCardApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.opendata.ResizeGameScreenApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.verify.StartFacialRecognitionVerifyApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiGetCloudStorageByRelationHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiGetUserCloudStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiRemoveUserCloudStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiSetUserCloudStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestLynxPaymentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestPaymentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestWXH5PaymentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestWXPaymentApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.permission.AuthorizeApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.preference.GetSettingApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.preference.OpenSettingApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.rank.GetRankDataProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.rank.GetRankListProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.rank.SetRankDataProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.reportpoints.ReportPointsProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.restart.RestartMiniProgramApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.scene.ReportSceneEventApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.screenrecord.OperateUserScreenRecordAbilityApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageToFriendApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.SetShareMenuVisibleApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.ShareAppMessageDirectlyApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.shortcut.ApiAddShortcutHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.shortcut.ApiCheckShortcutHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiClearStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiGetStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiGetStorageInfoHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiOptInternalStorageSyncHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiRemoveStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.storage.ApiSetStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.subscribe.SubscribeMessageApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.ShowActivityEnterApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.canvas.CanvasMeasureTxtAPiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.keyboard.HideKeyboardApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar.GetMenuButtonBoundingClientRectApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar.SetMenuButtonVisibilityApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar.ShowMorePanelApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.user.HostLoginApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.video.MergeVideoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.keyboard.ShowKeyboardApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.keyboard.UpdateKeyboardApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes47.dex */
public final class MiniprogramApiHandlerFetcher implements IApiHandlerFetcher {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public AbsApiHandler fetchApiHandler(IApiRuntime iApiRuntime, ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        apiName.getClass();
        switch (apiName.hashCode()) {
            case -2139808842:
                if (apiName.equals("appendFile")) {
                    return new ApiAppendFileHandler(iApiRuntime, MiniprogramApiInfoHolder.AppendFileApiInfo);
                }
                return null;
            case -2107296591:
                if (apiName.equals("destroyAudioInstance")) {
                    return new DestroyAudioInstanceApiHandler(iApiRuntime, MiniprogramApiInfoHolder.DestroyAudioInstanceApiInfo);
                }
                return null;
            case -2101490372:
                if (apiName.equals("setImRankData")) {
                    return new SetRankDataProgramApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SetRankDataApiInfo);
                }
                return null;
            case -2073025383:
                if (apiName.equals("saveFile")) {
                    return new ApiSaveFileHandler(iApiRuntime, MiniprogramApiInfoHolder.SaveFileApiInfo);
                }
                return null;
            case -2056950218:
                if (apiName.equals("requestWXPayment")) {
                    return new RequestWXPaymentApiHandler(iApiRuntime, MiniprogramApiInfoHolder.RequestWXPaymentApiInfo);
                }
                return null;
            case -2056786814:
                if (apiName.equals("removeHostEventListener")) {
                    return new RemoveHostEventListenerApiHandler(iApiRuntime, MiniprogramApiInfoHolder.RemoveHostEventListenerApiInfo);
                }
                return null;
            case -2029320615:
                if (apiName.equals("sortFavorites")) {
                    return new SortFavoritesApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SortFavoritesApiInfo);
                }
                return null;
            case -1995982721:
                if (apiName.equals("removeSavedFile")) {
                    return new ApiRemoveSavedFileHandler(iApiRuntime, MiniprogramApiInfoHolder.RemoveSavedFileApiInfo);
                }
                return null;
            case -1977595937:
                if (apiName.equals("getFavoritesList")) {
                    return new GetFavoritesListApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetFavoritesListApiInfo);
                }
                return null;
            case -1908087954:
                if (apiName.equals("clearStorage")) {
                    return new ApiClearStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.ClearStorageApiInfo);
                }
                return null;
            case -1851209669:
                if (apiName.equals("getSavedFileInfo")) {
                    return new ApiGetSavedFileInfoHandler(iApiRuntime, MiniprogramApiInfoHolder.GetSavedFileInfoApiInfo);
                }
                return null;
            case -1851124693:
                if (apiName.equals("getSavedFileList")) {
                    return new ApiGetSavedFileListHandler(iApiRuntime, MiniprogramApiInfoHolder.GetSavedFileListApiInfo);
                }
                return null;
            case -1839641016:
                if (apiName.equals("getExtConfigSync")) {
                    return new GetExtConfigTwinApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetExtConfigSyncApiInfo);
                }
                return null;
            case -1813545045:
                if (apiName.equals("measureText")) {
                    return new CanvasMeasureTxtAPiHandler(iApiRuntime, MiniprogramApiInfoHolder.MeasureTextApiInfo);
                }
                return null;
            case -1812996649:
                if (apiName.equals("applyUpdate")) {
                    return new ApplyUpdateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ApplyUpdateApiInfo);
                }
                return null;
            case -1798801137:
                if (apiName.equals("followDesignateAwemeUser")) {
                    return new FollowDesignateAwemeUserApiHandler(iApiRuntime, MiniprogramApiInfoHolder.FollowDesignateAwemeUserApiInfo);
                }
                return null;
            case -1796610084:
                if (apiName.equals("shareVideo")) {
                    return new ShareAppMessageDirectlyApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShareVideoApiInfo);
                }
                return null;
            case -1786198341:
                if (apiName.equals("addToFavorites")) {
                    return new AddToFavoritesApiHandler(iApiRuntime, MiniprogramApiInfoHolder.AddToFavoritesApiInfo);
                }
                return null;
            case -1756355064:
                if (apiName.equals("getConnectedWifi")) {
                    return new GetConnectedWifiApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetConnectedWifiApiInfo);
                }
                return null;
            case -1753281062:
                if (apiName.equals("offGetWifiList")) {
                    return new ListenWifiListStateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OffGetWifiListApiInfo);
                }
                return null;
            case -1711159612:
                if (apiName.equals("launchAppDirectly")) {
                    return new ApiLaunchAppDirectlyHandler(iApiRuntime, MiniprogramApiInfoHolder.LaunchAppDirectlyApiInfo);
                }
                return null;
            case -1701611132:
                if (apiName.equals("chooseImage")) {
                    return new ChooseImageApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ChooseImageApiInfo);
                }
                return null;
            case -1689721692:
                if (apiName.equals("chooseVideo")) {
                    return new ChooseVideoApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ChooseVideoApiInfo);
                }
                return null;
            case -1685952733:
                if (apiName.equals("stopGyroscope")) {
                    return new OperateGyroscopeApiHandler(iApiRuntime, MiniprogramApiInfoHolder.StopGyroscopeApiInfo);
                }
                return null;
            case -1650151807:
                if (apiName.equals("openAwemeUserProfile")) {
                    return new OpenAwemeUserProfileApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OpenAwemeUserProfileApiInfo);
                }
                return null;
            case -1605261470:
                if (apiName.equals("startFacialRecognitionVerify")) {
                    return new StartFacialRecognitionVerifyApiHandler(iApiRuntime, MiniprogramApiInfoHolder.StartFacialRecognitionVerifyApiInfo);
                }
                return null;
            case -1600367225:
                if (apiName.equals("readZipEntry")) {
                    return new ApiReadZipEntryHandler(iApiRuntime, MiniprogramApiInfoHolder.ReadZipEntryApiInfo);
                }
                return null;
            case -1595667102:
                if (apiName.equals("createVideoAd")) {
                    return new CreateVideoAdApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateVideoAdApiInfo);
                }
                return null;
            case -1594782195:
                if (apiName.equals("getExtConfig")) {
                    return new GetExtConfigTwinApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetExtConfigApiInfo);
                }
                return null;
            case -1575574577:
                if (apiName.equals("openCardProfile")) {
                    return new OpenCardProfileApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OpenCardProfileApiInfo);
                }
                return null;
            case -1574561970:
                if (apiName.equals("unlinkSync")) {
                    return new ApiUnLinkHandler(iApiRuntime, MiniprogramApiInfoHolder.UnlinkSyncApiInfo);
                }
                return null;
            case -1528590803:
                if (apiName.equals("rmdirSync")) {
                    return new ApiRmDirHandler(iApiRuntime, MiniprogramApiInfoHolder.RmdirSyncApiInfo);
                }
                return null;
            case -1432920999:
                if (apiName.equals("restartMiniProgramSync")) {
                    return new RestartMiniProgramApiHandler(iApiRuntime, MiniprogramApiInfoHolder.RestartMiniProgramSync);
                }
                return null;
            case -1423461020:
                if (apiName.equals("access")) {
                    return new ApiAccessHandler(iApiRuntime, MiniprogramApiInfoHolder.AccessApiInfo);
                }
                return null;
            case -1406748165:
                if (apiName.equals("writeFile")) {
                    return new ApiWriteFileHandler(iApiRuntime, MiniprogramApiInfoHolder.WriteFileApiInfo);
                }
                return null;
            case -1383206285:
                if (apiName.equals("previewImage")) {
                    return new PreviewImageApiHandler(iApiRuntime, MiniprogramApiInfoHolder.PreviewImageApiInfo);
                }
                return null;
            case -1360764789:
                if (apiName.equals("vibrateLong")) {
                    return new VibrateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.VibrateLongApiInfo);
                }
                return null;
            case -1351071995:
                if (apiName.equals("getUseDuration")) {
                    return new GetUseDurationApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetUseDurationApiInfo);
                }
                return null;
            case -1350947233:
                if (apiName.equals("setScreenBrightness")) {
                    return new SetScreenBrightnessApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SetScreenBrightnessApiInfo);
                }
                return null;
            case -1337695621:
                if (apiName.equals("_webviewGetPhoneNumber")) {
                    return new GetPhoneNumberApiHandler(iApiRuntime, MiniprogramApiInfoHolder._webviewGetPhoneNumberApiInfo);
                }
                return null;
            case -1334556682:
                if (apiName.equals("openModalWebview")) {
                    return new OpenModalWebviewApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OpenModalWebviewApiInfo);
                }
                return null;
            case -1333141828:
                if (apiName.equals("hideShareMenu")) {
                    return new SetShareMenuVisibleApiHandler(iApiRuntime, MiniprogramApiInfoHolder.HideShareMenuApiInfo);
                }
                return null;
            case -1330493515:
                if (apiName.equals("saveImageToPhotosAlbum")) {
                    return new SaveImageToAlbumApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SaveImageToPhotosAlbumApiInfo);
                }
                return null;
            case -1316780025:
                if (apiName.equals("addShortcut")) {
                    return new ApiAddShortcutHandler(iApiRuntime, MiniprogramApiInfoHolder.AddShortcutApiInfo);
                }
                return null;
            case -1309201344:
                if (apiName.equals("showEncourageCard")) {
                    return new ShowEncourageCardApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShowEncourageCardApiInfo);
                }
                return null;
            case -1274627634:
                if (apiName.equals("getStorageInfoSync")) {
                    return new ApiGetStorageInfoHandler(iApiRuntime, MiniprogramApiInfoHolder.GetStorageInfoSyncApiInfo);
                }
                return null;
            case -1272165862:
                if (apiName.equals("getSetting")) {
                    return new GetSettingApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetSettingApiInfo);
                }
                return null;
            case -1266638902:
                if (apiName.equals("operateUploadTask")) {
                    return new OperateUploadTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateUploadTaskApiInfo);
                }
                return null;
            case -1251412231:
                if (apiName.equals("renameSync")) {
                    return new ApiRenameHandler(iApiRuntime, MiniprogramApiInfoHolder.RenameSyncApiInfo);
                }
                return null;
            case -1225644142:
                if (apiName.equals("setKeepScreenOn")) {
                    return new SetKeepScreenOnApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SetKeepScreenOnApiInfo);
                }
                return null;
            case -1196745559:
                if (apiName.equals("requestWXH5Payment")) {
                    return new RequestWXH5PaymentApiHandler(iApiRuntime, MiniprogramApiInfoHolder.RequestWXH5PaymentApiInfo);
                }
                return null;
            case -1193916087:
                if (apiName.equals("createDownloadTask")) {
                    return new CreateDownloadTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateDownloadTaskApiInfo);
                }
                return null;
            case -1166168941:
                if (apiName.equals("getStorageInfo")) {
                    return new ApiGetStorageInfoHandler(iApiRuntime, MiniprogramApiInfoHolder.GetStorageInfoApiInfo);
                }
                return null;
            case -1165860224:
                if (apiName.equals("getStorageSync")) {
                    return new ApiGetStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.GetStorageSyncApiInfo);
                }
                return null;
            case -1161747819:
                if (apiName.equals("removeUserCloudStorage")) {
                    return new ApiRemoveUserCloudStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.RemoveUserCloudStorageApiInfo);
                }
                return null;
            case -1142033889:
                if (apiName.equals("accessSync")) {
                    return new ApiAccessHandler(iApiRuntime, MiniprogramApiInfoHolder.AccessSyncApiInfo);
                }
                return null;
            case -1122086302:
                if (apiName.equals("operateRecorder")) {
                    return new OperateRecorderApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateRecorderApiInfo);
                }
                return null;
            case -1099734237:
                if (apiName.equals("mergeVideo")) {
                    return new MergeVideoApiHandler(iApiRuntime, MiniprogramApiInfoHolder.MergeVideoApiInfo);
                }
                return null;
            case -1093043208:
                if (apiName.equals("operateInnerUploadTask")) {
                    return new OperateUploadTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateInnerUploadTaskApiInfo);
                }
                return null;
            case -1086481308:
                if (apiName.equals("preloadMiniProgram")) {
                    return new PreloadMiniProgramApiHandler(iApiRuntime, MiniprogramApiInfoHolder.PreloadMiniProgramApiInfo);
                }
                return null;
            case -1072939728:
                if (apiName.equals("addToUserFavorites")) {
                    return new AddToUserFavoritesApiHandler(iApiRuntime, MiniprogramApiInfoHolder.AddToUserFavoritesApiInfo);
                }
                return null;
            case -1055945373:
                if (apiName.equals("showDouyinOpenAuth")) {
                    return new ShowDouyinOpenAuthApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShowDouyinOpenAuthApiInfo);
                }
                return null;
            case -996417679:
                if (apiName.equals("appendFileSync")) {
                    return new ApiAppendFileHandler(iApiRuntime, MiniprogramApiInfoHolder.AppendFileSyncApiInfo);
                }
                return null;
            case -992303044:
                if (apiName.equals("operateSocketTask")) {
                    return new OperateSocketTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateSocketTaskApiInfo);
                }
                return null;
            case -985649064:
                if (apiName.equals("updateBannerAd")) {
                    return new UpdateBannerAdApiHandler(iApiRuntime, MiniprogramApiInfoHolder.UpdateBannerAdApiInfo);
                }
                return null;
            case -983696235:
                if (apiName.equals("operateInternalStorageSync")) {
                    return new ApiOptInternalStorageSyncHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateInternalStorageSyncApiInfo);
                }
                return null;
            case -949275885:
                if (apiName.equals("operateInterstitialAd")) {
                    return new OperateInterstitialAdApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateInterstitialAdApiInfo);
                }
                return null;
            case -944934523:
                if (apiName.equals("openDocument")) {
                    return new OpenDocumentApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OpenDocumentApiInfo);
                }
                return null;
            case -944833327:
                if (apiName.equals("followOfficialAccount")) {
                    return new ApiFollowOfficialAccountHandler(iApiRuntime, MiniprogramApiInfoHolder.FollowOfficialAccountApiInfo);
                }
                return null;
            case -934594754:
                if (apiName.equals("rename")) {
                    return new ApiRenameHandler(iApiRuntime, MiniprogramApiInfoHolder.RenameApiInfo);
                }
                return null;
            case -933251701:
                if (apiName.equals("createBannerAd")) {
                    return new CreateBannerAdApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateBannerAdApiInfo);
                }
                return null;
            case -891002358:
                if (apiName.equals("scanCode")) {
                    return new ScanCodeApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ScanCodeApiInfo);
                }
                return null;
            case -888091149:
                if (apiName.equals("getImageInfo")) {
                    return new GetImageInfoApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetImageInfoApiInfo);
                }
                return null;
            case -886619478:
                if (apiName.equals("getClipboardData")) {
                    return new GetClipboardDataApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetClipboardDataApiInfo);
                }
                return null;
            case -881434273:
                if (apiName.equals("createFollowButton")) {
                    return new ApiCreateFollowButtonHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateFollowButtonApiInfo);
                }
                return null;
            case -867956686:
                if (apiName.equals("readFile")) {
                    return new ApiReadFileHandler(iApiRuntime, MiniprogramApiInfoHolder.ReadFileApiInfo);
                }
                return null;
            case -857925820:
                if (apiName.equals("reportPageTimeline")) {
                    return new PageTimelineApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ReportPageTimeline);
                }
                return null;
            case -855847359:
                if (apiName.equals("operateModalWebviewState")) {
                    return new OperateModalWebviewStateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateModalWebviewStateApiInfo);
                }
                return null;
            case -847413691:
                if (apiName.equals("getStorage")) {
                    return new ApiGetStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.GetStorageApiInfo);
                }
                return null;
            case -841811261:
                if (apiName.equals("showFavoriteGuide")) {
                    return new ShowFavoriteGuideApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShowFavoriteGuideApiInfo);
                }
                return null;
            case -840447469:
                if (apiName.equals("unlink")) {
                    return new ApiUnLinkHandler(iApiRuntime, MiniprogramApiInfoHolder.UnlinkApiInfo);
                }
                return null;
            case -808937432:
                if (apiName.equals("getMemInfoSync")) {
                    return new GetMemInfoSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetMemInfoSyncApiInfo);
                }
                return null;
            case -805738695:
                if (apiName.equals("canLaunchAppSync")) {
                    return new ApiCanLaunchAppHandler(iApiRuntime, MiniprogramApiInfoHolder.CanLaunchAppSyncApiInfo);
                }
                return null;
            case -801459998:
                if (apiName.equals("callHostMethodSync")) {
                    return new CallHostMethodSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CallHostMethodSyncApiInfo);
                }
                return null;
            case -799949100:
                if (apiName.equals("saveFileSync")) {
                    return new ApiSaveFileHandler(iApiRuntime, MiniprogramApiInfoHolder.SaveFileSyncApiInfo);
                }
                return null;
            case -734965087:
                if (apiName.equals("hostLogin")) {
                    return new HostLoginApiHandler(iApiRuntime, MiniprogramApiInfoHolder.HostLoginApiInfo);
                }
                return null;
            case -734079374:
                if (apiName.equals("readdirSync")) {
                    return new ApiReadDirHandler(iApiRuntime, MiniprogramApiInfoHolder.ReaddirSyncApiInfo);
                }
                return null;
            case -732466452:
                if (apiName.equals("chooseLocation")) {
                    return new ChooseLocationApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ChooseLocationApiInfo);
                }
                return null;
            case -688781993:
                if (apiName.equals("removeStorage")) {
                    return new ApiRemoveStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.RemoveStorageApiInfo);
                }
                return null;
            case -675127954:
                if (apiName.equals("launchApp")) {
                    return new LaunchAppHandler(iApiRuntime, MiniprogramApiInfoHolder.LaunchAppApiInfo);
                }
                return null;
            case -666010662:
                if (apiName.equals("operateVideoAd")) {
                    return new OperateVideoAdApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateVideoAdApiInfo);
                }
                return null;
            case -652258705:
                if (apiName.equals("showActivityAd")) {
                    return new ShowActivityEnterApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShowActivityAdApiInfo);
                }
                return null;
            case -650072649:
                if (apiName.equals("getLocalPhoneNumberToken")) {
                    return new GetLocalPhoneNumberTokenApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetLocalPhoneNumberTokenApiInfo);
                }
                return null;
            case -619058524:
                if (apiName.equals("closeModalWebview")) {
                    return new CloseModalWebviewApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CloseModalWebviewApiInfo);
                }
                return null;
            case -617633438:
                if (apiName.equals("getLocalPhoneNumber")) {
                    return new GetLocalPhoneNumberApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetLocalPhoneNumberApiInfo);
                }
                return null;
            case -516489038:
                if (apiName.equals("reportAnalytics")) {
                    return new ReportAnalyticsApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ReportAnalyticsApiInfo);
                }
                return null;
            case -516304011:
                if (apiName.equals("joinGroup")) {
                    return new AwemeJoinGroupApiHandler(iApiRuntime, MiniprogramApiInfoHolder.AwemeJoinGroupApiInfo);
                }
                return null;
            case -515309424:
                if (apiName.equals("operateRequestTask")) {
                    return new OperateRequestTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateRequestTaskApiInfo);
                }
                return null;
            case -506374511:
                if (apiName.equals("copyFile")) {
                    return new ApiCopyFileHandler(iApiRuntime, MiniprogramApiInfoHolder.CopyFileApiInfo);
                }
                return null;
            case -479918196:
                if (apiName.equals("enableAccelerometer")) {
                    return new EnableAccelerometerApiHandler(iApiRuntime, MiniprogramApiInfoHolder.EnableAccelerometerApiInfo);
                }
                return null;
            case -453970459:
                if (apiName.equals("onBeforeCloseReturnSync")) {
                    return new OnBeforeCloseReturnSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OnBeforeCloseReturnSyncApiInfo);
                }
                return null;
            case -431751154:
                if (apiName.equals("operateGamePanel")) {
                    return new OperateGamePanelApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateGamePanelApiInfo);
                }
                return null;
            case -430902094:
                if (apiName.equals("operateAudio")) {
                    return new OperateAudioApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateAudioApiInfo);
                }
                return null;
            case -417988553:
                if (apiName.equals("sendUmengEventV1")) {
                    return new SendUmengEventV1ApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SendUmengEventV1ApiInfo);
                }
                return null;
            case -348232188:
                if (apiName.equals("showKeyboard")) {
                    return new ShowKeyboardApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShowKeyboardApiInfo);
                }
                return null;
            case -334289232:
                if (apiName.equals("stopCompass")) {
                    return new CompassApiHandler(iApiRuntime, MiniprogramApiInfoHolder.StopCompassApiInfo);
                }
                return null;
            case -330496154:
                if (apiName.equals("showECommerceAd")) {
                    return new ShowECommerceAdApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShowECommerceAdApiInfo);
                }
                return null;
            case -316023509:
                if (apiName.equals("getLocation")) {
                    return new GetLocationApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetLocationApiInfo);
                }
                return null;
            case -311904710:
                if (apiName.equals("showErrorPage")) {
                    return new ShowErrorPageApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShowErrorPageApiInfo);
                }
                return null;
            case -309598258:
                if (apiName.equals("getRecentAppList")) {
                    return new GetRecentAppListApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetRecentAppListApiInfo);
                }
                return null;
            case -295926431:
                if (apiName.equals("setAnalyticsConfigSync")) {
                    return new SetAnalyticsConfigSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SetAnalyticsConfigSyncApiInfo);
                }
                return null;
            case -271906454:
                if (apiName.equals("mkdirSync")) {
                    return new ApiMkDirHandler(iApiRuntime, MiniprogramApiInfoHolder.MkdirSyncApiInfo);
                }
                return null;
            case -253179333:
                if (apiName.equals("shareAppMessageDirectly")) {
                    return new ShareAppMessageDirectlyApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShareAppMessageDirectlyApiInfo);
                }
                return null;
            case -238006873:
                if (apiName.equals("callHostMethod")) {
                    return new CallHostMethodApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CallHostMethodApiInfo);
                }
                return null;
            case -212986520:
                if (apiName.equals("operateGridGamePanel")) {
                    return new OperateGridGamePanel(iApiRuntime, MiniprogramApiInfoHolder.CreateGridGamePanelApiInfo);
                }
                return null;
            case -198427820:
                if (apiName.equals("navigateToVideoView")) {
                    return new NavigateToVideoViewApiHandler(iApiRuntime, MiniprogramApiInfoHolder.NavigateToVideoViewApiInfo);
                }
                return null;
            case -174193941:
                if (apiName.equals("enableUserScreenRecord")) {
                    return new OperateUserScreenRecordAbilityApiHandler(iApiRuntime, MiniprogramApiInfoHolder.EnableUserScreenRecordApiInfo);
                }
                return null;
            case -129445612:
                if (apiName.equals("createCanvasEnvSync")) {
                    return new CreateCanvasEnvSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateCanvasEnvSyncApiInfo);
                }
                return null;
            case -128762883:
                if (apiName.equals("joinChatGroup")) {
                    return new JoinChatGroupApiHandler(iApiRuntime, MiniprogramApiInfoHolder.JoinChatGroupApiInfo);
                }
                return null;
            case -125689406:
                if (apiName.equals("reportSceneEvent")) {
                    return new ReportSceneEventApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ReportSceneEvent);
                }
                return null;
            case -121795425:
                if (apiName.equals("getPerformanceTimingSync")) {
                    return new GetPerformanceTimingSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetPerformanceTimingSyncApiInfo);
                }
                return null;
            case -28600637:
                if (apiName.equals("startGyroscope")) {
                    return new OperateGyroscopeApiHandler(iApiRuntime, MiniprogramApiInfoHolder.StartGyroscopeApiInfo);
                }
                return null;
            case -1055902:
                if (apiName.equals("checkAppInstall")) {
                    return new ApiCheckAppInstallHandler(iApiRuntime, MiniprogramApiInfoHolder.CheckAppInstallApiInfo);
                }
                return null;
            case 3540564:
                if (apiName.equals("stat")) {
                    return new ApiStatHandler(iApiRuntime, MiniprogramApiInfoHolder.StatApiInfo);
                }
                return null;
            case 38556058:
                if (apiName.equals("createInnerRequestTask")) {
                    return new CreateRequestTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateInnerRequestTaskApiInfo);
                }
                return null;
            case 40254432:
                if (apiName.equals("requestLynxPayment")) {
                    return new RequestLynxPaymentApiHandler(iApiRuntime, MiniprogramApiInfoHolder.RequestLynxPaymentApiInfo);
                }
                return null;
            case 58331922:
                if (apiName.equals("getHostLaunchQuerySync")) {
                    return new ApiGetHostLaunchQueryHandler(iApiRuntime, MiniprogramApiInfoHolder.GetHostLaunchQuerySyncApiInfo);
                }
                return null;
            case 67666159:
                if (apiName.equals("reportMetrics")) {
                    return new ReportMetricsApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ReportMetricsApiInfo);
                }
                return null;
            case 84278199:
                if (apiName.equals("reportAppLog")) {
                    return new ReportAppLogApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ReportAppLogApiInfo);
                }
                return null;
            case 103149417:
                if (apiName.equals("login")) {
                    return new LoginApiHandler(iApiRuntime, MiniprogramApiInfoHolder.LoginApiInfo);
                }
                return null;
            case 103950895:
                if (apiName.equals("mkdir")) {
                    return new ApiMkDirHandler(iApiRuntime, MiniprogramApiInfoHolder.MkdirApiInfo);
                }
                return null;
            case 108628082:
                if (apiName.equals("rmdir")) {
                    return new ApiRmDirHandler(iApiRuntime, MiniprogramApiInfoHolder.RmdirApiInfo);
                }
                return null;
            case 111449576:
                if (apiName.equals("unzip")) {
                    return new ApiUnZipHandler(iApiRuntime, MiniprogramApiInfoHolder.UnzipApiInfo);
                }
                return null;
            case 127274383:
                if (apiName.equals("getCloudStorageByRelation")) {
                    return new ApiGetCloudStorageByRelationHandler(iApiRuntime, MiniprogramApiInfoHolder.GetCloudStorageByRelationApiInfo);
                }
                return null;
            case 145875379:
                if (apiName.equals("createPreloadVideoTask")) {
                    return new CreatePreloadVideoTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreatePreloadVideoTaskApiInfo);
                }
                return null;
            case 192780627:
                if (apiName.equals("getScreenBrightness")) {
                    return new GetScreenBrightnessApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetScreenBrightnessApiInfo);
                }
                return null;
            case 238253184:
                if (apiName.equals("getGeneralInfo")) {
                    return new GetGeneralInfoApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetGeneralInfoApiInfo);
                }
                return null;
            case 244868847:
                if (apiName.equals("createAudioInstance")) {
                    return new CreateAudioInstanceApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateAudioInstanceApiInfo);
                }
                return null;
            case 249761080:
                if (apiName.equals("checkFollowState")) {
                    return new ApiCheckFollowStateHandler(iApiRuntime, MiniprogramApiInfoHolder.CheckFollowStateApiInfo);
                }
                return null;
            case 285565044:
                if (apiName.equals("getAppInfoSync")) {
                    return new GetAppInfoSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetAppInfoSyncApiInfo);
                }
                return null;
            case 303279837:
                if (apiName.equals("operateDxppTask")) {
                    return new OperateDxppTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateDxppTaskApiInfo);
                }
                return null;
            case 343518847:
                if (apiName.equals("operateInnerDownloadTask")) {
                    return new OperateDownloadTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateInnerDownloadTaskApiInfo);
                }
                return null;
            case 347617535:
                if (apiName.equals("base64ToTempFilePath")) {
                    return new Base64ToTempFilePathTwinApiHandler(iApiRuntime, MiniprogramApiInfoHolder.Base64ToTempFilePathApiInfo);
                }
                return null;
            case 356637605:
                if (apiName.equals("checkGroupInfo")) {
                    return new AwemeCheckGroupInfoApiHandler(iApiRuntime, MiniprogramApiInfoHolder.AwemeCheckGroupInfoApiInfo);
                }
                return null;
            case 369860521:
                if (apiName.equals("removeFromFavorites")) {
                    return new RemoveFromFavoritesApiHandler(iApiRuntime, MiniprogramApiInfoHolder.RemoveFromFavoritesApiInfo);
                }
                return null;
            case 389068739:
                if (apiName.equals("checkFollowAwemeState")) {
                    return new CheckFollowAwemeStateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CheckFollowAwemeStateApiInfo);
                }
                return null;
            case 413795712:
                if (apiName.equals("createInnerUploadTask")) {
                    return new CreateUploadTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateInnerUploadTaskApiInfo);
                }
                return null;
            case 419722080:
                if (apiName.equals("getBatteryInfoSync")) {
                    return new GetBatteryInfoTwinApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetBatteryInfoSyncApiInfo);
                }
                return null;
            case 470626362:
                if (apiName.equals("base64ToTempFilePathSync")) {
                    return new Base64ToTempFilePathTwinApiHandler(iApiRuntime, MiniprogramApiInfoHolder.Base64ToTempFilePathSyncApiInfo);
                }
                return null;
            case 501246579:
                if (apiName.equals("setUserCloudStorage")) {
                    return new ApiSetUserCloudStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.SetUserCloudStorageApiInfo);
                }
                return null;
            case 512616247:
                if (apiName.equals("reportPoints")) {
                    return new ReportPointsProgramApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ReportPointsApiInfo);
                }
                return null;
            case 535714639:
                if (apiName.equals("prefetchImages")) {
                    return new PrefetchImagesApiHandler(iApiRuntime, MiniprogramApiInfoHolder.PrefetchImagesApiInfo);
                }
                return null;
            case 539375333:
                if (apiName.equals("setMenuButtonVisibility")) {
                    return new SetMenuButtonVisibilityApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SetMenuButtonVisibilityApiInfo);
                }
                return null;
            case 550098086:
                if (apiName.equals("addPhoneRepeatCalendar")) {
                    return new ApiAddCalendarHandler(iApiRuntime, MiniprogramApiInfoHolder.AddPhoneRepeatCalendarApiInfo);
                }
                return null;
            case 571189794:
                if (apiName.equals("operateInnerRequestTask")) {
                    return new OperateRequestTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateInnerRequestTaskApiInfo);
                }
                return null;
            case 596706029:
                if (apiName.equals("getAnonymousIdSync")) {
                    return new GetAnonymousIdSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetAnonymousIdSyncApiInfo);
                }
                return null;
            case 638061061:
                if (apiName.equals("addHostEventListener")) {
                    return new AddHostEventListenerApiHandler(iApiRuntime, MiniprogramApiInfoHolder.AddHostEventListenerApiInfo);
                }
                return null;
            case 673865142:
                if (apiName.equals("getGoldCoinConfirmResult")) {
                    return new GetGoldCoinConfirmResultApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetGoldCoinConfirmResultApiInfo);
                }
                return null;
            case 675854625:
                if (apiName.equals("truncateSync")) {
                    return new ApiTruncateHandler(iApiRuntime, MiniprogramApiInfoHolder.TruncateSyncApiInfo);
                }
                return null;
            case 678509115:
                if (apiName.equals("operatePreloadVideoTask")) {
                    return new OperatePreloadVideoTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperatePreloadVideoTaskApiInfo);
                }
                return null;
            case 695408380:
                if (apiName.equals("getRenderEnvSync")) {
                    return new GetRenderEnvSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetRenderEnvSyncApiInfo);
                }
                return null;
            case 725240844:
                if (apiName.equals("requestSubscribeMessage")) {
                    return new SubscribeMessageApiHandler(iApiRuntime, MiniprogramApiInfoHolder.RequestSubscribeMessageApiInfo);
                }
                return null;
            case 737050313:
                if (apiName.equals("getWifiList")) {
                    return new GetWifiListApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetWifiListApiInfo);
                }
                return null;
            case 756805781:
                if (apiName.equals("saveVideoToPhotosAlbum")) {
                    return new SaveVideoToAlbumApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SaveVideoToPhotosAlbumApiInfo);
                }
                return null;
            case 772222029:
                if (apiName.equals("vibrateShort")) {
                    return new VibrateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.VibrateShortApiInfo);
                }
                return null;
            case 778171891:
                if (apiName.equals("sentryReport")) {
                    return new SentryReportApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SentryReportApiInfo);
                }
                return null;
            case 783988474:
                if (apiName.equals("getAppbrandSettingsSync")) {
                    return new GetAppbrandSettingsSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetAppbrandSettingsSyncApiInfo);
                }
                return null;
            case 816037456:
                if (apiName.equals("startCompass")) {
                    return new CompassApiHandler(iApiRuntime, MiniprogramApiInfoHolder.StartCompassApiInfo);
                }
                return null;
            case 882308706:
                if (apiName.equals("checkBindAweme")) {
                    return new CheckFollowAwemeStateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CheckBindAwemeApiInfo);
                }
                return null;
            case 890561234:
                if (apiName.equals("resizeGameScreen")) {
                    return new ResizeGameScreenApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ResizeGameScreenApiInfo);
                }
                return null;
            case 1011742215:
                if (apiName.equals("createInnerDownloadTask")) {
                    return new CreateDownloadTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateInnerDownloadTaskApiInfo);
                }
                return null;
            case 1019623583:
                if (apiName.equals("getSystemVolume")) {
                    return new GetSystemVolumeApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetSystemVolumeApiInfo);
                }
                return null;
            case 1021781457:
                if (apiName.equals("operateDownloadTask")) {
                    return new OperateDownloadTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateDownloadTaskApiInfo);
                }
                return null;
            case 1065964361:
                if (apiName.equals("hideKeyboard")) {
                    return new HideKeyboardApiHandler(iApiRuntime, MiniprogramApiInfoHolder.HideKeyboardApiInfo);
                }
                return null;
            case 1076965653:
                if (apiName.equals("navigateBackMiniProgram")) {
                    return new NavigateBackMiniProgramApiHandler(iApiRuntime, MiniprogramApiInfoHolder.NavigateBackMiniProgramApiInfo);
                }
                return null;
            case 1077412399:
                if (apiName.equals("exitMiniProgram")) {
                    return new ApiExitMiniProgramHandler(iApiRuntime, MiniprogramApiInfoHolder.ExitMiniProgramApiInfo);
                }
                return null;
            case 1080408887:
                if (apiName.equals("readdir")) {
                    return new ApiReadDirHandler(iApiRuntime, MiniprogramApiInfoHolder.ReaddirApiInfo);
                }
                return null;
            case 1089391545:
                if (apiName.equals("setStorage")) {
                    return new ApiSetStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.SetStorageApiInfo);
                }
                return null;
            case 1096215975:
                if (apiName.equals("reportGameTimeline")) {
                    return new ReportGameTimelineApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ReportGameTimeline);
                }
                return null;
            case 1129109141:
                if (apiName.equals("systemLog")) {
                    return new SystemLogApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SystemLogApiInfo);
                }
                return null;
            case 1140159543:
                if (apiName.equals("_serviceGetPhoneNumber")) {
                    return new GetPhoneNumberApiHandler(iApiRuntime, MiniprogramApiInfoHolder._serviceGetPhoneNumberApiInfo);
                }
                return null;
            case 1157692722:
                if (apiName.equals("showMorePanel")) {
                    return new ShowMorePanelApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShowMorePanelApiInfo);
                }
                return null;
            case 1174497238:
                if (apiName.equals("removeFromRecentAppList")) {
                    return new RemoveRecentAppsApiHandler(iApiRuntime, MiniprogramApiInfoHolder.RemoveFromRecentAppListApiInfo);
                }
                return null;
            case 1216153450:
                if (apiName.equals("onGetWifiList")) {
                    return new ListenWifiListStateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OnGetWifiListApiInfo);
                }
                return null;
            case 1240524369:
                if (apiName.equals("getAudioState")) {
                    return new GetAudioStateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetAudioStateApiInfo);
                }
                return null;
            case 1242666576:
                if (apiName.equals("disableUserScreenRecord")) {
                    return new OperateUserScreenRecordAbilityApiHandler(iApiRuntime, MiniprogramApiInfoHolder.DisableUserScreenRecordApiInfo);
                }
                return null;
            case 1257785303:
                if (apiName.equals("getHostLaunchQuery")) {
                    return new ApiGetHostLaunchQueryHandler(iApiRuntime, MiniprogramApiInfoHolder.GetHostLaunchQueryApiInfo);
                }
                return null;
            case 1317686031:
                if (apiName.equals("statSync")) {
                    return new ApiStatHandler(iApiRuntime, MiniprogramApiInfoHolder.StatSyncApiInfo);
                }
                return null;
            case 1334263271:
                if (apiName.equals("operateFollowButton")) {
                    return new ApiOperateFollowButtonHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateFollowButtonApiInfo);
                }
                return null;
            case 1342041536:
                if (apiName.equals("getFileInfo")) {
                    return new ApiGetFileInfoHandler(iApiRuntime, MiniprogramApiInfoHolder.GetFileInfoApiInfo);
                }
                return null;
            case 1346523697:
                if (apiName.equals("createGroupInfo")) {
                    return new AwemeCreateGroupInfoApiHandler(iApiRuntime, MiniprogramApiInfoHolder.AwemeCreateGroupInfoApiInfo);
                }
                return null;
            case 1357370868:
                if (apiName.equals("setStorageSync")) {
                    return new ApiSetStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.SetStorageSyncApiInfo);
                }
                return null;
            case 1364265769:
                if (apiName.equals("clearStorageSync")) {
                    return new ApiClearStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.ClearStorageSyncApiInfo);
                }
                return null;
            case 1373910992:
                if (apiName.equals("updateKeyboard")) {
                    return new UpdateKeyboardApiHandler(iApiRuntime, MiniprogramApiInfoHolder.UpdateKeyboardApiInfo);
                }
                return null;
            case 1382743845:
                if (apiName.equals("getBatteryInfo")) {
                    return new GetBatteryInfoTwinApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetBatteryInfoApiInfo);
                }
                return null;
            case 1387646559:
                if (apiName.equals("protocolPathToAbsPath")) {
                    return new ApiProtocolPathToAbsPathHandler(iApiRuntime, MiniprogramApiInfoHolder.ProtocolPathToAbsPathApiInfo);
                }
                return null;
            case 1392254680:
                if (apiName.equals("reportTimelinePoints")) {
                    return new ReportTimeLinePointsApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ReportTimelinePointsApiInfo);
                }
                return null;
            case 1419345712:
                if (apiName.equals("getImRankData")) {
                    return new GetRankDataProgramApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetRankDataApiInfo);
                }
                return null;
            case 1419591716:
                if (apiName.equals("getImRankList")) {
                    return new GetRankListProgramApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetRankListApiInfo);
                }
                return null;
            case 1431909580:
                if (apiName.equals("copyFileSync")) {
                    return new ApiCopyFileHandler(iApiRuntime, MiniprogramApiInfoHolder.CopyFileSyncApiInfo);
                }
                return null;
            case 1475610601:
                if (apiName.equals("authorize")) {
                    return new AuthorizeApiHandler(iApiRuntime, MiniprogramApiInfoHolder.AuthorizeApiInfo);
                }
                return null;
            case 1490611021:
                if (apiName.equals("reportJsRuntimeError")) {
                    return new ReportJsRuntimeErrorApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ReportJsRuntimeErrorApiInfo);
                }
                return null;
            case 1495070426:
                if (apiName.equals("getMenuButtonBoundingClientRect")) {
                    return new GetMenuButtonBoundingClientRectApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetMenuButtonBoundingClientRectApiInfo);
                }
                return null;
            case 1499009170:
                if (apiName.equals("removeStorageSync")) {
                    return new ApiRemoveStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.RemoveStorageSyncApiInfo);
                }
                return null;
            case 1548701269:
                if (apiName.equals("createDxppTask")) {
                    return new CreateDxppTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateDxppTaskApiInfo);
                }
                return null;
            case 1576904990:
                if (apiName.equals("setClipboardData")) {
                    return new SetClipboardDataApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SetClipboardDataApiInfo);
                }
                return null;
            case 1580328380:
                if (apiName.equals("getDxppTaskStatusSync")) {
                    return new GetDxppTaskStatusApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetDxppTaskStatusSyncApiInfo);
                }
                return null;
            case 1582448962:
                if (apiName.equals("createUploadTask")) {
                    return new CreateUploadTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateUploadTaskApiInfo);
                }
                return null;
            case 1620845941:
                if (apiName.equals("createHeliumCameraEnvSync")) {
                    return new CreateHeliumCameraEnvSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateHeliumCameraEnvSyncApiInfo);
                }
                return null;
            case 1652140151:
                if (apiName.equals("requestPayment")) {
                    return new RequestPaymentApiHandler(iApiRuntime, MiniprogramApiInfoHolder.RequestPaymentApiInfo);
                }
                return null;
            case 1713034038:
                if (apiName.equals("writeFileSync")) {
                    return new ApiWriteFileHandler(iApiRuntime, MiniprogramApiInfoHolder.WriteFileSyncApiInfo);
                }
                return null;
            case 1714085202:
                if (apiName.equals("getNetworkType")) {
                    return new GetNetworkTypeApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetNetworkTypeApiInfo);
                }
                return null;
            case 1717934873:
                if (apiName.equals("compressImage")) {
                    return new CompressImageApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CompressImageApiInfo);
                }
                return null;
            case 1789114534:
                if (apiName.equals("openSetting")) {
                    return new OpenSettingApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OpenSettingApiInfo);
                }
                return null;
            case 1811096719:
                if (apiName.equals("getUserInfo")) {
                    return new GetUserInfoApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetUserInfoApiInfo);
                }
                return null;
            case 1848375988:
                if (apiName.equals("openUserProfile")) {
                    return new OpenUserProfileApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OpenUserProfileApiInfo);
                }
                return null;
            case 1852984678:
                if (apiName.equals("truncate")) {
                    return new ApiTruncateHandler(iApiRuntime, MiniprogramApiInfoHolder.TruncateApiInfo);
                }
                return null;
            case 1856784820:
                if (apiName.equals("createSocketTask")) {
                    return new CreateSocketTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateSocketTaskApiInfo);
                }
                return null;
            case 1904259487:
                if (apiName.equals("getRoomInfo")) {
                    return new GetRoomInfoApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetRoomInfoApiInfo);
                }
                return null;
            case 1907068440:
                if (apiName.equals("createRequestTask")) {
                    return new CreateRequestTaskApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CreateRequestTaskApiInfo);
                }
                return null;
            case 1924332654:
                if (apiName.equals("checkSession")) {
                    return new CheckSessionApiHandler(iApiRuntime, MiniprogramApiInfoHolder.CheckSessionApiInfo);
                }
                return null;
            case 1930376107:
                if (apiName.equals("setSystemVolume")) {
                    return new SetSystemVolumeApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SetSystemVolumeApiInfo);
                }
                return null;
            case 1941421055:
                if (apiName.equals("getGpuInfoSync")) {
                    return new GetGpuInfoSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetGpuInfoSyncApiInfo);
                }
                return null;
            case 1952528449:
                if (apiName.equals("shareMessageToFriend")) {
                    return new SendMessageToFriendApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SendMessageToFriendApiInfo);
                }
                return null;
            case 1957417899:
                if (apiName.equals("addPhoneCalendar")) {
                    return new ApiAddCalendarHandler(iApiRuntime, MiniprogramApiInfoHolder.AddPhoneCalendarApiInfo);
                }
                return null;
            case 1966945002:
                if (apiName.equals("getThermalInfoSync")) {
                    return new GetThermalInfoSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetThermalInfoSyncApiInfo);
                }
                return null;
            case 1985626968:
                if (apiName.equals("isInUserFavoritesSync")) {
                    return new IsInUserFavoritesSyncApiHandler(iApiRuntime, MiniprogramApiInfoHolder.IsInUserFavoritesSyncApiInfo);
                }
                return null;
            case 2014655581:
                if (apiName.equals("setAudioState")) {
                    return new SetAudioStateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.SetAudioStateApiInfo);
                }
                return null;
            case 2022212160:
                if (apiName.equals("getCpuInfo")) {
                    return new GetCpuInfoApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetCpuInfoApiInfo);
                }
                return null;
            case 2042289485:
                if (apiName.equals("openCustomerService")) {
                    return new OpenCustomerServiceApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OpenCustomerServiceApiInfo);
                }
                return null;
            case 2044974439:
                if (apiName.equals("getUserCloudStorage")) {
                    return new ApiGetUserCloudStorageHandler(iApiRuntime, MiniprogramApiInfoHolder.GetUserCloudStorageApiInfo);
                }
                return null;
            case 2071405409:
                if (apiName.equals("showShareMenu")) {
                    return new SetShareMenuVisibleApiHandler(iApiRuntime, MiniprogramApiInfoHolder.ShowShareMenuApiInfo);
                }
                return null;
            case 2072157550:
                if (apiName.equals("checkShortcut")) {
                    return new ApiCheckShortcutHandler(iApiRuntime, MiniprogramApiInfoHolder.CheckShortcutApiInfo);
                }
                return null;
            case 2112368109:
                if (apiName.equals("readFileSync")) {
                    return new ApiReadFileHandler(iApiRuntime, MiniprogramApiInfoHolder.ReadFileSyncApiInfo);
                }
                return null;
            case 2116294163:
                if (apiName.equals("operateBannerAd")) {
                    return new OperateBannerAdApiHandler(iApiRuntime, MiniprogramApiInfoHolder.OperateBannerAdApiInfo);
                }
                return null;
            case 2141906060:
                if (apiName.equals("getAudioStateSync")) {
                    return new GetAudioStateApiHandler(iApiRuntime, MiniprogramApiInfoHolder.GetAudioStateSyncApiInfo);
                }
                return null;
            case 2144689523:
                if (apiName.equals("dealUserRelation")) {
                    return new DealUserRelationApiHandler(iApiRuntime, MiniprogramApiInfoHolder.DealUserRelationApiInfo);
                }
                return null;
            default:
                return null;
        }
    }

    public static void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateRequestTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateDownloadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateUploadTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateSocketTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateSocketTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiExitMiniProgramHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NavigateBackMiniProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenUserProfileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DealUserRelationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenCustomerServiceApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(JoinChatGroupApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SubscribeMessageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LaunchAppHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AuthorizeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCheckShortcutHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAddShortcutHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAddCalendarHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetPhoneNumberApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetPhoneNumberApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetLocalPhoneNumberApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetLocalPhoneNumberTokenApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LoginApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CheckSessionApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetUserInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCreateFollowButtonHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOperateFollowButtonHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCheckFollowStateHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiFollowOfficialAccountHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetCloudStorageByRelationHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetUserCloudStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSetUserCloudStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRemoveUserCloudStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetSettingApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenSettingApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(IsInUserFavoritesSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddToFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddToUserFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetFavoritesListApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveFromFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SortFavoritesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowFavoriteGuideApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetFileInfoHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetSavedFileListHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetSavedFileInfoHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRemoveSavedFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportAnalyticsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetAnalyticsConfigSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SystemLogApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportTimeLinePointsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportJsRuntimeErrorApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SentryReportApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportMetricsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportAppLogApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CanvasMeasureTxtAPiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateBannerAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateBannerAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateBannerAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateVideoAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateVideoAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateInterstitialAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowECommerceAdApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallHostMethodSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CallHostMethodApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AddHostEventListenerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveHostEventListenerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCheckAppInstallHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiLaunchAppDirectlyHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCanLaunchAppHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetRecentAppListApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RemoveRecentAppsApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowErrorPageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PreloadMiniProgramApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenModalWebviewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CloseModalWebviewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateModalWebviewStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HostLoginApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateDxppTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateDxppTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetDxppTaskStatusApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAppInfoSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetRenderEnvSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetGeneralInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetPerformanceTimingSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAppbrandSettingsSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAccessHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAccessHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCopyFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiCopyFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiMkDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiMkDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRenameHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRenameHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRmDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRmDirHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSaveFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSaveFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiStatHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiStatHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiTruncateHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiAppendFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiUnLinkHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiUnLinkHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiWriteFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiWriteFileHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiUnZipHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiReadZipEntryHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiProtocolPathToAbsPathHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ChooseImageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SaveImageToAlbumApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PreviewImageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PrefetchImagesApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CompressImageApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetImageInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(Base64ToTempFilePathTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(Base64ToTempFilePathTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateRecorderApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateAudioInstanceApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateAudioApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(DestroyAudioInstanceApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetAudioStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAudioStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetAudioStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ChooseVideoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SaveVideoToAlbumApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreatePreloadVideoTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperatePreloadVideoTaskApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenDocumentApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetMenuButtonVisibilityApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowMorePanelApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetMenuButtonBoundingClientRectApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowKeyboardApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateKeyboardApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HideKeyboardApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApplyUpdateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OnBeforeCloseReturnSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetHostLaunchQueryHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetHostLaunchQueryHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetExtConfigTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetExtConfigTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetStorageInfoHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiGetStorageInfoHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRemoveStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiRemoveStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiSetStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiClearStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiClearStorageHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApiOptInternalStorageSyncHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetShareMenuVisibleApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetShareMenuVisibleApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShareAppMessageDirectlyApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShareAppMessageDirectlyApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScanCodeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetScreenBrightnessApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetScreenBrightnessApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetKeepScreenOnApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetSystemVolumeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetSystemVolumeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetBatteryInfoTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetBatteryInfoTwinApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(VibrateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(VibrateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetNetworkTypeApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetLocationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ChooseLocationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RequestPaymentApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RequestWXPaymentApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(RequestWXH5PaymentApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(EnableAccelerometerApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CompassApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CompassApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SetClipboardDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetClipboardDataApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetConnectedWifiApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetWifiListApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ListenWifiListStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ListenWifiListStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetUseDurationApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendUmengEventV1ApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateCanvasEnvSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CreateHeliumCameraEnvSyncApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateUserScreenRecordAbilityApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateUserScreenRecordAbilityApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CheckFollowAwemeStateApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenAwemeUserProfileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeCreateGroupInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeCheckGroupInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AwemeJoinGroupApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NavigateToVideoViewApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowEncourageCardApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowDouyinOpenAuthApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StartFacialRecognitionVerifyApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ShowActivityEnterApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenCardProfileApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(FollowDesignateAwemeUserApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ResizeGameScreenApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OperateGamePanelApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MergeVideoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SendMessageToFriendApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetRoomInfoApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ReportSceneEventApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PageTimelineApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GetGoldCoinConfirmResultApiHandler.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.cp.apt.api.min35.fet.min169", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher
    public Map<String, AbsApiHandler> getAllBaseApiHandler(IApiRuntimeBase iApiRuntimeBase) {
        return Collections.emptyMap();
    }
}
