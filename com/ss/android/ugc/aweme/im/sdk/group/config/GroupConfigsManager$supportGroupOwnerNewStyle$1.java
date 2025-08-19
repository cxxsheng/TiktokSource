package com.ss.android.ugc.aweme.im.sdk.group.config;

import X.InterfaceC2249731Cum;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class GroupConfigsManager$supportGroupOwnerNewStyle$1 extends FunctionReferenceImpl implements Function2<InterfaceC2249731Cum, GroupSessionInfo, Boolean> {
    public static final GroupConfigsManager$supportGroupOwnerNewStyle$1 INSTANCE = new GroupConfigsManager$supportGroupOwnerNewStyle$1();

    public GroupConfigsManager$supportGroupOwnerNewStyle$1() {
        super(2, InterfaceC2249731Cum.class, "supportActionBarGroupOwnerNewStyle", "supportActionBarGroupOwnerNewStyle(Lcom/ss/android/ugc/aweme/im/sdk/chat/GroupSessionInfo;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(InterfaceC2249731Cum p0, GroupSessionInfo p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(p0.LJJLIIIJLLLLLLLZ(p1));
    }
}
