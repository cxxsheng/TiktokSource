package com.bytedance.xbridge.cn.gen;

import X.AbstractC1150870fwg;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatDownloadAppAd {
    public static XBridgeMethod create() {
        return new AbstractC1150870fwg() { // from class: X.0fxO
            public final String a = "luckycatDownloadAppAd";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                InterfaceC1151290fxM interfaceC1151290fxMLIZJ;
                super.release();
                if (C818870Vxa.LIZ.LJII() && (interfaceC1151290fxMLIZJ = LIZJ()) != null) {
                    interfaceC1151290fxMLIZJ.onDestroy();
                }
            }

            @Override // X.AbstractC1150870fwg
            public final boolean LJ(Context context, InterfaceC1151290fxM interfaceC1151290fxM, JSONObject jSONObject) throws JSONException {
                Uri currentUri;
                ContextProviderFactory contextProviderFactory;
                IBulletContainer iBulletContainer;
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null) {
                    currentUri = iBulletContainer.getCurrentUri();
                } else {
                    currentUri = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("page_url: ");
                sb.append(currentUri);
                C1160410gC4.LIZJ("LuckyCatStorageBridge", StringBuilderCache.release(sb));
                if (currentUri != null) {
                    jSONObject.put("page_url", currentUri.toString());
                }
                interfaceC1151290fxM.downloadApp(context, jSONObject);
                return true;
            }
        };
    }
}
