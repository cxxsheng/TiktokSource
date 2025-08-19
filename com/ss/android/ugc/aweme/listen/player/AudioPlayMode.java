package com.ss.android.ugc.aweme.listen.player;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class AudioPlayMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioPlayMode[] $VALUES;
    public static final AudioPlayMode PLAY_IN_ORDER;
    public static final AudioPlayMode PLAY_IN_REVERSE;
    public static final AudioPlayMode REPEAT;
    public final String desc;
    public final int iconRes;
    public final String id;
    public final String title;

    public static EnumEntries<AudioPlayMode> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public static AudioPlayMode[] values() {
        return (AudioPlayMode[]) $VALUES.clone();
    }

    static {
        AudioPlayMode audioPlayMode = new AudioPlayMode("REPEAT", 0, "循环播放", "循环", R.drawable.__res_0x7f082ddb, "repeat");
        REPEAT = audioPlayMode;
        AudioPlayMode audioPlayMode2 = new AudioPlayMode("PLAY_IN_REVERSE", 1, "倒序播放", "倒序", R.drawable.__res_0x7f082ce3, "reverse");
        PLAY_IN_REVERSE = audioPlayMode2;
        AudioPlayMode audioPlayMode3 = new AudioPlayMode("PLAY_IN_ORDER", 2, "顺序播放", "顺序", R.drawable.__res_0x7f082cdb, "order");
        PLAY_IN_ORDER = audioPlayMode3;
        AudioPlayMode[] audioPlayModeArr = {audioPlayMode, audioPlayMode2, audioPlayMode3};
        $VALUES = audioPlayModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioPlayModeArr);
    }

    public static AudioPlayMode valueOf(String str) {
        return (AudioPlayMode) Enum.valueOf(AudioPlayMode.class, str);
    }

    public AudioPlayMode(String str, int i, String str2, String str3, int i2, String str4) {
        this.desc = str2;
        this.title = str3;
        this.iconRes = i2;
        this.id = str4;
    }
}
