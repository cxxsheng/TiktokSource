package com.ss.android.ugc.aweme.im.sdk.group.config;

import X.InterfaceC2249731Cum;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class GroupConfigsManager$canShowGroupOwnerAirBorneMsg$1 extends FunctionReferenceImpl implements Function1<InterfaceC2249731Cum, Boolean> {
    public static final GroupConfigsManager$canShowGroupOwnerAirBorneMsg$1 INSTANCE = new GroupConfigsManager$canShowGroupOwnerAirBorneMsg$1();

    public GroupConfigsManager$canShowGroupOwnerAirBorneMsg$1() {
        super(1, InterfaceC2249731Cum.class, "supportShowGroupOwnerAirBorneMsg", "supportShowGroupOwnerAirBorneMsg()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(InterfaceC2249731Cum p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.LJIIIIZZ());
    }
}
