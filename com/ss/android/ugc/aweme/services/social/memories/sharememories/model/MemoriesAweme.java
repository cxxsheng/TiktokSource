package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.UUID;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes24.dex */
public final class MemoriesAweme extends Aweme {
    public static final Companion Companion = new Companion();
    public boolean isValid = true;

    public final boolean isValid() {
        return this.isValid;
    }

    public MemoriesAweme() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memories_");
        sb.append(UUID.randomUUID());
        setAid(StringBuilderCache.release(sb));
    }

    public final void setValid(boolean z) {
        this.isValid = z;
    }

    public static final class Companion {
        public final boolean isSubStory(String str) {
            if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "memories_", false, 2, null)) {
                return false;
            }
            return true;
        }

        public final boolean isSubStory(Aweme aweme) {
            String storyWrappedAwemeId;
            if (aweme == null || (storyWrappedAwemeId = aweme.getStoryWrappedAwemeId()) == null || !StringsKt__StringsJVMKt.startsWith$default(storyWrappedAwemeId, "memories_", false, 2, null)) {
                return false;
            }
            return true;
        }
    }
}
