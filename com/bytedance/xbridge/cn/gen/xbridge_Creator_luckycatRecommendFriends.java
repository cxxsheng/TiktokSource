package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.manager.RecommendTaskManager;
import com.ss.android.ugc.aweme.goldbooster_api.model.RecommendConfig;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatRecommendFriends {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0foQ
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatRecommendFriends";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
                Context context;
                setContextProviderFactory(xContextProviderFactory);
                if (xContextProviderFactory != null) {
                    context = (Context) xContextProviderFactory.provideInstance(Context.class);
                } else {
                    context = null;
                }
                this.a = context;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                JSONObject jSONObject = new JSONObject(params.toMap());
                Context context = this.a;
                if (context != null) {
                    boolean z2 = context instanceof FragmentActivity;
                    String strLIZ = null;
                    if (z2) {
                        InterfaceC1145690foK interfaceC1145690foK = new InterfaceC1145690foK() { // from class: X.0foP
                            @Override // X.InterfaceC1145690foK
                            public final void LIZ(int i, String dataMsg) throws JSONException {
                                Intrinsics.checkNotNullParameter(dataMsg, "dataMsg");
                                XBridgeMethod.Callback callback2 = callback;
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("err_code", i);
                                jSONObject2.put("err_message", dataMsg);
                                C639802Uv.LIZ(callback2, 1, "success", jSONObject2);
                            }
                        };
                        if (z2) {
                            RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getRecommendDialogService();
                            String strOptString = jSONObject.optString("status_extra");
                            if (!TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject2 = new JSONObject(strOptString);
                                if (jSONObject2.length() != 0) {
                                    Lazy lazy = RecommendTaskManager.LIZ;
                                    jSONObject2.optBoolean("task_complete");
                                    String strOptString2 = jSONObject2.optString("follow_tip_text");
                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                    RecommendTaskManager.LIZIZ(strOptString2);
                                    strLIZ = RecommendTaskManager.LIZ(jSONObject2);
                                    ALog.d("RecommendDialog", "not empty");
                                } else {
                                    ALog.d("RecommendDialog", "empty");
                                }
                            }
                            String strOptString3 = jSONObject.optString("task_id");
                            String strOptString4 = jSONObject.optString("task_name");
                            String strOptString5 = jSONObject.optString("task_key");
                            if (strLIZ != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Intrinsics.checkNotNull(strOptString3);
                            Intrinsics.checkNotNull(strOptString5);
                            Intrinsics.checkNotNull(strOptString4);
                            new RecommendConfig(z, strLIZ, strOptString3, strOptString5, strOptString4);
                            interfaceC1145690foK.LIZ(3, "网络错误");
                            return;
                        }
                        C639802Uv.LIZ(callback, 0, "fail", new JSONObject());
                        return;
                    }
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("err_message", "context is not or is not FragmentActivity");
                C639802Uv.LIZ(callback, 0, "fail", jSONObject3);
            }
        };
    }
}
