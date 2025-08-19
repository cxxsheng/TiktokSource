package com.bytedance.xbridge.cn.gen;

import X.AbstractC503701qy;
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
public class xbridge3_Creator_im_switchFloatIcon {
    public static IDLXBridgeMethod create() {
        return new AbstractC503701qy() { // from class: X.01qx
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC503801qz params = (InterfaceC503801qz) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.switchFloatIcon", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String iconUrl = params.getIconUrl();
                params.getRoomId();
                String strLJFF = XrtcSdkProxy.LIZJ().LJFF(params.getRoomId());
                if (strLJFF == null) {
                    strLJFF = "";
                }
                boolean zLJIIIIZZ = XrtcSdkProxy.LIZJ().LJIIIIZZ(strLJFF, iconUrl);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("result: ");
                sb.append(zLJIIIIZZ);
                C1827150xXS.LIZIZ("im.switchFloatIcon", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC498201q5(zLJIIIIZZ) { // from class: X.01b0
                    public Boolean LIZ;
                    public final /* synthetic */ boolean LIZIZ;

                    @Override // X.InterfaceC498201q5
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

                    @Override // X.InterfaceC498201q5
                    public final void setResult(Boolean bool) {
                        this.LIZ = bool;
                    }

                    {
                        this.LIZIZ = zLJIIIIZZ;
                        this.LIZ = Boolean.valueOf(zLJIIIIZZ);
                    }
                }, null, 2, null);
            }
        };
    }
}
