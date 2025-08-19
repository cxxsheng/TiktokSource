package com.ss.android.ugc.aweme.smartclient;

import X.C0B6L;
import X.C0BE4;
import X.InterfaceC300990BkE;
import X.InterfaceC912590ZkM;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class CommunityPitayaMessageHandler implements PTYMessageHandler {
    public final String TAG;
    public final String businessName;

    public CommunityPitayaMessageHandler(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.businessName = businessName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommunityPitayaMessageHandler_");
        sb.append(businessName);
        this.TAG = StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.pitaya.api.PTYMessageHandler
    public JSONObject onMessage(JSONObject message) {
        Object next;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            String strOptString = message.optString("client_action");
            JSONObject jSONObjectOptJSONObject = message.optJSONObject(MiPushMessage.KEY_EXTRA);
            String producerName = message.optString("scene_name");
            if (Intrinsics.areEqual(strOptString, "send_feature")) {
                JSONArray jSONArrayOptJSONArray = message.optJSONArray("features");
                C0BE4 c0be4 = C0BE4.LIZ;
                Intrinsics.checkNotNull(producerName);
                Intrinsics.checkNotNullParameter(producerName, "producerName");
                Iterator it = ((ArrayList) C0BE4.LIZLLL).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((InterfaceC300990BkE) next).LIZ().contains(producerName)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC300990BkE interfaceC300990BkE = (InterfaceC300990BkE) next;
                if (interfaceC300990BkE == null) {
                    return null;
                }
                return interfaceC300990BkE.LIZIZ(jSONArrayOptJSONArray);
            }
            if (Intrinsics.areEqual(strOptString, "use_strategy")) {
                JSONObject jSONObjectOptJSONObject2 = message.optJSONObject("strategy");
                Intrinsics.checkNotNull(producerName);
                makeDecision(jSONObjectOptJSONObject2, producerName, jSONObjectOptJSONObject);
                return null;
            }
            C0BE4 c0be42 = C0BE4.LIZ;
            C0BE4.LJ.post(new C0B6L(producerName, jSONObjectOptJSONObject));
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sma12.com334", "ome", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e(this.TAG, "onMessage: " + e);
            return null;
        }
    }

    private final void makeDecision(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        int iOptInt;
        Object value;
        InterfaceC912590ZkM featureManager;
        LiveData factor$default;
        InterfaceC912590ZkM featureManager2;
        if (jSONObject != null) {
            int iOptInt2 = jSONObject.optInt("decision");
            if (iOptInt2 != 1) {
                if (iOptInt2 == 2) {
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("score");
                    } else {
                        iOptInt = 0;
                    }
                    Lazy lazy = ServiceCache.LIZ;
                    IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
                    if (iFeatureService != null && (featureManager2 = iFeatureService.getFeatureManager()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append("_score");
                        featureManager2.LJII(Integer.valueOf(iOptInt), StringBuilderCache.release(sb));
                    }
                    IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                    if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, str, Boolean.FALSE, false, false, 12, null)) != null) {
                        value = factor$default.getValue();
                    } else {
                        value = null;
                    }
                    if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                        C0BE4 c0be4 = C0BE4.LIZ;
                        C0BE4.LJ.post(new C0B6L(str, jSONObject2));
                    }
                    IFeatureService iFeatureService2 = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
                    if (iFeatureService2 != null && (featureManager = iFeatureService2.getFeatureManager()) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append("_score");
                        featureManager.removeFeature(StringBuilderCache.release(sb2));
                        return;
                    }
                    return;
                }
                return;
            }
            C0BE4 c0be42 = C0BE4.LIZ;
            C0BE4.LJ.post(new C0B6L(str, jSONObject2));
        }
    }
}
