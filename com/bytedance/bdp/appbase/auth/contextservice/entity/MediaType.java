package com.bytedance.bdp.appbase.auth.contextservice.entity;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes4.dex */
public enum MediaType {
    READ_AUDIO,
    READ_VIDEO,
    READ_IMAGE,
    WRITE_MEDIA;

    public static final Companion Companion;
    public static final List<MediaType> all;

    public static final class Companion {
        public final List<MediaType> getAll() {
            return MediaType.all;
        }
    }

    static {
        MediaType mediaType = READ_AUDIO;
        MediaType mediaType2 = READ_VIDEO;
        MediaType mediaType3 = READ_IMAGE;
        MediaType mediaType4 = WRITE_MEDIA;
        Companion = new Companion();
        all = CollectionsKt__CollectionsKt.listOf((Object[]) new MediaType[]{mediaType2, mediaType, mediaType3, mediaType4});
    }
}
