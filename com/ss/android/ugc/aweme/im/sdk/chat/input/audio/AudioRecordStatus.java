package com.ss.android.ugc.aweme.im.sdk.chat.input.audio;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class AudioRecordStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioRecordStatus[] $VALUES;
    public static final AudioRecordStatus DEFAULT;
    public static final AudioRecordStatus RECORD_ASR;
    public static final AudioRecordStatus RECORD_CANCEL;
    public static final AudioRecordStatus RECORD_COMPLETE;
    public static final AudioRecordStatus RECORD_INIT_ERROR;
    public static final AudioRecordStatus RECORD_START;
    public static final AudioRecordStatus RRCORD_ERROR;

    public static EnumEntries<AudioRecordStatus> getEntries() {
        return $ENTRIES;
    }

    public static AudioRecordStatus[] values() {
        return (AudioRecordStatus[]) $VALUES.clone();
    }

    static {
        AudioRecordStatus audioRecordStatus = new AudioRecordStatus("DEFAULT", 0);
        DEFAULT = audioRecordStatus;
        AudioRecordStatus audioRecordStatus2 = new AudioRecordStatus("RECORD_START", 1);
        RECORD_START = audioRecordStatus2;
        AudioRecordStatus audioRecordStatus3 = new AudioRecordStatus("RECORD_CANCEL", 2);
        RECORD_CANCEL = audioRecordStatus3;
        AudioRecordStatus audioRecordStatus4 = new AudioRecordStatus("RRCORD_ERROR", 3);
        RRCORD_ERROR = audioRecordStatus4;
        AudioRecordStatus audioRecordStatus5 = new AudioRecordStatus("RECORD_COMPLETE", 4);
        RECORD_COMPLETE = audioRecordStatus5;
        AudioRecordStatus audioRecordStatus6 = new AudioRecordStatus("RECORD_INIT_ERROR", 5);
        RECORD_INIT_ERROR = audioRecordStatus6;
        AudioRecordStatus audioRecordStatus7 = new AudioRecordStatus("RECORD_ASR", 6);
        RECORD_ASR = audioRecordStatus7;
        AudioRecordStatus[] audioRecordStatusArr = {audioRecordStatus, audioRecordStatus2, audioRecordStatus3, audioRecordStatus4, audioRecordStatus5, audioRecordStatus6, audioRecordStatus7};
        $VALUES = audioRecordStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioRecordStatusArr);
    }

    public static AudioRecordStatus valueOf(String str) {
        return (AudioRecordStatus) Enum.valueOf(AudioRecordStatus.class, str);
    }

    public AudioRecordStatus(String str, int i) {
    }
}
