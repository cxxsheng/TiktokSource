package com.ss.android.ugc.aweme.ml.infra.runner;

import X.AnonymousClass1328;
import X.C19948512ue;
import X.C19956412vv;
import X.C199875132g;
import X.C20011013Bh;
import android.text.TextUtils;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.DataFetcher;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.PitayaMlConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartPitayaMlEngineRunner extends AnonymousClass1328 {
    public static final String LJIIIZ = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public final String LIZJ;
    public final InputFeaturesConfig LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public long LJI;
    public int LJII;
    public boolean LJIIIIZZ;

    @Override // X.C131Z
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // X.C131Z
    public final boolean LIZLLL() {
        return LIZJ();
    }

    @Override // X.C131Z
    public final boolean LIZIZ() {
        return !TextUtils.isEmpty(this.LIZJ);
    }

    @Override // X.C131Z
    public final boolean LIZJ() {
        boolean z;
        if (!this.LJIIIIZZ) {
            if (LIZIZ() && SmartClientExperiment.isOpenSmartClient() && SmartClientManager.INSTANCE.getInitSmartClient() && PitayaCoreFactory.getCore(LJIIIZ).isReady()) {
                z = true;
            } else {
                z = false;
            }
            this.LJIIIIZZ = z;
        }
        boolean z2 = C20011013Bh.LIZ;
        return this.LJIIIIZZ;
    }

    @Override // X.C131Z
    public final void LJ() {
        final String str = this.LIZJ;
        if (str == null) {
            return;
        }
        String str2 = LJIIIZ;
        if (PitayaCoreFactory.getCore(str2).isReady()) {
            IPitayaCore core = PitayaCoreFactory.getCore(str2);
            PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
            pTYTaskConfig.setCallType(13);
            core.runTask(str, null, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.ml.infra.runner.SmartPitayaMlEngineRunner$preloadEnv$2
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C131Z
    public final SmartOutputData LJII(SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LJIIJ(true, inputData, new SmartService.Callback() { // from class: X.12w7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
            public final void onSmartResult(SmartOutputData smartOutputData) {
                objectRef.element = smartOutputData;
            }
        });
        return (SmartOutputData) objectRef.element;
    }

    @Override // X.C131Z
    public final void LJI(SmartInputData inputData, SmartService.Callback callback) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        LJIIJ(true, inputData, callback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartPitayaMlEngineRunner(String name, PitayaMlConfig config, SmartSceneConfig sceneConfig) {
        super(sceneConfig, name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        this.LIZJ = config.getBusinessName();
        this.LIZLLL = sceneConfig.getFeatures();
        this.LJ = config.getOutType();
        this.LJFF = config.getEnabledFetcher();
    }

    @Override // X.AnonymousClass1328
    public final void LJIIIZ(int i, JSONObject json, C19948512ue params) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(params, "params");
        if (i == 2) {
            json.putOpt("sdk_duration", Long.valueOf(this.LJI));
            json.putOpt("sdk_success", Integer.valueOf(this.LJII));
            json.putOpt("sdk_type", "pitaya-ml");
        }
    }

    public final void LJIIJ(boolean z, final SmartInputData smartInputData, final SmartService.Callback callback) {
        long jCurrentTimeMillis;
        PTYTaskData pTYTaskData;
        final SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        try {
            this.LJI = -1L;
            this.LJII = 0;
            String str = this.LIZJ;
            if (str == null) {
                smartOutputData.LJ = -1;
                callback.onSmartResult(smartOutputData);
                return;
            }
            if (!LIZJ()) {
                boolean z2 = C20011013Bh.LIZ;
                smartOutputData.LJ = -2;
                callback.onSmartResult(smartOutputData);
                return;
            }
            final Ref.LongRef longRef = new Ref.LongRef();
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            longRef.element = jCurrentTimeMillis;
            if (this.LJFF) {
                pTYTaskData = new PTYTaskData(null);
                final String str2 = this.LIZIZ;
                pTYTaskData.setDataFetcher(new DataFetcher(str2, smartInputData) { // from class: X.12vw
                    public final SmartInputData LIZ;
                    public final C19948612uf LIZIZ;

                    {
                        Intrinsics.checkNotNullParameter(smartInputData, "inputData");
                        Intrinsics.checkNotNullParameter(str2, "logTag");
                        this.LIZ = smartInputData;
                        this.LIZIZ = C595102Dq.LIZ().LJIIL("static");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0033 A[PHI: r4
                      0x0033: PHI (r4v2 java.lang.String) = (r4v5 java.lang.Object), (r4v6 java.lang.Object) binds: [B:8:0x0021, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // com.bytedance.pitaya.api.bean.DataFetcher
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.String[] fetchAsString(java.lang.String[] r7, java.lang.String r8) {
                        /*
                            r6 = this;
                            java.lang.String r0 = "keys"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            java.lang.String r0 = "default"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            int r1 = r7.length
                            java.lang.String[] r3 = new java.lang.String[r1]
                            r2 = 0
                            r0 = 0
                        Lf:
                            if (r0 >= r1) goto L16
                            r3[r0] = r8
                            int r0 = r0 + 1
                            goto Lf
                        L16:
                            int r1 = r7.length
                        L17:
                            if (r2 >= r1) goto L84
                            com.ss.ugc.clientai.core.api.SmartInputData r4 = r6.LIZ
                            r0 = r7[r2]
                            java.lang.Object r4 = X.C19956412vv.LIZ(r0, r4)
                            if (r4 != 0) goto L33
                            X.12uf r5 = r6.LIZIZ
                            r4 = 0
                            if (r5 == 0) goto L30
                            r0 = r7[r2]
                            java.lang.Object r4 = r5.LJFF(r0, r4)
                            if (r4 != 0) goto L33
                        L30:
                            int r2 = r2 + 1
                            goto L17
                        L33:
                            boolean r0 = r4 instanceof java.lang.String
                            if (r0 == 0) goto L66
                            r0 = r4
                        L38:
                            r3[r2] = r0
                            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "DataFetcherImpl fetchAsString "
                            r5.append(r0)
                            r0 = r7[r2]
                            r5.append(r0)
                            java.lang.String r0 = " : "
                            r5.append(r0)
                            r0 = r3[r2]
                            r5.append(r0)
                            java.lang.String r0 = ", org: "
                            r5.append(r0)
                            r5.append(r4)
                            java.lang.String r0 = ", default:"
                            r5.append(r0)
                            r5.append(r8)
                            com.bytedance.memoryx.StringBuilderCache.release(r5)
                            goto L30
                        L66:
                            boolean r0 = r4 instanceof java.lang.Number
                            if (r0 == 0) goto L6f
                            java.lang.String r0 = r4.toString()
                            goto L38
                        L6f:
                            boolean r0 = r4 instanceof java.lang.Boolean
                            if (r0 == 0) goto L82
                            r0 = r4
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 == 0) goto L7f
                            java.lang.String r0 = "true"
                            goto L38
                        L7f:
                            java.lang.String r0 = "false"
                            goto L38
                        L82:
                            r0 = r8
                            goto L38
                        L84:
                            return r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C19956512vw.fetchAsString(java.lang.String[], java.lang.String):java.lang.String[]");
                    }

                    @Override // com.bytedance.pitaya.api.bean.DataFetcher
                    public final double[] fetchAsNumber(String[] keys, double d) {
                        double dDoubleValue;
                        double dDoubleValue2;
                        double d2;
                        Intrinsics.checkNotNullParameter(keys, "keys");
                        ArrayList arrayList = new ArrayList();
                        int length = keys.length;
                        for (int i = 0; i < length; i++) {
                            Object objLIZ = C19956412vv.LIZ(keys[i], this.LIZ);
                            if (objLIZ == null) {
                                C19948612uf c19948612uf = this.LIZIZ;
                                objLIZ = null;
                                if (c19948612uf != null) {
                                    objLIZ = c19948612uf.LJFF(keys[i], null);
                                }
                            }
                            if (objLIZ instanceof Number) {
                                arrayList.add(Double.valueOf(((Number) objLIZ).doubleValue()));
                            } else if (objLIZ instanceof Boolean) {
                                if (((Boolean) objLIZ).booleanValue()) {
                                    d2 = 1.0d;
                                } else {
                                    d2 = 0.0d;
                                }
                                arrayList.add(Double.valueOf(d2));
                            } else if (objLIZ instanceof String) {
                                Number numberLIZJ = C620002Nf.LIZJ(objLIZ);
                                if (numberLIZJ != null) {
                                    dDoubleValue2 = numberLIZJ.doubleValue();
                                } else {
                                    dDoubleValue2 = d;
                                }
                                arrayList.add(Double.valueOf(dDoubleValue2));
                            } else if (objLIZ instanceof int[]) {
                                int length2 = ((int[]) objLIZ).length;
                                for (int i2 = 0; i2 < length2; i2++) {
                                    arrayList.add(Double.valueOf(r8[i2]));
                                }
                            } else if (objLIZ instanceof long[]) {
                                int length3 = ((long[]) objLIZ).length;
                                for (int i3 = 0; i3 < length3; i3++) {
                                    arrayList.add(Double.valueOf(r10[i3]));
                                }
                            } else if (objLIZ instanceof float[]) {
                                int length4 = ((float[]) objLIZ).length;
                                for (int i4 = 0; i4 < length4; i4++) {
                                    arrayList.add(Double.valueOf(r8[i4]));
                                }
                            } else if (objLIZ instanceof double[]) {
                                for (double d3 : (double[]) objLIZ) {
                                    arrayList.add(Double.valueOf(d3));
                                }
                            } else if (objLIZ instanceof Object[]) {
                                for (Object obj : (Object[]) objLIZ) {
                                    Number numberLIZJ2 = C620002Nf.LIZJ(obj);
                                    if (numberLIZJ2 != null) {
                                        dDoubleValue = numberLIZJ2.doubleValue();
                                    } else {
                                        dDoubleValue = d;
                                    }
                                    arrayList.add(Double.valueOf(dDoubleValue));
                                }
                            } else if (objLIZ instanceof JSONArray) {
                                JSONArray jSONArray = (JSONArray) objLIZ;
                                int length5 = jSONArray.length();
                                for (int i5 = 0; i5 < length5; i5++) {
                                    arrayList.add(Double.valueOf(jSONArray.optDouble(i5, d)));
                                }
                            } else {
                                arrayList.add(Double.valueOf(d));
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("DataFetcherImpl fetchAsNumber ");
                            sb.append(keys[i]);
                            sb.append(" : ");
                            sb.append(objLIZ);
                            sb.append(", default:");
                            sb.append(d);
                            StringBuilderCache.release(sb);
                        }
                        return CollectionsKt___CollectionsKt.toDoubleArray(arrayList);
                    }
                });
            } else {
                pTYTaskData = new PTYTaskData(C199875132g.LIZLLL(smartInputData, this.LIZIZ, this.LIZLLL));
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            synchronized (this) {
                IPitayaCore core = PitayaCoreFactory.getCore(LJIIIZ);
                PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(true, null, -1.0f);
                pTYTaskConfig.setCallType(14);
                core.runTask(str, pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.ml.infra.runner.SmartPitayaMlEngineRunner$doRun$1$2
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z3, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                        int code;
                        JSONObject params;
                        JSONArray jSONArrayOptJSONArray;
                        String strOptString;
                        Map<String, Object> map;
                        Map<String, Object> map2;
                        JSONObject params2;
                        this.this$0.LJI = System.currentTimeMillis() - jCurrentTimeMillis2;
                        if (C20011013Bh.LIZ) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - longRef.element;
                            this.this$0.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pitaya-ml sdk run, outputType:");
                            sb.append(this.this$0.LJ);
                            sb.append(" onTaskResult: cost=");
                            sb.append(jCurrentTimeMillis3);
                            sb.append(", sdkCost=");
                            sb.append(this.this$0.LJI);
                            sb.append(" success=");
                            sb.append(z3);
                            sb.append(" errorCode=");
                            sb.append(pTYError);
                            sb.append(" resultJson=");
                            if (pTYTaskData2 != null) {
                                params2 = pTYTaskData2.getParams();
                            } else {
                                params2 = null;
                            }
                            sb.append(params2);
                            sb.append(" enabledFetcher=");
                            sb.append(this.this$0.LJFF);
                            sb.append(", threadName=");
                            sb.append(ThreadMethodProxy.currentThread().getName());
                            StringBuilderCache.release(sb);
                        }
                        SmartPitayaMlEngineRunner smartPitayaMlEngineRunner = this.this$0;
                        if (pTYError != null) {
                            code = pTYError.getCode();
                        } else {
                            code = 0;
                        }
                        smartPitayaMlEngineRunner.LJII = code;
                        if (pTYTaskData2 != null) {
                            params = pTYTaskData2.getParams();
                        } else {
                            params = null;
                        }
                        if (z3 && params != null) {
                            SmartPitayaMlEngineRunner smartPitayaMlEngineRunner2 = this.this$0;
                            SmartOutputData smartOutputData2 = smartOutputData;
                            SmartInputData smartInputData2 = smartInputData;
                            smartPitayaMlEngineRunner2.getClass();
                            JSONArray jSONArrayOptJSONArray2 = params.optJSONArray("outputs");
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 1) {
                                smartOutputData2.LJ = 0;
                                int length = jSONArrayOptJSONArray2.length();
                                for (int i = 0; i < length; i++) {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i);
                                    if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(MiPushMessage.KEY_EXTRA)) != null && (strOptString = jSONArrayOptJSONArray.optString(0)) != null) {
                                        SmartOutputData smartOutputData3 = new SmartOutputData((Object) null);
                                        smartOutputData3.LIZIZ(jSONObjectOptJSONObject);
                                        smartOutputData2.LIZJ().put(strOptString, smartOutputData3);
                                        String strOptString2 = jSONArrayOptJSONArray.optString(1);
                                        if (strOptString2 != null) {
                                            Object objLIZ = C19956412vv.LIZ(strOptString2, smartInputData2);
                                            if (objLIZ != null && (map2 = smartOutputData3.LIZLLL) != null) {
                                                map2.put("target", objLIZ);
                                            }
                                            String strOptString3 = jSONArrayOptJSONArray.optString(2);
                                            if (strOptString3 != null && (map = smartOutputData3.LIZLLL) != null) {
                                                map.put("group", strOptString3);
                                            }
                                        }
                                    }
                                }
                            } else {
                                smartOutputData2.LIZIZ(params);
                            }
                        } else {
                            smartOutputData.LJ = -4;
                        }
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.inf1.run1.sma92", "doru", "java/lang/Exception", ProfileManager.VERSION);
            smartOutputData.LJ = -6;
            callback.onSmartResult(smartOutputData);
        }
    }
}
