package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_fast_publish_msg_type_black_list_config")
/* loaded from: classes.dex */
public final class ImFastPublishBlackListSetting {

    @Group(isDefault = true, value = "默认无")
    public static final int[] LIZ = new int[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImFastPublishBlackListSetting$value$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImFastPublishBlackListSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            try {
                Object valueSafely = SettingsManager.getInstance().getValueSafely("im_fast_publish_msg_type_black_list_config", int[].class, ImFastPublishBlackListSetting.LIZ);
                if (valueSafely instanceof int[]) {
                    return (int[]) valueSafely;
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ImFastPublishBlackListSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                int[] iArr = ImFastPublishBlackListSetting.LIZ;
                return ImFastPublishBlackListSetting.LIZ;
            }
        }
    });
}
