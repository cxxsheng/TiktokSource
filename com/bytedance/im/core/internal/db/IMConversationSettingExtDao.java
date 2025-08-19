package com.bytedance.im.core.internal.db;

import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationSettingExtDao extends IMBaseConversationExtDao {

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.db.IMBaseConversationExtDao
    public final String E3() {
        return "conversation_setting_ext";
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationSettingExtDao(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
