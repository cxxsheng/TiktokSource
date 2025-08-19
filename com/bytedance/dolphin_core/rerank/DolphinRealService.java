package com.bytedance.dolphin_core.rerank;

import X.C13DN;
import X.C13EE;
import X.C13EG;
import X.C13EH;
import X.C13EJ;
import X.C13EK;
import X.C13EO;
import X.C13EP;
import X.InterfaceC19932112s0;
import com.bytedance.scene.Scene;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DolphinRealService implements C13EE {
    @Override // X.C13EE
    public InterfaceC19932112s0 getDolphinFeaturesService() {
        return C13EH.LIZ;
    }

    @Override // X.C13EE
    public C13DN getFeatureCenter() {
        return C13EH.LIZIZ;
    }

    public void unRegisterDolphinFeaturesService() {
        C13EG c13eg = C13EH.LIZ;
        if (c13eg != null) {
            c13eg.LJIILJJIL();
        }
        C13EH.LIZ = null;
    }

    @Override // X.C13EE
    public InterfaceC19932112s0 registerFeatureService(C13EJ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C13EG c13eg = new C13EG();
        C13EH.LIZ = c13eg;
        c13eg.LJIILIIL(config);
        return C13EH.LIZ;
    }

    @Override // X.C13EE
    public void registerSeqFeatureMessageHandler(C13EO taskDepend, String appId, String business) {
        Intrinsics.checkNotNullParameter(taskDepend, "taskDepend");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(business, "business");
        taskDepend.LIZ(appId, business, new C13EP() { // from class: X.13EI
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // X.C13EP
            public final JSONObject onMessage(JSONObject message) throws JSONException {
                Intrinsics.checkNotNullParameter(message, "message");
                JSONObject jSONObjectOptJSONObject = message.optJSONObject("dolphin_get_feature_event");
                if (jSONObjectOptJSONObject != null) {
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("gid_list");
                    String strOptString = jSONObjectOptJSONObject.optString(Scene.SCENE_SERVICE);
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("features");
                    C13EG c13eg = C13EH.LIZ;
                    if (jSONArrayOptJSONArray != null && jSONObjectOptJSONObject2 != null && strOptString != null && strOptString.length() != 0 && c13eg != null) {
                        JSONObject jSONObject = new JSONObject();
                        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "features.keys()");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String strOptString2 = jSONObjectOptJSONObject2.optString(next);
                            if (next != null && next.length() != 0 && strOptString2 != null && strOptString2.length() != 0) {
                                JSONArray jSONArray = new JSONArray();
                                int length = jSONArrayOptJSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    String strOptString3 = jSONArrayOptJSONArray.optString(i);
                                    if (strOptString2 != null) {
                                        switch (strOptString2.hashCode()) {
                                            case -1034364087:
                                                if (strOptString2.equals("number")) {
                                                    jSONArray.put(Float.valueOf(c13eg.LJIIIIZZ(next, strOptString3)));
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case -891985903:
                                                if (strOptString2.equals("string")) {
                                                    jSONArray.put(c13eg.LIZIZ(next, strOptString3));
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case 3083190:
                                                if (strOptString2.equals("dict")) {
                                                    JSONObject jSONObjectLIZLLL = c13eg.LIZLLL(next, strOptString3);
                                                    if (jSONObjectLIZLLL == null) {
                                                        jSONObjectLIZLLL = new JSONObject();
                                                    }
                                                    jSONArray.put(jSONObjectLIZLLL);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case 3322014:
                                                if (strOptString2.equals("list")) {
                                                    JSONArray jSONArrayLJ = c13eg.LJ(next, strOptString3);
                                                    if (jSONArrayLJ == null) {
                                                        jSONArrayLJ = new JSONArray();
                                                    }
                                                    jSONArray.put(jSONArrayLJ);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                        }
                                    }
                                }
                                jSONObject.put(next, jSONArray);
                            }
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("features", jSONObject);
                        jSONObject2.put("dolphin_get_feature_event", jSONObject3);
                        return jSONObject2;
                    }
                    return new JSONObject();
                }
                return new JSONObject();
            }
        });
    }

    public void registerAppLogCallback(C13EO taskDepend, String appId, String business, C13EK c13ek) {
        Intrinsics.checkNotNullParameter(taskDepend, "taskDepend");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(business, "business");
        taskDepend.LIZLLL(appId, business, c13ek);
    }

    public void registerMessageHandler(C13EO taskDepend, String appId, String business, C13EP messageHandler) {
        Intrinsics.checkNotNullParameter(taskDepend, "taskDepend");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        taskDepend.LIZ(appId, business, messageHandler);
    }
}
