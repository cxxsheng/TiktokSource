package com.bytedance.xbridge.cn.gen;

import X.AbstractC21300218Hd;
import X.C553401yz;
import X.C579200Mgt;
import X.InterfaceC21300118Hc;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class xbridge3_Creator_im_getGroupUserInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC21300218Hd() { // from class: X.18He
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final InterfaceC21300418Hf params = (InterfaceC21300418Hf) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final String conversationId = params.getConversationId();
                String userId = params.getUserId();
                String secUserId = params.getSecUserId();
                if (conversationId.length() > 0 && userId.length() > 0 && secUserId.length() > 0) {
                    GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                    GroupMemberManager.LJIILL(C522410KUa.LJ(userId), new Function1<IMMember, Unit>() { // from class: com.ss.android.ugc.aweme.im.bridge.ImGetGroupUserInfoMethod$handle$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(IMMember iMMember) {
                            String str;
                            List<String> urlList;
                            IMMember iMMember2 = iMMember;
                            if (iMMember2 != null) {
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC21300118Hc.class);
                                String str2 = conversationId;
                                InterfaceC21300118Hc interfaceC21300118Hc = (InterfaceC21300118Hc) xBaseModelCreateXModel;
                                UrlModel displayAvatar = iMMember2.getDisplayAvatar();
                                if (displayAvatar != null && (urlList = displayAvatar.getUrlList()) != null) {
                                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                                } else {
                                    str = null;
                                }
                                interfaceC21300118Hc.setAvatar(str);
                                interfaceC21300118Hc.setNickname(iMMember2.getNickName());
                                interfaceC21300118Hc.setGroupAlias(C579200Mgt.LJI(iMMember2, "group.alias.default", str2));
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC21300118Hc, null, 2, null);
                                C553401yz.LIZ(1, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
                            } else {
                                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), "response is null", null);
                            }
                            return Unit.INSTANCE;
                        }
                    }, conversationId, "ImGetGroupUserInfoMethod");
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                    C553401yz.LIZ(0, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
                }
            }
        };
    }
}
