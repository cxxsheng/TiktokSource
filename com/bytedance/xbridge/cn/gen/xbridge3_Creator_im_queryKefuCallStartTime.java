package com.bytedance.xbridge.cn.gen;

import X.AbstractC510601s5;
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
public class xbridge3_Creator_im_queryKefuCallStartTime {
    public static IDLXBridgeMethod create() {
        return new AbstractC510601s5() { // from class: X.01s4
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC510801s7 params = (InterfaceC510801s7) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.queryKefuCallStartTime", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String strLJFF = XrtcSdkProxy.LIZJ().LJFF(params.getRoomId());
                if (strLJFF == null) {
                    strLJFF = "";
                }
                final long jLIZIZ = XrtcSdkProxy.LIZJ().LIZIZ(strLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("result: ");
                sb.append(jLIZIZ);
                C1827150xXS.LIZIZ("im.queryKefuCallStartTime", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC510901s8(jLIZIZ) { // from class: X.01s6
                    public Number LIZ;
                    public final /* synthetic */ long LIZIZ;

                    @Override // X.InterfaceC510901s8
                    public final Number getStartTime() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(convert());
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("start_time", Long.valueOf(this.LIZIZ)));
                    }

                    @Override // X.InterfaceC510901s8
                    public final void setStartTime(Number number) {
                        this.LIZ = number;
                    }

                    {
                        this.LIZIZ = jLIZIZ;
                        this.LIZ = Long.valueOf(jLIZIZ);
                    }
                }, null, 2, null);
            }
        };
    }
}
