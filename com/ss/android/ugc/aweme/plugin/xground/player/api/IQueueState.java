package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes35.dex */
public enum IQueueState {
    DEFULT_ERROR,
    ERROR,
    INQUEUE,
    DEQUEUE,
    RANKING,
    READY,
    EXPIRE;

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.LIZ[ordinal()]) {
            case 1:
                return "ERROR";
            case 2:
                return "INQUEUE";
            case 3:
                return "DEQUEUE";
            case 4:
                return "RANKING";
            case 5:
                return "READY";
            case 6:
                return "EXPIRE";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueState$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[IQueueState.values().length];
            LIZ = iArr;
            try {
                iArr[IQueueState.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.pl.api.IQueueState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[IQueueState.INQUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.xg.pl.api.IQueueState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[IQueueState.DEQUEUE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.plu.xg.pl.api.IQueueState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[IQueueState.RANKING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.plu.xg.pl.api.IQueueState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[IQueueState.READY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.plu.xg.pl.api.IQueueState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[IQueueState.EXPIRE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.plu.xg.pl.api.IQueueState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }
}
