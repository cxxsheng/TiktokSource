package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes48.dex */
public enum AlphaLayout {
    TOP(0),
    BOTTOM(1),
    LEFT(2),
    RIGHT(3);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$AlphaLayout[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "";
                    }
                    return "RIGHT";
                }
                return "LEFT";
            }
            return "BOTTOM";
        }
        return "TOP";
    }

    /* renamed from: com.ss.bytertc.engine.data.AlphaLayout$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$AlphaLayout;

        static {
            int[] iArr = new int[AlphaLayout.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$AlphaLayout = iArr;
            try {
                iArr[AlphaLayout.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.AlphaLayout$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$AlphaLayout[AlphaLayout.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.AlphaLayout$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$AlphaLayout[AlphaLayout.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.AlphaLayout$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$AlphaLayout[AlphaLayout.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.AlphaLayout$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static AlphaLayout fromId(int i) {
        for (AlphaLayout alphaLayout : values()) {
            if (alphaLayout.value() == i) {
                return alphaLayout;
            }
        }
        return null;
    }

    AlphaLayout(int i) {
        this.value = i;
    }
}
