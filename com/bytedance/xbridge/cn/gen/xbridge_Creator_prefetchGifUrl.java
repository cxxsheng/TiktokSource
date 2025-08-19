package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge_Creator_prefetchGifUrl {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0L70
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "prefetchGifUrl";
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
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                String string;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Context context = this.a;
                if (context != null) {
                    Map<String, Object> map = null;
                    if (context instanceof Activity) {
                        XReadableMap map2 = params.getMap("gif_url");
                        try {
                            if (map2 != null) {
                                map = map2.toMap();
                            }
                            new JSONObject(map);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.xb.gif50", "mol", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (map2 == null) {
                            return;
                        }
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUri(XCollectionsKt.optString(map2, "uri", ""));
                        XReadableArray array = map2.getArray("middle");
                        if (array == null || (string = array.getString(0)) == null) {
                            string = "";
                        }
                        urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(string));
                        C639802Uv.LIZ(callback, 1, "success", new JSONObject());
                        return;
                    }
                }
                C639802Uv.LIZ(callback, 0, "fail", new JSONObject());
            }
        };
    }
}
