package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes8.dex */
public enum PublishState {
    PUBLISHED(0),
    UNPUBLISHED(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$PublishState[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "kPublishStateUnpublished";
        }
        return "kPublishStatePublished";
    }

    /* renamed from: com.ss.bytertc.engine.data.PublishState$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$PublishState;

        static {
            int[] iArr = new int[PublishState.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$PublishState = iArr;
            try {
                iArr[PublishState.PUBLISHED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.PublishState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PublishState[PublishState.UNPUBLISHED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.PublishState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static PublishState fromId(int i) {
        for (PublishState publishState : values()) {
            if (publishState.value() == i) {
                return publishState;
            }
        }
        return null;
    }

    PublishState(int i) {
        this.value = i;
    }
}
