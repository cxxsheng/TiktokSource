package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20377514he;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationSettingExtDaoDelegate extends BaseDaoDelegate implements InterfaceC20377514he {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationSettingExtDaoDelegate(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20377514he
    public final boolean LJJIJIIJIL(String str, List<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        return h3().LJJIJIIJIL(str, keys);
    }
}
