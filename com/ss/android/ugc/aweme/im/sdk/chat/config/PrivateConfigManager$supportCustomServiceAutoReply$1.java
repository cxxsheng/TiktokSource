package com.ss.android.ugc.aweme.im.sdk.chat.config;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final /* synthetic */ class PrivateConfigManager$supportCustomServiceAutoReply$1 extends FunctionReferenceImpl implements Function2<IPrivateConfig, Long, Boolean> {
    public static final PrivateConfigManager$supportCustomServiceAutoReply$1 INSTANCE = new PrivateConfigManager$supportCustomServiceAutoReply$1();

    public PrivateConfigManager$supportCustomServiceAutoReply$1() {
        super(2, IPrivateConfig.class, "supportChatRole", "supportChatRole(J)Z", 0);
    }

    public final Boolean invoke(IPrivateConfig p0, long j) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.LJ(j));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(IPrivateConfig iPrivateConfig, Long l) {
        return invoke(iPrivateConfig, l.longValue());
    }
}
