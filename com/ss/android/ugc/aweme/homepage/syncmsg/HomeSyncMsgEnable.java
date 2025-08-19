package com.ss.android.ugc.aweme.homepage.syncmsg;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("hp_message_enable")
/* loaded from: classes.dex */
public final class HomeSyncMsgEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HomeSyncMsgEnable$mEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgEnable$mEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("hp_message_enable", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.syn1.HomeSyncMsgEnable$mEnable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = HomeSyncMsgEnable.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
