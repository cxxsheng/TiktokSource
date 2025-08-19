package com.ss.android.downloadlib.addownload.chain.intercept;

import android.text.TextUtils;
import com.ss.android.download.api.ITTDownloadIntercept;
import com.ss.android.download.api.config.IDownloadButtonClickListener;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadHelper;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager;
import com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper;
import com.ss.android.downloadlib.addownload.chain.tools.TTDownloadBusinessTool;
import com.ss.android.downloadlib.addownload.manager.DownloadStartHelper;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.RealChainInfo;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.Chain;
import com.ss.android.downloadlib.utils.DirUtils;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.PermissionUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.downloader.downloader.DownloadProcessDispatcher;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdBeginDownloadIntercept implements ITTDownloadIntercept {

    public interface IPreHandleDownloadCallback {
        void onHandleFinish(boolean z);
    }

    @Override // com.ss.android.download.api.ITTDownloadIntercept
    public String getTag() {
        return "BEGIN_DOWNLOAD_APP";
    }

    /* renamed from: com.ss.android.downloadlib.addownload.chain.intercept.AdBeginDownloadIntercept$preHandleStartDownload$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430081 implements PermissionUtils.Listener {
        public final /* synthetic */ IPreHandleDownloadCallback $callback;
        public final /* synthetic */ RealChainInfo $realChainInfo;

        @Override // com.ss.android.downloadlib.utils.PermissionUtils.Listener
        public void onGranted() {
            TTDownloaderLogger.INSTANCE.innerLogD(AdBeginDownloadIntercept.this.getTag(), "preHandleStartDownload", "用户通过了权限申请");
            this.$callback.onHandleFinish(true);
        }

        @Override // com.ss.android.downloadlib.utils.PermissionUtils.Listener
        public void onDenied(String str) {
            TTDownloaderLogger.INSTANCE.innerLogD(AdBeginDownloadIntercept.this.getTag(), "preHandleStartDownload", "用户拒绝了权限申请,不能开始下载");
            DownloadDispatcher downloadDispatcher = DownloadDispatcher.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(downloadDispatcher, "DownloadDispatcher.getInstance()");
            downloadDispatcher.getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.chain.intercept.AdBeginDownloadIntercept$preHandleStartDownload$1$onDenied$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class, null);
                    if (iAdHostUIProvider != null) {
                        iAdHostUIProvider.showToast(1, this.this$0.$realChainInfo.getContext(), this.this$0.$realChainInfo.getNativeDownloadModel().getModel(), "您已禁止使用存储权限，请授权后再下载", null, 1);
                    }
                    AdEventHandler adEventHandler = AdEventHandler.getInstance();
                    AdDownloadModel model = this.this$0.$realChainInfo.getNativeDownloadModel().getModel();
                    Intrinsics.checkExpressionValueIsNotNull(model, "realChainInfo.nativeDownloadModel.model");
                    adEventHandler.sendEvent(model.getId(), 1);
                    AdEventHandler.getInstance().sendUserEvent("bdal_download_storage_deny", new JSONObject(), this.this$0.$realChainInfo.getNativeDownloadModel());
                    this.this$0.$callback.onHandleFinish(false);
                }
            });
        }

        public C2430081(IPreHandleDownloadCallback iPreHandleDownloadCallback, RealChainInfo realChainInfo) {
            this.$callback = iPreHandleDownloadCallback;
            this.$realChainInfo = realChainInfo;
        }
    }

    private final boolean downloadButtonClickCallback(RealChainInfo realChainInfo) throws JSONException {
        IDownloadButtonClickListener iDownloadButtonClickListener;
        SoftReference<IDownloadButtonClickListener> downloadButtonClickListener = realChainInfo.getDownloadButtonClickListener();
        if (downloadButtonClickListener != null && downloadButtonClickListener.get() != null) {
            SoftReference<IDownloadButtonClickListener> downloadButtonClickListener2 = realChainInfo.getDownloadButtonClickListener();
            if (downloadButtonClickListener2 != null && (iDownloadButtonClickListener = downloadButtonClickListener2.get()) != null) {
                iDownloadButtonClickListener.handleComplianceDialog(true);
            }
            realChainInfo.setDownloadButtonClickListener(null);
            return true;
        }
        TTDownloaderMonitor.inst().monitorPathError("mDownloadButtonClickListener has recycled");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean needRequestPermission(com.ss.android.downloadlib.addownload.model.RealChainInfo r8) {
        /*
            r7 = this;
            org.json.JSONObject r2 = com.ss.android.downloadlib.utils.DownloadSettingUtils.getAdSettingJson()
            r6 = 1
            r1 = 0
            if (r2 == 0) goto L2a
            java.lang.String r0 = "enable_request_permission_opt"
            int r0 = r2.optInt(r0, r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L12:
            com.ss.android.downloadad.api.model.NativeDownloadModel r0 = r8.getNativeDownloadModel()
            java.lang.String r5 = r0.getFilePath()
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r4 = 0
            if (r0 == 0) goto L2c
            if (r2 == 0) goto L2c
            int r0 = r2.intValue()
            if (r0 != r6) goto L2c
            return r4
        L2a:
            r2 = r1
            goto L12
        L2c:
            r3 = 2
            if (r5 == 0) goto L47
            java.io.File r2 = android.os.Environment.getDataDirectory()
            java.lang.String r0 = "Environment.getDataDirectory()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            java.lang.String r2 = r2.getAbsolutePath()
            java.lang.String r0 = "Environment.getDataDirectory().absolutePath"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r5, r2, r4, r3, r1)
            if (r0 == r6) goto L77
        L47:
            android.content.Context r2 = com.ss.android.downloadlib.addownload.GlobalInfo.getContext()
            java.lang.String r0 = "GlobalInfo.getContext()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(r2)
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.getParent()
            if (r0 == 0) goto L66
            if (r5 == 0) goto L66
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r5, r0, r4, r3, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L66:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L77
            com.ss.android.downloadlib.utils.PermissionUtils r0 = com.ss.android.downloadlib.utils.PermissionUtils.INSTANCE
            boolean r0 = r0.checkPermissionForStartDownload()
            r0 = r0 ^ 1
            return r0
        L77:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.chain.intercept.AdBeginDownloadIntercept.needRequestPermission(com.ss.android.downloadlib.addownload.model.RealChainInfo):boolean");
    }

    private final void setDownloadFilePath(RealChainInfo realChainInfo) {
        TTDownloadSettingsModel tTDownloadSettingsModel;
        TTDownloadSettingsModel tTDownloadSettingsModel2;
        if (!PermissionUtils.whetherNeedOptReadWritePermission()) {
            if (!PermissionUtils.hasPermission("android.permission.WRITE_EXTERNAL_STORAGE") && !realChainInfo.getNativeDownloadModel().enableNewActivity()) {
                String defaultExtPrivatePath = DownloadDirUtils.getDefaultExtPrivatePath();
                AdDownloadModel model = realChainInfo.getNativeDownloadModel().getModel();
                Intrinsics.checkExpressionValueIsNotNull(model, "realChainInfo.nativeDownloadModel.model");
                if (model.isAd() && (tTDownloadSettingsModel2 = TTDownloadSettingsAdapter.INSTANCE.get()) != null && tTDownloadSettingsModel2.getEnableBusinessDownloadFile() == 1) {
                    String businessPrivatePath = DirUtils.getBusinessPrivatePath();
                    if (!TextUtils.isEmpty(businessPrivatePath)) {
                        defaultExtPrivatePath = businessPrivatePath;
                    }
                }
                realChainInfo.getNativeDownloadModel().getModel().setFilePath(defaultExtPrivatePath);
                return;
            }
            return;
        }
        if (PermissionUtils.hasPermission("android.permission.READ_MEDIA_IMAGES") || PermissionUtils.hasPermission("android.permission.READ_MEDIA_AUDIO") || PermissionUtils.hasPermission("android.permission.READ_MEDIA_VIDEO") || realChainInfo.getNativeDownloadModel().enableNewActivity()) {
            return;
        }
        String defaultExtPrivatePath2 = DownloadDirUtils.getDefaultExtPrivatePath();
        AdDownloadModel model2 = realChainInfo.getNativeDownloadModel().getModel();
        Intrinsics.checkExpressionValueIsNotNull(model2, "realChainInfo.nativeDownloadModel.model");
        if (model2.isAd() && (tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get()) != null && tTDownloadSettingsModel.getEnableBusinessDownloadFile() == 1) {
            String businessPrivatePath2 = DirUtils.getBusinessPrivatePath();
            if (!TextUtils.isEmpty(businessPrivatePath2)) {
                defaultExtPrivatePath2 = businessPrivatePath2;
            }
        }
        realChainInfo.getNativeDownloadModel().getModel().setFilePath(defaultExtPrivatePath2);
    }

    private final void preHandleStartDownload(RealChainInfo realChainInfo, IPreHandleDownloadCallback iPreHandleDownloadCallback) {
        String str;
        setDownloadFilePath(realChainInfo);
        if (needRequestPermission(realChainInfo)) {
            if (PermissionUtils.whetherNeedOptReadWritePermission()) {
                str = "android.permission.READ_MEDIA_IMAGES";
            } else {
                str = "android.permission.READ_EXTERNAL_STORAGE";
            }
            PermissionUtils.request(new String[]{str}, new C2430081(iPreHandleDownloadCallback, realChainInfo));
            return;
        }
        iPreHandleDownloadCallback.onHandleFinish(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String generateDownloadSavePath(com.ss.android.downloadlib.addownload.model.RealChainInfo r7, com.ss.android.socialbase.downloader.setting.DownloadSetting r8) throws java.lang.Throwable {
        /*
            r6 = this;
            com.ss.android.downloadlib.addownload.DownloadHelper r0 = r7.getHelper()
            java.lang.String r2 = r0.getFileSavePath(r8)
            java.lang.String r0 = "realChainInfo.helper.getFileSavePath(setting)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L6f
            r3 = 2
            r0 = 0
            java.lang.String r1 = "/"
            r5 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r2, r1, r5, r3, r0)
            if (r0 == 0) goto L6f
            kotlin.text.Regex r0 = new kotlin.text.Regex
            r0.<init>(r1)
            java.util.List r4 = r0.split(r2, r5)
            boolean r0 = r4.isEmpty()
            r3 = 1
            if (r0 != 0) goto L7b
            int r0 = r4.size()
            java.util.ListIterator r1 = r4.listIterator(r0)
        L36:
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r1.previous()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 == 0) goto L36
            int r0 = r1.nextIndex()
            int r0 = r0 + 1
            java.util.List r1 = kotlin.collections.CollectionsKt.take(r4, r0)
        L52:
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.Object[] r0 = r1.toArray(r0)
            if (r0 == 0) goto L80
            java.lang.String[] r0 = (java.lang.String[]) r0
            r1 = r0[r3]
            java.lang.String r0 = "content:"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L6f
            java.lang.String r1 = r2.substring(r3)
            java.lang.String r0 = "(this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
        L6f:
            com.ss.android.downloadad.api.model.NativeDownloadModel r0 = r7.getNativeDownloadModel()
            com.ss.android.downloadad.api.download.AdDownloadModel r0 = r0.getModel()
            r0.setFilePath(r2)
            return r2
        L7b:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L52
        L80:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T>"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.chain.intercept.AdBeginDownloadIntercept.generateDownloadSavePath(com.ss.android.downloadlib.addownload.model.RealChainInfo, com.ss.android.socialbase.downloader.setting.DownloadSetting):java.lang.String");
    }

    @Override // com.ss.android.download.api.ITTDownloadIntercept
    public void doProcess(ITTDownloadIntercept.Chain chain, int i) {
        Boolean boolNeedSendClickEvent;
        AdDownloadController controller;
        ITTDownloadIntercept.ChainInfo info = chain.getInfo();
        if (info != null) {
            RealChainInfo realChainInfo = (RealChainInfo) info;
            if (realChainInfo.getReDownloadSign()) {
                boolNeedSendClickEvent = Boolean.FALSE;
            } else {
                boolNeedSendClickEvent = TTDownloadBusinessTool.INSTANCE.needSendClickEvent(realChainInfo);
            }
            ITTDownloadIntercept.ChainInfo info2 = chain.getInfo();
            if (info2 != null) {
                ((RealChainInfo) info2).setSendClickEvent(boolNeedSendClickEvent);
                boolean zBooleanValue = false;
                if (!realChainInfo.getReDownloadSign() && TTDownloadBusinessTool.INSTANCE.needBeginDownload(realChainInfo)) {
                    ModelManager.getInstance().putNativeModel(realChainInfo.getNativeDownloadModel());
                    TTDownloadBusinessTool tTDownloadBusinessTool = TTDownloadBusinessTool.INSTANCE;
                    if (tTDownloadBusinessTool.needOpenWeb(realChainInfo)) {
                        if (Intrinsics.areEqual(tTDownloadBusinessTool.needSendClickEvent(realChainInfo), Boolean.TRUE)) {
                            AdEventHandler adEventHandler = AdEventHandler.getInstance();
                            AdDownloadModel model = realChainInfo.getNativeDownloadModel().getModel();
                            Intrinsics.checkExpressionValueIsNotNull(model, "realInfo.nativeDownloadModel.model");
                            adEventHandler.sendClickEvent(model.getId(), 2);
                        }
                        TTDownloaderLogger.INSTANCE.innerLogD(getTag(), "doProcess", "需要跳转兜底落地页，不需要开始下载");
                        chain.proceed("LANDING_PAGE");
                        return;
                    }
                    if (realChainInfo.isNormalScene()) {
                        TTDownloaderLogger.INSTANCE.innerLogD(getTag(), "doProcess", "外卡场景，第一次下载");
                        if (realChainInfo.getNativeDownloadModel().isAd() && realChainInfo.getDownloadButtonClickListener() != null) {
                            if (downloadButtonClickCallback(realChainInfo) && (controller = realChainInfo.getNativeDownloadModel().getController()) != null && controller.isAutoDownloadOnCardShow()) {
                                if (boolNeedSendClickEvent != null) {
                                    zBooleanValue = boolNeedSendClickEvent.booleanValue();
                                }
                                innerStartDownload(zBooleanValue, true, realChainInfo, chain);
                                return;
                            }
                            return;
                        }
                        if (boolNeedSendClickEvent != null) {
                            zBooleanValue = boolNeedSendClickEvent.booleanValue();
                        }
                        innerStartDownload(zBooleanValue, true, realChainInfo, chain);
                        return;
                    }
                    TTDownloaderLogger.INSTANCE.innerLogD(getTag(), "doProcess", "落地页场景，由于已经前置处理了合规相关的逻辑，在此处可直接执行开始下载的逻辑");
                    if (boolNeedSendClickEvent != null) {
                        zBooleanValue = boolNeedSendClickEvent.booleanValue();
                    }
                    innerStartDownload(zBooleanValue, true, realChainInfo, chain);
                    return;
                }
                if (realChainInfo.getDownloadInfo() != null && realChainInfo.getDownloadInfo().getStatus() != -3 && !DownloadProcessDispatcher.getInstance().canResume(realChainInfo.getDownloadInfo().getId())) {
                    innerStartDownload(false, false, realChainInfo, chain);
                    return;
                } else if (realChainInfo.getDownloadInfo() != null && DownloadFileUtils.isMediaUri(realChainInfo.getDownloadInfo().getSavePath()) && !DownloadFileUtils.checkUriInsert(realChainInfo.getDownloadInfo().getSavePath())) {
                    innerStartDownload(false, false, realChainInfo, chain);
                    return;
                } else {
                    chain.proceed(i);
                    return;
                }
            }
            throw new TypeCastException("null cannot be cast to non-null type com.ss.android.downloadlib.addownload.model.RealChainInfo");
        }
        throw new TypeCastException("null cannot be cast to non-null type com.ss.android.downloadlib.addownload.model.RealChainInfo");
    }

    public final void handleDownloadStart(final RealChainInfo realChainInfo, final boolean z, final ITTDownloadIntercept.Chain chain) throws Throwable {
        boolean z2;
        if (DownloadSettingUtils.getSetting(realChainInfo.getNativeDownloadModel()).optInt("start_download_to_sub_thread", 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator it = DownloadHelper.getDownloadListeners(DownloadStatusChangeListener.class, realChainInfo.getStatusChangeListenerMap()).iterator();
        while (it.hasNext()) {
            ((DownloadStatusChangeListener) it.next()).onDownloadStart(realChainInfo.getNativeDownloadModel().getModel(), realChainInfo.getNativeDownloadModel().getController());
        }
        DownloadSetting setting = DownloadSettingUtils.getSetting(realChainInfo.getNativeDownloadModel());
        Intrinsics.checkExpressionValueIsNotNull(setting, "DownloadSettingUtils.get…Info.nativeDownloadModel)");
        final AppTaskBuilder appTaskBuilderGenerateAppTaskBuilder = DownloadStartHelper.INSTANCE.generateAppTaskBuilder(realChainInfo.getContext(), realChainInfo.getNativeDownloadModel(), setting, generateDownloadSavePath(realChainInfo, setting), realChainInfo.getDownloadProcessListener(), realChainInfo.getDownloadExtraInfo());
        if (z2) {
            Chain.createOnIo(new Chain.IRun() { // from class: com.ss.android.downloadlib.addownload.chain.intercept.AdBeginDownloadIntercept.handleDownloadStart.1
                @Override // com.ss.android.downloadlib.utils.Chain.IRun
                /* renamed from: run, reason: collision with other method in class */
                public /* bridge */ /* synthetic */ Object mo769run(Object obj) {
                    return Integer.valueOf(run(obj));
                }

                public final int run(Object obj) {
                    return DownloadInsideHelper.addDownloadTaskWithNewDownloader(realChainInfo.getNativeDownloadModel(), DownloadInsideHelper.shouldAddToDownloadManage(realChainInfo.getNativeDownloadModel()), appTaskBuilderGenerateAppTaskBuilder, realChainInfo.getDownloadExtraInfo());
                }
            }, null).nextOnMain(new Chain.IRun() { // from class: com.ss.android.downloadlib.addownload.chain.intercept.AdBeginDownloadIntercept.handleDownloadStart.2
                @Override // com.ss.android.downloadlib.utils.Chain.IRun
                /* renamed from: run */
                public /* bridge */ /* synthetic */ Object mo769run(Object obj) throws JSONException {
                    run((Integer) obj);
                    return Unit.INSTANCE;
                }

                public final void run(Integer downloadId) throws JSONException {
                    AdBeginDownloadIntercept adBeginDownloadIntercept = AdBeginDownloadIntercept.this;
                    Intrinsics.checkExpressionValueIsNotNull(downloadId, "downloadId");
                    adBeginDownloadIntercept.handleDownloadStartFinish(downloadId.intValue(), z, realChainInfo, chain);
                }
            }).start();
        } else {
            handleDownloadStartFinish(DownloadInsideHelper.addDownloadTaskWithNewDownloader(realChainInfo.getNativeDownloadModel(), DownloadInsideHelper.shouldAddToDownloadManage(realChainInfo.getNativeDownloadModel()), appTaskBuilderGenerateAppTaskBuilder, realChainInfo.getDownloadExtraInfo()), z, realChainInfo, chain);
        }
        String externalSavePath = appTaskBuilderGenerateAppTaskBuilder.getExternalSavePath();
        if (setting.optInt("enable_external_ttdownload", 0) == 1 && !TextUtils.isEmpty(externalSavePath)) {
            realChainInfo.getNativeDownloadModel().getModel().setFilePath(externalSavePath);
        }
    }

    private final void innerStartDownload(boolean z, final boolean z2, final RealChainInfo realChainInfo, final ITTDownloadIntercept.Chain chain) {
        TTDownloaderLogger.INSTANCE.innerLogD(getTag(), "innerStartDownload", "处理开始下载的逻辑");
        if (z) {
            AdEventHandler adEventHandler = AdEventHandler.getInstance();
            AdDownloadModel model = realChainInfo.getNativeDownloadModel().getModel();
            Intrinsics.checkExpressionValueIsNotNull(model, "realChainInfo.nativeDownloadModel.model");
            adEventHandler.sendClickEvent(model.getId(), 2);
        }
        preHandleStartDownload(realChainInfo, new IPreHandleDownloadCallback() { // from class: com.ss.android.downloadlib.addownload.chain.intercept.AdBeginDownloadIntercept.innerStartDownload.1
            @Override // com.ss.android.downloadlib.addownload.chain.intercept.AdBeginDownloadIntercept.IPreHandleDownloadCallback
            public void onHandleFinish(boolean z3) throws Throwable {
                if (z3) {
                    TTDownloaderLogger.INSTANCE.innerLogD(AdBeginDownloadIntercept.this.getTag(), "innerStartDownload", "通过了权限检查,可以开始下载了");
                    AdBeginDownloadIntercept.this.handleDownloadStart(realChainInfo, z2, chain);
                }
            }
        });
    }

    public final void handleDownloadStartFinish(int i, boolean z, RealChainInfo realChainInfo, ITTDownloadIntercept.Chain chain) throws JSONException {
        if (i != 0) {
            NativeDownloadModel nativeDownloadModel = realChainInfo.getNativeDownloadModel();
            if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeDownloadModel)) {
                DownloadTaskQueueManagementManager.getInstance().handleDownloadStart(nativeDownloadModel);
            }
            if (z) {
                if (nativeDownloadModel.getDownloadStartDate() == 0) {
                    nativeDownloadModel.getModel().setDownloadStartDate(System.currentTimeMillis());
                }
                if (nativeDownloadModel.getIsOrderDownload() == 1 && DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("order_download_message_retain_opt", 0) == 1 && DownloadSettingUtils.checkPackageNameEnableOrderMessage(nativeDownloadModel)) {
                    OrderDownloaderRetainHelper.getInstance().showOrderDownloadUnInstalledMessage(nativeDownloadModel, i);
                }
                if (realChainInfo.getDownloadInfo() != null) {
                    AdEventHandler.getInstance().sendUserEvent("bdal_click_start_with_download_info", new JSONObject(), nativeDownloadModel);
                }
                realChainInfo.getHelper().sendClickStartEventAfterReceivedProgress();
            }
        } else {
            DownloadInfo infoFailed = new DownloadInfo.Builder(realChainInfo.getNativeDownloadModel().getDownloadUrl()).build();
            Intrinsics.checkExpressionValueIsNotNull(infoFailed, "infoFailed");
            infoFailed.setStatus(-1);
            DownloadStartHelper.INSTANCE.sendUiChangeMessage(realChainInfo);
            AdEventHandler adEventHandler = AdEventHandler.getInstance();
            AdDownloadModel model = realChainInfo.getNativeDownloadModel().getModel();
            Intrinsics.checkExpressionValueIsNotNull(model, "realChainInfo.nativeDownloadModel.model");
            adEventHandler.sendDownloadFailedEvent(model.getId(), new BaseException(2, "start download failed, id=0"));
            TTDownloaderMonitor.inst().monitorPathError("beginDownloadWithNewDownloader");
        }
        if (DownloadInsideHelper.shouldResponseItemClick(DownloadStartHelper.INSTANCE.isDownloadStarted(realChainInfo), realChainInfo.getNativeDownloadModel())) {
            chain.proceed("LANDING_PAGE");
        }
    }
}
