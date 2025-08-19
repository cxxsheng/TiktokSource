package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LocalVideoMemoryAweme extends Aweme {
    public static final Companion Companion = new Companion();
    public String uriString = "";

    @JvmStatic
    public static final LocalVideoMemoryAweme create(LocalData localData) {
        return Companion.create(localData);
    }

    public final String getUriString() {
        return this.uriString;
    }

    public static final class Companion {
        @JvmStatic
        public final LocalVideoMemoryAweme create(LocalData localData) {
            Intrinsics.checkNotNullParameter(localData, "localData");
            LocalVideoMemoryAweme localVideoMemoryAweme = new LocalVideoMemoryAweme();
            initWithLocalData(localVideoMemoryAweme, localData);
            return localVideoMemoryAweme;
        }

        private final LocalVideoMemoryAweme initWithLocalData(LocalVideoMemoryAweme localVideoMemoryAweme, LocalData localData) {
            localVideoMemoryAweme.uriString = localData.getUri();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local_");
            sb.append(UUID.randomUUID());
            localVideoMemoryAweme.setAid(StringBuilderCache.release(sb));
            Video video = new Video();
            VideoUrlModel videoUrlModel = new VideoUrlModel();
            videoUrlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(localVideoMemoryAweme.getUriString()));
            videoUrlModel.setSourceId(videoUrlModel.getAid());
            video.setPlayAddr(videoUrlModel);
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(localVideoMemoryAweme.getUriString()));
            urlModel.setWidth(Integer.valueOf(localData.getWidth()));
            urlModel.setHeight(Integer.valueOf(localData.getHeight()));
            video.setOriginCover(urlModel);
            video.setWidth(localData.getWidth());
            video.setHeight(localData.getHeight());
            localVideoMemoryAweme.setVideo(video);
            localVideoMemoryAweme.duration = Integer.valueOf((int) localData.getDurationMs());
            localVideoMemoryAweme.setCreateTime(localData.getTaken());
            localVideoMemoryAweme.setCollectStatus(1);
            return localVideoMemoryAweme;
        }
    }
}
