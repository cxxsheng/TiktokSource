package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LaunchConfigKt {
    public static final LaunchConfig launcherConfig(Function1<? super LaunchConfig, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LaunchConfig launchConfig = new LaunchConfig();
        block.invoke(launchConfig);
        return launchConfig;
    }
}
