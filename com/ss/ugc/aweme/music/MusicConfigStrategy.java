package com.ss.ugc.aweme.music;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class MusicConfigStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicConfigStrategy[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final MusicConfigStrategy Hot;

    @SerializedName("0")
    public static final MusicConfigStrategy NoneMusic;

    @SerializedName("2")
    public static final MusicConfigStrategy Specify;
    public final int value;

    public static EnumEntries<MusicConfigStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MusicConfigStrategy[] values() {
        return (MusicConfigStrategy[]) $VALUES.clone();
    }

    static {
        MusicConfigStrategy musicConfigStrategy = new MusicConfigStrategy("NoneMusic", 0, 0);
        NoneMusic = musicConfigStrategy;
        MusicConfigStrategy musicConfigStrategy2 = new MusicConfigStrategy("Hot", 1, 1);
        Hot = musicConfigStrategy2;
        MusicConfigStrategy musicConfigStrategy3 = new MusicConfigStrategy("Specify", 2, 2);
        Specify = musicConfigStrategy3;
        MusicConfigStrategy[] musicConfigStrategyArr = {musicConfigStrategy, musicConfigStrategy2, musicConfigStrategy3};
        $VALUES = musicConfigStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicConfigStrategyArr);
    }

    public static MusicConfigStrategy valueOf(String str) {
        return (MusicConfigStrategy) Enum.valueOf(MusicConfigStrategy.class, str);
    }

    public MusicConfigStrategy(String str, int i, int i2) {
        this.value = i2;
    }
}
