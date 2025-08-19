package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class UpdateLyricsMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateLyricsMethod[] $VALUES;
    public static final UpdateLyricsMethod INIT;
    public static final UpdateLyricsMethod PLAYER;
    public static final UpdateLyricsMethod SEEKING;
    public static final UpdateLyricsMethod SEEK_COMPLETE;
    public final String value;

    public static EnumEntries<UpdateLyricsMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static UpdateLyricsMethod[] values() {
        return (UpdateLyricsMethod[]) $VALUES.clone();
    }

    static {
        UpdateLyricsMethod updateLyricsMethod = new UpdateLyricsMethod("INIT", 0, "init");
        INIT = updateLyricsMethod;
        UpdateLyricsMethod updateLyricsMethod2 = new UpdateLyricsMethod("PLAYER", 1, "player");
        PLAYER = updateLyricsMethod2;
        UpdateLyricsMethod updateLyricsMethod3 = new UpdateLyricsMethod("SEEK_COMPLETE", 2, "seek_complete");
        SEEK_COMPLETE = updateLyricsMethod3;
        UpdateLyricsMethod updateLyricsMethod4 = new UpdateLyricsMethod("SEEKING", 3, "seeking");
        SEEKING = updateLyricsMethod4;
        UpdateLyricsMethod[] updateLyricsMethodArr = {updateLyricsMethod, updateLyricsMethod2, updateLyricsMethod3, updateLyricsMethod4};
        $VALUES = updateLyricsMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateLyricsMethodArr);
    }

    public static UpdateLyricsMethod valueOf(String str) {
        return (UpdateLyricsMethod) Enum.valueOf(UpdateLyricsMethod.class, str);
    }

    public UpdateLyricsMethod(String str, int i, String str2) {
        this.value = str2;
    }
}
