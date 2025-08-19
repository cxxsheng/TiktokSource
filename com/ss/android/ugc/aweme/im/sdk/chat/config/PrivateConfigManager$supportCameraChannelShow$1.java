package com.ss.android.ugc.aweme.im.sdk.chat.config;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class PrivateConfigManager$supportCameraChannelShow$1 extends FunctionReferenceImpl implements Function2<IPrivateConfig, SessionInfo, Boolean> {
    public static final PrivateConfigManager$supportCameraChannelShow$1 INSTANCE = new PrivateConfigManager$supportCameraChannelShow$1();

    public PrivateConfigManager$supportCameraChannelShow$1() {
        super(2, IPrivateConfig.class, "supportCameraChannelShow", "supportCameraChannelShow(Lcom/ss/android/ugc/aweme/im/sdk/chat/SessionInfo;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(IPrivateConfig p0, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.LJIIIZ(sessionInfo));
    }
}
