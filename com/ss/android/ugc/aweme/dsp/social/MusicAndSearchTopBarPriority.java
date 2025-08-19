package com.ss.android.ugc.aweme.dsp.social;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class MusicAndSearchTopBarPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicAndSearchTopBarPriority[] $VALUES;
    public static final MusicAndSearchTopBarPriority MusicHigh;
    public static final MusicAndSearchTopBarPriority SearchHigh;
    public static final MusicAndSearchTopBarPriority UnKnow;

    public static EnumEntries<MusicAndSearchTopBarPriority> getEntries() {
        return $ENTRIES;
    }

    public static MusicAndSearchTopBarPriority[] values() {
        return (MusicAndSearchTopBarPriority[]) $VALUES.clone();
    }

    static {
        MusicAndSearchTopBarPriority musicAndSearchTopBarPriority = new MusicAndSearchTopBarPriority("MusicHigh", 0);
        MusicHigh = musicAndSearchTopBarPriority;
        MusicAndSearchTopBarPriority musicAndSearchTopBarPriority2 = new MusicAndSearchTopBarPriority("SearchHigh", 1);
        SearchHigh = musicAndSearchTopBarPriority2;
        MusicAndSearchTopBarPriority musicAndSearchTopBarPriority3 = new MusicAndSearchTopBarPriority("UnKnow", 2);
        UnKnow = musicAndSearchTopBarPriority3;
        MusicAndSearchTopBarPriority[] musicAndSearchTopBarPriorityArr = {musicAndSearchTopBarPriority, musicAndSearchTopBarPriority2, musicAndSearchTopBarPriority3};
        $VALUES = musicAndSearchTopBarPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicAndSearchTopBarPriorityArr);
    }

    public static MusicAndSearchTopBarPriority valueOf(String str) {
        return (MusicAndSearchTopBarPriority) Enum.valueOf(MusicAndSearchTopBarPriority.class, str);
    }

    public MusicAndSearchTopBarPriority(String str, int i) {
    }
}
