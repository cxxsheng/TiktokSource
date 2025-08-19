package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatOpenSysPermissionPage {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0foW
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatOpenSysPermissionPage";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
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
                boolean zLJ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Context topActivity = this.a;
                if (topActivity == null) {
                    topActivity = ActivityStack.getTopActivity();
                }
                if (topActivity == null) {
                    zLJ = false;
                } else {
                    FactoryPermissionUtils.LIZIZ(topActivity);
                    if (!FactoryPermissionUtils.LIZLLL(topActivity) && !FactoryPermissionUtils.LIZJ(topActivity)) {
                        zLJ = FactoryPermissionUtils.LJ(topActivity);
                    } else {
                        zLJ = true;
                    }
                }
                if (zLJ) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data_msg", "success");
                    jSONObject.put("data_code", 1);
                    C639802Uv.LIZ(callback, 1, "", jSONObject);
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data_msg", "fail");
                jSONObject2.put("data_code", 0);
                C639802Uv.LIZ(callback, 1, "", jSONObject2);
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Context topActivity2 = this.a;
                if (topActivity2 == null) {
                    topActivity2 = ActivityStack.getTopActivity();
                }
                Intrinsics.checkNotNull(topActivity2);
                toastUtils.showToast(topActivity2, "请到系统设置中手动打开", 1);
            }
        };
    }
}
