package com.bytedance.xbridge.cn.gen;

import X.C0KHS;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailConfig;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_dsp_openAwemeDetail {
    public static IDLXBridgeMethod create() {
        return new C0KHS() { // from class: X.0KHW
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String string;
                Object obj;
                C0KHV params = (C0KHV) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Map<String, Object> extra = params.getExtra();
                if (extra == null || (obj = extra.get("enter_from")) == null || (string = obj.toString()) == null) {
                    string = "music_list";
                }
                MusicChartManager.LIZ.LJIILIIL(params.getSessionId(), params.getMusicId(), params.getAwemeId(), params.getChartId(), true, false, params.getVersion(), new MusicChartDetailConfig(string, 0), params.getExtra(), new C0KHX(callback));
            }
        };
    }
}
