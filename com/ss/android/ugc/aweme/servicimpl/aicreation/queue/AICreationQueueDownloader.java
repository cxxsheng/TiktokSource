package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GNG;
import X.C0TQG;
import X.C1FEY;
import X.C2268221DjV;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.setting.AiPortraitHomepage;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS39S2000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationQueueDownloader {
    public static final String LIZ;

    static {
        String sAigcDir = C1FEY.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(sAigcDir, "sAigcDir");
        LIZ = sAigcDir;
    }

    public static final void LIZIZ(int i, C0GNG c0gng, String str) {
        if (i == 1) {
            if (c0gng != null) {
                c0gng.LIZ(1);
            } else {
                return;
            }
        } else if (c0gng == null) {
            return;
        } else {
            c0gng.LJI(1);
        }
        c0gng.LIZLLL(str);
    }

    public static void LIZ(final String str, final int i, final int i2, final String str2, final int i3, final Long l, List list, final String str3, final String str4, final Function0 onDownloadSuccess, final Function0 onDownloadFailed, final C0GNG c0gng) {
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(onDownloadSuccess, "onDownloadSuccess");
        Intrinsics.checkNotNullParameter(onDownloadFailed, "onDownloadFailed");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str4);
        sb.append(str3);
        final String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (AiPortraitHomepage.isOpened() && file.exists() && file.length() > 0) {
            onDownloadSuccess.invoke();
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (list == null || list.isEmpty() || ((list.size() == 1 && ((CharSequence) CollectionsKt___CollectionsKt.first(list)).length() == 0) || str == null || str4 == null)) {
            LIZIZ(i2, c0gng, strRelease);
            onDownloadFailed.invoke();
            AICreationQueueMobHelper.LIZJ(l, jCurrentTimeMillis, false, str, str2, i, i2, i3, -100006, "download file error: data invalid");
            return;
        }
        if (!new File(str4).exists()) {
            new File(str4).mkdirs();
        }
        String str5 = (String) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (str5 == null) {
            AICreationQueueMobHelper.LIZJ(l, jCurrentTimeMillis, false, str, str2, i, i2, i3, -100007, "download file error: imageUrl null");
            LIZIZ(i2, c0gng, strRelease);
            onDownloadFailed.invoke();
            return;
        }
        if (list.size() > 1) {
            listEmptyList = list.subList(1, list.size());
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String strHexDigest = Md5Utils.hexDigest(str5);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZ);
        sb2.append(strHexDigest);
        sb2.append('/');
        final String strRelease2 = StringBuilderCache.release(sb2);
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str5);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("StaticResource/img/AIGC-effect aid/");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb3.append(appContextManager.getAppId());
        sb3.append('/');
        sb3.append(appContextManager.getChannel());
        sb3.append("/Android");
        absDownloadTaskWith.LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("x-security-argus", StringBuilderCache.release(sb3)));
        absDownloadTaskWith.LIZJ(listEmptyList);
        absDownloadTaskWith.name(str3);
        absDownloadTaskWith.retryCount(3);
        absDownloadTaskWith.savePath(strRelease2);
        absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueDownloader$downloadFile$1
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                super.onStart(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String name;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease2);
                sb4.append(str3);
                if (!FileUtils.copyFile(StringBuilderCache.release(sb4), str4, str3)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease2);
                    if (downloadInfo != null) {
                        name = downloadInfo.getName();
                    } else {
                        name = null;
                    }
                    sb5.append(name);
                    FileUtils.copyFile(StringBuilderCache.release(sb5), str4, str3);
                }
                if (!Intrinsics.areEqual(str, "lora_sync")) {
                    try {
                        FileUtils.removeDir(strRelease2);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueDownloader$downloadFile$1", "osuc3", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                if (new File(strRelease).length() == 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("aigc video download file size == 0: ");
                    sb6.append(strRelease);
                    CreativeMonitorExperiment.LIZLLL(new Exception(StringBuilderCache.release(sb6)), 2, null);
                    AICreationQueueMobHelper.LIZJ(l, jCurrentTimeMillis, false, str, str2, i, i2, i3, -100004, "download success but file size is 0");
                    AICreationQueueDownloader.LIZIZ(i2, c0gng, strRelease);
                    onDownloadFailed.invoke();
                    return;
                }
                String strLJIIIIZZ = C0TQG.LJIIIIZZ(strRelease);
                if (strLJIIIIZZ != null) {
                    String str6 = strRelease;
                    C2268221DjV.LIZ().LJIJ();
                    CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS39S2000000_9(strLJIIIIZZ, str6, 1));
                }
                AICreationQueueMobHelper.LIZJ(l, jCurrentTimeMillis, true, str, str2, i, i2, i3, null, null);
                AICreationQueueDownloader.LIZIZ(i2, c0gng, strRelease);
                onDownloadSuccess.invoke();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String message;
                String str6 = str;
                int i4 = i;
                int i5 = i2;
                String str7 = str2;
                int i6 = i3;
                Long l2 = l;
                long j = jCurrentTimeMillis;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("download video failed: ");
                if (baseException != null) {
                    message = baseException.getMessage();
                } else {
                    message = null;
                }
                sb4.append(message);
                AICreationQueueMobHelper.LIZJ(l2, j, false, str6, str7, i4, i5, i6, -100005, StringBuilderCache.release(sb4));
                AICreationQueueDownloader.LIZIZ(i2, c0gng, strRelease);
                onDownloadFailed.invoke();
                if (!Intrinsics.areEqual(str, "lora_sync")) {
                    try {
                        FileUtils.removeDir(strRelease2);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueDownloader$downloadFile$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        });
        absDownloadTaskWith.autoRemoveListener(true);
        absDownloadTaskWith.monitorScene("ai_creation_queue");
        absDownloadTaskWith.download();
    }
}
