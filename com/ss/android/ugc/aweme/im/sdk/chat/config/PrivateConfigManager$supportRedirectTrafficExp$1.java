package com.ss.android.ugc.aweme.im.sdk.chat.config;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class PrivateConfigManager$supportRedirectTrafficExp$1 extends FunctionReferenceImpl implements Function1<IPrivateConfig, Boolean> {
    public static final PrivateConfigManager$supportRedirectTrafficExp$1 INSTANCE = new PrivateConfigManager$supportRedirectTrafficExp$1();

    public PrivateConfigManager$supportRedirectTrafficExp$1() {
        super(1, IPrivateConfig.class, "supportRedirectTrafficExp", "supportRedirectTrafficExp()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(IPrivateConfig p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.LJIIJ());
    }
}
