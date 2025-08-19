package com.ss.android.ugc.aweme.discover.commodity.helper;

import X.C0Z1B;
import X.C1181720gkR;
import X.C1222900hor;
import X.C1222930hou;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class RealTimeRankPitayaHelper {
    public static final Gson LIZ = new Gson();

    public static String LIZ() {
        Object valueForKey;
        IKVStore iKVStoreCreateInMemoryKVStore;
        if (!C1181720gkR.LIZ()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                try {
                    System.currentTimeMillis();
                    IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                    if (featureCore != null && (iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore("douyin_clientai_ecom_feature")) != null) {
                        valueForKey = iKVStoreCreateInMemoryKVStore.getValueForKey("pitaya_douyin_feature_search_in_mall_key");
                    } else {
                        valueForKey = null;
                    }
                    if (valueForKey instanceof JSONArray) {
                        C0Z1B.LIZ((JSONArray) valueForKey, new ALambdaS910S0100000_26(arrayList, (List<C1222930hou>) 33));
                    }
                } catch (Error e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.rea23", "grefrepar", "java/lang/Error", ProfileManager.VERSION);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.h.rea23", "grefrepar", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZIZ("search");
            C1222900hor c1222900hor = new C1222900hor();
            c1222900hor.LIZ(CollectionsKt___CollectionsKt.toList(arrayList));
            String json = GsonProtectorUtils.toJson(LIZ, c1222900hor);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Throwable th) {
            LIZIZ("search");
            throw th;
        }
    }

    public static void LIZIZ(final String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("run_type", eventName);
        core.runTask("search_in_mall_feature", new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.discover.commodity.helper.RealTimeRankPitayaHelper$sendEventToPitaya$2
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pitaya runtask eventName = ");
                sb.append(eventName);
                sb.append(", result: ");
                sb.append(z);
                sb.append(", errorCode: ");
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                Logger.d("RealTimeRankManager", StringBuilderCache.release(sb));
            }
        });
    }
}
