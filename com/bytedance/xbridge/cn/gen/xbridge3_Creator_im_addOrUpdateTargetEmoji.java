package com.bytedance.xbridge.cn.gen;

import X.C0K6B;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_im_addOrUpdateTargetEmoji {
    public static final xbridge3_Creator_im_addOrUpdateTargetEmoji INSTANCE = new xbridge3_Creator_im_addOrUpdateTargetEmoji();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new C0K6B() { // from class: X.0K8x
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC516910K8w params = (InterfaceC516910K8w) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String actionType = params.getActionType();
                if (Intrinsics.areEqual(actionType, "ADD")) {
                    String conversationShortId = params.getConversationShortId();
                    EmojiServiceProxy.get().LJIILL();
                    ElfEmojiDataManager.LIZ(Long.parseLong(conversationShortId), Long.parseLong(params.getResourceId()), new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 414));
                    return;
                }
                if (Intrinsics.areEqual(actionType, "UPDATE")) {
                    String conversationShortId2 = params.getConversationShortId();
                    String version = params.getVersion();
                    List<InterfaceC516930K8y> emojiIdNameList = params.getEmojiIdNameList();
                    if (version != null && emojiIdNameList != null) {
                        String resourceId = params.getResourceId();
                        ArrayList arrayList = new ArrayList();
                        for (InterfaceC516930K8y interfaceC516930K8y : emojiIdNameList) {
                            Emoji emoji = new Emoji();
                            emoji.setId(Long.parseLong(interfaceC516930K8y.getEmojiId()));
                            emoji.setStickerType(23);
                            emoji.setDisplayName(interfaceC516930K8y.getEmojiName());
                            arrayList.add(emoji);
                        }
                        EmojiServiceProxy.get().LJIILL();
                        C1740810vIC.LIZ.LJ(Long.parseLong(conversationShortId2), Long.parseLong(resourceId), Long.parseLong(version), arrayList);
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5Y.class);
                        ((C0K5Y) xBaseModelCreateXModel).setStatusCode(0);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    IMLog2.LIZJ(IMModuleTag.IM_ELF_EMOJI, "cid is error");
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5Y.class);
                    ((C0K5Y) xBaseModelCreateXModel2).setStatusCode(1);
                    callback.onFailure(1, "cid is null or version is null", (XBaseResultModel) xBaseModelCreateXModel2);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add_error: invalid actionType=");
                sb.append(actionType);
                String strRelease = StringBuilderCache.release(sb);
                XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5Y.class);
                ((C0K5Y) xBaseModelCreateXModel3).setStatusCode(1);
                callback.onFailure(1, strRelease, (XBaseResultModel) xBaseModelCreateXModel3);
                IMLog2.LIZJ(IMModuleTag.IM_ELF_EMOJI, "actionType is error");
            }
        };
    }
}
