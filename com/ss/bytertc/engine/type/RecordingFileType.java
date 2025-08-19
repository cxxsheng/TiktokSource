package com.ss.bytertc.engine.type;

/* loaded from: classes30.dex */
public enum RecordingFileType {
    AAC(0),
    MP4(1);

    public int value;

    public int value() {
        return this.value;
    }

    public static RecordingFileType fromId(int i) {
        for (RecordingFileType recordingFileType : values()) {
            if (recordingFileType.value() == i) {
                return recordingFileType;
            }
        }
        return AAC;
    }

    RecordingFileType(int i) {
        this.value = i;
    }
}
