package com.bytedance.ies.ugc.aweme.network.zstd;

import X.C1291930jcC;
import X.C412090Fz2;
import X.C412120Fz5;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ZstdDictUpdateTask implements LegoTask {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(35));

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Map<String, C412120Fz5> mapLIZIZ;
        System.out.println((Object) "ZstdDictUpdateTask run");
        C412090Fz2 c412090Fz2 = (C412090Fz2) this.a.getValue();
        Map<String, String> mapLIZ = null;
        if (c412090Fz2 != null) {
            mapLIZ = c412090Fz2.LIZ();
        }
        synchronized (C1291930jcC.LIZ) {
            C1291930jcC.LJ = mapLIZ;
            C1291930jcC.LIZJ.clear();
            if (mapLIZ != null) {
                for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                    C1291930jcC.LIZJ.storeString(entry.getKey(), entry.getValue());
                }
            }
        }
        C412090Fz2 c412090Fz22 = (C412090Fz2) this.a.getValue();
        if (c412090Fz22 != null && (mapLIZIZ = c412090Fz22.LIZIZ()) != null) {
            System.out.println((Object) "ZstdDictUpdateTask download");
            for (Map.Entry<String, C412120Fz5> entry2 : mapLIZIZ.entrySet()) {
                final String key = entry2.getKey();
                C412120Fz5 value = entry2.getValue();
                if (value != null) {
                    Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(119));
                    DownloadTask downloadTaskWith = BaseDownloader.with(AppContextManager.INSTANCE.getApplicationContext());
                    downloadTaskWith.url(value.LIZIZ());
                    downloadTaskWith.md5(value.LIZ());
                    downloadTaskWith.savePath((String) lazy.getValue());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(key);
                    sb.append(".dict");
                    downloadTaskWith.name(StringBuilderCache.release(sb));
                    downloadTaskWith.monitorScene("zstd_dict_download");
                    downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0lmt
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onStart(DownloadInfo downloadInfo) {
                            String url;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Downloader onStart with ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb2.append(url);
                            StringBuilderCache.release(sb2);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            if (downloadInfo == null) {
                                return;
                            }
                            C1291930jcC c1291930jcC = C1291930jcC.LIZ;
                            String version = key;
                            String targetFilePath = downloadInfo.getTargetFilePath();
                            Intrinsics.checkNotNullExpressionValue(targetFilePath, "getTargetFilePath(...)");
                            synchronized (c1291930jcC) {
                                Intrinsics.checkNotNullParameter(version, "version");
                                C1291930jcC.LIZIZ.storeString(version, targetFilePath);
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            String url;
                            Integer numValueOf;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Downloader onFailed with ");
                            String errorMessage = null;
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb2.append(url);
                            sb2.append(": ");
                            sb2.append(baseException);
                            StringBuilderCache.release(sb2);
                            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                            eventJsonBuilderNewBuilder.addValuePair("dict_id", key);
                            eventJsonBuilderNewBuilder.addValuePair("params", GsonProtectorUtils.toJson(new Gson(), this.a.getValue()));
                            if (baseException != null) {
                                numValueOf = Integer.valueOf(baseException.getErrorCode());
                            } else {
                                numValueOf = null;
                            }
                            eventJsonBuilderNewBuilder.addValuePair("err_code", numValueOf);
                            if (baseException != null) {
                                errorMessage = baseException.getErrorMessage();
                            }
                            eventJsonBuilderNewBuilder.addValuePair("err_msg", errorMessage);
                            TerminalMonitor.monitorCommonLog("zstd_dict_download_error", eventJsonBuilderNewBuilder.build());
                        }
                    });
                    downloadTaskWith.download();
                }
            }
        }
    }
}
