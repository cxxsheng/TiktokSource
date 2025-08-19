package com.bytedance.minigame.nativegame.downloader;

import X.C472290IXg;
import X.C472370IXo;
import X.C473420Iaf;
import X.C473450Iai;
import X.C473460Iaj;
import X.C473750IbC;
import X.C481000Imt;
import X.C489900J2z;
import X.InterfaceC492940JEr;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.bdp.unitycontainer.loading.LoadingErrorCode;
import com.bytedance.minigame.common.GameReStartUtil;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.nativegame.NativeGameLoadingState;
import com.bytedance.minigame.nativegame.pipeline.StarkLocations;
import com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsNativePackageAsset implements StarkPipelineResult {
    public final BdpAppContext bdpAppContext;
    public boolean canShowAfterPlayView;
    public final MiniAppFileDao fileDao;
    public volatile boolean hasCLickPlayAgain;
    public final String sTAG;

    public abstract void playAgainLater();

    public final BdpAppContext getBdpAppContext() {
        return this.bdpAppContext;
    }

    public final boolean getHasCLickPlayAgain() {
        return this.hasCLickPlayAgain;
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPreparingStartUpAssets() {
        BdpLogger.d(this.sTAG, "onPreparingStartUpAssets");
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPackageDownloadStart() throws JSONException, Resources.NotFoundException {
        ((MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(NativeGameLoadingState.PKG_DOWNLOAD_START.getProgress());
        if (this.canShowAfterPlayView) {
            dispatchBackGroundButtonShow();
        }
        BdpLogger.d(this.sTAG, "onPackageDownloadStart");
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchBackGroundButtonHide() throws Resources.NotFoundException {
        String string;
        BdpLogger.d(this.sTAG, "onBackGroundButtonHide");
        try {
            string = this.bdpAppContext.getApplicationContext().getResources().getString(R.string.__res_0x7f115d13);
            Intrinsics.checkNotNullExpressionValue(string, "bdpAppContext.applicatio…me_uc_move_to_background)");
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.dow.abs20", "dis2bacgrobuthi", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            String str = this.sTAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getString error:");
            sb.append(e.getMessage());
            BdpLogger.e(str, StringBuilderCache.release(sb));
            string = "稍后再玩";
        }
        ((MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class)).showPlayAgainLaterViewVisibility(string, 8, null);
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchBackGroundButtonShow() throws JSONException, Resources.NotFoundException {
        String string;
        BdpLogger.d(this.sTAG, "onPackageDownloadServiceCreated");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            string = this.bdpAppContext.getApplicationContext().getResources().getString(R.string.__res_0x7f115d13);
            Intrinsics.checkNotNullExpressionValue(string, "bdpAppContext.applicatio…me_uc_move_to_background)");
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.dow.abs20", "dis2bacgrobuts", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            String str = this.sTAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getString error:");
            sb.append(e.getMessage());
            BdpLogger.e(str, StringBuilderCache.release(sb));
            string = "稍后再玩";
        }
        ((MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class)).showPlayAgainLaterViewVisibility(string, 0, new InterfaceC492940JEr() { // from class: com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset.dispatchBackGroundButtonShow.1
            @Override // X.InterfaceC492940JEr
            public void btnClick() throws JSONException {
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (!booleanRef2.element) {
                    booleanRef2.element = true;
                    this.reportEvent("mp_unity_silent_download_btn_click");
                    this.playAgainLater();
                }
            }
        });
        reportEvent("mp_unity_silent_download_btn_show");
    }

    public final void setHasCLickPlayAgain(boolean z) {
        this.hasCLickPlayAgain = z;
    }

    public final void reportEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String appId = this.bdpAppContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            jSONObject.put("mp_id", appId);
            jSONObject.put("mp_name", this.bdpAppContext.getAppInfo().getAppName());
            MiniAppFileDao miniAppFileDao = this.fileDao;
            C473750IbC.LIZIZ(miniAppFileDao.schema, miniAppFileDao.metaInfo, str, C472290IXg.LIZIZ(miniAppFileDao).LIZ, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.dow.abs20", "re", "org/json/JSONException", ProfileManager.VERSION);
            String str2 = this.sTAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSONObject put error:");
            sb.append(e.getMessage());
            BdpLogger.e(str2, StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPrepareStartUpAssetsReady(StarkLocations locations) {
        Intrinsics.checkNotNullParameter(locations, "locations");
        ((MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(NativeGameLoadingState.LINK_SO_END.getProgress());
        BdpLogger.i(this.sTAG, "onPrepareStartUpAssetsSuccess");
        if (!C489900J2z.LIZ().LJIILL()) {
            C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
            Intrinsics.checkNotNull(c473420IafLIZ);
            c473420IafLIZ.LJFF("load_success");
            C473750IbC.LJFF(this.bdpAppContext, "success", c473420IafLIZ.LIZIZ, c473420IafLIZ.LIZ(), c473420IafLIZ.LIZIZ(), c473420IafLIZ.LIZLLL(), "success", c473420IafLIZ.LJIIIIZZ, c473420IafLIZ.LJ());
            IAppInfo appInfo = this.bdpAppContext.getAppInfo();
            if (appInfo.getAppId() != null) {
                String appId = appInfo.getAppId();
                Intrinsics.checkNotNull(appId);
                C473460Iaj c473460Iaj = new C473460Iaj(appId, appInfo.getAppName(), appInfo.getIcon(), appInfo.getVersion(), appInfo.getVersionType().name(), String.valueOf(appInfo.getExtraJson()));
                C473450Iai c473450Iai = C473450Iai.LIZ;
                synchronized (c473450Iai) {
                    List<C473460Iaj> listLIZ = c473450Iai.LIZ();
                    Iterator it = ((ArrayList) listLIZ).iterator();
                    C473460Iaj c473460Iaj2 = null;
                    while (it.hasNext()) {
                        C473460Iaj c473460Iaj3 = (C473460Iaj) it.next();
                        if (TextUtils.equals(c473460Iaj.LIZ, c473460Iaj3.LIZ)) {
                            c473460Iaj2 = c473460Iaj3;
                        }
                    }
                    BdpLogger.d("ScGameInfoCenter", "onGameInstalled, ", c473460Iaj);
                    TypeIntrinsics.asMutableCollection(listLIZ).remove(c473460Iaj2);
                    ((ArrayList) listLIZ).add(c473460Iaj);
                    C473450Iai.LIZJ(listLIZ);
                }
            }
        }
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPackageDownloadError(String url, String errMsg) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        showReStartGameBtn(LoadingErrorCode.PACKAGE_DOWNLOAD_ERROR, null, "Package download error");
        String str = this.sTAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPackageDownloadError: url(");
        sb.append(url);
        sb.append(") msg(");
        sb.append(errMsg);
        sb.append(')');
        BdpLogger.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPackageDownloadSuccess(String url, String filePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        BdpLogger.d(this.sTAG, "onPackageDownloadSuccess");
        BdpLogger.i(this.sTAG, "Retry get settings from cache in onPackageDownloadSuccess");
        ((MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(NativeGameLoadingState.PKG_DOWNLOAD_SUCCESS.getProgress());
    }

    public AbsNativePackageAsset(BdpAppContext bdpAppContext, MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.bdpAppContext = bdpAppContext;
        this.fileDao = fileDao;
        this.sTAG = "AbsNativePackageAssetLoad";
        if ((C481000Imt.LIZ(HostAppInfoUtil.getHostInfo().getAppId()) || C481000Imt.LIZIZ(HostAppInfoUtil.getHostInfo().getAppId())) && ((UserInfoManager) bdpAppContext.getService(UserInfoManager.class)).isLogin()) {
            Object objLIZ = C472370IXo.LIZ("enable_service_download", Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(objLIZ, "get(\n                   …D, true\n                )");
            this.canShowAfterPlayView = ((Boolean) objLIZ).booleanValue();
        }
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType messageType, StarkLocations starkLocations) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        BdpLogger.d(this.sTAG, "onPreparingMessage");
        if (LaunchSchedulerListener.PrepareMessageType.UNZIPPING_START == messageType) {
            ((MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(NativeGameLoadingState.UN_ZIP_START.getProgress());
        } else {
            if (LaunchSchedulerListener.PrepareMessageType.LINK_START != messageType) {
                return;
            }
            ((MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(NativeGameLoadingState.LINK_SO_START.getProgress());
        }
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPrepareStartUpAssetsError(String errMsg, LaunchSchedulerListener.UCResult errCode) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        ((MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class)).showGameLoadingFail(errCode.toString(), errMsg, this.bdpAppContext.getApplicationContext().getString(R.string.__res_0x7f115d0d), new InterfaceC492940JEr() { // from class: com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset.dispatchPrepareStartUpAssetsError.1
            @Override // X.InterfaceC492940JEr
            public void btnClick() {
                GameReStartUtil.Companion.reStartGame(AbsNativePackageAsset.this.getBdpAppContext());
            }
        });
        String str = this.sTAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrepareStartUpAssetsError ");
        sb.append(errMsg);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            c473420IafLIZ.LJFF("startup_assets_error");
            C473750IbC.LJFF(this.bdpAppContext, "startup_assets_error", c473420IafLIZ.LIZIZ, c473420IafLIZ.LIZ(), c473420IafLIZ.LIZIZ(), c473420IafLIZ.LIZLLL(), errMsg, c473420IafLIZ.LJIIIIZZ, c473420IafLIZ.LJ());
        }
        MiniAppFileDao miniAppFileDao = this.fileDao;
        UcMonitor.LJI(miniAppFileDao.schema, miniAppFileDao.metaInfo, "prepare_startup_assets_error", errCode.toString(), errMsg);
    }

    public final void showReStartGameBtn(LoadingErrorCode code, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(code, "code");
        MiniGameLaunchViewService miniGameLaunchViewService = (MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class);
        String strValueOf = String.valueOf(code.getValue());
        if (str2 == null) {
            str3 = "游戏启动失败，无法进入游戏";
        } else {
            str3 = str2;
        }
        miniGameLaunchViewService.showGameLoadingFail(strValueOf, str3, "重试", new InterfaceC492940JEr() { // from class: com.bytedance.minigame.nativegame.downloader.AbsNativePackageAsset.showReStartGameBtn.1
            @Override // X.InterfaceC492940JEr
            public void btnClick() {
                GameReStartUtil.Companion.reStartGame(AbsNativePackageAsset.this.getBdpAppContext());
            }
        });
        if (code == LoadingErrorCode.PACKAGE_DOWNLOAD_ERROR) {
            return;
        }
        GameTimeline gameTimeline = (GameTimeline) this.bdpAppContext.getService(GameTimeline.class);
        if (str == null) {
            str = "";
        }
        LoadFailedType.MiniGameInitError miniGameInitError = LoadFailedType.MiniGameInitError.INSTANCE;
        if (str2 == null) {
            str2 = "game launch failed";
        }
        gameTimeline.loadFailed(str, miniGameInitError, str2, code.getValue());
    }

    @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
    public void dispatchPackageDownloadProgress(String url, int i, long j, long j2) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(url, "url");
        BdpLogger.d(this.sTAG, "onPackageDownloadProgress");
        ((MiniGameLaunchViewService) this.bdpAppContext.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress((int) ((i / 100.0f) * (NativeGameLoadingState.PKG_DOWNLOAD_SUCCESS.getProgress() - NativeGameLoadingState.PKG_DOWNLOAD_START.getProgress())));
        if (i > 75 && this.canShowAfterPlayView) {
            dispatchBackGroundButtonHide();
        }
    }
}
