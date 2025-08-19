package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes42.dex */
public enum SimulcastStreamType {
    SIMULCAST_STREAM_TYPE_WEAK(0),
    SIMULCAST_STREAM_TYPE_LOW(1),
    SIMULCAST_STREAM_TYPE_MID(2),
    SIMULCAST_STREAM_TYPE_HIGH(3);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$SimulcastStreamType[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "valid";
                    }
                    return "kSimulcastStreamTypeHigh";
                }
                return "kSimulcastStreamTypeMid";
            }
            return "kSimulcastStreamTypeLow";
        }
        return "kSimulcastStreamTypeWeak";
    }

    /* renamed from: com.ss.bytertc.engine.data.SimulcastStreamType$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$SimulcastStreamType;

        static {
            int[] iArr = new int[SimulcastStreamType.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$SimulcastStreamType = iArr;
            try {
                iArr[SimulcastStreamType.SIMULCAST_STREAM_TYPE_WEAK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.SimulcastStreamType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SimulcastStreamType[SimulcastStreamType.SIMULCAST_STREAM_TYPE_LOW.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.SimulcastStreamType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SimulcastStreamType[SimulcastStreamType.SIMULCAST_STREAM_TYPE_MID.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.SimulcastStreamType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SimulcastStreamType[SimulcastStreamType.SIMULCAST_STREAM_TYPE_HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.SimulcastStreamType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static SimulcastStreamType fromId(int i) {
        for (SimulcastStreamType simulcastStreamType : values()) {
            if (simulcastStreamType.value() == i) {
                return simulcastStreamType;
            }
        }
        return null;
    }

    SimulcastStreamType(int i) {
        this.value = i;
    }
}
