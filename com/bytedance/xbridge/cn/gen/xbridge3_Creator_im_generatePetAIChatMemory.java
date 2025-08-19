package com.bytedance.xbridge.cn.gen;

import X.C0KQZ;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImGenerateChatMemoryMethod$handle$1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class xbridge3_Creator_im_generatePetAIChatMemory {
    public static IDLXBridgeMethod create() {
        return new C0KQZ() { // from class: X.0KQX
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC521370KQa params = (InterfaceC521370KQa) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(params.getConShortId());
                if (longOrNull != null) {
                    long jLongValue = longOrNull.longValue();
                    if (!C1846380y2T.LIZIZ.LIZIZ().LJFF(Long.valueOf(jLongValue))) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "im_elf_ai_bot_enable is false", null, 4, null);
                        return;
                    } else {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImGenerateChatMemoryMethod$handle$1(jLongValue, params, null), 2, null);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C0KQY.class), null, 2, null);
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "conShortId is invalid", null, 4, null);
            }
        };
    }
}
