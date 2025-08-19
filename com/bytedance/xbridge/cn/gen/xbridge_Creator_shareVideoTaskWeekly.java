package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_shareVideoTaskWeekly {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0foV
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "shareVideoTaskWeekly";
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
                String string2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Context context = this.a;
                if (context != null && (context instanceof FragmentActivity)) {
                    XReadableMap map = params.getMap("gif_url");
                    XReadableMap map2 = params.getMap("download_url");
                    String str = "";
                    XCollectionsKt.optString(params, "share_desc", "");
                    XCollectionsKt.optString(params, "success_toast", "");
                    if (map != null && map2 != null) {
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUri(XCollectionsKt.optString(map, "uri", ""));
                        XReadableArray array = map.getArray("middle");
                        if (array == null || (string = array.getString(0)) == null) {
                            string = "";
                        }
                        urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(string));
                        UrlModel urlModel2 = new UrlModel();
                        urlModel2.setUri(XCollectionsKt.optString(map2, "uri", ""));
                        XReadableArray array2 = map2.getArray("url_list");
                        if (array2 != null && (string2 = array2.getString(0)) != null) {
                            str = string2;
                        }
                        urlModel2.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(str));
                    }
                }
            }
        };
    }
}
