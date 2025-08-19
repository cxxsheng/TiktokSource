package com.bytedance.xbridge.cn.gen;

import X.AbstractC501001qX;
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
public class xbridge3_Creator_im_queryKefuCallState {
    public static IDLXBridgeMethod create() {
        return new AbstractC501001qX() { // from class: X.01qi
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC501101qY params = (InterfaceC501101qY) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.queryKefuCallState", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String strLJFF = XrtcSdkProxy.LIZJ().LJFF(params.getRoomId());
                if (strLJFF == null) {
                    strLJFF = "";
                }
                int iLJIIL = XrtcSdkProxy.LIZJ().LJIIL(strLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("kefu_state: ");
                sb.append(iLJIIL);
                C1827150xXS.LIZIZ("im.queryKefuCallState", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC497701q0(iLJIIL) { // from class: X.01bo
                    public Number LIZ;
                    public final /* synthetic */ int LIZIZ;

                    @Override // X.InterfaceC497701q0
                    public final Number getKefuState() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(convert());
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("kefu_state", Integer.valueOf(this.LIZIZ)));
                    }

                    @Override // X.InterfaceC497701q0
                    public final void setKefuState(Number number) {
                        this.LIZ = number;
                    }

                    {
                        this.LIZIZ = iLJIIL;
                        this.LIZ = Integer.valueOf(iLJIIL);
                    }
                }, null, 2, null);
            }
        };
    }
}
