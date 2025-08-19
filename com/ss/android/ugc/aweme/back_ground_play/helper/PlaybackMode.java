package com.ss.android.ugc.aweme.back_ground_play.helper;

import X.C23682099p;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PlaybackMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaybackMode[] $VALUES;
    public static final PlaybackMode AUTO_NEXT;
    public static final PlaybackMode COMPLETE_PAUSE;
    public static final C23682099p Companion;
    public static final PlaybackMode REPEAT_CURRENT;
    public static final Lazy<Map<Integer, PlaybackMode>> idToMode$delegate;
    public static final Lazy<Map<Integer, PlaybackMode>> indexToMode$delegate;
    public final int id;
    public final int index;
    public final String mob;
    public final int titleResId;
    public final int titleResIdForLarge;
    public final int toastResId;

    public static EnumEntries<PlaybackMode> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getMob() {
        return this.mob;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    public final int getTitleResIdForLarge() {
        return this.titleResIdForLarge;
    }

    public final int getToastResId() {
        return this.toastResId;
    }

    public static PlaybackMode[] values() {
        return (PlaybackMode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.099p] */
    static {
        PlaybackMode playbackMode = new PlaybackMode(0, 0, R.id.bya, R.string.__res_0x7f110d35, R.string.__res_0x7f110d36, "AUTO_NEXT", "continue", R.string.__res_0x7f110d37);
        AUTO_NEXT = playbackMode;
        PlaybackMode playbackMode2 = new PlaybackMode(1, 1, R.id.byc, R.string.__res_0x7f110d3a, R.string.__res_0x7f110d3b, "REPEAT_CURRENT", "replay", R.string.__res_0x7f110d3c);
        REPEAT_CURRENT = playbackMode2;
        PlaybackMode playbackMode3 = new PlaybackMode(2, 2, R.id.byb, R.string.__res_0x7f110d38, R.string.__res_0x7f110d38, "COMPLETE_PAUSE", "pause", R.string.__res_0x7f110d39);
        COMPLETE_PAUSE = playbackMode3;
        PlaybackMode[] playbackModeArr = {playbackMode, playbackMode2, playbackMode3};
        $VALUES = playbackModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playbackModeArr);
        Companion = new Object() { // from class: X.099p
        };
        indexToMode$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(180));
        idToMode$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(179));
    }

    public static PlaybackMode valueOf(String str) {
        return (PlaybackMode) Enum.valueOf(PlaybackMode.class, str);
    }

    public PlaybackMode(int i, int i2, int i3, int i4, int i5, String str, String str2, int i6) {
        this.index = i2;
        this.mob = str2;
        this.id = i3;
        this.titleResId = i4;
        this.titleResIdForLarge = i5;
        this.toastResId = i6;
    }
}
