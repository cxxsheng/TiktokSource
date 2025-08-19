package com.ss.android.ugc.aweme.im.sdk.chat.config;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final /* synthetic */ class PrivateConfigManager$supportShowSafeDialog$1 extends FunctionReferenceImpl implements Function2<IPrivateConfig, Integer, Boolean> {
    public static final PrivateConfigManager$supportShowSafeDialog$1 INSTANCE = new PrivateConfigManager$supportShowSafeDialog$1();

    public PrivateConfigManager$supportShowSafeDialog$1() {
        super(2, IPrivateConfig.class, "supportShowSafeDialog", "supportShowSafeDialog(I)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(IPrivateConfig iPrivateConfig, Integer num) {
        return invoke(iPrivateConfig, num.intValue());
    }

    public final Boolean invoke(IPrivateConfig p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.LJIIJJI(i));
    }
}
