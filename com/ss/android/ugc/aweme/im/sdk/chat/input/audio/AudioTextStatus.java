package com.ss.android.ugc.aweme.im.sdk.chat.input.audio;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class AudioTextStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioTextStatus[] $VALUES;
    public static final AudioTextStatus DEFAULT;
    public static final AudioTextStatus TEXT_COMPLETE;
    public static final AudioTextStatus TEXT_ERROR;
    public static final AudioTextStatus TEXT_ERROR_TOAST;
    public static final AudioTextStatus TEXT_START;

    public static EnumEntries<AudioTextStatus> getEntries() {
        return $ENTRIES;
    }

    public static AudioTextStatus[] values() {
        return (AudioTextStatus[]) $VALUES.clone();
    }

    static {
        AudioTextStatus audioTextStatus = new AudioTextStatus("DEFAULT", 0);
        DEFAULT = audioTextStatus;
        AudioTextStatus audioTextStatus2 = new AudioTextStatus("TEXT_START", 1);
        TEXT_START = audioTextStatus2;
        AudioTextStatus audioTextStatus3 = new AudioTextStatus("TEXT_COMPLETE", 2);
        TEXT_COMPLETE = audioTextStatus3;
        AudioTextStatus audioTextStatus4 = new AudioTextStatus("TEXT_ERROR", 3);
        TEXT_ERROR = audioTextStatus4;
        AudioTextStatus audioTextStatus5 = new AudioTextStatus("TEXT_ERROR_TOAST", 4);
        TEXT_ERROR_TOAST = audioTextStatus5;
        AudioTextStatus[] audioTextStatusArr = {audioTextStatus, audioTextStatus2, audioTextStatus3, audioTextStatus4, audioTextStatus5};
        $VALUES = audioTextStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioTextStatusArr);
    }

    public static AudioTextStatus valueOf(String str) {
        return (AudioTextStatus) Enum.valueOf(AudioTextStatus.class, str);
    }

    public AudioTextStatus(String str, int i) {
    }
}
