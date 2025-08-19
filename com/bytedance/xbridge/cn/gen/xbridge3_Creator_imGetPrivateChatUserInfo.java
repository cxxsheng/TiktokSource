package com.bytedance.xbridge.cn.gen;

import X.AbstractC21295418Fh;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class xbridge3_Creator_imGetPrivateChatUserInfo {
    public static final xbridge3_Creator_imGetPrivateChatUserInfo INSTANCE = new xbridge3_Creator_imGetPrivateChatUserInfo();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC21295418Fh() { // from class: X.18GB
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String str;
                String uid;
                String nickname;
                String str2;
                UrlModel displayAvatar;
                List<String> urlList;
                UrlModel displayAvatar2;
                List<String> urlList2;
                InterfaceC21295618Fj params = (InterfaceC21295618Fj) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.getCid());
                if (conversationLJII != null && conversationLJII.isSingleChat()) {
                    User userLIZIZ = C0FQE.LIZIZ();
                    long jLJ = C1754620veT.LJ(conversationLJII.getConversationId());
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "imGetPrivateChatUserInfo";
                    IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC21295518Fi.class);
                    InterfaceC21295518Fi interfaceC21295518Fi = (InterfaceC21295518Fi) xBaseModelCreateXModel;
                    ArrayList arrayList = new ArrayList();
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C18GC.class);
                    C18GC c18gc = (C18GC) xBaseModelCreateXModel2;
                    c18gc.setUid(userLIZIZ.getUid());
                    c18gc.setSelf(Boolean.TRUE);
                    c18gc.setNickname(userLIZIZ.getNickname());
                    if (iMUserLJIILJJIL != null && (displayAvatar2 = iMUserLJIILJJIL.getDisplayAvatar()) != null && (urlList2 = displayAvatar2.getUrlList()) != null) {
                        str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
                    } else {
                        str = null;
                    }
                    c18gc.setAvatarUrl(str);
                    arrayList.add(xBaseModelCreateXModel2);
                    XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C18GC.class);
                    C18GC c18gc2 = (C18GC) xBaseModelCreateXModel3;
                    if (iMUserLJIILJJIL != null) {
                        uid = iMUserLJIILJJIL.getUid();
                    } else {
                        uid = null;
                    }
                    c18gc2.setUid(uid);
                    c18gc2.setSelf(Boolean.FALSE);
                    if (iMUserLJIILJJIL != null) {
                        nickname = iMUserLJIILJJIL.getNickname();
                    } else {
                        nickname = null;
                    }
                    c18gc2.setNickname(nickname);
                    if (iMUserLJIILJJIL != null && (displayAvatar = iMUserLJIILJJIL.getDisplayAvatar()) != null && (urlList = displayAvatar.getUrlList()) != null) {
                        str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                    } else {
                        str2 = null;
                    }
                    c18gc2.setAvatarUrl(str2);
                    arrayList.add(xBaseModelCreateXModel3);
                    interfaceC21295518Fi.setUserInfos(arrayList);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "not group", null, 4, null);
            }
        };
    }
}
