package com.bytedance.xbridge.cn.gen;

import com.GlobalProxyLancet;
import com.bytedance.android.xrsdk.api.jsb.JsbRoomState;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import defpackage.x;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_im_closeKefuCall {
    public static IDLXBridgeMethod create() {
        return new x() { // from class: X.01qn
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC502501qm params = (InterfaceC502501qm) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.closeKefuRtcCall", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String strLJFF = XrtcSdkProxy.LIZJ().LJFF(params.getRoomId());
                if (strLJFF == null) {
                    strLJFF = "";
                }
                boolean zLJIIJ = XrtcSdkProxy.LIZJ().LJIIJ(strLJFF, JsbRoomState.END);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("result: ");
                sb.append(zLJIIJ);
                C1827150xXS.LIZIZ("im.closeKefuRtcCall", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC498101q4(zLJIIJ) { // from class: X.01ay
                    public Boolean LIZ;
                    public final /* synthetic */ boolean LIZIZ;

                    @Override // X.InterfaceC498101q4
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

                    @Override // X.InterfaceC498101q4
                    public final void setResult(Boolean bool) {
                        this.LIZ = bool;
                    }

                    {
                        this.LIZIZ = zLJIIJ;
                        this.LIZ = Boolean.valueOf(zLJIIJ);
                    }
                }, null, 2, null);
            }
        };
    }
}
