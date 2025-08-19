package com.bytedance.xbridge.cn.gen;

import X.AbstractC501601qd;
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
public class xbridge3_Creator_im_switchKefuCallAudioRoute {
    public static IDLXBridgeMethod create() {
        return new AbstractC501601qd() { // from class: X.01qg
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC501801qf params = (InterfaceC501801qf) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.switchKefuCallAudioRoute", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String strLJFF = XrtcSdkProxy.LIZJ().LJFF(params.getRoomId());
                if (strLJFF == null) {
                    strLJFF = "";
                }
                int iLJII = XrtcSdkProxy.LIZJ().LJII(params.getRoute().intValue(), strLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current_route: ");
                sb.append(iLJII);
                C1827150xXS.LIZIZ("im.switchKefuCallAudioRoute", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC497601pz(iLJII) { // from class: X.01bc
                    public Number LIZ;
                    public final /* synthetic */ int LIZIZ;

                    @Override // X.InterfaceC497601pz
                    public final Number getCurrentRoute() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject(convert());
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("current_route", Integer.valueOf(this.LIZIZ)));
                    }

                    @Override // X.InterfaceC497601pz
                    public final void setCurrentRoute(Number number) {
                        this.LIZ = number;
                    }

                    {
                        this.LIZIZ = iLJII;
                        this.LIZ = Integer.valueOf(iLJII);
                    }
                }, null, 2, null);
            }
        };
    }
}
