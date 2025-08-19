package com.ss.android.ugc.aweme.im.sdk.group.config;

import X.InterfaceC2249731Cum;
import com.bytedance.im.core.model.Conversation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class GroupConfigsManager$supportShowAutoRemoveExpiredVipSetting$1$1 extends FunctionReferenceImpl implements Function2<InterfaceC2249731Cum, Conversation, Boolean> {
    public static final GroupConfigsManager$supportShowAutoRemoveExpiredVipSetting$1$1 INSTANCE = new GroupConfigsManager$supportShowAutoRemoveExpiredVipSetting$1$1();

    public GroupConfigsManager$supportShowAutoRemoveExpiredVipSetting$1$1() {
        super(2, InterfaceC2249731Cum.class, "supportShowAutoRemoveVipExpiredMemberSetting", "supportShowAutoRemoveVipExpiredMemberSetting(Lcom/bytedance/im/core/model/Conversation;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(InterfaceC2249731Cum p0, Conversation p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(p0.LJJJJI(p1));
    }
}
