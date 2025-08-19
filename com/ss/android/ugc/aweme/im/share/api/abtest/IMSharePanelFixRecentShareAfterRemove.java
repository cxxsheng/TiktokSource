package com.ss.android.ugc.aweme.im.share.api.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_share_panel_fix_recent_share_after_remove")
/* loaded from: classes.dex */
public final class IMSharePanelFixRecentShareAfterRemove {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMSharePanelFixRecentShareAfterRemove$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelFixRecentShareAfterRemove$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_share_panel_fix_recent_share_after_remove", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sha.api.ab.IMSharePanelFixRecentShareAfterRemove$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = IMSharePanelFixRecentShareAfterRemove.LIZ;
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
