package com.ss.android.ugc.aweme.init.runnable;

import X.C1257660iiv;
import X.C385001Uv;
import com.bytedance.android.bst.api.config.IBstConfigProvider;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.ugc.aweme.experiment.BstSDKInitOptExp;
import com.ss.android.ugc.aweme.experiment.BstSDKUpdateSettingsExp;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BstConfigProviderImpl implements IBstConfigProvider {
    public static final BstConfigProviderImpl LIZ = new BstConfigProviderImpl();

    public static BstConfigProviderImpl LIZJ() {
        return new BstConfigProviderImpl();
    }

    @Override // com.bytedance.android.bst.api.config.IBstConfigProvider
    public final boolean LIZ() {
        return BstSDKInitOptExp.LIZ();
    }

    @Override // com.bytedance.android.bst.api.config.IBstConfigProvider
    public final long LIZIZ() {
        Lazy lazy = BstSDKUpdateSettingsExp.LIZ;
        return ((Number) BstSDKUpdateSettingsExp.LIZ.getValue()).longValue();
    }

    @Override // com.bytedance.android.bst.api.config.IBstConfigProvider
    public final C1257660iiv getConfig() {
        boolean z;
        final C1257660iiv c1257660iiv = new C1257660iiv();
        c1257660iiv.LIZ = AFLambdaS385S0000000_27.get$arr$(74);
        c1257660iiv.LIZIZ = (BstConfigProviderImpl$getConfig$1$2) new Function1<String, String>() { // from class: com.ss.android.ugc.aweme.init.runnable.BstConfigProviderImpl$getConfig$1$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(String str) {
                Object objCreateFailure;
                JsonElement jsonElement;
                Object objCreateFailure2;
                String key = str;
                Intrinsics.checkNotNullParameter(key, "key");
                int iHashCode = key.hashCode();
                if (iHashCode != -1303729259) {
                    if (iHashCode != 222702587) {
                        if (iHashCode != 1885816527 || !key.equals("bst_ab_configs")) {
                            return null;
                        }
                        try {
                            objCreateFailure2 = (JsonObject) C385001Uv.LJ("ab_repo_cold_boot").LJII("bst_ab_configs_new", "com/ss/android/ugc/aweme/init/runnable/BstSDKABSettings", JsonObject.class, null, "ExpGroup2");
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ini.run.bs", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        JsonElement jsonElement2 = (JsonElement) objCreateFailure2;
                        if (jsonElement2 == null) {
                            return null;
                        }
                        return jsonElement2.toString();
                    }
                    if (!key.equals("bst_rules") || (jsonElement = (JsonElement) SettingsManager.getInstance().getValueSafely("bst_rules", JsonObject.class, null)) == null) {
                        return null;
                    }
                    return jsonElement.toString();
                }
                if (!key.equals("bst_config_inner")) {
                    return null;
                }
                try {
                    objCreateFailure = (JsonObject) C385001Uv.LJ("ab_repo_cold_boot").LJII("bst_config_inner", "com/ss/android/ugc/aweme/init/runnable/BstSDKInnerSettings", JsonObject.class, null, "ExpGroup2");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ini.run.bst2", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JsonElement jsonElement3 = (JsonElement) objCreateFailure;
                if (jsonElement3 == null) {
                    return null;
                }
                return jsonElement3.toString();
            }
        };
        ArrayList arrayList = (ArrayList) c1257660iiv.LIZJ;
        arrayList.add("com.ss.android.ugc.aweme.search.activity.SearchResultActivity");
        arrayList.add("com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity");
        c1257660iiv.LIZLLL = new Function3<Long, Long, String, Object>() { // from class: com.ss.android.ugc.aweme.init.runnable.BstConfigProviderImpl$getConfig$1$4
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Long l, Long l2, String str) {
                String logDirPath;
                Object objCreateFailure;
                long jLongValue = l.longValue();
                long jLongValue2 = l2.longValue();
                String tag = str;
                Intrinsics.checkNotNullParameter(tag, "tag");
                ALogConfig aLogConfig = ALog.sConfig;
                if (aLogConfig != null && (logDirPath = aLogConfig.getLogDirPath()) != null) {
                    try {
                        ApmAgent.activeUploadAlog(logDirPath, jLongValue, jLongValue2, tag, new IALogActiveUploadObserver(c1257660iiv) { // from class: X.02bn
                            @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
                            public final void flushAlogDataToFile() {
                                try {
                                    ALog.syncFlush();
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ini.run.BstConfigProviderImpl$getConfig$1$4$1$1$1", "flushAlogDataToFile", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        });
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ini.run.BstConfigProviderImpl$getConfig$1$4", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    return Result.m1865boximpl(objCreateFailure);
                }
                return "fail";
            }
        };
        if (AppContextManager.INSTANCE.getAppId() == 1128) {
            z = true;
        } else {
            z = false;
        }
        c1257660iiv.LJ = z;
        return c1257660iiv;
    }
}
