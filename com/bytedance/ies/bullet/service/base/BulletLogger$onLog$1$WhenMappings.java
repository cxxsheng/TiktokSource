package com.bytedance.ies.bullet.service.base;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes26.dex */
public /* synthetic */ class BulletLogger$onLog$1$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[LogLevel.values().length];
        try {
            iArr[LogLevel.D.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.BulletLogger$onLog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LogLevel.E.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.se.ba.BulletLogger$onLog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LogLevel.W.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.bul.se.ba.BulletLogger$onLog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
