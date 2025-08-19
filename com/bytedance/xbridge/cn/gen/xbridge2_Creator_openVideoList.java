package com.bytedance.xbridge.cn.gen;

import X.AbstractC1192070h18;
import Y.AConsumerS113S0100000_26;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes20.dex */
public class xbridge2_Creator_openVideoList {
    public static IDLXBridgeMethod create() {
        return new AbstractC1192070h18() { // from class: X.0h16
            public final String c = "openVideoList";

            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
            public final String getName() {
                return this.c;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1192100h1B params = (InterfaceC1192100h1B) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(params.toJSON(), "item_ids");
                    String str = SearchApi.LIZ;
                    Intrinsics.checkNotNull(jSONArray);
                    SearchApi.LIZLLL(jSONArray).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new ALambdaS249S0300000_26(params, (InterfaceC1192100h1B) this, (C1192050h16) callback, (CompletionBlock<InterfaceC1192080h19>) 10), 13), new AConsumerS113S0100000_26(new ALambdaS909S0100000_25(callback, (CompletionBlock<InterfaceC1192080h19>) 66), 13));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.xb.id.xop13", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
