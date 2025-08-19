package com.bytedance.im.core.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CreateConversationMemberBean {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public CreateConversationMemberBean(long j, String bizRole, String groupSymbol) {
        Intrinsics.checkNotNullParameter(bizRole, "bizRole");
        Intrinsics.checkNotNullParameter(groupSymbol, "groupSymbol");
        this.LIZ = j;
        this.LIZIZ = bizRole;
        this.LIZJ = groupSymbol;
    }
}
