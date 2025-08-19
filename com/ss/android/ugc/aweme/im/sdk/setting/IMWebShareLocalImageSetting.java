package com.ss.android.ugc.aweme.im.sdk.setting;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_enable_custom_card_cover")
/* loaded from: classes.dex */
public final class IMWebShareLocalImageSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMWebShareLocalImageSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.setting.IMWebShareLocalImageSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Boolean boolValueOf;
            boolean zBooleanValue = true;
            try {
                boolValueOf = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_enable_custom_card_cover", true));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.set.IMWebShareLocalImageSetting$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                Lazy lazy = IMWebShareLocalImageSetting.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
