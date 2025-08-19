package com.ss.android.ugc.aweme.face2face.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AwemeSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeSource[] $VALUES;
    public static final AwemeSource LAST_LIKE;
    public static final AwemeSource VIDEO_PLAY;
    public final String value;

    public static EnumEntries<AwemeSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AwemeSource[] values() {
        return (AwemeSource[]) $VALUES.clone();
    }

    static {
        AwemeSource awemeSource = new AwemeSource("VIDEO_PLAY", 0, "video_play");
        VIDEO_PLAY = awemeSource;
        AwemeSource awemeSource2 = new AwemeSource("LAST_LIKE", 1, "last_like");
        LAST_LIKE = awemeSource2;
        AwemeSource[] awemeSourceArr = {awemeSource, awemeSource2};
        $VALUES = awemeSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeSourceArr);
    }

    public static AwemeSource valueOf(String str) {
        return (AwemeSource) Enum.valueOf(AwemeSource.class, str);
    }

    public AwemeSource(String str, int i, String str2) {
        this.value = str2;
    }
}
