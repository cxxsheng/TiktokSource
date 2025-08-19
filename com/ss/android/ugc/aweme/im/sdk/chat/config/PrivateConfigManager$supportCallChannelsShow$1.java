package com.ss.android.ugc.aweme.im.sdk.chat.config;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class PrivateConfigManager$supportCallChannelsShow$1 extends FunctionReferenceImpl implements Function1<IPrivateConfig, Boolean> {
    public static final PrivateConfigManager$supportCallChannelsShow$1 INSTANCE = new PrivateConfigManager$supportCallChannelsShow$1();

    public PrivateConfigManager$supportCallChannelsShow$1() {
        super(1, IPrivateConfig.class, "supportCallChannelsShow", "supportCallChannelsShow()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(IPrivateConfig p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.LJIIIIZZ());
    }
}
