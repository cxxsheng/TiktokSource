package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("share_web_vh_fix_settings")
/* loaded from: classes.dex */
public final class ShareWebViewHolderBgBugFixSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ShareWebViewHolderBgBugFixSetting$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.ShareWebViewHolderBgBugFixSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("im_new_message_fragment_preload", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ShareWebViewHolderBgBugFixSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = ShareWebViewHolderBgBugFixSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
