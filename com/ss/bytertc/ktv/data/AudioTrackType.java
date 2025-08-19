package com.ss.bytertc.ktv.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes30.dex */
public enum AudioTrackType {
    ORIGINAL(1),
    ACCOMPANY(2);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$ktv$data$AudioTrackType[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "AUDIO_TRACK_TYPE_ORIGINAL";
        }
        return "AUDIO_TRACK_TYPE_ACCOMPANY";
    }

    /* renamed from: com.ss.bytertc.ktv.data.AudioTrackType$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$ktv$data$AudioTrackType;

        static {
            int[] iArr = new int[AudioTrackType.values().length];
            $SwitchMap$com$ss$bytertc$ktv$data$AudioTrackType = iArr;
            try {
                iArr[AudioTrackType.ACCOMPANY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.kt.dat.AudioTrackType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$AudioTrackType[AudioTrackType.ORIGINAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.kt.dat.AudioTrackType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static AudioTrackType fromId(int i) {
        for (AudioTrackType audioTrackType : values()) {
            if (audioTrackType.value() == i) {
                return audioTrackType;
            }
        }
        return null;
    }

    AudioTrackType(int i) {
        this.value = i;
    }
}
