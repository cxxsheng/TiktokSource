package com.ss.android.ugc.aweme.im.sdk.group.config;

import X.InterfaceC2249731Cum;
import com.bytedance.im.core.model.Conversation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final /* synthetic */ class GroupConfigsManager$disableAddManagerWhenOnlyOne$1 extends FunctionReferenceImpl implements Function3<InterfaceC2249731Cum, Conversation, Boolean, Boolean> {
    public static final GroupConfigsManager$disableAddManagerWhenOnlyOne$1 INSTANCE = new GroupConfigsManager$disableAddManagerWhenOnlyOne$1();

    public GroupConfigsManager$disableAddManagerWhenOnlyOne$1() {
        super(3, InterfaceC2249731Cum.class, "disableAddManagerWhenOnlyOne", "disableAddManagerWhenOnlyOne(Lcom/bytedance/im/core/model/Conversation;Z)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC2249731Cum interfaceC2249731Cum, Conversation conversation, Boolean bool) {
        return invoke(interfaceC2249731Cum, conversation, bool.booleanValue());
    }

    public final Boolean invoke(InterfaceC2249731Cum p0, Conversation p1, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(p0.LJJIIZI(p1, z));
    }
}
