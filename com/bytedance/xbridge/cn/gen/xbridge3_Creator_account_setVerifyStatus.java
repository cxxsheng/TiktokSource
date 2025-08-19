package com.bytedance.xbridge.cn.gen;

import X.AbstractC804440VaJ;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_setVerifyStatus {
    public static IDLXBridgeMethod create() {
        return new AbstractC804440VaJ() { // from class: X.0Va9
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) {
                int iIntValue;
                InterfaceC804350VaA interfaceC804350VaA = (InterfaceC804350VaA) xBaseParamModel;
                Number afid = interfaceC804350VaA.getAfid();
                if (afid != null) {
                    iIntValue = afid.intValue();
                } else {
                    iIntValue = 0;
                }
                Number status = interfaceC804350VaA.getStatus();
                if (Intrinsics.areEqual((Object) status, (Object) 0)) {
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC804360VaB.class), null, 2, null);
                    C803570VXk c803570VXkLIZJ = C803570VXk.LIZJ();
                    String verifyWay = interfaceC804350VaA.getVerifyWay();
                    String verifyTicket = interfaceC804350VaA.getVerifyTicket();
                    Map<String, Object> verifyExtraParams = interfaceC804350VaA.getVerifyExtraParams();
                    Map<String, Object> extraBizParams = interfaceC804350VaA.getExtraBizParams();
                    c803570VXkLIZJ.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTwiceVerifySuccess, verifyWay=");
                    sb.append(verifyWay);
                    sb.append(", afid=");
                    sb.append(iIntValue);
                    C803580VXl.LIZIZ("TwiceVerifyManager", StringBuilderCache.release(sb));
                    C803590VXm c803590VXmLIZIZ = c803570VXkLIZJ.LIZIZ(iIntValue);
                    if (c803590VXmLIZIZ != null && c803590VXmLIZIZ.LIZIZ != null) {
                        HashMap map = new HashMap();
                        JSONObject jSONObject = c803590VXmLIZIZ.LIZLLL;
                        if (jSONObject != null) {
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (!TextUtils.isEmpty(next) && c803590VXmLIZIZ.LIZLLL.opt(next) != null) {
                                    map.put(next, c803590VXmLIZIZ.LIZLLL.opt(next).toString());
                                }
                            }
                        }
                        if (extraBizParams != null && !extraBizParams.isEmpty()) {
                            for (Map.Entry<String, Object> entry : extraBizParams.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (!TextUtils.isEmpty(key) && value != null && !TextUtils.isEmpty(value.toString())) {
                                    map.put(entry.getKey(), value.toString());
                                }
                            }
                        }
                        C06SW c06sw = c803590VXmLIZIZ.LIZIZ;
                        c803570VXkLIZJ.LJI(c803590VXmLIZIZ);
                        c06sw.LIZ(verifyWay, verifyTicket, map, verifyExtraParams);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual((Object) status, (Object) 1)) {
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC804360VaB.class), null, 2, null);
                    C803570VXk.LIZJ().LIZLLL(iIntValue);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "status error", null, 4, null);
                    C803570VXk.LIZJ().LIZLLL(iIntValue);
                }
            }
        };
    }
}
