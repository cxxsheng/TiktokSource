package com.bytedance.xbridge.cn.gen;

import X.AbstractC1149820fuz;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge2_Creator_poi_lynx_track_params {
    public static IDLXBridgeMethod create() {
        return new AbstractC1149820fuz() { // from class: X.0fv3
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws JSONException {
                Object tag;
                InterfaceC1149850fv2 params = (InterfaceC1149850fv2) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC1149830fv0 interfaceC1149830fv0 = (InterfaceC1149830fv0) XBridgeKTXKt.createXModel(InterfaceC1149830fv0.class);
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (Intrinsics.areEqual(params.getBundle(), "city_poi_aweme_card") && Intrinsics.areEqual(params.getEventName(), "feed_enter")) {
                        View lynxView = CubeServiceImpl.createICubeServicebyMonsterPlugin(false).getLynxView(getContextProviderFactory());
                        if (lynxView != null) {
                            tag = lynxView.getTag(R.id.t0n);
                        } else {
                            tag = null;
                        }
                        if (tag instanceof Aweme) {
                            jSONObject.put("group_id", C16EO.LIZIZ((Aweme) tag));
                            jSONObject.put("author_id", C16EO.LIZJ((Aweme) tag));
                            jSONObject.put("poi_id", C16EO.LJJIFFI((Aweme) tag));
                            jSONObject.put("city_info", C16EO.LJI());
                        }
                    }
                    interfaceC1149830fv0.setParams(jSONObject);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1149830fv0, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.xpo3", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                }
            }
        };
    }
}
