package com.ss.android.ugc.aweme.player.queue;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class MediaQuality {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaQuality[] $VALUES;
    public static final MediaQuality AUDIO_DEFAULT;
    public static final MediaQuality AUDIO_HIGHER;
    public static final MediaQuality AUDIO_HIGHEST;
    public static final MediaQuality AUDIO_LOW;
    public static final MediaQuality AUDIO_MEDIUM;
    public final int level;
    public final String quality;

    public static EnumEntries<MediaQuality> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public final String getQuality() {
        return this.quality;
    }

    public static MediaQuality[] values() {
        return (MediaQuality[]) $VALUES.clone();
    }

    static {
        MediaQuality mediaQuality = new MediaQuality("AUDIO_DEFAULT", 0, "default", 6);
        AUDIO_DEFAULT = mediaQuality;
        MediaQuality mediaQuality2 = new MediaQuality("AUDIO_LOW", 1, "low", 1);
        AUDIO_LOW = mediaQuality2;
        MediaQuality mediaQuality3 = new MediaQuality("AUDIO_MEDIUM", 2, "medium", 3);
        AUDIO_MEDIUM = mediaQuality3;
        MediaQuality mediaQuality4 = new MediaQuality("AUDIO_HIGHER", 3, "higher", 6);
        AUDIO_HIGHER = mediaQuality4;
        MediaQuality mediaQuality5 = new MediaQuality("AUDIO_HIGHEST", 4, "highest", 7);
        AUDIO_HIGHEST = mediaQuality5;
        MediaQuality[] mediaQualityArr = {mediaQuality, mediaQuality2, mediaQuality3, mediaQuality4, mediaQuality5};
        $VALUES = mediaQualityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaQualityArr);
    }

    public static MediaQuality valueOf(String str) {
        return (MediaQuality) Enum.valueOf(MediaQuality.class, str);
    }

    public MediaQuality(String str, int i, String str2, int i2) {
        this.quality = str2;
        this.level = i2;
    }
}
