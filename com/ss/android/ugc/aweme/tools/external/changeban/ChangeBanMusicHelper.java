package com.ss.android.ugc.aweme.tools.external.changeban;

import X.C0G0D;
import X.C20737715ye;
import X.C21629519e6;
import X.C427350GiY;
import X.C427410Gie;
import X.C427420Gif;
import X.HandlerC1345470l0Y;
import android.app.Activity;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.SlidesConfig;
import com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS42S1300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class ChangeBanMusicHelper {
    public Activity LIZ;
    public Aweme LIZIZ;
    public DoubleBallLoadingDialog LIZJ;
    public List<String> LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIJ;
    public Integer LJIIJJI;
    public Integer LJIIL;
    public Integer LJIILIIL;
    public Boolean LJIILL;
    public String LJIILLIIL;
    public int LJIIZILJ;
    public final HandlerC1345470l0Y LJIJ;
    public final C427350GiY LJIJI;
    public final List<String> LJIIIIZZ = new ArrayList();
    public final List<SlidesConfig> LJIIIZ = new ArrayList();
    public List<Integer> LJIILJJIL = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0GiY] */
    public ChangeBanMusicHelper() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0l0Y
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                DoubleBallLoadingDialog.CancelType cancelType;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 0 && this.r.LIZJ == null) {
                    if (ABManager.getInstance().getBooleanValue(true, "ban_music_change_loading_support_cancel", 31744, true)) {
                        cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                    } else {
                        cancelType = DoubleBallLoadingDialog.CancelType.GONE;
                    }
                    ChangeBanMusicHelper changeBanMusicHelper = this.r;
                    C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                    Activity activity = changeBanMusicHelper.LIZ;
                    Activity activity2 = null;
                    if (activity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        activity = null;
                    }
                    final ChangeBanMusicHelper changeBanMusicHelper2 = this.r;
                    InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0GiX
                        @Override // X.InterfaceC1655406Tl
                        public final void LIZ() {
                            DoubleBallLoadingDialog doubleBallLoadingDialog = changeBanMusicHelper2.LIZJ;
                            if (doubleBallLoadingDialog != null) {
                                doubleBallLoadingDialog.dismiss();
                            }
                            if (ABManager.getInstance().getBooleanValue(true, "ban_music_change_loading_support_cancel", 31744, true)) {
                                ChangeBanMusicHelper changeBanMusicHelper3 = changeBanMusicHelper2;
                                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(changeBanMusicHelper3.LJIIJJI, changeBanMusicHelper3.LJIIL, changeBanMusicHelper3.LJIILIIL);
                                ChangeBanMusicHelper changeBanMusicHelper4 = changeBanMusicHelper2;
                                listMutableListOf.addAll(changeBanMusicHelper4.LJIILJJIL);
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : listMutableListOf) {
                                    Integer num = (Integer) obj;
                                    if (num == null || !DownloadServiceManager.INSTANCE.getDownloadService().isDownloading(num.intValue())) {
                                        break;
                                    } else {
                                        arrayList.add(obj);
                                    }
                                }
                                DownloadServiceManager.INSTANCE.getDownloadService().cancelAll(arrayList);
                                changeBanMusicHelper4.LJFF(null);
                            }
                        }
                    };
                    c1345490l0a.getClass();
                    changeBanMusicHelper.LIZJ = C1345490l0a.LIZIZ(activity, cancelType, interfaceC1655406Tl);
                    DoubleBallLoadingDialog doubleBallLoadingDialog = this.r.LIZJ;
                    if (doubleBallLoadingDialog != null) {
                        doubleBallLoadingDialog.setIndeterminate(true);
                    }
                    ChangeBanMusicHelper changeBanMusicHelper3 = this.r;
                    DoubleBallLoadingDialog doubleBallLoadingDialog2 = changeBanMusicHelper3.LIZJ;
                    if (doubleBallLoadingDialog2 != null) {
                        Activity activity3 = changeBanMusicHelper3.LIZ;
                        if (activity3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        } else {
                            activity2 = activity3;
                        }
                        doubleBallLoadingDialog2.setMessage(activity2.getResources().getString(R.string.__res_0x7f1126bd));
                    }
                    DoubleBallLoadingDialog doubleBallLoadingDialog3 = this.r.LIZJ;
                    if (doubleBallLoadingDialog3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog3);
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ChangeBanMusicHelper_<init>_mHandler");
        this.LJIJ = (HandlerC1345470l0Y) transmitHandler;
        this.LJIJI = new IRecordService.UICallback() { // from class: X.0GiY
            @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService.UICallback
            public final boolean checkCanceled() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService.UICallback
            public final void preSuccess() {
                ChangeBanMusicHelper changeBanMusicHelper = this.LIZ;
                changeBanMusicHelper.getClass();
                Worker.postMain(new RunnableC427360GiZ(changeBanMusicHelper));
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService.UICallback
            public final void postSuccess() {
                ChangeBanMusicHelper changeBanMusicHelper = this.LIZ;
                changeBanMusicHelper.getClass();
                Worker.postMain(new RunnableC427360GiZ(changeBanMusicHelper));
                if (C427410Gie.LIZ()) {
                    return;
                }
                Activity activity = this.LIZ.LIZ;
                if (activity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    activity = null;
                }
                final ChangeBanMusicHelper changeBanMusicHelper2 = this.LIZ;
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0Gib
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final ChangeBanMusicHelper changeBanMusicHelper3 = changeBanMusicHelper2;
                        changeBanMusicHelper3.LJIJ.postDelayed(new Runnable() { // from class: X.0Gic
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Activity activity2 = changeBanMusicHelper3.LIZ;
                                Activity activity3 = null;
                                if (activity2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    activity2 = null;
                                }
                                if (!activity2.isFinishing()) {
                                    Activity activity4 = changeBanMusicHelper3.LIZ;
                                    if (activity4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("context");
                                    } else {
                                        activity3 = activity4;
                                    }
                                    activity3.finish();
                                }
                            }
                        }, 100L);
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService.UICallback
            public final void preFail(int i) {
                this.LIZ.LJFF(null);
                this.LIZ.LJII(i, "download fail cause preFail", false);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService.UICallback
            public final void postFail(List<String> failJobList) {
                Intrinsics.checkNotNullParameter(failJobList, "failJobList");
                ChangeBanMusicHelper changeBanMusicHelper = this.LIZ;
                Activity activity = changeBanMusicHelper.LIZ;
                if (activity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    activity = null;
                }
                changeBanMusicHelper.LJFF(activity.getString(R.string.__res_0x7f112623));
                this.LIZ.LJII(-100002, "download fail cause postFail", false);
            }
        };
    }

    public final void LJFF(final String str) {
        Worker.postMain(new Runnable() { // from class: X.0Gia
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ChangeBanMusicHelper changeBanMusicHelper = this.a;
                changeBanMusicHelper.getClass();
                Worker.postMain(new RunnableC427360GiZ(changeBanMusicHelper));
                Activity activity = null;
                if (str != null) {
                    Activity activity2 = this.a.LIZ;
                    if (activity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    } else {
                        activity = activity2;
                    }
                    DmtToast.makeNegativeToast(activity.getApplicationContext(), str).show();
                    return;
                }
                Activity activity3 = this.a.LIZ;
                if (activity3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    activity = activity3;
                }
                DmtToast.makeNegativeToast(activity.getApplicationContext(), R.string.__res_0x7f112620).show();
            }
        });
    }

    public static boolean LIZ(Aweme aweme) {
        List<ImageUrlStruct> list;
        List<ImageUrlStruct> list2;
        ImageUrlStruct imageUrlStruct;
        if (C21629519e6.LJJJLL(aweme) || (aweme != null && aweme.getAwemeType() == 68 && (list = aweme.images) != null && list.size() == 1 && (list2 = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null && imageUrlStruct.clipType == 5)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            com.ss.ugc.aweme.OriginalAudioStruct r0 = r8.originalAudio
            r1 = 0
            r4 = 0
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.playUrl
            if (r0 == 0) goto L7b
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L7b
            java.lang.Object r3 = r0.get(r1)
            java.lang.String r3 = (java.lang.String) r3
        L16:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.ugc.aweme.OriginalAudioStruct r0 = r8.originalAudio
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.playUrl
            if (r0 == 0) goto L79
            java.lang.String r0 = r0.getUri()
        L26:
            java.lang.String r0 = com.bytedance.common.utility.DigestUtils.md5Hex(r0)
            r1.append(r0)
            java.lang.String r0 = ".wav"
            r1.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = "mOutPutDir"
            if (r3 == 0) goto L68
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.LJIIJ
            if (r0 != 0) goto L46
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r4
        L46:
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.LJII = r0
            int r0 = r3.length()
            if (r0 == 0) goto L62
            java.lang.String r0 = r7.LJII
            boolean r0 = com.ss.android.ugc.aweme.video.FileHelper.LIZ(r0)
            if (r0 == 0) goto L7d
            if (r3 == 0) goto L68
        L62:
            int r0 = r3.length()
            if (r0 != 0) goto L70
        L68:
            java.lang.String r2 = "change ban music - downloadVoiceAudio, no voice url"
            r1 = 4
            java.lang.String r0 = "change_ban_music"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
        L70:
            X.0G9o r0 = new X.0G9o
            r0.<init>(r7)
            com.ss.android.cloudcontrol.library.utils.Worker.postWorker(r0)
            return
        L79:
            r0 = r4
            goto L26
        L7b:
            r3 = r4
            goto L16
        L7d:
            com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager r2 = com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager.INSTANCE
            com.ss.android.ugc.aweme.download.component_api.service.IDownloadService r0 = r2.getDownloadService()
            com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask r1 = r0.with(r3)
            com.ss.ugc.aweme.OriginalAudioStruct r0 = r8.originalAudio
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.playUrl
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getUrlList()
            r1.LIZJ(r0)
            r1.name(r5)
            java.lang.String r0 = r7.LJIIJ
            if (r0 != 0) goto Lca
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
        La2:
            r1.savePath(r4)
            r0 = 3
            r1.retryCount(r0)
            r1.LJJIJIIJIL = r0
            java.lang.String r0 = "change_ban_music_voice"
            r1.monitorScene(r0)
            boolean r0 = r2.isAutoRemoveListener()
            r1.autoRemoveListener(r0)
            X.0Gik r0 = new X.0Gik
            r0.<init>()
            r1.subThreadListener(r0)
            int r0 = r1.download()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.LJIIL = r0
            return
        Lca:
            r4 = r0
            goto La2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static List LJIIIIZZ(Aweme aweme, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strLIZ = C20737715ye.LIZ(aweme, (String) it.next());
            if (strLIZ != null) {
                arrayList.add(strLIZ);
            }
        }
        return arrayList;
    }

    public final Object LIZIZ(ImageUrlStruct imageUrlStruct, Continuation<? super String> continuation) {
        final String str;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        List<String> list = imageUrlStruct.urlList;
        Aweme aweme = null;
        if (list != null) {
            str = list.get(0);
        } else {
            str = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DigestUtils.md5Hex(imageUrlStruct.uri));
        sb.append(".jpg");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        String str2 = this.LJIIJ;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOutPutDir");
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        if (str != null && str.length() != 0) {
            if (FileHelper.LIZ(strRelease2)) {
                Result.m1866constructorimpl(strRelease2);
                safeContinuation.resumeWith(strRelease2);
            } else {
                DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
                AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(str);
                absDownloadTaskWith.LIZJ(imageUrlStruct.urlList);
                absDownloadTaskWith.name(strRelease);
                String str3 = this.LJIIJ;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOutPutDir");
                    str3 = null;
                }
                absDownloadTaskWith.savePath(str3);
                absDownloadTaskWith.retryCount(3);
                absDownloadTaskWith.LJJIJIIJIL = 3;
                absDownloadTaskWith.monitorScene("change_ban_music_download_image");
                absDownloadTaskWith.autoRemoveListener(downloadServiceManager.isAutoRemoveListener());
                absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0Gij
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        super.onCanceled(downloadInfo);
                        Continuation<String> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(null);
                        continuation2.resumeWith(null);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("change ban music - downloadImage - cancel, imageUrl=");
                        sb3.append(str);
                        CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb3));
                        this.a.LJI(2, 0, "canceled", str);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onStart(DownloadInfo downloadInfo) {
                        super.onStart(downloadInfo);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("change ban music - downloadImage - start, awemeId=");
                        Aweme aweme2 = this.a.LIZIZ;
                        if (aweme2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("aweme");
                            aweme2 = null;
                        }
                        sb3.append(aweme2.getAid());
                        sb3.append(", imageUrl=");
                        sb3.append(str);
                        sb3.append(", path=");
                        sb3.append(this.a.LJII);
                        CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb3));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        super.onSuccessed(downloadInfo);
                        Continuation<String> continuation2 = safeContinuation;
                        String strLIZ = C427480Gil.LIZ(downloadInfo);
                        Result.m1866constructorimpl(strLIZ);
                        continuation2.resumeWith(strLIZ);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("change ban music - downloadImage - success, imageUrl=");
                        sb3.append(str);
                        CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb3));
                        this.a.LJI(0, 0, "", str);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        int errorCode;
                        String errorMessage;
                        super.onFailed(downloadInfo, baseException);
                        Continuation<String> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(null);
                        continuation2.resumeWith(null);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("change ban music - downloadImage - failed, imageUrl=");
                        sb3.append(str);
                        CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb3));
                        ChangeBanMusicHelper changeBanMusicHelper = this.a;
                        if (baseException != null) {
                            errorCode = baseException.getErrorCode();
                            errorMessage = baseException.getErrorMessage();
                            if (errorMessage == null) {
                            }
                            changeBanMusicHelper.LJI(1, errorCode, errorMessage, str);
                        }
                        errorCode = 0;
                        errorMessage = "";
                        changeBanMusicHelper.LJI(1, errorCode, errorMessage, str);
                    }
                });
                int iDownload = absDownloadTaskWith.download();
                this.LJIILIIL = Boxing.boxInt(iDownload);
                if (C427420Gif.LIZ()) {
                    Aweme aweme2 = this.LIZIZ;
                    if (aweme2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("aweme");
                    } else {
                        aweme = aweme2;
                    }
                    if (LIZ(aweme)) {
                        ((ArrayList) this.LJIILJJIL).add(Boxing.boxInt(iDownload));
                    }
                }
            }
        } else {
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void LJII(int i, String str, boolean z) {
        String str2;
        int i2 = !z ? 1 : 0;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        Aweme aweme = this.LIZIZ;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aweme");
            aweme = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("aweme_id", aweme.getAid());
        eventJsonBuilderNewBuilder.addValuePair("use_type", "replace_music");
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", str);
        List<String> list = this.LIZLLL;
        if (list == null || (str2 = (String) ((ArrayList) list).get(0)) == null) {
            str2 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("video_url", str2);
        TerminalMonitor.monitorStatusRate("original_video_success_rate", i2, eventJsonBuilderNewBuilder.build());
    }

    public final Object LIZJ(Video video, final String str, Continuation<? super String> continuation) {
        List<String> listEmptyList;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (video == null) {
            CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - fetch slides video, video is null");
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        } else {
            VideoUrlModel playAddrH264 = video.getPlayAddrH264();
            if (playAddrH264 != null && !CollectionUtils.isEmpty(playAddrH264.getUrlList())) {
                List listLIZ = C0G0D.LIZ(playAddrH264.getUrlList());
                Aweme aweme = this.LIZIZ;
                if (aweme == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("aweme");
                    aweme = null;
                }
                List listLJIIIIZZ = LJIIIIZZ(aweme, listLIZ);
                if ((!((ArrayList) listLJIIIIZZ).isEmpty()) && listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
                    if (listLJIIIIZZ.size() > 1) {
                        listEmptyList = listLJIIIIZZ.subList(1, listLJIIIIZZ.size());
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    String strMd5Hex = DigestUtils.md5Hex(playAddrH264.getBitRatedRatioUri());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strMd5Hex);
                    sb.append(".mp4");
                    String strRelease = StringBuilderCache.release(sb);
                    DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
                    AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with((String) listLJIIIIZZ.get(0));
                    absDownloadTaskWith.LIZJ(listEmptyList);
                    absDownloadTaskWith.name(strRelease);
                    absDownloadTaskWith.savePath(str);
                    absDownloadTaskWith.retryCount(3);
                    absDownloadTaskWith.LJJIJIIJIL = 3;
                    absDownloadTaskWith.monitorScene("change_ban_music_download_slides_video");
                    absDownloadTaskWith.autoRemoveListener(downloadServiceManager.isAutoRemoveListener());
                    absDownloadTaskWith.subThreadListener(new AbsDownloadListener(this) { // from class: X.0Gii
                        public final /* synthetic */ ChangeBanMusicHelper b;

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onStart(DownloadInfo downloadInfo) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("change ban music - downloadVideoForSlides - start, filePath=");
                            sb2.append(str);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb2));
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onCanceled(DownloadInfo downloadInfo) {
                            super.onCanceled(downloadInfo);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("change ban music - downloadVideoForSlides - cancel, filePath=");
                            sb2.append(str);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb2));
                            this.b.LJII(0, "download cancel", false);
                            Continuation<String> continuation2 = safeContinuation;
                            Result.m1866constructorimpl(null);
                            continuation2.resumeWith(null);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            String strLIZ = C427480Gil.LIZ(downloadInfo);
                            if (new File(strLIZ).length() == 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("change music ban - downloadVideoForSlides - download file size == 0: ");
                                sb2.append(this.b.LIZLLL);
                                CrashlyticsWrapper.logException(new Exception(StringBuilderCache.release(sb2)));
                                this.b.LJII(-100001, "download success but file size is 0", false);
                                Continuation<String> continuation2 = safeContinuation;
                                Result.m1866constructorimpl(null);
                                continuation2.resumeWith(null);
                                return;
                            }
                            this.b.LJII(0, "", true);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("change ban music - downloadVideoForSlides - success, filePath=");
                            sb3.append(str);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb3));
                            Continuation<String> continuation3 = safeContinuation;
                            Result.m1866constructorimpl(strLIZ);
                            continuation3.resumeWith(strLIZ);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            String errorMessage;
                            int errorCode;
                            String errorMessage2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("change ban music - downloadVideoForSlides - fail, filePath=");
                            sb2.append(str);
                            sb2.append(", msg=");
                            if (baseException != null) {
                                errorMessage = baseException.getErrorMessage();
                            } else {
                                errorMessage = null;
                            }
                            sb2.append(errorMessage);
                            CrashlyticsWrapper.log(4, "change_ban_music", StringBuilderCache.release(sb2));
                            ChangeBanMusicHelper changeBanMusicHelper = this.b;
                            if (baseException != null) {
                                errorCode = baseException.getErrorCode();
                                errorMessage2 = baseException.getErrorMessage();
                                if (errorMessage2 == null) {
                                }
                                changeBanMusicHelper.LJII(errorCode, errorMessage2, false);
                                Continuation<String> continuation2 = safeContinuation;
                                Result.m1866constructorimpl(null);
                                continuation2.resumeWith(null);
                            }
                            errorCode = 0;
                            errorMessage2 = "";
                            changeBanMusicHelper.LJII(errorCode, errorMessage2, false);
                            Continuation<String> continuation22 = safeContinuation;
                            Result.m1866constructorimpl(null);
                            continuation22.resumeWith(null);
                        }

                        {
                            this.b = this;
                        }
                    });
                    ((ArrayList) this.LJIILJJIL).add(Boxing.boxInt(absDownloadTaskWith.download()));
                } else {
                    CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - fetch slides video, urlList is null or empty");
                    Result.m1866constructorimpl(null);
                    safeContinuation.resumeWith(null);
                }
            } else {
                CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - fetch slides video url fail");
                Result.m1866constructorimpl(null);
                safeContinuation.resumeWith(null);
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void LJI(int i, int i2, String str, String str2) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        Aweme aweme = this.LIZIZ;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aweme");
            aweme = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("aweme_id", aweme.getAid());
        eventJsonBuilderNewBuilder.addValuePair("use_type", "replace_music");
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i2));
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", str);
        eventJsonBuilderNewBuilder.addValuePair("audio_url", str2);
        TerminalMonitor.monitorStatusRate("original_audio_success_rate", i, eventJsonBuilderNewBuilder.build());
    }

    public final void LJ(Aweme aweme, Activity activity, Boolean bool, String str) {
        VideoUrlModel playAddrH264;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (activity != null && !activity.isFinishing()) {
            this.LIZ = activity;
            this.LIZIZ = aweme;
            this.LJIILL = bool;
            this.LJIILLIIL = str;
            this.LJIILJJIL = new ArrayList();
            sendEmptyMessageDelayed(0, 500L);
            Activity activity2 = null;
            if (C427420Gif.LIZ() && LIZ(aweme)) {
                CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - start download slides materials");
                ArrayList arrayList = new ArrayList();
                List<ImageUrlStruct> list = aweme.images;
                if (list != null) {
                    for (Object obj : list) {
                        Intrinsics.checkNotNull(obj);
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    LJFF(null);
                    CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - tryDownloadImagesAndGoEdit - fail, imageUrlStructs isNullOrEmpty");
                    return;
                }
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                Activity activity3 = this.LIZ;
                if (activity3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    activity2 = activity3;
                }
                asyncServiceAsyncSpi.withDialog(activity2);
                asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(this, (ChangeBanMusicHelper) arrayList, (List<ImageUrlStruct>) 172));
                return;
            }
            if (aweme.getAwemeType() == 68) {
                if (C427410Gie.LIZ()) {
                    CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - start download image");
                    ArrayList arrayList2 = new ArrayList();
                    List<ImageUrlStruct> list2 = aweme.images;
                    if (list2 != null) {
                        for (Object obj2 : list2) {
                            Intrinsics.checkNotNull(obj2);
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        LJFF(null);
                        CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - tryDownloadImagesAndGoEdit - fail, imageUrlStructs isNullOrEmpty");
                        return;
                    }
                    AsyncService<IExternalService> asyncServiceAsyncSpi2 = IExternalService.Companion.asyncSpi(null);
                    Activity activity4 = this.LIZ;
                    if (activity4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    } else {
                        activity2 = activity4;
                    }
                    asyncServiceAsyncSpi2.withDialog(activity2);
                    asyncServiceAsyncSpi2.execute(new ALambdaS482S0200000_9(this, (ChangeBanMusicHelper) arrayList2, (List<ImageUrlStruct>) 171));
                    return;
                }
                return;
            }
            Video video = aweme.getVideo();
            if (video != null && (playAddrH264 = video.getPlayAddrH264()) != null && !CollectionUtils.isEmpty(playAddrH264.getUrlList())) {
                this.LIZLLL = LJIIIIZZ(aweme, C0G0D.LIZ(playAddrH264.getUrlList()));
                String strMd5Hex = DigestUtils.md5Hex(playAddrH264.getBitRatedRatioUri());
                AsyncService<IExternalService> asyncServiceAsyncSpi3 = IExternalService.Companion.asyncSpi(null);
                asyncServiceAsyncSpi3.withDialog(activity);
                asyncServiceAsyncSpi3.execute(new ALambdaS42S1300000_9(this, strMd5Hex, aweme, activity, 8));
                return;
            }
            CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - fetch video url fail");
            return;
        }
        CrashlyticsWrapper.log(4, "change_ban_music", "change ban music - activity is null or finishing");
    }
}
