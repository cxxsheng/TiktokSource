package com.tt.miniapp.page;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.lynx.VerticalPosition;

/* loaded from: classes4.dex */
public /* synthetic */ class AppbrandViewWindowRoot$addBulletContainers$addAction$1$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[VerticalPosition.values().length];
        try {
            iArr[VerticalPosition.TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandViewWindowRoot$addBulletContainers$addAction$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalPosition.BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.pag.AppbrandViewWindowRoot$addBulletContainers$addAction$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalPosition.TOP_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.tt.m.pag.AppbrandViewWindowRoot$addBulletContainers$addAction$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
