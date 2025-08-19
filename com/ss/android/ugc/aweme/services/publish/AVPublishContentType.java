package com.ss.android.ugc.aweme.services.publish;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class AVPublishContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AVPublishContentType[] $VALUES;
    public final String contentType;
    public static final AVPublishContentType Video = new AVPublishContentType("Video", 0, UGCMonitor.TYPE_VIDEO);
    public static final AVPublishContentType FastPublishVideo = new AVPublishContentType("FastPublishVideo", 1, UGCMonitor.TYPE_VIDEO);
    public static final AVPublishContentType Photo = new AVPublishContentType("Photo", 2, UGCMonitor.TYPE_PHOTO);
    public static final AVPublishContentType Image = new AVPublishContentType("Image", 3, "image");
    public static final AVPublishContentType EditAweme = new AVPublishContentType("EditAweme", 4, "edit_aweme");
    public static final AVPublishContentType SLIDES = new AVPublishContentType("SLIDES", 5, "slides");
    public static final AVPublishContentType NewStory = new AVPublishContentType("NewStory", 6, "new_story");

    public static final /* synthetic */ AVPublishContentType[] $values() {
        return new AVPublishContentType[]{Video, FastPublishVideo, Photo, Image, EditAweme, SLIDES, NewStory};
    }

    public static EnumEntries<AVPublishContentType> getEntries() {
        return $ENTRIES;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public static AVPublishContentType[] values() {
        return (AVPublishContentType[]) $VALUES.clone();
    }

    static {
        AVPublishContentType[] aVPublishContentTypeArr$values = $values();
        $VALUES = aVPublishContentTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(aVPublishContentTypeArr$values);
    }

    public static AVPublishContentType valueOf(String str) {
        return (AVPublishContentType) Enum.valueOf(AVPublishContentType.class, str);
    }

    public AVPublishContentType(String str, int i, String str2) {
        this.contentType = str2;
    }
}
