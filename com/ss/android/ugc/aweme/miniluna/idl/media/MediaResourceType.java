package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2190701Ahl;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MediaResourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaResourceType[] $VALUES;
    public static final C2190701Ahl Companion;
    public static final MediaResourceType TRACK;
    public static final MediaResourceType TRACK_VIDEO_MIX;
    public static final MediaResourceType VIDEO;
    public final String serverValue;

    public static EnumEntries<MediaResourceType> getEntries() {
        return $ENTRIES;
    }

    public final String getServerValue() {
        return this.serverValue;
    }

    public static MediaResourceType[] values() {
        return (MediaResourceType[]) $VALUES.clone();
    }

    static {
        MediaResourceType mediaResourceType = new MediaResourceType("TRACK", 0, "track");
        TRACK = mediaResourceType;
        MediaResourceType mediaResourceType2 = new MediaResourceType("VIDEO", 1, UGCMonitor.TYPE_VIDEO);
        VIDEO = mediaResourceType2;
        MediaResourceType mediaResourceType3 = new MediaResourceType("TRACK_VIDEO_MIX", 2, "track_video_mix");
        TRACK_VIDEO_MIX = mediaResourceType3;
        MediaResourceType[] mediaResourceTypeArr = {mediaResourceType, mediaResourceType2, mediaResourceType3};
        $VALUES = mediaResourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaResourceTypeArr);
        Companion = new C2190701Ahl();
    }

    public static MediaResourceType valueOf(String str) {
        return (MediaResourceType) Enum.valueOf(MediaResourceType.class, str);
    }

    public MediaResourceType(String str, int i, String str2) {
        this.serverValue = str2;
    }
}
