package com.bytedance.xbridge.cn.gen;

import X.AbstractC529680KjD;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImPetAIDeleteTopicMethod$handle$1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class xbridge3_Creator_im_deletePetAITopic {
    public static IDLXBridgeMethod create() {
        return new AbstractC529680KjD() { // from class: X.0KjC
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC529690KjE params = (InterfaceC529690KjE) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(params.getConShortId());
                if (longOrNull != null) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImPetAIDeleteTopicMethod$handle$1(longOrNull.longValue(), params, callback, null), 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "conShortId is invalid", null, 4, null);
                }
            }
        };
    }
}
