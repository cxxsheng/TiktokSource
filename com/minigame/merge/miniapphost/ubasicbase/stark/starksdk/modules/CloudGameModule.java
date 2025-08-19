package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0JFX;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CloudGameModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public C0JFX LIZIZ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public final C0JFX getCloudProxy() {
        return this.LIZIZ;
    }

    public final void setCloudProxy(C0JFX c0jfx) {
        this.LIZIZ = c0jfx;
    }

    public CloudGameModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @UNBridgeMethod(sync = true)
    public final boolean hasRunCloudGame(@UNBridgeParam UNBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0JFX c0jfx = this.LIZIZ;
        if (c0jfx != null) {
            return c0jfx.LIZ();
        }
        return false;
    }

    @UNBridgeMethod
    public final void showClientGame(@UNBridgeParam UNBridgeContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        C0JFX c0jfx = this.LIZIZ;
        if (c0jfx != null) {
            c0jfx.LIZIZ();
        }
        context.callBackResult(new HashMap());
    }

    @UNBridgeMethod
    public final void sendDataToCloudGame(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("data") JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        C0JFX c0jfx = this.LIZIZ;
        if (c0jfx != null) {
            c0jfx.LIZJ(data);
        }
        context.callBackResult(new HashMap());
    }
}
