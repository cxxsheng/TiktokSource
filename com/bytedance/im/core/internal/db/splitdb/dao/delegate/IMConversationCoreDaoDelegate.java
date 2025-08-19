package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20393114kA;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationCoreInfo;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationCoreDaoDelegate extends BaseDaoDelegate implements InterfaceC20393114kA {
    @Override // X.InterfaceC20393114kA
    public final void updateCreatorUid() {
        k3().updateCreatorUid();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationCoreDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20393114kA
    public final boolean delete(String str) {
        return k3().delete(str, false);
    }

    @Override // X.InterfaceC20393114kA
    public final ConversationCoreInfo get(String str) {
        return k3().get(str);
    }

    @Override // X.InterfaceC20393114kA
    public final String getConsultConversationId(String str) {
        return k3().getConsultConversationId(str);
    }

    @Override // X.InterfaceC20393114kA
    public final Map<String, ConversationCoreInfo> getCoreInfoMap(List<String> list) {
        Map<String, ConversationCoreInfo> coreInfoMap = k3().getCoreInfoMap(list);
        if (coreInfoMap == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return coreInfoMap;
    }

    @Override // X.InterfaceC20393114kA
    public final boolean insertOrUpdate(ConversationCoreInfo conversationCoreInfo) {
        return k3().insertOrUpdate(conversationCoreInfo);
    }

    @Override // X.InterfaceC20393114kA
    public final boolean LJJJJJL(String str, ConversationCoreInfo conversationCoreInfo) {
        return k3().LJJJJJL(str, conversationCoreInfo);
    }

    @Override // X.InterfaceC20393114kA
    public final boolean updateName(String str, String str2) {
        return k3().updateName(str, str2);
    }
}
