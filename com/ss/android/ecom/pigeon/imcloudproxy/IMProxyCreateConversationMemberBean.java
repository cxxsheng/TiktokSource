package com.ss.android.ecom.pigeon.imcloudproxy;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IMProxyCreateConversationMemberBean {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String getBizRole() {
        return this.LIZIZ;
    }

    public final String getGroupSymbol() {
        return this.LIZJ;
    }

    public final long getUserId() {
        return this.LIZ;
    }

    public IMProxyCreateConversationMemberBean(long j, String bizRole, String groupSymbol) {
        Intrinsics.checkNotNullParameter(bizRole, "bizRole");
        Intrinsics.checkNotNullParameter(groupSymbol, "groupSymbol");
        this.LIZ = j;
        this.LIZIZ = bizRole;
        this.LIZJ = groupSymbol;
    }
}
