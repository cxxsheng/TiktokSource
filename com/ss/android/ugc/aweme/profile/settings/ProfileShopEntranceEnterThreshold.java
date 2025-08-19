package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("enter_upstair_shop_offset")
/* loaded from: classes.dex */
public final class ProfileShopEntranceEnterThreshold {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileShopEntranceEnterThreshold$threshold$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.profile.settings.ProfileShopEntranceEnterThreshold$threshold$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 20;
            try {
                intValue = SettingsManager.getInstance().getIntValue("enter_upstair_shop_offset", 20);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.ProfileShopEntranceEnterThreshold$threshold$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });
}
