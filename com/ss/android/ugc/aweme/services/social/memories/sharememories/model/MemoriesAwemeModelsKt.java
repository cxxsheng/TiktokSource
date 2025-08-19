package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesAwemeModelsKt {
    public static final boolean isMemoriesFakeAweme(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (!(aweme instanceof LocalImagesMemoryAweme) && !(aweme instanceof LocalVideoMemoryAweme) && !(aweme instanceof PlaceholderAweme) && !(aweme instanceof LocalThemeVideoMemoryAweme)) {
            return false;
        }
        return true;
    }
}
