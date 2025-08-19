package com.ss.android.ugc.aweme.im.abtest;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_group_ai_at_bubble_block_list")
/* loaded from: classes.dex */
public final class IMGroupAIMsgQuickAtBlockSetting {

    @Group(isDefault = true, value = "默认空")
    public static final int[] LIZ = new int[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMGroupAIMsgQuickAtBlockSetting$blockList$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMGroupAIMsgQuickAtBlockSetting$blockList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            int[] iArr;
            try {
                iArr = (int[]) SettingsManager.getInstance().getValueSafely("im_group_ai_at_bubble_block_list", int[].class, IMGroupAIMsgQuickAtBlockSetting.LIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMGroupAIMsgQuickAtBlockSetting$blockList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                iArr = null;
            }
            if (iArr == null) {
                return IMGroupAIMsgQuickAtBlockSetting.LIZ;
            }
            return iArr;
        }
    });
}
