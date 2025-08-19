package com.bytedance.xbridge.cn.gen;

import X.AbstractC21297218Fz;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class xbridge3_Creator_getIMUserDisplayName {
    public static final xbridge3_Creator_getIMUserDisplayName INSTANCE = new xbridge3_Creator_getIMUserDisplayName();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC21297218Fz() { // from class: X.18G3
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C18G1 params = (C18G1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                long jCurrentTimeMillis = System.currentTimeMillis();
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = params.getUid();
                c0ff8.LIZ.LIZIZ = params.getSecUid();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "GetIMUserDisplayNameMethod";
                IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS517S0200000_44(params, (C18G1) callback, (CompletionBlock<C18G0>) 35));
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
