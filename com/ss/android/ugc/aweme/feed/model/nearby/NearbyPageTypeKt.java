package com.ss.android.ugc.aweme.feed.model.nearby;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes2.dex */
public final class NearbyPageTypeKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NearbyPageType.values().length];
            try {
                iArr[NearbyPageType.TAB_GROUP_BUY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.nea.NearbyPageTypeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[NearbyPageType.PAGE_GROUP_BUY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.mo.nea.NearbyPageTypeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
