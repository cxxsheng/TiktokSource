package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_disable_send_medical_top_card_message")
/* loaded from: classes.dex */
public final class ImServiceMedicalChatIdentityCardSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImServiceMedicalChatIdentityCardSetting$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ImServiceMedicalChatIdentityCardSetting$value$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v3, types: [int] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i;
            boolean intValue = 0;
            try {
                intValue = SettingsManager.getInstance().getIntValue("im_disable_send_medical_top_card_message", 0);
                i = intValue;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.ImServiceMedicalChatIdentityCardSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, intValue, intValue, 14);
                Lazy lazy = ImServiceMedicalChatIdentityCardSetting.LIZ;
                i = intValue;
            }
            return Integer.valueOf(i);
        }
    });
}
