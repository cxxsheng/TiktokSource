package com.ss.android.ugc.aweme.im.abtest;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_once_pic_video_flash_setting")
/* loaded from: classes.dex */
public final class IMfixOncePicTextMsgFlashSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMfixOncePicTextMsgFlashSetting$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMfixOncePicTextMsgFlashSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Boolean boolValueOf;
            boolean zBooleanValue = true;
            try {
                boolValueOf = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_textmsg_specialtext_ui_fix", true));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMfixOncePicTextMsgFlashSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
