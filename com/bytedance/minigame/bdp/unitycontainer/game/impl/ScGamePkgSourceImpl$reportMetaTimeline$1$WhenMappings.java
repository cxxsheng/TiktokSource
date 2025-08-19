package com.bytedance.minigame.bdp.unitycontainer.game.impl;

import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes4.dex */
public /* synthetic */ class ScGamePkgSourceImpl$reportMetaTimeline$1$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[RequestType.values().length];
        try {
            iArr[RequestType.normal.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.gam.im.ScGamePkgSourceImpl$reportMetaTimeline$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestType.async.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.bd.uni8.gam.im.ScGamePkgSourceImpl$reportMetaTimeline$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
