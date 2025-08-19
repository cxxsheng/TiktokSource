package com.ss.android.ugc.aweme.im.sdk.group.config;

import X.InterfaceC2249731Cum;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class GroupConfigsManager$canShowGroupBadMemberManage$1$1 extends FunctionReferenceImpl implements Function1<InterfaceC2249731Cum, Boolean> {
    public static final GroupConfigsManager$canShowGroupBadMemberManage$1$1 INSTANCE = new GroupConfigsManager$canShowGroupBadMemberManage$1$1();

    public GroupConfigsManager$canShowGroupBadMemberManage$1$1() {
        super(1, InterfaceC2249731Cum.class, "supportBadGroupManage", "supportBadGroupManage()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(InterfaceC2249731Cum p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.LJJJJJ());
    }
}
