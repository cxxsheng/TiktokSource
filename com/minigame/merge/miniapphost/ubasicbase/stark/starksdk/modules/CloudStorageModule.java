package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.OpenDataService;
import com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.entity.UserRelation;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CloudStorageModule implements IBridgeModule {
    public final BdpAppContext LIZ;

    @UNBridgeMethod
    public final void getUserCloudStorage(@UNBridgeParam UNBridgeMethod context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @UNBridgeMethod
    public final void removeUserCloudStorage(@UNBridgeParam UNBridgeMethod context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @UNBridgeMethod
    public final void setUserCloudStorage(@UNBridgeParam UNBridgeMethod context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public CloudStorageModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @UNBridgeMethod
    public final void getCloudStorageByRelation(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("param") JSONObject param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        JSONArray jSONArrayOptJSONArray = param.optJSONArray("keyList");
        String type = param.optString("type");
        String strOptString = param.optString(MiPushMessage.KEY_EXTRA);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            OpenDataService openDataService = (OpenDataService) this.LIZ.getService(OpenDataService.class);
            Intrinsics.checkNotNullExpressionValue(type, "type");
            Chain<N> map = openDataService.getUserCloudStorageByRelation(jSONArrayOptJSONArray, new UserRelation(type, strOptString)).map(new ALambdaS948S0100000_11(context, 482));
            map.onLifecycleOnlyDestroy(this.LIZ);
            map.start(null);
            return;
        }
        context.callBackFailed(-1, "keyList is null or empty");
    }
}
