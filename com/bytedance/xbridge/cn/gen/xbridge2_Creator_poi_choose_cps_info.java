package com.bytedance.xbridge.cn.gen;

import X.AbstractC1490910on8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_poi_choose_cps_info {
    public static IDLXBridgeMethod create() {
        return new AbstractC1490910on8() { // from class: X.0oms
            public final String c = "poi_choose_cps_info";

            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
            public final String getName() {
                return this.c;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1490780omv params = (InterfaceC1490780omv) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String cpsInfo = params.getCpsInfo();
                String poiListInfo = params.getPoiListInfo();
                String poiMarketCpsInfo = params.getPoiMarketCpsInfo();
                String poiPublishType = params.getPoiPublishType();
                if (C041T.LIZ(poiMarketCpsInfo)) {
                    try {
                        if (JSONObjectProtectorUtils.getBoolean(new JSONObject(poiMarketCpsInfo), "is_from_market")) {
                            EventBusWrapper.post(new C1490740omr(poiPublishType));
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.xpo", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                if ((cpsInfo == null || cpsInfo.length() == 0) && (poiListInfo == null || poiListInfo.length() == 0)) {
                    return;
                }
                Map<String, Object> poiPublishParam = params.getPoiPublishParam();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (poiPublishParam != null) {
                    for (Map.Entry<String, Object> entry : poiPublishParam.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                    }
                }
                if (C041T.LIZ(cpsInfo)) {
                    String poiContentExtra = params.getPoiContentExtra();
                    if (cpsInfo != null) {
                        EventBusWrapper.post(new C319580CXx(cpsInfo, poiContentExtra, poiPublishType, linkedHashMap));
                    }
                } else if (C041T.LIZ(poiListInfo)) {
                    try {
                        EventBusWrapper.post(new C1492340opR((C1490100olp) GsonUtil.fromJson(poiListInfo, C1490100olp.class), poiPublishType, linkedHashMap));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.br.xb.xpo", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1490860on3.class), null, 2, null);
            }
        };
    }
}
