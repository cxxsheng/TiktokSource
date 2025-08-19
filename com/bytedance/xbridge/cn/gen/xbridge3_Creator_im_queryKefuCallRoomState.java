package com.bytedance.xbridge.cn.gen;

import X.AbstractC511901sI;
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
public class xbridge3_Creator_im_queryKefuCallRoomState {
    public static IDLXBridgeMethod create() {
        return new AbstractC511901sI() { // from class: X.01sH
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC512101sK params = (InterfaceC512101sK) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.queryKefuCallRoomState", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String strLJFF = XrtcSdkProxy.LIZJ().LJFF(params.getRoomId());
                if (strLJFF == null) {
                    strLJFF = "";
                }
                final int iLJ = XrtcSdkProxy.LIZJ().LJ(strLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("room_state: ");
                sb.append(iLJ);
                C1827150xXS.LIZIZ("im.queryKefuCallRoomState", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC512201sL(iLJ) { // from class: X.01sJ
                    public Number LIZ;
                    public final /* synthetic */ int LIZIZ;

                    @Override // X.InterfaceC512201sL
                    public final Number getRoomState() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(convert());
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("room_state", Integer.valueOf(this.LIZIZ)));
                    }

                    @Override // X.InterfaceC512201sL
                    public final void setRoomState(Number number) {
                        this.LIZ = number;
                    }

                    {
                        this.LIZIZ = iLJ;
                        this.LIZ = Integer.valueOf(iLJ);
                    }
                }, null, 2, null);
            }
        };
    }
}
