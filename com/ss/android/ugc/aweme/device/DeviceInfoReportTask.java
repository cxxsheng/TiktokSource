package com.ss.android.ugc.aweme.device;

import X.C468470IIo;
import android.content.Context;
import android.media.AudioManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.view.accessibility.AccessibilityManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.device.DeviceInfoReporter;
import com.ss.android.ugc.aweme.experiment.DeviceReporExperiment;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class DeviceInfoReportTask implements LegoTask {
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
        if (((Boolean) DeviceReporExperiment.LIZ.getValue()).booleanValue()) {
            return WorkType.APP_BACKGROUND;
        }
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws Throwable {
        final Context applicationContext;
        if (!DeviceInfoReporter.LIZIZ && DeviceInfoReporter.LIZ() && (applicationContext = AppContextManager.INSTANCE.getApplicationContext()) != null) {
            Single.fromCallable(new Callable() { // from class: X.0IIn
                /* JADX WARN: Removed duplicated region for block: B:55:0x01d2  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() throws org.json.JSONException, java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 477
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC468460IIn.call():java.lang.Object");
                }
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SingleObserver<C468470IIo>() { // from class: X.0IIs
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C468470IIo c468470IIo) {
                    int intProperty;
                    boolean zBooleanValue;
                    float fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
                    boolean zIsEnabled;
                    C468470IIo c468470IIo2 = c468470IIo;
                    C468490IIq c468490IIq = c468470IIo2.LIZ;
                    C468480IIp c468480IIp = c468470IIo2.LIZIZ;
                    C468520IIt c468520IIt = c468470IIo2.LIZJ;
                    C468540IIv c468540IIv = c468470IIo2.LIZLLL;
                    C468500IIr c468500IIr = c468470IIo2.LJ;
                    if (c468490IIq != null && c468480IIp != null && c468520IIt != null && c468540IIv != null && c468500IIr != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("cpu_vendor", c468490IIq.LIZ);
                        eventMapBuilderNewBuilder.appendParam("cpu_core_nums", c468490IIq.LIZJ);
                        eventMapBuilderNewBuilder.appendParam("cpu_freq", c468490IIq.LIZIZ);
                        eventMapBuilderNewBuilder.appendParam("screen_dpi", c468480IIp.LIZ);
                        eventMapBuilderNewBuilder.appendParam("screen_width", c468480IIp.LIZIZ);
                        eventMapBuilderNewBuilder.appendParam("screen_height", c468480IIp.LIZJ);
                        eventMapBuilderNewBuilder.appendParam("app_storage_size", c468520IIt.LJ);
                        eventMapBuilderNewBuilder.appendParam("storage_total_external_size", c468520IIt.LIZIZ / 20971520);
                        eventMapBuilderNewBuilder.appendParam("storage_available_external_size", c468520IIt.LIZ / 20971520);
                        eventMapBuilderNewBuilder.appendParam("storage_total_internal_size", c468520IIt.LIZLLL / 20971520);
                        eventMapBuilderNewBuilder.appendParam("storage_available_internal_size", c468520IIt.LIZJ / 20971520);
                        eventMapBuilderNewBuilder.appendParam("g_house_file_cnt", c468520IIt.LJII);
                        eventMapBuilderNewBuilder.appendParam("memory_total_size", c468540IIv.LIZ);
                        eventMapBuilderNewBuilder.appendParam("memory_available_size", c468540IIv.LIZIZ);
                        eventMapBuilderNewBuilder.appendParam("draft_storage_size", c468520IIt.LJI);
                        String str = Build.BRAND;
                        eventMapBuilderNewBuilder.appendParam(Constants.PHONE_BRAND, str);
                        eventMapBuilderNewBuilder.appendParam("os_version", Build.VERSION.RELEASE);
                        eventMapBuilderNewBuilder.appendParam("os_api_level", Build.VERSION.SDK_INT);
                        eventMapBuilderNewBuilder.appendParam("Board", Build.BOARD);
                        eventMapBuilderNewBuilder.appendParam(Constants.PHONE_BRAND, str);
                        eventMapBuilderNewBuilder.appendParam("device", Build.DEVICE);
                        eventMapBuilderNewBuilder.appendParam("hardware", Build.HARDWARE);
                        eventMapBuilderNewBuilder.appendParam("manufacturer", Build.MANUFACTURER);
                        eventMapBuilderNewBuilder.appendParam("model", Build.MODEL);
                        eventMapBuilderNewBuilder.appendParam("product", Build.PRODUCT);
                        String[] strArr = Build.SUPPORTED_ABIS;
                        boolean z = false;
                        String strRelease = "";
                        if (strArr != null) {
                            for (String str2 : strArr) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease);
                                sb.append(str2);
                                sb.append("_");
                                strRelease = StringBuilderCache.release(sb);
                            }
                        }
                        eventMapBuilderNewBuilder.appendParam("abis", strRelease);
                        eventMapBuilderNewBuilder.appendParam("build_time", Build.TIME);
                        eventMapBuilderNewBuilder.appendParam("install_on_sdcard", c468520IIt.LJFF);
                        eventMapBuilderNewBuilder.appendParam("font_scale", Float.valueOf(c468500IIr.LIZ));
                        try {
                            intProperty = ((BatteryManager) applicationContext.getSystemService("batterymanager")).getIntProperty(4);
                        } catch (Exception unused) {
                            intProperty = 0;
                        }
                        eventMapBuilderNewBuilder.appendParam("power_percent", intProperty);
                        try {
                            PowerManager powerManager = (PowerManager) applicationContext.getSystemService("power");
                            zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(powerManager.getClass().getMethod("isPowerSaveMode", new Class[0]), powerManager, new Object[0])).booleanValue();
                        } catch (Exception e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            zBooleanValue = false;
                        }
                        eventMapBuilderNewBuilder.appendParam("saving_mode", Boolean.valueOf(zBooleanValue));
                        eventMapBuilderNewBuilder.appendParam("light_percent", Float.valueOf((c468480IIp.LIZLLL * 1.0f) / DeviceInfoReporter.LIZIZ()));
                        eventMapBuilderNewBuilder.appendParam("light_adapt_mode", c468480IIp.LJ);
                        try {
                            AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                            fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = (GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3) * 1.0f) / GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3);
                        } catch (Exception unused2) {
                            fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = 0.0f;
                        }
                        eventMapBuilderNewBuilder.appendParam("audio_percent", Float.valueOf(fCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume));
                        try {
                            zIsEnabled = ((AccessibilityManager) applicationContext.getSystemService("accessibility")).isEnabled();
                        } catch (Exception unused3) {
                            zIsEnabled = false;
                        }
                        eventMapBuilderNewBuilder.appendParam("disabled_mode", Boolean.valueOf(zIsEnabled));
                        try {
                            if (Process.myUid() / 100000 == 999) {
                                z = true;
                            }
                        } catch (Exception unused4) {
                        }
                        eventMapBuilderNewBuilder.appendParam("clone", Boolean.valueOf(z));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("device_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.device.DeviceInfoReporter", "com.ss.android.ugc.aweme.device.DeviceInfoReporter$1", "onSuccess", "(Lcom/ss/android/ugc/aweme/device/DeviceInfoReporter$DeviceInfoData;)V", "0");
                    }
                }
            });
            DeviceInfoReporter.LIZIZ = true;
        }
    }
}
