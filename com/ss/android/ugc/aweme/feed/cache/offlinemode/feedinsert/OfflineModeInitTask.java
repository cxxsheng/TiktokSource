package com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert;

import X.AnonymousClass0137;
import X.AnonymousClass0138;
import X.C20166313og;
import X.C20187213s3;
import X.C223900mw;
import X.C793202wZ;
import X.RunnableC20132313jC;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes36.dex */
public final class OfflineModeInitTask implements LegoTask {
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
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        File[] fileArrListFiles;
        if (C793202wZ.LIZ) {
            if (NetworkUtils.LJFF(AppContextManager.INSTANCE.getApplicationContext())) {
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 7});
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                OfflineActiveDownloadManager.LJIIJ(listListOf);
            }
            OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
            OfflineActiveDownloadManager.LJJIJIIJIL();
        }
        if (AnonymousClass0137.LIZ) {
            if (OfflineKevaUtils.LJIIIIZZ() > 0) {
                if (System.currentTimeMillis() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("last_use_cache_time", 0L) > AnonymousClass0138.LIZ * 24 * 60 * 60 * 1000) {
                    OfflineReportEvent.LIZJ(3);
                    C20187213s3.LIZJ(false);
                    OfflineModeFeedInsertManager.LIZLLL().clear();
                    Schedulers.io().scheduleDirect(RunnableC20132313jC.a);
                    C20166313og.LIZIZ(false);
                    Keva.getRepo("offline_mode_keva").storeBoolean("offline_auto_clean_cache", true);
                    return;
                }
                return;
            }
            if (!C223900mw.LIZ) {
                return;
            }
            try {
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()), "offline-mode");
                if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.feedinsert.OfflineModeInitTask", "delOfflineModeFiles", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
