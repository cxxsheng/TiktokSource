package com.bytedance.xbridge.cn.gen;

import X.AbstractC502201qj;
import X.C1827150xXS;
import X.InterfaceC498601q9;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class xbridge3_Creator_im_startKefuCall {
    public static IDLXBridgeMethod create() {
        return new AbstractC502201qj() { // from class: X.0xXk
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC502301qk params = (InterfaceC502301qk) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("im.startKefuCall", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                final String uuid = params.getUuid();
                InterfaceC1827370xXo interfaceC1827370xXoRemove = C1827340xXl.d.remove(uuid);
                if (interfaceC1827370xXoRemove == null) {
                    C1827150xXS.LIZIZ("im.startKefuCall", "result: false");
                    return;
                }
                IXrtcJsbService iXrtcJsbServiceLIZJ = XrtcSdkProxy.LIZJ();
                String imSchema = interfaceC1827370xXoRemove.getImSchema();
                String numpadSchema = interfaceC1827370xXoRemove.getNumpadSchema();
                iXrtcJsbServiceLIZJ.LIZJ(new AwemeCallExtraParam(null, null, null, "kefu", null, null, 1, 0, null, null, null, false, null, false, null, null, 1001, new AwemeCallExtraParam.CustomerCallParams(imSchema, interfaceC1827370xXoRemove.getCallPageSchema(), true, interfaceC1827370xXoRemove.getBusinessExtra(), uuid, null, numpadSchema), true, null, 0, null, 0, false, false, null, null, null, null, null, new XrMobParams(XrMobEnterFrom.KEFU.getValue(), XrMobEnterMethod.KEFU.getValue(), null, null)), new Function2<Boolean, String, Unit>() { // from class: com.bytedance.android.xrtc.js.xbridge.impl.operation.XrStartKefuCallMethod$handle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                        boolean zBooleanValue = bool.booleanValue();
                        Intrinsics.checkNotNullParameter(str, "<unused var>");
                        if (zBooleanValue) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("result: ");
                            sb.append(zBooleanValue);
                            C1827150xXS.LIZIZ("im.startKefuCall", StringBuilderCache.release(sb));
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC498601q9(uuid) { // from class: X.01b8
                                public String LIZ;
                                public final /* synthetic */ String LIZIZ;

                                @Override // X.InterfaceC498601q9
                                public final String getRoomId() {
                                    return this.LIZ;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final JSONObject toJSON() {
                                    return new JSONObject(convert());
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final Map<String, Object> convert() {
                                    return MapsKt__MapsKt.hashMapOf(TuplesKt.to("room_id", this.LIZIZ));
                                }

                                @Override // X.InterfaceC498601q9
                                public final void setRoomId(String str2) {
                                    this.LIZ = str2;
                                }

                                {
                                    this.LIZIZ = str;
                                    this.LIZ = str;
                                }
                            }, null, 2, null);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        };
    }
}
