package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_mix_photo_get_session_info")
/* loaded from: classes.dex */
public final class ShootTogetherGetSessionInfoSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ShootTogetherGetSessionInfoSetting$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.setting.ShootTogetherGetSessionInfoSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("im_mix_photo_get_session_info", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.set.ShootTogetherGetSessionInfoSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                Lazy lazy = ShootTogetherGetSessionInfoSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
