package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LocalImagesMemoryAweme extends Aweme {
    public static final Companion Companion = new Companion();
    public final String audioUris;
    public final List<String> uris;

    @JvmStatic
    public static final LocalImagesMemoryAweme create(List<LocalData> list, String str) {
        return Companion.create(list, str);
    }

    public final List<String> getUris() {
        return this.uris;
    }

    public LocalImagesMemoryAweme() {
        this(CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public static final class Companion {
        @JvmStatic
        public final LocalImagesMemoryAweme create(List<LocalData> localData, String str) {
            Intrinsics.checkNotNullParameter(localData, "localData");
            return new LocalImagesMemoryAweme(localData, str);
        }
    }

    public LocalImagesMemoryAweme(List<LocalData> list, String str) {
        this.audioUris = str;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((LocalData) it.next()).getUri());
        }
        this.uris = arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_");
        sb.append(UUID.randomUUID());
        setAid(StringBuilderCache.release(sb));
        Video video = new Video();
        VideoUrlModel videoUrlModel = new VideoUrlModel();
        videoUrlModel.setUri("https://lf3-static.bytednsdoc.com/obj/eden-cn/nulogeh7kyhdkl/images_no_sound_volume_audio_file.mp3");
        String[] strArr = new String[1];
        String str2 = this.audioUris;
        strArr[0] = str2 != null ? str2 : "https://lf3-static.bytednsdoc.com/obj/eden-cn/nulogeh7kyhdkl/images_no_sound_volume_audio_file.mp3";
        videoUrlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(strArr));
        videoUrlModel.setSourceId(videoUrlModel.getAid());
        video.setPlayAddr(videoUrlModel);
        setVideo(video);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (LocalData localData : list) {
            ImageUrlStruct imageUrlStruct = new ImageUrlStruct();
            imageUrlStruct.urlList = CollectionsKt__CollectionsKt.arrayListOf(localData.getUri());
            imageUrlStruct.downloadUrlList = CollectionsKt__CollectionsKt.emptyList();
            imageUrlStruct.width = localData.getWidth();
            imageUrlStruct.height = localData.getHeight();
            arrayList2.add(imageUrlStruct);
        }
        this.images = arrayList2;
        setCreateTime(list.get(0).getTaken());
        this.photosCurPos = 0;
        setAwemeType(68);
        setCollectStatus(1);
    }
}
