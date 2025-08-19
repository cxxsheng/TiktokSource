package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_audio_play_disable_idle")
/* loaded from: classes.dex */
public final class IMAudioPlayScreenOnSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMAudioPlayScreenOnSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.IMAudioPlayScreenOnSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                boolean booleanValue = SettingsManager.getInstance().getBooleanValue("im_audio_play_disable_idle", true);
                Lazy lazy = IMAudioPlayScreenOnSetting.LIZ;
                if (booleanValue) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMAudioPlayScreenOnSetting$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
            return Boolean.valueOf(z);
        }
    });
}
