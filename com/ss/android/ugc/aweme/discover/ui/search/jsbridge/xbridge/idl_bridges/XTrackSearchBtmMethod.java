package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC1192550h1u;
import X.C1166420gLl;
import X.C1IUN;
import X.InterfaceC1192560h1v;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class XTrackSearchBtmMethod extends AbstractC1192550h1u implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 222));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        String str;
        InterfaceC1192560h1v params = (InterfaceC1192560h1v) xBaseParamModel;
        String str2 = "";
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            String eventName = params.getEventName();
            HashMap map = new HashMap();
            map.put("btm", params.getBtmId());
            String dcmId = params.getDcmId();
            if (dcmId != null) {
            }
            map.put("btm_biz", "search");
            Number eventType = params.getEventType();
            if (Intrinsics.areEqual((Object) eventType, (Object) 1)) {
                str = "exposure";
            } else if (!Intrinsics.areEqual((Object) eventType, (Object) 2)) {
                str = "";
            } else {
                str = "click";
            }
            map.put("btm_type", str);
            JSONObject jsonObject = C1IUN.LIZJ.h().jsonObject(params.getParams());
            Iterator<String> itKeys = jsonObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jsonObject.get(next).toString());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XTrackSearchBtmMethod", "com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XTrackSearchBtmMethod", "handle", "(Lcom/ss/android/ugc/aweme/discover/ui/search/jsbridge/xbridge/idl/AbsTrackSearchBtmMethodIDL$TrackSearchBtmParamModel;Lcom/bytedance/ies/xbridge/model/idl/CompletionBlock;Lcom/bytedance/ies/xbridge/XBridgePlatformType;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xtr", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "trackSearchBtm");
            String message = e.getMessage();
            if (message != null) {
                str2 = message;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, str2, null, 4, null);
        }
    }
}
