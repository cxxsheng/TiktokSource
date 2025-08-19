package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class webcast_Creator_getMaixuRoomStatus_webcast_sdk {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        return JSB2ConvertUtilsKt.getStatelessMethodV2(new BaseStatelessMethod<Object, JSONObject>() { // from class: X.06ga
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final JSONObject invoke(Object params, CallContext context) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                return new C1713206gZ().LJIIIIZZ();
            }
        }, "getMaixuRoomStatus", contextProviderFactory);
    }
}
