package com.ss.android.ugc.aweme.commercialize.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("live_game_edit_anchor_enable")
/* loaded from: classes.dex */
public final class PublishSupportEditGamePromoteAnchorSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PublishSupportEditGamePromoteAnchorSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.settings.PublishSupportEditGamePromoteAnchorSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("live_game_edit_anchor_enable", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set1.PublishSupportEditGamePromoteAnchorSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = PublishSupportEditGamePromoteAnchorSettings.LIZ;
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
