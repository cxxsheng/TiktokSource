package com.bytedance.im.core.internal.db.splitdb.dao;

import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDbIMConversationSettingExtDao extends SplitDbIMConversationExtBaseDao {

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationExtBaseDao
    public final String E3() {
        return "conversation_setting_ext";
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMConversationSettingExtDao(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
