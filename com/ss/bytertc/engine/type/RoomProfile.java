package com.ss.bytertc.engine.type;

/* loaded from: classes8.dex */
public enum RoomProfile {
    COMMUNICATION(0),
    GAME(2),
    CLOUD_GAME(3),
    LOW_LATENCY(4),
    CHAT_ROOM(6),
    INTERACTIVE_PODCAST(10),
    CHORUS(12),
    GAME_STREAMING(14),
    MEETING(16),
    MEETING_ROOM(17),
    CLASSROOM(18),
    CALL(19),
    LIVE(20);

    public final int value;

    public int value() {
        return this.value;
    }

    public static RoomProfile fromId(int i) {
        for (RoomProfile roomProfile : values()) {
            if (roomProfile.value() == i) {
                return roomProfile;
            }
        }
        return COMMUNICATION;
    }

    RoomProfile(int i) {
        this.value = i;
    }
}
