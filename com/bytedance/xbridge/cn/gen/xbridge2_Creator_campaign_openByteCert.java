package com.bytedance.xbridge.cn.gen;

import X.C18IM;
import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge2_Creator_campaign_openByteCert {
    public static IDLXBridgeMethod create() {
        return new C18IM() { // from class: X.18IO
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                C18IN params = (C18IN) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                if (!(currentActivity instanceof Activity)) {
                    CampaignLogger.INSTANCE.e("CampaignOpenByCert", "context is invalid");
                    return;
                }
                HashMap<String, String> map = new HashMap<>();
                map.put("mode", params.getMode().toString());
                map.put(Scene.SCENE_SERVICE, params.getScene());
                map.put("flow", params.getFlow());
                map.put("useAliCloud", "true");
                map.put("use_new_api", "true");
                String ticket = params.getTicket();
                if (ticket != null) {
                    map.put("ticket", ticket);
                }
                String identityName = params.getIdentityName();
                if (identityName != null) {
                    map.put("identity_name", identityName);
                }
                String identityCode = params.getIdentityCode();
                if (identityCode != null) {
                    map.put("identity_code", identityCode);
                }
                String certAppId = params.getCertAppId();
                if (certAppId != null) {
                    map.put("cert_app_id", certAppId);
                }
                Map<String, Object> h5QueryParams = params.getH5QueryParams();
                if (h5QueryParams != null) {
                    map.put("h5_query_params", GsonProtectorUtils.toJson(new Gson(), h5QueryParams));
                }
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("certParam = ");
                sb.append(map);
                campaignLogger.e("CampaignOpenByCert", StringBuilderCache.release(sb));
                try {
                    CertServiceImpl.LJII().LJFF((Activity) currentActivity, map, new IAwemeCert.H5CallbackProxy() { // from class: X.18IQ
                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.H5CallbackProxy
                        public final void onH5Close(JSONObject data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onH5Close data = ");
                            sb2.append(data);
                            campaignLogger2.e("CampaignOpenByCert", StringBuilderCache.release(sb2));
                            CompletionBlock<C18IK> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C18IK.class));
                            C18IK c18ik = (C18IK) xBaseModelCreateXModel;
                            c18ik.setErrorCode(Integer.valueOf(data.optInt("error_code")));
                            c18ik.setErrorMsg(data.optString("error_msg"));
                            Object objOpt = data.opt("ext_data");
                            if (objOpt != null) {
                                Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
                                JSONObject jSONObject = (JSONObject) objOpt;
                                HashMap map2 = new HashMap();
                                Iterator<String> itKeys = jSONObject.keys();
                                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map2.put(next, jSONObject.get(next));
                                }
                                c18ik.setExtData(map2);
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    }, new IAwemeCert.IWebEventCallbackProxy() { // from class: X.18IP
                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IWebEventCallbackProxy
                        public void onWebEvent(String str, JSONObject jSONObject) {
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("event=");
                            sb2.append(str);
                            sb2.append(" data=");
                            sb2.append(jSONObject);
                            campaignLogger2.e("CampaignOpenByCert", StringBuilderCache.release(sb2));
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.br.cam32", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("exception =");
                    sb2.append(e);
                    campaignLogger2.e("CampaignOpenByCert", StringBuilderCache.release(sb2));
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, e.toString(), null, 4, null);
                }
            }
        };
    }
}
