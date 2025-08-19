package com.bytedance.android.shopping.mall.feed.jsb;

import X.C0N07;
import X.C584940Mq9;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallGetBCMFullChainJSB extends C0N07 {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return "ec.getBCMFullChain";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallGetBCMFullChainJSB(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
    }

    @Override // X.C0N07
    public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, final Map<String, ? extends Object> params, Map<String, Object> result) {
        int iIntValue;
        boolean zBooleanValue;
        JSONObject json;
        Boolean bool;
        Integer num;
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        ALogger.INSTANCE.btmApi("ec.getBCMFullChain", false, new Function0<Object>() { // from class: com.bytedance.android.shopping.mall.feed.jsb.ECMallGetBCMFullChainJSB$handleCall$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapsKt__MapsKt.toMap(params).toString();
            }
        });
        Object obj = params.get("chainLength");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 20;
        }
        Object obj2 = params.get("isDomainStandard");
        if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        BcmRawChain bcmChainByFinder = BcmSDK.LIZ.getBcmChainByFinder(null, CollectionsKt__CollectionsJVMKt.listOf("ecom_entrance"), iIntValue, zBooleanValue);
        if (bcmChainByFinder != null && (json = bcmChainByFinder.toJSON()) != null) {
            result.put(MiPushMessage.KEY_CONTENT, json);
        } else {
            result.put("err_message", "params is empty");
        }
        return C0N07.LJFF(this);
    }
}
