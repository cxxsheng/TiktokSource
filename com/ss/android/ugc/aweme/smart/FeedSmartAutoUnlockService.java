package com.ss.android.ugc.aweme.smart;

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
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class FeedSmartAutoUnlockService {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_fresh", "homepage_follow", "homepage_playlet_stream", "playlet_center_page_stream", "homepage_familiar"});

    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
    public static boolean LIZ(String str) {
        try {
            if (!CollectionsKt___CollectionsKt.contains(LIZ, str)) {
                ALog.i("FeedSmartAutoUnlockService", "getPredictResult->not in homepage scene, directly return true");
                return true;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            ?? r1 = Unit.INSTANCE;
            callResult.value = r1;
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = r1;
            }
            callScope.getCallResult();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPredictResult->businessId: ");
            sb.append("iaa_auto_unlock_service_douyin");
            ALog.i("FeedSmartAutoUnlockService", StringBuilderCache.release(sb));
            if ("iaa_auto_unlock_service_douyin".length() == 0) {
                return booleanRef.element;
            }
            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            PTYTaskData pTYTaskData = new PTYTaskData(new JSONObject());
            PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(true, null, -1.0f);
            pTYTaskConfig.setCallType(14);
            core.runTask("iaa_auto_unlock_service_douyin", pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.smart.FeedSmartAutoUnlockService$getPredictResult$3
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getPredictResult->on response: success=");
                    sb2.append(z);
                    sb2.append(" errorCode=");
                    sb2.append(pTYError);
                    sb2.append(" resultJson=");
                    JSONObject params = null;
                    if (pTYTaskData2 != null) {
                        params = pTYTaskData2.getParams();
                    }
                    sb2.append(params);
                    ALog.i("FeedSmartAutoUnlockService", StringBuilderCache.release(sb2));
                    if (z && pTYTaskData2 != null && pTYTaskData2.getParams() != null) {
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        JSONObject params2 = pTYTaskData2.getParams();
                        Intrinsics.checkNotNull(params2);
                        booleanRef2.element = params2.optBoolean("iaa_is_auto_unlock", false);
                    }
                }
            });
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getPredictResult-> ready to return: ");
            sb2.append(booleanRef.element);
            ALog.i("FeedSmartAutoUnlockService", StringBuilderCache.release(sb2));
            return booleanRef.element;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sma.FeedSmartAutoUnlockService", "getPredictResult", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getPredictResult-> caught exception: ");
            sb3.append(e);
            ALog.i("FeedSmartAutoUnlockService", StringBuilderCache.release(sb3));
            return false;
        }
    }
}
