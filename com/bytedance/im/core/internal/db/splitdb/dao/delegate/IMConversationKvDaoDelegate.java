package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20369714gO;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationKvDaoDelegate extends BaseDaoDelegate implements InterfaceC20369714gO {
    @Override // X.InterfaceC20369714gO
    public final int LJIJI() {
        return m3().LJIJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationKvDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20369714gO
    public final long LJJJJI(String str) {
        return m3().LJJJJI(str);
    }

    @Override // X.InterfaceC20369714gO
    public final boolean deleteKey(List<String> list) {
        return m3().deleteKey(list);
    }

    @Override // X.InterfaceC20369714gO
    public final Map<String, String> getConversationAllKV(String str) {
        Map<String, String> conversationAllKV = m3().getConversationAllKV(str);
        if (conversationAllKV == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return conversationAllKV;
    }

    @Override // X.InterfaceC20369714gO
    public final boolean delete(String str, String str2) {
        return m3().delete(str, str2);
    }

    @Override // X.InterfaceC20369714gO
    public final String get(String str, String str2) {
        return m3().get(str, str2);
    }

    @Override // X.InterfaceC20369714gO
    public final int insertOrUpdateKV(String str, Map<String, String> map) {
        return m3().insertOrUpdateKV(str, map);
    }

    @Override // X.InterfaceC20369714gO
    public final boolean insertOrUpdateKV(String str, String str2, String str3) {
        return m3().insertOrUpdateKV(str, str2, str3);
    }

    @Override // X.InterfaceC20369714gO
    public final void insertOrUpdate(String conversationId, String key, String value) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        m3().insertOrUpdate(conversationId, key, value);
    }
}
