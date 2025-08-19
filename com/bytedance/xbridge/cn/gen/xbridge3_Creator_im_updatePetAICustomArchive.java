package com.bytedance.xbridge.cn.gen;

import X.C0KQT;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImUpdateCustomArchiveMethod$handle$1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class xbridge3_Creator_im_updatePetAICustomArchive {
    public static IDLXBridgeMethod create() {
        return new C0KQT() { // from class: X.0KQV
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0KQU params = (C0KQU) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(params.getConShortId());
                if (longOrNull != null) {
                    long jLongValue = longOrNull.longValue();
                    if (!C1846380y2T.LIZIZ.LIZIZ().LJFF(Long.valueOf(jLongValue))) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "im_elf_ai_bot_enable is false", null, 4, null);
                        return;
                    }
                    if (params.getEnable() && params.getContent() == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "enable=true, but content is null", null, 4, null);
                        return;
                    }
                    Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(params.getUserId());
                    if (longOrNull2 != null) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImUpdateCustomArchiveMethod$handle$1(jLongValue, params, longOrNull2.longValue(), callback, null), 2, null);
                        return;
                    } else {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "userId is invalid", null, 4, null);
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "conShortId is invalid", null, 4, null);
            }
        };
    }
}
