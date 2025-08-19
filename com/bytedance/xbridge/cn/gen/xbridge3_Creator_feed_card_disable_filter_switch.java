package com.bytedance.xbridge.cn.gen;

import X.AbstractC504601r7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_feed_card_disable_filter_switch {
    public static IDLXBridgeMethod create() {
        return new AbstractC504601r7() { // from class: X.01r8
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC504801r9 params = (InterfaceC504801r9) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                LocalTest.get().closeAlienCardControl(params.getSwitch());
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505001rB() { // from class: X.01Zz
                    public Number LIZ = 1;
                    public String LIZIZ = "";

                    @Override // X.InterfaceC505001rB
                    public final Number getCode() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC505001rB
                    public final String getMsg() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.mapOf(TuplesKt.to("code", ProfileManager.VERSION), TuplesKt.to("msg", ""));
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        JSONObject jSONObject;
                        Map<String, Object> mapConvert = convert();
                        if (mapConvert == null || (jSONObject = FormatExtensionKtKt.toJSONObject(mapConvert)) == null) {
                            return new JSONObject();
                        }
                        return jSONObject;
                    }

                    @Override // X.InterfaceC505001rB
                    public final void setCode(Number number) {
                        this.LIZ = number;
                    }

                    @Override // X.InterfaceC505001rB
                    public final void setMsg(String str) {
                        this.LIZIZ = str;
                    }
                }, null, 2, null);
            }
        };
    }
}
