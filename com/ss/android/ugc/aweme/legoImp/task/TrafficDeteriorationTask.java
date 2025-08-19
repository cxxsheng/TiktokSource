package com.ss.android.ugc.aweme.legoImp.task;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.FileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.TrafficDeteriorationTask;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes35.dex */
public class TrafficDeteriorationTask implements LegoTask {
    public static Boolean a = Boolean.FALSE;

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

    public static boolean LIZLLL() {
        boolean z;
        if (Long.valueOf(Keva.getRepo("traffic_ab_sp").getLong("key_lab_time", 0L)).longValue() == 0) {
            Keva.getRepo("traffic_ab_sp").storeLong("key_lab_time", System.currentTimeMillis());
            Keva.getRepo("traffic_ab_sp").storeLong("key_first_upload", System.currentTimeMillis());
        }
        if ((System.currentTimeMillis() - Keva.getRepo("traffic_ab_sp").getLong("key_lab_time", 0L)) / 1000 < 86400) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (Keva.getRepo("traffic_ab_sp").getInt("key_lab_size", 0) >= 40) {
                return true;
            }
            return false;
        }
        Keva.getRepo("traffic_ab_sp").storeLong("key_lab_time", System.currentTimeMillis());
        Keva.getRepo("traffic_ab_sp").storeInt("key_lab_size", 0);
        return false;
    }

    public static void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        sb.append("/traffic_de_ab/");
        sb.append(i);
        final String strRelease = StringBuilderCache.release(sb);
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with("https://lf6-dycdn-tos.pstatp.com/obj/ies-model/13353e8b9c05");
        absDownloadTaskWith.retryCount(0);
        absDownloadTaskWith.savePath(strRelease);
        absDownloadTaskWith.name("datafile");
        absDownloadTaskWith.autoRemoveListener(true);
        absDownloadTaskWith.monitorScene("traffic_de_ab");
        absDownloadTaskWith.setCacheLifeTimeMax(86400L);
        absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0KfX
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                try {
                    FileUtils.removeDir(String.valueOf(new File(strRelease)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.TrafficDeteriorationTask$1", "osuc3", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                try {
                    FileUtils.removeDir(String.valueOf(new File(strRelease)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.TrafficDeteriorationTask$1", "ofai", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        absDownloadTaskWith.download();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        int intValue;
        try {
            if (Keva.getRepo("traffic_ab_sp").getInt("key_lab_total_size", 0) >= 120 || LIZLLL() || (intValue = ABManager.getInstance().getIntValue(true, "traffic_deterioration_ab", 31744, 0)) == 0) {
                return;
            }
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue == 4) {
                            AppBackgroundSwitchAB.LIZ().subscribe(new Consumer() { // from class: X.12He
                                public final /* synthetic */ int b = 10;
                                public final /* synthetic */ int c = 0;
                                public final /* synthetic */ int d = 1;

                                @Override // io.reactivex.functions.Consumer
                                public final void accept(Object obj) {
                                    TrafficDeteriorationTask trafficDeteriorationTask = this.a;
                                    int i = this.b;
                                    int i2 = this.c;
                                    int i3 = this.d;
                                    trafficDeteriorationTask.getClass();
                                    if (((Boolean) obj).booleanValue() && !TrafficDeteriorationTask.a.booleanValue()) {
                                        trafficDeteriorationTask.LIZJ(i, i2, i3);
                                        TrafficDeteriorationTask.a = Boolean.TRUE;
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    LIZJ(10, 120000, 1);
                    return;
                }
                LIZJ(10, 0, 0);
                return;
            }
            LIZJ(10, 0, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.tra14", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(final int i, int i2, final int i3) {
        final AtomicInteger atomicInteger = new AtomicInteger();
        Runnable runnable = new Runnable() { // from class: X.12Hd
            @Override // java.lang.Runnable
            public final void run() {
                int i4;
                TrafficDeteriorationTask trafficDeteriorationTask = this.a;
                int i5 = i;
                int i6 = i3;
                AtomicInteger atomicInteger2 = atomicInteger;
                trafficDeteriorationTask.getClass();
                int i7 = 0;
                for (int i8 = 0; i8 < i5; i8++) {
                    if (i6 == 0) {
                        if (!NetworkStateManager.getInstance().LIZJ()) {
                            break;
                        }
                        TrafficDeteriorationTask.LIZ(i8);
                        atomicInteger2.set(i8);
                    } else {
                        if (i6 != 1 || !NetworkStateManager.getInstance().LIZ() || NetworkStateManager.getInstance().LIZJ()) {
                            break;
                        }
                        TrafficDeteriorationTask.LIZ(i8);
                        atomicInteger2.set(i8);
                    }
                }
                Keva.getRepo("traffic_ab_sp").storeInt("key_lab_size", Keva.getRepo("traffic_ab_sp").getInt("key_lab_size", 0) + atomicInteger2.get() + 1);
                Keva.getRepo("traffic_ab_sp").storeInt("key_lab_total_size", Keva.getRepo("traffic_ab_sp").getInt("key_lab_total_size", 0) + atomicInteger2.get() + 1);
                int i9 = Keva.getRepo("traffic_ab_sp").getInt("key_lab_total_size", 0);
                if (i9 % 10 != 0) {
                    i4 = (i9 / 10) + 1;
                } else {
                    i4 = i9 / 10;
                }
                int i10 = i9 * 10;
                long j = Keva.getRepo("traffic_ab_sp").getLong("key_first_upload", 0L);
                if (j != 0) {
                    i7 = (int) ((Keva.getRepo("traffic_ab_sp").getLong("key_lab_time", 0L) - j) / 86400000);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("aggregated_times", i4);
                eventMapBuilderNewBuilder.appendParam("aggregated_dataload", i10);
                eventMapBuilderNewBuilder.appendParam("aggregated_days", i7);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_dataload_deterioration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.legoImp.task.TrafficDeteriorationTask", "com.ss.android.ugc.aweme.legoImp.task.TrafficDeteriorationTask", "mobUpload", "()V", ProfileManager.VERSION);
            }
        };
        if (i2 > 0) {
            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(runnable, i2);
        } else {
            runnable.run();
        }
    }
}
