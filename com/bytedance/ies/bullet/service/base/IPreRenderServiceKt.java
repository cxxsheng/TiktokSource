package com.bytedance.ies.bullet.service.base;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes15.dex */
public final class IPreRenderServiceKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CacheType.values().length];
            try {
                iArr[CacheType.REUSE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.IPreRenderServiceKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CacheType.PRE_RENDER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.bul.se.ba.IPreRenderServiceKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String provideSuffix(CacheType cacheType) {
        if (cacheType == null) {
            return "";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[cacheType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "(PreRender)";
        }
        return "(ReUse)";
    }
}
