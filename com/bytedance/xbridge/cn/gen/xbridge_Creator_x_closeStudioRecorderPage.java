package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge_Creator_x_closeStudioRecorderPage {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0KWG
            public final String a = "x.closeStudioRecorderPage";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "ContextProviderFactory not found", null, 8, null);
                    return;
                }
                Activity activity = (Activity) contextProviderFactory.provideInstance(FragmentActivity.class);
                if (activity == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "Activity not found", null, 8, null);
                } else {
                    activity.finish();
                    XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                }
            }
        };
    }
}
