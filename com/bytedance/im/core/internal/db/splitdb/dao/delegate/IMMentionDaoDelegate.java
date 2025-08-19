package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20384814ip;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMMentionDaoDelegate extends BaseDaoDelegate implements InterfaceC20384814ip {
    @Override // X.InterfaceC20384814ip
    public final int LJIIL() {
        return r3().LJIIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMentionDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20384814ip
    public final boolean deleteAll(List<String> list) {
        return r3().deleteAll(list);
    }

    @Override // X.InterfaceC20384814ip
    public final boolean deleteAll(String str) {
        return r3().deleteAll(str);
    }

    @Override // X.InterfaceC20384814ip
    public final boolean delete(String str, String str2) {
        return r3().delete(str2);
    }

    @Override // X.InterfaceC20384814ip
    public final List<Message> getUnreadSelfMentionedMsg(String str, long j) {
        List<Message> unreadSelfMentionedMsg = r3().getUnreadSelfMentionedMsg(str, j);
        if (unreadSelfMentionedMsg == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return unreadSelfMentionedMsg;
    }
}
