package com.ss.byteaudiokit.type.stream;

/* loaded from: classes8.dex */
public enum BAudioKitVoiceReverbType {
    ORIGINAL(0),
    ECHO(1),
    CONCERT(2),
    ETHEREAL(3),
    KTV(4),
    STUDIO(5),
    VIRTUAL_STEREO(6),
    SPACIOUS(7),
    TYPE_3D(8),
    POP(9),
    DISCO(10),
    OLD_RECORD(11),
    HARMONY(12),
    ROCK(13),
    BLUES(14),
    JAZZ(15),
    ELECTRONIC(16),
    VINYL(17),
    CHAMBER(18);

    public final int value;

    public int value() {
        return this.value;
    }

    BAudioKitVoiceReverbType(int i) {
        this.value = i;
    }
}
