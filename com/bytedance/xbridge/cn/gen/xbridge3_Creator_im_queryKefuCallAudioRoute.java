package com.bytedance.xbridge.cn.gen;

import X.AbstractC507501ra;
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
public class xbridge3_Creator_im_queryKefuCallAudioRoute {
    public static IDLXBridgeMethod create() {
        return new AbstractC507501ra() { // from class: X.01rZ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC507601rb params = (InterfaceC507601rb) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.queryKefuCallAudioRoute", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String strLJFF = XrtcSdkProxy.LIZJ().LJFF(params.getRoomId());
                if (strLJFF == null) {
                    strLJFF = "";
                }
                int iLJIIIZ = XrtcSdkProxy.LIZJ().LJIIIZ(strLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("route: ");
                sb.append(iLJIIIZ);
                C1827150xXS.LIZIZ("im.queryKefuCallAudioRoute", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC507301rY(iLJIIIZ) { // from class: X.01rX
                    public Number LIZ;
                    public final /* synthetic */ int LIZIZ;

                    @Override // X.InterfaceC507301rY
                    public final Number getRoute() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(convert());
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("route", Integer.valueOf(this.LIZIZ)));
                    }

                    @Override // X.InterfaceC507301rY
                    public final void setRoute(Number number) {
                        this.LIZ = number;
                    }

                    {
                        this.LIZIZ = iLJIIIZ;
                        this.LIZ = Integer.valueOf(iLJIIIZ);
                    }
                }, null, 2, null);
            }
        };
    }
}
