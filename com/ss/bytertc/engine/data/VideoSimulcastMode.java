package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes42.dex */
public enum VideoSimulcastMode {
    VIDEO_SIMULCAST_MODE_ONLY_ONE(0),
    VIDEO_SIMULCAST_MODE_ON_DEMAND(1),
    VIDEO_SIMULCAST_MODE_ALWAYS_SIMULCAST(2);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$VideoSimulcastMode[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "valid";
                }
                return "kVideoSimulcastModeAlwaysSimulcast";
            }
            return "kVideoSimulcastModeOnDemand";
        }
        return "kVideoSimulcastModeOnlyOne";
    }

    /* renamed from: com.ss.bytertc.engine.data.VideoSimulcastMode$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$VideoSimulcastMode;

        static {
            int[] iArr = new int[VideoSimulcastMode.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$VideoSimulcastMode = iArr;
            try {
                iArr[VideoSimulcastMode.VIDEO_SIMULCAST_MODE_ONLY_ONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.VideoSimulcastMode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$VideoSimulcastMode[VideoSimulcastMode.VIDEO_SIMULCAST_MODE_ON_DEMAND.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.VideoSimulcastMode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$VideoSimulcastMode[VideoSimulcastMode.VIDEO_SIMULCAST_MODE_ALWAYS_SIMULCAST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.VideoSimulcastMode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static VideoSimulcastMode fromId(int i) {
        for (VideoSimulcastMode videoSimulcastMode : values()) {
            if (videoSimulcastMode.value() == i) {
                return videoSimulcastMode;
            }
        }
        return null;
    }

    VideoSimulcastMode(int i) {
        this.value = i;
    }
}
