package com.ss.android.ugc.aweme.video;

import X.C438890H2u;
import X.C687002fR;
import X.InterfaceC1294900jgz;
import Y.ACallableS122S0200000_27;
import Y.ACallableS414S0100000_27;
import android.content.Context;
import android.content.SharedPreferences;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombinerImpl;
import com.ss.android.ugc.aweme.requestcombine.model.RateSettingCombineModel;
import com.ss.android.ugc.aweme.setting.SettingRetryPolicy;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.aweme.video.api.BitRateSettingsApi;
import com.ss.android.ugc.aweme.video.simkit.PlayerTypeAbConfigV2Aweme;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;

/* loaded from: classes21.dex */
public final class VideoBitRateABManager implements SettingRetryPolicy.OnSettingRetryListener, InterfaceC1294900jgz {
    public static final VideoBitRateABManager f = new VideoBitRateABManager();
    public static final HashSet<String> g;
    public RateSettingsResponse a;
    public volatile RateSettingsResponse b;
    public volatile boolean c;
    public Boolean d;
    public boolean e;

    /* loaded from: classes.dex */
    public class RequestConfigTask implements LegoTask {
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
            return WorkType.BOOT_FINISH;
        }

        public RequestConfigTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            CrashlyticsWrapper.log("RequestConfigTask");
            synchronized (VideoBitRateABManager.this) {
                if (VideoBitRateABManager.this.e) {
                    return;
                }
                try {
                    VideoBitRateABManager.this.LIZIZ(BitRateSettingsApi.LIZ());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.vid240", "re", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // X.InterfaceC1294900jgz
    public final void onSettingCombileFetchSuccess() {
        LIZLLL();
    }

    public void onABTestValuesMayChangedEvent() {
        if (!ColdLaunchRequestCombinerImpl.LIZJ().LIZ()) {
            reloadData();
        }
    }

    public final void LJ() {
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new RequestConfigTask());
        taskTransaction.commit();
    }

    public VideoBitRateABManager() {
        SettingRetryPolicy.inst().registerRetryPolicy(2, this);
        if (C687002fR.LIZJ()) {
            Task.callInBackground(new ACallableS414S0100000_27(this, 33));
            ColdLaunchRequestCombinerImpl.LIZJ().LIZIZ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.setting.SettingRetryPolicy.OnSettingRetryListener, com.ss.android.ugc.aweme.setting.IAbTestManager
    public final void reloadData() {
        boolean zLIZJ = C687002fR.LIZJ();
        Boolean bool = this.d;
        if (bool != null && zLIZJ == bool.booleanValue()) {
            if (zLIZJ && !this.e) {
                LIZLLL();
                return;
            }
            return;
        }
        this.d = Boolean.valueOf(zLIZJ);
        if (!zLIZJ) {
            return;
        }
        LIZLLL();
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        g = hashSet;
        hashSet.add("DE");
        hashSet.add("FR");
        hashSet.add("GB");
        hashSet.add("BR");
        hashSet.add("RU");
        hashSet.add("AE");
        hashSet.add("SA");
        hashSet.add("IT");
        hashSet.add("MX");
        hashSet.add("ES");
        hashSet.add("TR");
        hashSet.add("PL");
        hashSet.add("BD");
        hashSet.add("IN");
        hashSet.add("ID");
        hashSet.add("JP");
        hashSet.add("MY");
        hashSet.add("PH");
        hashSet.add("TH");
        hashSet.add("VN");
        hashSet.add("CN");
    }

    public final synchronized void LIZJ() {
        String lowerCase;
        if (this.b != null) {
            return;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String string = KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "bitrate_manager_sp_rate_setting", 0).getString("bitrate_manager_sp_rate_setting", null);
        if (string == null) {
            if (!g.contains(C438890H2u.LIZIZ())) {
                lowerCase = "us";
            } else {
                lowerCase = C438890H2u.LIZIZ().toLowerCase();
            }
            Context applicationContext = appContextManager.getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rate_settings/");
            sb.append(lowerCase);
            sb.append(".json");
            string = LIZ(applicationContext, StringBuilderCache.release(sb));
        }
        this.b = (RateSettingsResponse) GsonProtectorUtils.fromJson(new Gson(), string, new TypeToken<RateSettingsResponse<PlayerTypeAbConfigV2Aweme>>() { // from class: X.0G0a
        }.getType());
    }

    public final void LIZLLL() {
        if (ColdLaunchRequestCombinerImpl.LIZJ().LIZ()) {
            RateSettingCombineModel rateSettingCombineModel = (RateSettingCombineModel) ColdLaunchRequestCombinerImpl.LIZJ().getResponse("/aweme/v1/rate/settings/");
            if (rateSettingCombineModel != null) {
                if (rateSettingCombineModel.getHttpCode() == 200 && rateSettingCombineModel.getRateSetting().status_code == 0) {
                    RateSettingCombineModel rateSettingCombineModel2 = (RateSettingCombineModel) ColdLaunchRequestCombinerImpl.LIZJ().getResponse("/aweme/v1/rate/settings/");
                    if (rateSettingCombineModel2 != null) {
                        if (ABManager.getInstance().getBooleanValue(true, "is_async_setting", 31744, true)) {
                            Task.callInBackground(new ACallableS122S0200000_27(rateSettingCombineModel2, this, 14));
                            return;
                        } else {
                            LIZIZ(rateSettingCombineModel2.getRateSetting());
                            return;
                        }
                    }
                    return;
                }
                if (rateSettingCombineModel.getHttpCode() == 509) {
                    return;
                }
            }
            LJ();
            return;
        }
        LJ();
    }

    @Override // X.InterfaceC1294900jgz
    public final void onSettingCombileFetchError(Throwable th) {
        LJ();
    }

    public final void LIZIZ(RateSettingsResponse rateSettingsResponse) {
        if (rateSettingsResponse != null) {
            try {
                if (rateSettingsResponse.isValid()) {
                    LJFF(rateSettingsResponse);
                    this.e = true;
                    SettingRetryPolicy.inst().notifyLoadFinish(2, true);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.vid36", "hratbit2res1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                return;
            }
        }
        SettingRetryPolicy.inst().notifyLoadFinish(2, false);
    }

    public final void LJFF(RateSettingsResponse rateSettingsResponse) {
        if (rateSettingsResponse != null && rateSettingsResponse.isValid()) {
            try {
                synchronized (this) {
                    this.a = rateSettingsResponse;
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "bitrate_manager_sp_rate_setting", 0);
                    sharedPreferences.edit().putString("bitrate_manager_sp_rate_setting", new Gson().toJson(rateSettingsResponse)).apply();
                }
                this.c = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.vid36", "ucon", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static String LIZ(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
        } catch (IOException e) {
            e = e;
            inputStreamOpen = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            String str2 = new String(bArr, "UTF-8");
            IOUtils.close(inputStreamOpen);
            return str2;
        } catch (IOException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.vid36", "gcon2", "java/io/IOException", ProfileManager.VERSION);
            IOUtils.close(inputStreamOpen);
            return null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = inputStreamOpen;
            IOUtils.close(inputStream);
            throw th;
        }
    }
}
