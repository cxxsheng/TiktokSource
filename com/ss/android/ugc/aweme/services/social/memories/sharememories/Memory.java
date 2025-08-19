package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class Memory {
    public final Object content;
    public final String mid;

    public abstract MemoryType getType();

    public static final class AwemeMemory extends Memory {
        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory
        public MemoryType getType() {
            return MemoryType.AWEME;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public AwemeMemory(Aweme content) {
            Intrinsics.checkNotNullParameter(content, "content");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("a:");
            sb.append(content.getAid());
            super(content, StringBuilderCache.release(sb));
        }
    }

    public static final class LocalMemory extends Memory {
        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory
        public MemoryType getType() {
            return MemoryType.LOCAL;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public LocalMemory(LocalData content) {
            Intrinsics.checkNotNullParameter(content, "content");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("l:");
            sb.append(content.getUri());
            super(content, StringBuilderCache.release(sb));
        }
    }

    public static final class ThemeVideoMemory extends Memory {
        public final List<LocalData> assets;
        public LocalData compileResult;
        public final MemoriesThemeVideoServerInfo content;
        public volatile boolean valid;

        public final List<LocalData> getAssets() {
            return this.assets;
        }

        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory
        public MemoriesThemeVideoServerInfo getContent() {
            return this.content;
        }

        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory
        public MemoryType getType() {
            return MemoryType.LOCAL;
        }

        public final boolean getValid() {
            return this.valid;
        }

        public final LocalData getCoverData() {
            return (LocalData) CollectionsKt___CollectionsKt.first((List) this.assets);
        }

        public final LocalData getLocalData() {
            LocalData localData = this.compileResult;
            if (localData == null) {
                return (LocalData) CollectionsKt___CollectionsKt.first((List) this.assets);
            }
            return localData;
        }

        public final void updateCompileResult(LocalData localData) {
            Intrinsics.checkNotNullParameter(localData, "localData");
            this.compileResult = localData;
            this.valid = true;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public ThemeVideoMemory(MemoriesThemeVideoServerInfo content, List<LocalData> assets) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(assets, "assets");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("t:");
            sb.append(content.getId());
            super(content, StringBuilderCache.release(sb));
            this.content = content;
            this.assets = assets;
        }
    }

    public Object getContent() {
        return this.content;
    }

    public final String getMid() {
        return this.mid;
    }

    public Memory(Object obj, String str) {
        this.content = obj;
        this.mid = str;
    }
}
