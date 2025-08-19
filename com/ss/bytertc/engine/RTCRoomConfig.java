package com.ss.bytertc.engine;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.type.RoomProfile;

/* loaded from: classes8.dex */
public class RTCRoomConfig {
    public boolean isAutoSubscribeAudio;
    public boolean isAutoSubscribeVideo;
    public boolean isPublishAudio;
    public boolean isPublishVideo;
    public RoomProfile profile;

    public boolean isAutoSubscribeAudio() {
        return this.isAutoSubscribeAudio;
    }

    public boolean isAutoSubscribeVideo() {
        return this.isAutoSubscribeVideo;
    }

    public boolean isPublishAudio() {
        return this.isPublishAudio;
    }

    public boolean isPublishVideo() {
        return this.isPublishVideo;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCRoomConfig{profile=");
        sb.append(this.profile);
        sb.append(", isPublishAudio=");
        sb.append(this.isPublishAudio);
        sb.append(", isPublishVideo=");
        sb.append(this.isPublishVideo);
        sb.append(", isAutoSubscribeAudio=");
        sb.append(this.isAutoSubscribeAudio);
        sb.append(", isAutoSubscribeVideo=");
        sb.append(this.isAutoSubscribeVideo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public int getProfile() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$type$RoomProfile[this.profile.ordinal()]) {
            case 2:
                return 3;
            case 3:
                return 2;
            case 4:
                return 4;
            case 5:
                return 6;
            case 6:
                return 10;
            case 7:
                return 12;
            case 8:
                return 14;
            case 9:
                return 16;
            case 10:
                return 17;
            case 11:
                return 18;
            case 12:
                return 19;
            case 13:
                return 20;
            default:
                return 0;
        }
    }

    /* renamed from: com.ss.bytertc.engine.RTCRoomConfig$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$type$RoomProfile;

        static {
            int[] iArr = new int[RoomProfile.values().length];
            $SwitchMap$com$ss$bytertc$engine$type$RoomProfile = iArr;
            try {
                iArr[RoomProfile.COMMUNICATION.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.CLOUD_GAME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.GAME.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.LOW_LATENCY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.CHAT_ROOM.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.INTERACTIVE_PODCAST.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.CHORUS.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.GAME_STREAMING.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.MEETING.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.MEETING_ROOM.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.CLASSROOM.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
                CatcherTrace.reportThrowable(e11, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.CALL.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
                CatcherTrace.reportThrowable(e12, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$RoomProfile[RoomProfile.LIVE.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
                CatcherTrace.reportThrowable(e13, "c.s.byt.eng.RTCRoomConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public RTCRoomConfig(RoomProfile roomProfile, boolean z, boolean z2, boolean z3, boolean z4) {
        this.profile = roomProfile;
        this.isPublishAudio = z;
        this.isPublishVideo = z2;
        this.isAutoSubscribeAudio = z3;
        this.isAutoSubscribeVideo = z4;
    }
}
