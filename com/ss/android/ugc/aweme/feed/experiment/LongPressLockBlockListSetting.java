package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("long_press_lock_block_list")
/* loaded from: classes.dex */
public final class LongPressLockBlockListSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final int[] LIZ = new int[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LongPressLockBlockListSetting$list$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.feed.experiment.LongPressLockBlockListSetting$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                int[] iArr = LongPressLockBlockListSetting.LIZ;
                int[] iArr2 = (int[]) settingsManager.getValueSafely("long_press_lock_block_list", int[].class, iArr);
                if (iArr2 == null) {
                    int[] iArr3 = LongPressLockBlockListSetting.LIZ;
                    return iArr;
                }
                return iArr2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ex.LongPressLockBlockListSetting$list$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                int[] iArr4 = LongPressLockBlockListSetting.LIZ;
                return LongPressLockBlockListSetting.LIZ;
            }
        }
    });
}
