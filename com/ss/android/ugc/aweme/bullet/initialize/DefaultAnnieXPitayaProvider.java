package com.ss.android.ugc.aweme.bullet.initialize;

import X.C0CZQ;
import X.C0CZS;
import X.C1222890hoq;
import X.C547700LTh;
import X.InterfaceC547680LTf;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.android.anniex.ability.service.AnnieXPitayaProvider;
import com.bytedance.android.anniex.pitaya.StrategyError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYModelInfo;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DefaultAnnieXPitayaProvider extends AnnieXPitayaProvider {
    public static final IPitayaCore b = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    public boolean a;

    @Override // com.bytedance.android.anniex.ability.service.AnnieXPitayaProvider
    public final boolean LIZ() {
        return this.a;
    }

    public DefaultAnnieXPitayaProvider() {
        HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXPitayaProvider.1
            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
            public void onHostSetup(boolean z) {
                if (z) {
                    DefaultAnnieXPitayaProvider.this.a = true;
                }
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AnnieXBlankDetect onHostSetup success: ");
                sb.append(z);
                String strRelease = StringBuilderCache.release(sb);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("AnnieXBlankDetect", strRelease, null, null);
            }
        });
    }

    @Override // com.bytedance.android.anniex.ability.service.AnnieXPitayaProvider
    public final void LIZIZ(Bitmap snapshot, final C1222890hoq taskConfig, final JSONObject data, final C547700LTh c547700LTh) throws JSONException {
        final C0CZS c0czs;
        StrategyError.ErrorCode errorCode;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(data, "data");
        data.put("image", new PTYCvMat(snapshot, null));
        if (!this.a) {
            c547700LTh.LIZ(false, false, null, null, null, null);
        }
        String key = taskConfig.LIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "caijing_half_blank_detection")) {
            c0czs = new C0CZS(4, "caijing_half_blank_detection", true);
        } else {
            c0czs = null;
        }
        final JSONObject jSONObject = new JSONObject();
        final PTYTaskResultCallback pTYTaskResultCallback = new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXPitayaProviderKt$getAdapterCallback$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                JSONObject params;
                StrategyError strategyError;
                JSONObject params2;
                String name;
                String version;
                String deployment;
                Integer numValueOf;
                List<PTYModelInfo> models;
                JSONObject jSONObject2 = jSONObject;
                long jElapsedRealtime = -1;
                if (jSONObject2 != null) {
                    long jOptLong = jSONObject2.optLong("start_time", -1L);
                    if (jOptLong != -1) {
                        jElapsedRealtime = SystemClock.elapsedRealtime() - jOptLong;
                    }
                }
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    jSONObject3.put("algorithm_duration", jElapsedRealtime);
                }
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c0czs);
                sb.append(" inference result: ");
                String buildTime = null;
                if (pTYTaskData != null) {
                    params = pTYTaskData.getParams();
                } else {
                    params = null;
                }
                sb.append(params);
                sb.append(", error is ");
                sb.append(pTYError);
                Integer numValueOf2 = null;
                hybridLogger.i("AnnieXBlankDetect", StringBuilderCache.release(sb), null, null);
                InterfaceC547680LTf interfaceC547680LTf = c547700LTh;
                if (interfaceC547680LTf != null) {
                    if (pTYError == null) {
                        strategyError = null;
                    } else {
                        strategyError = new StrategyError(pTYError.getDomain(), pTYError.getCode(), pTYError.getSubCode(), pTYError.getSummary(), pTYError.getStacks());
                    }
                    if (pTYTaskData != null) {
                        params2 = pTYTaskData.getParams();
                    } else {
                        params2 = null;
                    }
                    JSONObject jSONObject4 = jSONObject;
                    C0CZS c0czs2 = c0czs;
                    if (pTYPackageInfo != null) {
                        name = pTYPackageInfo.getName();
                        version = pTYPackageInfo.getVersion();
                        deployment = pTYPackageInfo.getDeployment();
                        numValueOf = Integer.valueOf(pTYPackageInfo.getTaskType());
                        numValueOf2 = Integer.valueOf(pTYPackageInfo.getFrom());
                        buildTime = pTYPackageInfo.getBuildTime();
                    } else {
                        name = null;
                        version = null;
                        deployment = null;
                        numValueOf = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (pTYPackageInfo != null && (models = pTYPackageInfo.getModels()) != null) {
                        for (PTYModelInfo pTYModelInfo : models) {
                            arrayList.add(new Object(pTYModelInfo.getName(), pTYModelInfo.getVersion(), pTYModelInfo.getEngineType(), pTYModelInfo.getModelGroup(), pTYModelInfo.getOriginModelPath()) { // from class: X.0Zk9
                                public final String LIZ;
                                public final String LIZIZ;
                                public final int LIZJ;
                                public final String LIZLLL;
                                public final String LJ;

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (!(obj instanceof C912460Zk9)) {
                                        return false;
                                    }
                                    C912460Zk9 c912460Zk9 = (C912460Zk9) obj;
                                    return Intrinsics.areEqual(this.LIZ, c912460Zk9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c912460Zk9.LIZIZ) && this.LIZJ == c912460Zk9.LIZJ && Intrinsics.areEqual(this.LIZLLL, c912460Zk9.LIZLLL) && Intrinsics.areEqual(this.LJ, c912460Zk9.LJ);
                                }

                                public final int hashCode() {
                                    int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
                                    String str = this.LIZLLL;
                                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                                    String str2 = this.LJ;
                                    return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
                                }

                                public final String toString() {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("PitayaModelInfo(name=");
                                    sb2.append(this.LIZ);
                                    sb2.append(", version=");
                                    sb2.append(this.LIZIZ);
                                    sb2.append(", engineType=");
                                    sb2.append(this.LIZJ);
                                    sb2.append(", modelGroup=");
                                    sb2.append(this.LIZLLL);
                                    sb2.append(", originModelPath=");
                                    sb2.append(this.LJ);
                                    sb2.append(')');
                                    return StringBuilderCache.release(sb2);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    Intrinsics.checkNotNullParameter(version, "version");
                                    this.LIZ = name;
                                    this.LIZIZ = version;
                                    this.LIZJ = i;
                                    this.LIZLLL = str;
                                    this.LJ = str;
                                }
                            });
                        }
                    }
                    interfaceC547680LTf.LIZ(true, z, strategyError, params2, jSONObject4, new C0CZQ(c0czs2, name, version, deployment, numValueOf, numValueOf2, buildTime, arrayList));
                }
            }
        };
        try {
            if (c0czs != null) {
                if (c0czs.LIZIZ) {
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    b.queryPackage(c0czs.LIZ, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXPitayaProvider$preCheckAndActualInference$1
                        @Override // com.bytedance.pitaya.api.PTYPackageCallback
                        public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) throws JSONException {
                            String str;
                            String version;
                            String name;
                            String version2;
                            String deployment;
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            JSONObject jSONObject2 = jSONObject;
                            if (z) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            jSONObject2.put("is_local_exist", str);
                            JSONObject jSONObject3 = jSONObject;
                            if (pTYPackageInfo == null || (version = pTYPackageInfo.getVersion()) == null) {
                                version = "";
                            }
                            jSONObject3.put("package_version", version);
                            jSONObject.put("pkg_query_duration", jElapsedRealtime2);
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c0czs);
                            sb.append(" queryPackage success: ");
                            sb.append(z);
                            sb.append(", \nerror is ");
                            sb.append(pTYError);
                            sb.append(", \npack_name: ");
                            String str2 = "null";
                            if (pTYPackageInfo == null || (name = pTYPackageInfo.getName()) == null) {
                                name = "null";
                            }
                            sb.append(name);
                            sb.append("\npack_version: ");
                            if (pTYPackageInfo == null || (version2 = pTYPackageInfo.getVersion()) == null) {
                                version2 = "null";
                            }
                            sb.append(version2);
                            sb.append("\npack_deployment: ");
                            if (pTYPackageInfo != null && (deployment = pTYPackageInfo.getDeployment()) != null) {
                                str2 = deployment;
                            }
                            sb.append(str2);
                            hybridLogger.i("AnnieXBlankDetect", StringBuilderCache.release(sb), null, null);
                            if (z) {
                                jSONObject.put("start_time", SystemClock.elapsedRealtime());
                                IPitayaCore iPitayaCore = DefaultAnnieXPitayaProvider.b;
                                String str3 = c0czs.LIZ;
                                PTYTaskData pTYTaskData = new PTYTaskData(data);
                                C1222890hoq c1222890hoq = taskConfig;
                                iPitayaCore.runTask(str3, pTYTaskData, new PTYTaskConfig(c1222890hoq.LIZIZ, c1222890hoq.LIZJ, c1222890hoq.LIZLLL), pTYTaskResultCallback);
                                return;
                            }
                            pTYTaskResultCallback.onResult(false, pTYError, null, null);
                            IPitayaCore iPitayaCore2 = DefaultAnnieXPitayaProvider.b;
                            final C0CZS c0czs2 = c0czs;
                            iPitayaCore2.downloadPackage(c0czs2.LIZ, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXPitayaProvider$preCheckAndActualInference$1$onResult$1
                                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                                public void onResult(boolean z2, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                                    HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(c0czs2);
                                    sb2.append(" downloadPackage success: ");
                                    sb2.append(z2);
                                    sb2.append(", error is ");
                                    sb2.append(pTYError2);
                                    hybridLogger2.i("AnnieXBlankDetect", StringBuilderCache.release(sb2), null, null);
                                }
                            });
                        }
                    });
                    return;
                }
                errorCode = StrategyError.ErrorCode.STRATEGY_DISABLE;
            } else {
                errorCode = StrategyError.ErrorCode.STRATEGY_UNKNOWN;
            }
            PTYError pTYError = new PTYError(StrategyError.Domain.BDP.getDomain(), errorCode.getCode(), errorCode.getCode(), errorCode.name(), null);
            pTYTaskResultCallback.onResult(false, pTYError, null, null);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c0czs);
            sb.append(" inference error: ");
            sb.append(pTYError);
            hybridLogger.e("AnnieXBlankDetect", StringBuilderCache.release(sb), null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.DefaultAnnieXPitayaProvider", "pre1chandact3inf9", "java/lang/Exception", ProfileManager.VERSION);
            StrategyError.ErrorCode errorCode2 = StrategyError.ErrorCode.UNKNOWN_EXCEPTION;
            PTYError pTYError2 = new PTYError(StrategyError.Domain.BDP.getDomain(), errorCode2.getCode(), errorCode2.getCode(), e.getMessage(), CollectionsKt__CollectionsJVMKt.listOf(Log.getStackTraceString(e)));
            pTYTaskResultCallback.onResult(false, pTYError2, null, null);
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c0czs);
            sb2.append(" inference error: ");
            sb2.append(pTYError2);
            hybridLogger2.e("AnnieXBlankDetect", StringBuilderCache.release(sb2), null, null);
        }
    }
}
