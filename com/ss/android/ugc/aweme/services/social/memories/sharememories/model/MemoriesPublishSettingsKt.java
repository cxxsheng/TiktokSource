package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesPublishSettingsKt {
    public static final MemoriesPublishSettings settings(Function1<? super MemoriesPublishSettings, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        MemoriesPublishSettings memoriesPublishSettings = new MemoriesPublishSettings();
        block.invoke(memoriesPublishSettings);
        return memoriesPublishSettings;
    }
}
