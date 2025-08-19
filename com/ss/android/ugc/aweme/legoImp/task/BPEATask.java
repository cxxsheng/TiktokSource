package com.ss.android.ugc.aweme.legoImp.task;

import X.C1241610iJ2;
import X.C1242400iKJ;
import X.C1242410iKK;
import X.C1242440iKN;
import X.C1243820iMb;
import X.C1243910iMk;
import X.C1243980iMr;
import X.C1244000iMt;
import X.C1244170iNA;
import X.C1244220iNF;
import X.C1244290iNM;
import X.C1244340iNR;
import X.C1244370iNU;
import X.C1244440iNb;
import X.C207498161l;
import X.C385001Uv;
import X.C386801Vn;
import X.C388301Wc;
import X.C440180H7t;
import X.InterfaceC1244060iMz;
import X.InterfaceC1244280iNL;
import Y.ACallableS122S0200000_27;
import Y.ACallableS414S0100000_27;
import android.content.Context;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.cert.token.session.SessionChecker;
import com.bytedance.bpea.core.abnormal.AbnormalHandleAction;
import com.bytedance.bpea.core.event.EventLevel;
import com.bytedance.bpea.store.statement.BusinessStatements;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.IBpeaBusinessService;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.timonkit.Timon;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.BPEATask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS440S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class BPEATask implements LegoTask {
    public static final /* synthetic */ int g = 0;
    public final String a = "BPEA";
    public String b = "";
    public final C1243820iMb c = new C1243820iMb("Collect", null);
    public final C1243820iMb d = new C1243820iMb("Collect", "HybridTokenCert");
    public final C1244370iNU e = new InterfaceC1244060iMz() { // from class: X.0iNU
        @Override // X.InterfaceC1244060iMz
        public final AbnormalHandleAction LIZ(CertContext context) {
            String strCertType;
            Intrinsics.checkNotNullParameter(context, "context");
            Cert cert = context.getCert();
            if (cert != null) {
                strCertType = cert.certType();
            } else {
                strCertType = null;
            }
            if (Intrinsics.areEqual(strCertType, "HybridTokenCert") && !C1244410iNY.LIZ().LJ()) {
                return AbnormalHandleAction.WARNING;
            }
            return AbnormalHandleAction.ERROR;
        }
    };
    public final C1244440iNb f = new InterfaceC1244060iMz() { // from class: X.0iNb
        @Override // X.InterfaceC1244060iMz
        public final AbnormalHandleAction LIZ(CertContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AbnormalHandleAction.WARNING;
        }
    };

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
        return WorkType.MAIN;
    }

    public final String LIZ() {
        boolean z;
        if (this.b.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                String strLIZIZ = C440180H7t.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                this.b = strLIZIZ;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.bpe", "gcaprna", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return this.b;
    }

    public final void LJ() {
        Object objCreateFailure;
        try {
            JsonObject jsonObject = (JsonObject) C385001Uv.LJ("ab_repo_cold_boot").LJII("bpea_limit_config", "com/ss/android/ugc/aweme/settings/BPEALimitConfigSettings", JsonObject.class, null, "ExpGroup2");
            if (jsonObject != null) {
                String asString = jsonObject.get("maxAppVersion").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                if (AppContextManager.INSTANCE.getUpdateVersionCode() > Long.parseLong(asString)) {
                    return;
                }
                C1242410iKK c1242410iKK = C1242400iKJ.LIZ;
                JSONObject jSONObjectLIZIZ = FastJSONObject.LIZIZ(jsonObject);
                Intrinsics.checkNotNullExpressionValue(jSONObjectLIZIZ, "jsonElementToJSONObject(...)");
                C1242400iKJ.LIZ(jSONObjectLIZIZ);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.bpe", "sedylimcon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("BPEATask", thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.BPEATask.LJFF():void");
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws BPEAException, IllegalAccessException, InstantiationException {
        Object objCreateFailure;
        if (C386801Vn.LIZ()) {
            if (C386801Vn.LIZIZ()) {
                return;
            }
        } else if (C388301Wc.LIZ()) {
            return;
        }
        final long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        final long jNanoTime = System.nanoTime();
        C1244220iNF.LIZ = false;
        InterfaceC1244280iNL interfaceC1244280iNL = new InterfaceC1244280iNL() { // from class: X.0iNI
            @Override // X.InterfaceC1244280iNL
            public void onEvent(C1244290iNM event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Task.callInBackground(new ACallableS122S0200000_27(this.LIZ, event, 6));
            }
        };
        Set<InterfaceC1244280iNL> set = C1244170iNA.LIZ;
        if (!set.contains(interfaceC1244280iNL)) {
            set.add(interfaceC1244280iNL);
        }
        InterfaceC1244280iNL interfaceC1244280iNL2 = new InterfaceC1244280iNL() { // from class: X.0iNJ
            @Override // X.InterfaceC1244280iNL
            public void onEvent(C1244290iNM event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Task.callInBackground(new ACallableS122S0200000_27(this.LIZ, event, 7));
            }
        };
        if (!set.contains(interfaceC1244280iNL2)) {
            set.add(interfaceC1244280iNL2);
        }
        C1244220iNF.LIZ(this.c, "LegalChecker", -1001, new InterfaceC1244060iMz() { // from class: X.0iNT
            @Override // X.InterfaceC1244060iMz
            public final AbnormalHandleAction LIZ(CertContext context2) {
                String strCertType;
                Intrinsics.checkNotNullParameter(context2, "context");
                Cert cert = context2.getCert();
                if (cert != null) {
                    strCertType = cert.certType();
                } else {
                    strCertType = null;
                }
                if (Intrinsics.areEqual(strCertType, "HybridTokenCert")) {
                    if (C1244410iNY.LIZ().LIZJ()) {
                        return AbnormalHandleAction.ERROR;
                    }
                    return AbnormalHandleAction.WARNING;
                }
                String[] entryDataTypes = context2.getEntryDataTypes();
                if (entryDataTypes != null && ArraysKt___ArraysKt.contains(entryDataTypes, "locationSDK")) {
                    return AbnormalHandleAction.ERROR;
                }
                return AbnormalHandleAction.IGNORE;
            }
        });
        C1244220iNF.LIZ(this.c, "LegalChecker", -1000, new InterfaceC1244060iMz() { // from class: X.0iNS
            @Override // X.InterfaceC1244060iMz
            public final AbnormalHandleAction LIZ(CertContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                String[] entryDataTypes = context2.getEntryDataTypes();
                if (entryDataTypes != null && ArraysKt___ArraysKt.contains(entryDataTypes, "locationSDK")) {
                    return AbnormalHandleAction.ERROR;
                }
                return AbnormalHandleAction.IGNORE;
            }
        });
        C1244220iNF.LIZ(this.c, "ConditionChecker", -2101, new InterfaceC1244060iMz() { // from class: X.0iNV
            @Override // X.InterfaceC1244060iMz
            public final AbnormalHandleAction LIZ(CertContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                String[] entryDataTypes = context2.getEntryDataTypes();
                if (entryDataTypes != null && ArraysKt___ArraysKt.contains(entryDataTypes, "locationSDK")) {
                    return AbnormalHandleAction.ERROR;
                }
                return AbnormalHandleAction.IGNORE;
            }
        });
        C1244220iNF.LIZ(this.c, "ConditionChecker", -2001, new InterfaceC1244060iMz() { // from class: X.0iNf
            @Override // X.InterfaceC1244060iMz
            public final AbnormalHandleAction LIZ(CertContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return AbnormalHandleAction.ERROR;
            }
        });
        Task.callInBackground(new Callable() { // from class: X.0iNd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z;
                SessionChecker sessionChecker = SessionChecker.INSTANCE;
                C1250440iXH c1250440iXH = C1250440iXH.LIZJ;
                sessionChecker.addPageContextProviders(c1250440iXH);
                WebViewPageContextProvider webViewPageContextProvider = WebViewPageContextProvider.INSTANCE;
                sessionChecker.addPageContextProviders(webViewPageContextProvider);
                sessionChecker.addApiContextProvider(C1250430iXG.LIZJ);
                boolean z2 = true;
                if (C1244410iNY.LIZ().LIZLLL()) {
                    z = true;
                } else {
                    z = false;
                }
                sessionChecker.setEnableSessionCheck(z);
                c1250440iXH.LIZIZ = C1244410iNY.LIZ().LIZ();
                webViewPageContextProvider.LIZIZ = C1244410iNY.LIZ().LIZ();
                PthreadTimer pthreadTimer = C0X5F.LIZ;
                C0X5F.LIZ(C1244410iNY.LIZ().LIZIZ() * 1000);
                sessionChecker.setLatestUrlGetter(AFLambdaS440S0000000_27.get$arr$(5));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enableSessionCheck = ");
                if (!C1244410iNY.LIZ().LIZLLL()) {
                    z2 = false;
                }
                sb.append(z2);
                StringBuilderCache.release(sb);
                return 0;
            }
        });
        C1244220iNF.LIZJ(this.c);
        C1244220iNF.LIZIZ(this.c, new Class[]{C1243980iMr.class, C1244340iNR.class, C1243910iMk.class, C1244000iMt.class});
        C1241610iJ2.LIZ();
        final long jNanoTime2 = System.nanoTime();
        LJFF();
        LJ();
        Task.callInBackground(new Callable() { // from class: X.0iJ4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objCreateFailure2;
                try {
                    boolean z = Timon.LIZ;
                    IBpeaBusinessService iBpeaBusinessService = (IBpeaBusinessService) Timon.LIZJ(IBpeaBusinessService.class);
                    iBpeaBusinessService.LJJIIZI((Map) BusinessStatements.LIZ.getValue());
                    iBpeaBusinessService.LJJIL((JsonObject) C385001Uv.LJ("ab_repo_cold_boot").LJII("bpea_cert_info", "com/ss/android/ugc/aweme/legoImp/task/BPEAFactSettings", JsonObject.class, null, "ExpGroup2"));
                    objCreateFailure2 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.BPEATask$setDynamicCertStatements$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                if (thM1869exceptionOrNullimpl != null) {
                    ALog.e("TimonTask", thM1869exceptionOrNullimpl);
                }
                return Result.m1865boximpl(objCreateFailure2);
            }
        });
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.0iNa
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                Task.callInBackground(new ACallableS414S0100000_27(this.a, 20));
            }
        });
        final long jNanoTime3 = System.nanoTime();
        try {
            JSONObject jSONObjectLIZ = C207498161l.LIZ();
            C1242410iKK c1242410iKK = C1242400iKJ.LIZ;
            jSONObjectLIZ.optString("limitVersion");
            jSONObjectLIZ.optString("maxAppVersion");
            JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("certToLimit");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZ.optJSONObject("limitToCondition");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectLIZ.optJSONObject("conditions");
            C1242410iKK c1242410iKK2 = C1242400iKJ.LIZ;
            c1242410iKK2.LIZ = jSONObjectOptJSONObject;
            c1242410iKK2.LIZIZ = jSONObjectOptJSONObject2;
            c1242410iKK2.LIZJ = jSONObjectOptJSONObject3;
            C1242400iKJ.LIZIZ(C1242440iKN.LIZ());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.bpe", "sedeflim", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("BPEATask", thM1869exceptionOrNullimpl);
        }
        final long jNanoTime4 = System.nanoTime();
        final long jCurrentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
        Task.callInBackground(new Callable() { // from class: X.0iMq
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                BPEATask bPEATask = this.a;
                long j = jNanoTime2;
                long j2 = jNanoTime;
                float f = (j - j2) / 1000000.0f;
                long j3 = jNanoTime3;
                float f2 = (j3 - j) / 1000000.0f;
                long j4 = jNanoTime4;
                long j5 = jCurrentThreadTimeMillis2 - jCurrentThreadTimeMillis;
                bPEATask.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("initCost", Float.valueOf((j4 - j2) / 1000000.0f));
                jSONObject.put("threadInitCost", j5);
                jSONObject.put("loadConfigCost", Float.valueOf((j4 - j3) / 1000000.0f));
                jSONObject.put("initSDKCost", Float.valueOf(f));
                jSONObject.put("setDynamicConfigCost", Float.valueOf(f2));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("processName", bPEATask.LIZ());
                ApmAgent.monitorEvent("bpea_performance_init", jSONObject2, jSONObject, null);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(C1244290iNM c1244290iNM) {
        String strCertToken;
        String entryToken;
        String strCertType;
        String strCertToken2;
        String strCertType2;
        String strCertToken3;
        Cert cert;
        Cert cert2;
        Cert cert3;
        Cert cert4;
        String strCertToken4;
        Cert cert5;
        String string;
        Cert cert6;
        Map<String, Object> mapCustomInfo;
        Cert cert7;
        Cert cert8;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("bpea_error_code", String.valueOf(c1244290iNM.LIZJ));
        String str = c1244290iNM.LIZLLL;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("bpea_error_msg", str);
        CertContext certContext = c1244290iNM.LIZ;
        if (certContext == null || (cert8 = certContext.getCert()) == null || (strCertToken = cert8.certToken()) == null) {
            strCertToken = "";
        }
        linkedHashMap.put("bpea_cert_token", strCertToken);
        CertContext certContext2 = c1244290iNM.LIZ;
        if (certContext2 == null || (entryToken = certContext2.getEntryToken()) == null) {
            entryToken = "";
        }
        linkedHashMap.put("bpea_entry_token", entryToken);
        linkedHashMap.put("bpea_event_level", String.valueOf(c1244290iNM.LJFF.getValue()));
        linkedHashMap.put("bpea_event_type", c1244290iNM.LIZIZ);
        CertContext certContext3 = c1244290iNM.LIZ;
        String strCertToken5 = null;
        if (certContext3 != null && (cert7 = certContext3.getCert()) != null) {
            strCertType = cert7.certType();
        } else {
            strCertType = null;
        }
        if (Intrinsics.areEqual(strCertType, "HybridTokenCert")) {
            CertContext certContext4 = c1244290iNM.LIZ;
            if (certContext4 != null && (cert6 = certContext4.getCert()) != null && (mapCustomInfo = cert6.customInfo()) != null) {
                linkedHashMap.put("api_type", String.valueOf(mapCustomInfo.get("api_type")));
                linkedHashMap.put("api_name", String.valueOf(mapCustomInfo.get("api_name")));
                linkedHashMap.put("api_module", String.valueOf(mapCustomInfo.get("api_module")));
                linkedHashMap.put("api_namespace", String.valueOf(mapCustomInfo.get("api_namespace")));
                linkedHashMap.put("page_id", String.valueOf(mapCustomInfo.get("page_id")));
                linkedHashMap.put("page_type", String.valueOf(mapCustomInfo.get("page_type")));
            }
            linkedHashMap.put("bpea_cert_type", "Hybrid");
        } else {
            linkedHashMap.put("bpea_cert_type", "Regular");
        }
        Map<String, Object> map = c1244290iNM.LJII;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value == null || (string = value.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put(key, string);
            }
        }
        Throwable bPEACustomException = c1244290iNM.LJI;
        if (bPEACustomException == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("custom error:code=");
            sb.append(c1244290iNM.LIZJ);
            sb.append(" msg=");
            sb.append(c1244290iNM.LIZLLL);
            sb.append(" cert=");
            CertContext certContext5 = c1244290iNM.LIZ;
            if (certContext5 != null && (cert5 = certContext5.getCert()) != null) {
                strCertToken4 = cert5.certToken();
            } else {
                strCertToken4 = null;
            }
            sb.append(strCertToken4);
            bPEACustomException = new BPEACustomException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bpea_custom_error_");
        sb2.append(c1244290iNM.LIZJ);
        sb2.append('_');
        CertContext certContext6 = c1244290iNM.LIZ;
        if (certContext6 != null && (cert4 = certContext6.getCert()) != null) {
            strCertToken2 = cert4.certToken();
        } else {
            strCertToken2 = null;
        }
        sb2.append(strCertToken2);
        String strRelease = StringBuilderCache.release(sb2);
        Ensure.ensureNotReachHere(bPEACustomException, strRelease, linkedHashMap);
        if (c1244290iNM.LJFF == EventLevel.ERROR) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(" \nerrorMap=");
            sb3.append(linkedHashMap);
            sb3.append("\nstack=");
            sb3.append(bPEACustomException);
            StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(" \nerrorMap=");
            sb4.append(linkedHashMap);
            sb4.append("\nstack=");
            sb4.append(bPEACustomException);
            StringBuilderCache.release(sb4);
        }
        CertContext certContext7 = c1244290iNM.LIZ;
        if (certContext7 != null && (cert3 = certContext7.getCert()) != null) {
            strCertType2 = cert3.certType();
        } else {
            strCertType2 = null;
        }
        if (Intrinsics.areEqual(strCertType2, "HybridTokenCert")) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("hybrid_bpea_error:code=");
            sb5.append(c1244290iNM.LIZJ);
            sb5.append(" msg=");
            sb5.append(c1244290iNM.LIZLLL);
            sb5.append(" cert=");
            CertContext certContext8 = c1244290iNM.LIZ;
            if (certContext8 != null && (cert2 = certContext8.getCert()) != null) {
                strCertToken3 = cert2.certToken();
            } else {
                strCertToken3 = null;
            }
            sb5.append(strCertToken3);
            HybridBPEACustomException hybridBPEACustomException = new HybridBPEACustomException(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("hybrid_bpea_error_");
            sb6.append(c1244290iNM.LIZJ);
            sb6.append('_');
            CertContext certContext9 = c1244290iNM.LIZ;
            if (certContext9 != null && (cert = certContext9.getCert()) != null) {
                strCertToken5 = cert.certToken();
            }
            sb6.append(strCertToken5);
            Ensure.ensureNotReachHere(hybridBPEACustomException, StringBuilderCache.release(sb6), linkedHashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1244290iNM r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.BPEATask.LIZJ(X.0iNM):void");
    }
}
