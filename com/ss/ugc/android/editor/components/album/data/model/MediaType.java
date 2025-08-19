package com.ss.ugc.android.editor.components.album.data.model;

import android.net.Uri;
import android.provider.MediaStore;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaType[] $VALUES;
    public static final MediaType IMAGE;
    public static final MediaType VIDEO;
    public final Uri contentUri;

    public static EnumEntries<MediaType> getEntries() {
        return $ENTRIES;
    }

    public final Uri getContentUri() {
        return this.contentUri;
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }

    static {
        Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        MediaType mediaType = new MediaType(EXTERNAL_CONTENT_URI, 0, "IMAGE");
        IMAGE = mediaType;
        Uri EXTERNAL_CONTENT_URI2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI2, "EXTERNAL_CONTENT_URI");
        MediaType mediaType2 = new MediaType(EXTERNAL_CONTENT_URI2, 1, "VIDEO");
        VIDEO = mediaType2;
        MediaType[] mediaTypeArr = {mediaType, mediaType2};
        $VALUES = mediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaTypeArr);
    }

    public static MediaType valueOf(String str) {
        return (MediaType) Enum.valueOf(MediaType.class, str);
    }

    public MediaType(Uri uri, int i, String str) {
        this.contentUri = uri;
    }
}
