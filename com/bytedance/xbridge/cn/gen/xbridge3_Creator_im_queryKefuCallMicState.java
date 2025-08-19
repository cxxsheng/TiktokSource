package com.bytedance.xbridge.cn.gen;

import X.AbstractC511301sC;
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
public class xbridge3_Creator_im_queryKefuCallMicState {
    public static IDLXBridgeMethod create() {
        return new AbstractC511301sC() { // from class: X.01sB
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC511501sE params = (InterfaceC511501sE) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.queryKefuCallMicState", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String strLJFF = XrtcSdkProxy.LIZJ().LJFF(params.getRoomId());
                if (strLJFF == null) {
                    strLJFF = "";
                }
                final boolean zLJI = XrtcSdkProxy.LIZJ().LJI(strLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mic_state: ");
                sb.append(zLJI);
                C1827150xXS.LIZIZ("im.queryKefuCallMicState", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC511601sF(zLJI) { // from class: X.01sD
                    public Boolean LIZ;
                    public final /* synthetic */ boolean LIZIZ;

                    @Override // X.InterfaceC511601sF
                    public final Boolean getMicState() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(convert());
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("mic_state", Boolean.valueOf(this.LIZIZ)));
                    }

                    @Override // X.InterfaceC511601sF
                    public final void setMicState(Boolean bool) {
                        this.LIZ = bool;
                    }

                    {
                        this.LIZIZ = zLJI;
                        this.LIZ = Boolean.valueOf(zLJI);
                    }
                }, null, 2, null);
            }
        };
    }
}
