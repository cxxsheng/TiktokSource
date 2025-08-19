package com.ss.android.ugc.aweme.im.service.model.audio;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class AudioPlayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioPlayStatus[] $VALUES;
    public static final AudioPlayStatus DEFAULT;
    public static final AudioPlayStatus DOWN_COMPLETE;
    public static final AudioPlayStatus DOWN_ERROR;
    public static final AudioPlayStatus DOWN_PROGRESS;
    public static final AudioPlayStatus DOWN_START;
    public static final AudioPlayStatus PLAY_ON_COMPLETE;
    public static final AudioPlayStatus PLAY_ON_ERROR;
    public static final AudioPlayStatus PLAY_PAUSE;
    public static final AudioPlayStatus PLAY_PREPARE_START;
    public static final AudioPlayStatus PLAY_PREPARE_SUCCESS;
    public static final AudioPlayStatus PLAY_PROGRESS;
    public static final AudioPlayStatus PLAY_START;
    public static final AudioPlayStatus PLAY_STOP;

    public static EnumEntries<AudioPlayStatus> getEntries() {
        return $ENTRIES;
    }

    public static AudioPlayStatus[] values() {
        return (AudioPlayStatus[]) $VALUES.clone();
    }

    static {
        AudioPlayStatus audioPlayStatus = new AudioPlayStatus("DEFAULT", 0);
        DEFAULT = audioPlayStatus;
        AudioPlayStatus audioPlayStatus2 = new AudioPlayStatus("DOWN_START", 1);
        DOWN_START = audioPlayStatus2;
        AudioPlayStatus audioPlayStatus3 = new AudioPlayStatus("DOWN_PROGRESS", 2);
        DOWN_PROGRESS = audioPlayStatus3;
        AudioPlayStatus audioPlayStatus4 = new AudioPlayStatus("DOWN_COMPLETE", 3);
        DOWN_COMPLETE = audioPlayStatus4;
        AudioPlayStatus audioPlayStatus5 = new AudioPlayStatus("DOWN_ERROR", 4);
        DOWN_ERROR = audioPlayStatus5;
        AudioPlayStatus audioPlayStatus6 = new AudioPlayStatus("PLAY_PREPARE_START", 5);
        PLAY_PREPARE_START = audioPlayStatus6;
        AudioPlayStatus audioPlayStatus7 = new AudioPlayStatus("PLAY_PREPARE_SUCCESS", 6);
        PLAY_PREPARE_SUCCESS = audioPlayStatus7;
        AudioPlayStatus audioPlayStatus8 = new AudioPlayStatus("PLAY_START", 7);
        PLAY_START = audioPlayStatus8;
        AudioPlayStatus audioPlayStatus9 = new AudioPlayStatus("PLAY_PROGRESS", 8);
        PLAY_PROGRESS = audioPlayStatus9;
        AudioPlayStatus audioPlayStatus10 = new AudioPlayStatus("PLAY_PAUSE", 9);
        PLAY_PAUSE = audioPlayStatus10;
        AudioPlayStatus audioPlayStatus11 = new AudioPlayStatus("PLAY_STOP", 10);
        PLAY_STOP = audioPlayStatus11;
        AudioPlayStatus audioPlayStatus12 = new AudioPlayStatus("PLAY_ON_COMPLETE", 11);
        PLAY_ON_COMPLETE = audioPlayStatus12;
        AudioPlayStatus audioPlayStatus13 = new AudioPlayStatus("PLAY_ON_ERROR", 12);
        PLAY_ON_ERROR = audioPlayStatus13;
        AudioPlayStatus[] audioPlayStatusArr = {audioPlayStatus, audioPlayStatus2, audioPlayStatus3, audioPlayStatus4, audioPlayStatus5, audioPlayStatus6, audioPlayStatus7, audioPlayStatus8, audioPlayStatus9, audioPlayStatus10, audioPlayStatus11, audioPlayStatus12, audioPlayStatus13};
        $VALUES = audioPlayStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioPlayStatusArr);
    }

    public static AudioPlayStatus valueOf(String str) {
        return (AudioPlayStatus) Enum.valueOf(AudioPlayStatus.class, str);
    }

    public AudioPlayStatus(String str, int i) {
    }
}
