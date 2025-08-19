package com.bytedance.timon.bpea.impl;

import X.C1243360iLr;
import X.C1243460iM1;
import X.C1243490iM4;
import X.C1243510iM6;
import X.C1243780iMX;
import X.C1246500iQv;
import X.C833450Wg0;
import android.app.Application;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.IBPEADomainModule;
import com.bytedance.timon.bpea.impl.monitor.PerfReport;
import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS301S0300000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS94S1300000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TimonBPEAService implements ITMLifecycleService {
    public static volatile TimonBPEAService LIZLLL;
    public Application LIZ;
    public JsonObject LIZIZ;
    public long LIZJ;

    public static TimonBPEAService LIZIZ() {
        if (LIZLLL == null) {
            synchronized (TimonBPEAService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new TimonBPEAService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "bpea";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.MAIN;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.MIDDLE;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        if (TMEnv.LIZLLL) {
            if (TMEnv.LJIJ && C1243360iLr.LIZ("init.bpea.enable", true)) {
                return true;
            }
            return false;
        }
        if (TMEnv.LJIJ && C833450Wg0.LIZ(this)) {
            return true;
        }
        return false;
    }

    public final void LIZJ() {
        Object objCreateFailure;
        JsonObject asJsonObject;
        try {
            JsonObject jsonObject = (JsonObject) new Gson().fromJson((JsonElement) C1243460iM1.LIZ("bpea"), JsonObject.class);
            if (jsonObject != null) {
                asJsonObject = jsonObject.getAsJsonObject("modules");
            } else {
                asJsonObject = null;
            }
            this.LIZIZ = asJsonObject;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.bp.im.TimonBPEAService", "locon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1243490iM4.LIZLLL().e("Timon-BPEA Service", "loadConfig failed!", thM1869exceptionOrNullimpl);
        }
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() throws JSONException {
        String strLIZ;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PerfReport perfReport = new PerfReport();
        ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("settings changed,current thread:");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        iLoggerLIZLLL.d("TimonBPEAService", StringBuilderCache.release(sb));
        LIZJ();
        JsonObject jsonObject = this.LIZIZ;
        if (jsonObject != null) {
            ServiceManager.get();
            Set<IBPEADomainModule> setCom_bytedance_timon_bpea_IBPEADomainModule = MonsterSingleTon.com_bytedance_timon_bpea_IBPEADomainModule(false);
            Intrinsics.checkExpressionValueIsNotNull(setCom_bytedance_timon_bpea_IBPEADomainModule, "ServiceManager.get()\n   …DomainModule::class.java)");
            for (IBPEADomainModule iBPEADomainModule : setCom_bytedance_timon_bpea_IBPEADomainModule) {
                String strLIZJ = iBPEADomainModule.LIZJ();
                ALambdaS301S0300000_27 aLambdaS301S0300000_27 = new ALambdaS301S0300000_27(iBPEADomainModule, jsonObject, perfReport, 4);
                Map<String, String> map = C1243780iMX.LIZIZ;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                aLambdaS301S0300000_27.invoke();
                String str = map.get(strLIZJ);
                if (str != null) {
                    perfReport.LIZ(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), str);
                }
            }
        }
        if (this.LIZ != null && (strLIZ = C1246500iQv.LIZ()) != null) {
            perfReport.LIZIZ.put("processName", strLIZ);
        }
        perfReport.LIZ(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), "bpea_config_update_cost");
        perfReport.LIZIZ();
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        boolean z;
        Integer num;
        ThreadLocal<JSONObject> threadLocal = AppLogReportUtil.LIZ;
        if (c1243510iM6 != null) {
            z = c1243510iM6.LJFF;
        } else {
            z = false;
        }
        AppLogReportUtil.LIZJ = z;
        if (c1243510iM6 != null) {
            num = c1243510iM6.LJ;
        } else {
            num = null;
        }
        ALambdaS94S1300000_27 aLambdaS94S1300000_27 = new ALambdaS94S1300000_27(this, application, str, num, 1);
        if (num != null && (num.intValue() & 1) <= 0) {
            if ((num.intValue() & 2) > 0) {
                aLambdaS94S1300000_27.invoke();
            }
        } else {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS858S0100000_27((Function0) aLambdaS94S1300000_27, 78));
        }
    }
}
