package com.bytedance.xbridge.cn.gen;

import X.AbstractC1504040p8J;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxLongLinkManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge3_Creator_openTaskDialog {
    public static IDLXBridgeMethod create() {
        return new AbstractC1504040p8J() { // from class: X.0p8M
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws JSONException {
                InterfaceC1504050p8K params = (InterfaceC1504050p8K) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                JSONObject jSONObject = new JSONObject();
                try {
                    String taskId = params.getTaskId();
                    String str = "";
                    if (taskId == null) {
                        taskId = "";
                    }
                    jSONObject.put("task_id", taskId);
                    String challengeId = params.getChallengeId();
                    if (challengeId != null) {
                        str = challengeId;
                    }
                    jSONObject.put("challenge_id", str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.ta.xop6", "h", "org/json/JSONException", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "json exception", null, 4, null);
                }
                Boolean openSharePanel = params.getOpenSharePanel();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(openSharePanel, bool)) {
                    EventBusWrapper.post(new C1330870kd0(jSONObject));
                    callback.onSuccess(new XBaseResultModel() { // from class: X.01pf
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return MapsKt__MapsKt.emptyMap();
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject();
                        }
                    }, "open share panel");
                    return;
                }
                if (Intrinsics.areEqual(params.getRegisterLongLink(), bool)) {
                    NationalTaskServiceImpl.LJJIIJZLJL().checkLongLinkTask();
                }
                NationalTaskServiceImpl.LJJIIJZLJL().LJJIII();
                if (FlyBoxLongLinkManager.LIZ.LIZIZ(params.getTaskId(), params.getChallengeId())) {
                    callback.onSuccess(new XBaseResultModel() { // from class: X.01pg
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return MapsKt__MapsKt.emptyMap();
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject();
                        }
                    }, "pop up success");
                } else {
                    callback.onSuccess(new XBaseResultModel() { // from class: X.01ph
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return MapsKt__MapsKt.emptyMap();
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject();
                        }
                    }, "empty schema");
                }
            }
        };
    }
}
