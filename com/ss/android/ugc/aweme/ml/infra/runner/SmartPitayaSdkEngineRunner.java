package com.ss.android.ugc.aweme.ml.infra.runner;

import X.AnonymousClass1328;
import X.C19948512ue;
import X.C199875132g;
import X.C20011013Bh;
import android.text.TextUtils;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.PitayaConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartPitayaSdkEngineRunner extends AnonymousClass1328 {
    public static final String LJIIIIZZ = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public final String LIZJ;
    public final InputFeaturesConfig LIZLLL;
    public final String LJ;
    public long LJFF;
    public int LJI;
    public boolean LJII;

    @Override // X.C131Z
    public final void LJ() {
    }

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
        if (!this.LJII) {
            if (LIZIZ() && SmartClientExperiment.isOpenSmartClient() && SmartClientManager.INSTANCE.getInitSmartClient() && PitayaCoreFactory.getCore(LJIIIIZZ).isReady()) {
                z = true;
            } else {
                z = false;
            }
            this.LJII = z;
        }
        boolean z2 = C20011013Bh.LIZ;
        return this.LJII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C131Z
    public final SmartOutputData LJII(SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LJIIJ(true, inputData, new SmartService.Callback() { // from class: X.12w8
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
        LJIIJ(false, inputData, callback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartPitayaSdkEngineRunner(String name, PitayaConfig config, SmartSceneConfig sceneConfig) {
        super(sceneConfig, name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        this.LIZJ = config.getBusinessName();
        this.LIZLLL = sceneConfig.getFeatures();
        this.LJ = config.getOutType();
    }

    @Override // X.AnonymousClass1328
    public final void LJIIIZ(int i, JSONObject json, C19948512ue params) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(params, "params");
        if (i == 2) {
            json.putOpt("sdk_duration", Long.valueOf(this.LJFF));
            json.putOpt("sdk_success", Integer.valueOf(this.LJI));
            json.putOpt("sdk_type", "pitaya-py");
        }
    }

    public final void LJIIJ(boolean z, SmartInputData smartInputData, final SmartService.Callback callback) {
        long jCurrentTimeMillis;
        final SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        try {
            this.LJFF = -1L;
            this.LJI = 0;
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
            PTYTaskData pTYTaskData = new PTYTaskData(C199875132g.LIZLLL(smartInputData, this.LIZIZ, this.LIZLLL));
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            synchronized (this) {
                PitayaCoreFactory.getCore(LJIIIIZZ).runTask(str, pTYTaskData, new PTYTaskConfig(z, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.ml.infra.runner.SmartPitayaSdkEngineRunner$doRun$1$1
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z3, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                        int code;
                        JSONObject params;
                        JSONObject params2;
                        this.this$0.LJFF = System.currentTimeMillis() - jCurrentTimeMillis2;
                        if (C20011013Bh.LIZ) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - longRef.element;
                            this.this$0.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pitaya sdk run, outputType:");
                            sb.append(this.this$0.LJ);
                            sb.append(" onTaskResult cost:");
                            sb.append(jCurrentTimeMillis3);
                            sb.append(" success:");
                            sb.append(z3);
                            sb.append(" errorCode:");
                            sb.append(pTYError);
                            sb.append(" resultJson:");
                            if (pTYTaskData2 != null) {
                                params2 = pTYTaskData2.getParams();
                            } else {
                                params2 = null;
                            }
                            sb.append(params2);
                            StringBuilderCache.release(sb);
                        }
                        SmartPitayaSdkEngineRunner smartPitayaSdkEngineRunner = this.this$0;
                        if (pTYError != null) {
                            code = pTYError.getCode();
                        } else {
                            code = 0;
                        }
                        smartPitayaSdkEngineRunner.LJI = code;
                        if (pTYTaskData2 != null) {
                            params = pTYTaskData2.getParams();
                        } else {
                            params = null;
                        }
                        if (z3 && params != null) {
                            SmartPitayaSdkEngineRunner smartPitayaSdkEngineRunner2 = this.this$0;
                            SmartOutputData smartOutputData2 = smartOutputData;
                            if (Intrinsics.areEqual(smartPitayaSdkEngineRunner2.LJ, "multi_task")) {
                                smartOutputData2.LJ = 0;
                                JSONObject jSONObjectOptJSONObject = params.optJSONObject("result");
                                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() >= 0) {
                                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        SmartOutputData smartOutputData3 = new SmartOutputData((Object) null);
                                        smartOutputData3.LIZIZ(jSONObjectOptJSONObject.optJSONObject(next));
                                        smartOutputData2.LIZJ().put(next, smartOutputData3);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.inf1.run1.sma88", "doru", "java/lang/Exception", ProfileManager.VERSION);
            smartOutputData.LJ = -6;
            callback.onSmartResult(smartOutputData);
        }
    }
}
