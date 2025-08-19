package com.ss.android.ugc.aweme.longervideo.landscape.common;

import X.C23688099v;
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
    public static final C23688099v Companion;
    public static final PlaybackMode REPEAT_CURRENT;
    public static final Lazy<Map<Integer, PlaybackMode>> idToMode$delegate;
    public static final Lazy<Map<Integer, PlaybackMode>> indexToMode$delegate;
    public final int id;
    public final int index;
    public final String mob;
    public final int titleResId;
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

    public final int getToastResId() {
        return this.toastResId;
    }

    public static PlaybackMode[] values() {
        return (PlaybackMode[]) $VALUES.clone();
    }

    static {
        PlaybackMode playbackMode = new PlaybackMode(0, 0, R.id.p70, R.string.__res_0x7f11557e, "AUTO_NEXT", R.string.__res_0x7f11557d, "auto_play");
        AUTO_NEXT = playbackMode;
        PlaybackMode playbackMode2 = new PlaybackMode(1, 1, R.id.p72, R.string.__res_0x7f115583, "REPEAT_CURRENT", R.string.__res_0x7f115582, "loop");
        REPEAT_CURRENT = playbackMode2;
        PlaybackMode playbackMode3 = new PlaybackMode(2, 2, R.id.p71, R.string.__res_0x7f115580, "COMPLETE_PAUSE", R.string.__res_0x7f11557f, "pause_after_play");
        COMPLETE_PAUSE = playbackMode3;
        PlaybackMode[] playbackModeArr = {playbackMode, playbackMode2, playbackMode3};
        $VALUES = playbackModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playbackModeArr);
        Companion = new C23688099v();
        indexToMode$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(661));
        idToMode$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(660));
    }

    public static PlaybackMode valueOf(String str) {
        return (PlaybackMode) Enum.valueOf(PlaybackMode.class, str);
    }

    public PlaybackMode(int i, int i2, int i3, int i4, String str, int i5, String str2) {
        this.index = i2;
        this.mob = str2;
        this.id = i3;
        this.toastResId = i4;
        this.titleResId = i5;
    }
}
