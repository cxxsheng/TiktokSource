package com.ss.android.ugc.aweme.im.sdk.chat.config;

import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final /* synthetic */ class PrivateConfigManager$supportOperatorSceneNotice$conversationSupportRoles$1 extends FunctionReferenceImpl implements Function1<IPrivateConfig, Set<? extends Long>> {
    public static final PrivateConfigManager$supportOperatorSceneNotice$conversationSupportRoles$1 INSTANCE = new PrivateConfigManager$supportOperatorSceneNotice$conversationSupportRoles$1();

    public PrivateConfigManager$supportOperatorSceneNotice$conversationSupportRoles$1() {
        super(1, IPrivateConfig.class, "supportChatRoles", "supportChatRoles()Ljava/util/Set;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Set<Long> invoke(IPrivateConfig p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0.LIZ();
    }
}
