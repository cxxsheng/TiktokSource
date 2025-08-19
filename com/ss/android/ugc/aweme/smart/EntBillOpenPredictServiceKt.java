package com.ss.android.ugc.aweme.smart;

import X.C776480URf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class EntBillOpenPredictServiceKt {
    public static final Object LIZ(C776480URf c776480URf, Continuation<? super Boolean> continuation) throws JSONException {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        try {
            if (c776480URf.LIZ == EntBillOpenPredictScene.unknown) {
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                Result.m1866constructorimpl(boolBoxBoolean);
                cancellableContinuationImpl.resumeWith(boolBoxBoolean);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("show_event_name", c776480URf.LIZ.getValue());
            PTYTaskData pTYTaskData = new PTYTaskData(jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start request, scene: ");
            sb.append(c776480URf.LIZ);
            ALog.i("EntBillOpenPredictService", StringBuilderCache.release(sb));
            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(true, null, -1.0f);
            pTYTaskConfig.setCallType(14);
            core.runTask("playlet_predict", pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.smart.EntBillOpenPredictServiceKt$await$2$2
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("on response: success=");
                    sb2.append(z);
                    sb2.append(" errorCode=");
                    sb2.append(pTYError);
                    sb2.append(" resultJson=");
                    JSONObject params = null;
                    if (pTYTaskData2 != null) {
                        params = pTYTaskData2.getParams();
                    }
                    sb2.append(params);
                    ALog.i("EntBillOpenPredictService", StringBuilderCache.release(sb2));
                    if (z && pTYTaskData2 != null && pTYTaskData2.getParams() != null) {
                        JSONObject params2 = pTYTaskData2.getParams();
                        Intrinsics.checkNotNull(params2);
                        Boolean boolValueOf = Boolean.valueOf(params2.optBoolean("predict_result", false));
                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(boolValueOf);
                        cancellableContinuation.resumeWith(boolValueOf);
                        return;
                    }
                    CancellableContinuation<Boolean> cancellableContinuation2 = cancellableContinuationImpl;
                    Boolean bool = Boolean.FALSE;
                    Result.m1866constructorimpl(bool);
                    cancellableContinuation2.resumeWith(bool);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sma.ent34", "awa1", "java/lang/Exception", ProfileManager.VERSION);
            Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
            Result.m1866constructorimpl(boolBoxBoolean2);
            cancellableContinuationImpl.resumeWith(boolBoxBoolean2);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
