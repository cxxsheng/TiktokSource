package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LocalThemeVideoMemoryAweme extends Aweme {
    public static final Companion Companion = new Companion();
    public final Memory.ThemeVideoMemory memoryInfo;
    public final MemoriesThemeVideoServerInfo serverInfo;
    public String uriString;

    public final Memory.ThemeVideoMemory getMemoryInfo() {
        return this.memoryInfo;
    }

    public final MemoriesThemeVideoServerInfo getServerInfo() {
        return this.serverInfo;
    }

    public final String getUriString() {
        return this.uriString;
    }

    public final boolean isValid() {
        return this.memoryInfo.getValid();
    }

    public final void updateCompileResult(LocalData compileResult) {
        Intrinsics.checkNotNullParameter(compileResult, "compileResult");
        this.uriString = compileResult.getUri();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_");
        sb.append(UUID.randomUUID());
        setAid(StringBuilderCache.release(sb));
        Video video = new Video();
        VideoUrlModel videoUrlModel = new VideoUrlModel();
        videoUrlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(this.uriString));
        videoUrlModel.setSourceId(videoUrlModel.getAid());
        video.setPlayAddr(videoUrlModel);
        video.setWidth(compileResult.getWidth());
        video.setHeight(compileResult.getHeight());
        setVideo(video);
        this.duration = Integer.valueOf((int) compileResult.getDurationMs());
        setCreateTime(compileResult.getTaken());
        setCollectStatus(1);
        this.memoryInfo.updateCompileResult(compileResult);
    }

    public static final class Companion {
        public final LocalThemeVideoMemoryAweme create(MemoriesThemeVideoServerInfo info, Memory.ThemeVideoMemory memory) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(memory, "memory");
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme = new LocalThemeVideoMemoryAweme(info, memory);
            if (memory.getValid()) {
                localThemeVideoMemoryAweme.updateCompileResult(memory.getLocalData());
            }
            return localThemeVideoMemoryAweme;
        }
    }

    public LocalThemeVideoMemoryAweme(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Memory.ThemeVideoMemory themeVideoMemory) {
        this.serverInfo = memoriesThemeVideoServerInfo;
        this.memoryInfo = themeVideoMemory;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_");
        sb.append(UUID.randomUUID());
        setAid(StringBuilderCache.release(sb));
        this.uriString = "";
    }
}
