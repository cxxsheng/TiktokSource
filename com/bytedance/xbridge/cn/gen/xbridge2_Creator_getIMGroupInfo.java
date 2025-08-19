package com.bytedance.xbridge.cn.gen;

import X.AbstractC20860516dM;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class xbridge2_Creator_getIMGroupInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC20860516dM() { // from class: X.16dL
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC20860816dP params = (InterfaceC20860816dP) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                List<String> conversationIdList = params.getConversationIdList();
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = conversationIdList.iterator();
                while (true) {
                    String name = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    String next = it.next();
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(next);
                    if (conversationLJII != null && conversationLJII.isGroupChat()) {
                        InterfaceC20860716dO interfaceC20860716dO = (InterfaceC20860716dO) XBridgeKTXKt.createXModel(InterfaceC20860716dO.class);
                        interfaceC20860716dO.setAvatar(C1754270vdu.LIZLLL().LJJIIJ(conversationLJII));
                        interfaceC20860716dO.setMemberCount(Integer.valueOf(conversationLJII.getMemberCount()));
                        ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                        if (coreInfo != null) {
                            name = coreInfo.getName();
                        }
                        interfaceC20860716dO.setName(name);
                        interfaceC20860716dO.setOwnerID(String.valueOf(conversationLJII.getCoreInfo().getOwner()));
                        interfaceC20860716dO.setConversationId(next);
                        arrayList.add(interfaceC20860716dO);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("conversation:");
                        sb.append(next);
                        sb.append(" invalid");
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                    }
                }
                if (arrayList.isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("not found conversations params:");
                    sb2.append(params.toJSON());
                    IMLog.LIZJ(StringBuilderCache.release(sb2));
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                    return;
                }
                InterfaceC20860616dN interfaceC20860616dN = (InterfaceC20860616dN) XBridgeKTXKt.createXModel(InterfaceC20860616dN.class);
                interfaceC20860616dN.setGroupInfoList(arrayList);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC20860616dN, null, 2, null);
            }
        };
    }
}
