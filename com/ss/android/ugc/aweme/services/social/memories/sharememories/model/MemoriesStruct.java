package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesStruct extends StoryGroupStruct {
    public MemoriesStruct() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesStruct(List<? extends StoryStruct> storyList, int i, int i2) {
        super(storyList, i, i2);
        Intrinsics.checkNotNullParameter(storyList, "storyList");
    }
}
