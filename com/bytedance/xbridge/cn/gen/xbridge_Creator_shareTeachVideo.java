package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_shareTeachVideo {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0foU
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "shareTeachVideo";
            }

            public static List LIZ(XReadableArray xReadableArray) {
                ArrayList arrayList = new ArrayList();
                if (xReadableArray != null && xReadableArray.size() > 0) {
                    int size = xReadableArray.size();
                    for (int i = 0; i < size; i++) {
                        arrayList.add(xReadableArray.getString(i));
                    }
                }
                return arrayList;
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
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                JSONObject jSONObject = new JSONObject();
                Context context = this.a;
                if (context != null && (context instanceof Activity)) {
                    XCollectionsKt.optString(params, "aid", "default_video_aid");
                    XCollectionsKt.optInt(params, "coinCount", 0);
                    XCollectionsKt.optInt(params, "countDownDuration", 5);
                    XCollectionsKt.optString(params, "desc", "");
                    LIZ(params.getArray("downloadUrl"));
                    List listLIZ = LIZ(params.getArray("playUrl"));
                    XCollectionsKt.optString(params, "enter_from", "");
                    if (CollectionUtils.isEmpty(listLIZ)) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("message", "play_url is empty");
                        C639802Uv.LIZ(callback, 0, "fail", jSONObject2);
                        return;
                    }
                    int iOptInt = XCollectionsKt.optInt(params, "isPrefetch", 0);
                    if (iOptInt != 0) {
                        if (iOptInt != 1) {
                            jSONObject.put("is_prefetch", -1);
                            C639802Uv.LIZ(callback, 1, "success", jSONObject);
                            return;
                        } else {
                            jSONObject.put("is_prefetch", 1);
                            C639802Uv.LIZ(callback, 1, "success", jSONObject);
                            return;
                        }
                    }
                    jSONObject.put("is_prefetch", 0);
                    C639802Uv.LIZ(callback, 1, "success", jSONObject);
                    return;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("err_msg", "context is null or not Activity");
                C639802Uv.LIZ(callback, 0, "fail", jSONObject3);
            }
        };
    }
}
