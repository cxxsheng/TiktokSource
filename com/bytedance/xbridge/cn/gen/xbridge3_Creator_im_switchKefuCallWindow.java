package com.bytedance.xbridge.cn.gen;

import X.AbstractC503301qu;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_im_switchKefuCallWindow {
    public static IDLXBridgeMethod create() {
        return new AbstractC503301qu() { // from class: X.01qt
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean z;
                InterfaceC503401qv params = (InterfaceC503401qv) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.switchKefuCallWindow", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (params.isFull().intValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                String strLJFF = XrtcSdkProxy.LIZJ().LJFF(params.getRoomId());
                if (strLJFF == null) {
                    strLJFF = "";
                }
                boolean zLJIIJJI = XrtcSdkProxy.LIZJ().LJIIJJI(strLJFF, !z);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("result: ");
                sb.append(zLJIIJJI);
                C1827150xXS.LIZIZ("im.switchKefuCallWindow", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC498401q7(zLJIIJJI) { // from class: X.01b2
                    public Boolean LIZ;
                    public final /* synthetic */ boolean LIZIZ;

                    @Override // X.InterfaceC498401q7
                    public final Boolean getResult() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(convert());
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("result", Boolean.valueOf(this.LIZIZ)));
                    }

                    @Override // X.InterfaceC498401q7
                    public final void setResult(Boolean bool) {
                        this.LIZ = bool;
                    }

                    {
                        this.LIZIZ = zLJIIJJI;
                        this.LIZ = Boolean.valueOf(zLJIIJJI);
                    }
                }, null, 2, null);
            }
        };
    }
}
