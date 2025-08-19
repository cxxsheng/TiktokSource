package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes13.dex */
public enum AVSyncEvent {
    INVALID_UID_REPEATED(0);

    public int value;

    public int value() {
        return this.value;
    }

    /* renamed from: com.ss.bytertc.engine.data.AVSyncEvent$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$AVSyncEvent;

        static {
            int[] iArr = new int[AVSyncEvent.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$AVSyncEvent = iArr;
            try {
                iArr[AVSyncEvent.INVALID_UID_REPEATED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.AVSyncEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        if (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$AVSyncEvent[ordinal()] != 1) {
            return "";
        }
        return "kAVSyncEventInvalidUidRepeated";
    }

    public static AVSyncEvent fromId(int i) {
        for (AVSyncEvent aVSyncEvent : values()) {
            if (aVSyncEvent.value() == i) {
                return aVSyncEvent;
            }
        }
        return null;
    }

    AVSyncEvent(int i) {
        this.value = i;
    }
}
