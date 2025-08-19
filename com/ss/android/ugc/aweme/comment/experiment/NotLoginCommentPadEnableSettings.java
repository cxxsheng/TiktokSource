package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("afd_unlogin_comment_pad_enable")
/* loaded from: classes.dex */
public final class NotLoginCommentPadEnableSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NotLoginCommentPadEnableSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentPadEnableSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("afd_unlogin_comment_pad_enable", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ex.NotLoginCommentPadEnableSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = NotLoginCommentPadEnableSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
