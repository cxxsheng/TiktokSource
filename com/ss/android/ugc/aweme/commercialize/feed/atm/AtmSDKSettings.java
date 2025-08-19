package com.ss.android.ugc.aweme.commercialize.feed.atm;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("atm_sdk_settings")
/* loaded from: classes.dex */
public final class AtmSDKSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AtmSDKSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            Object obj = null;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Lazy lazy = AtmSDKSettings.LIZ;
                objCreateFailure = String.valueOf(settingsManager.getValueSafely("atm_sdk_settings", JsonObject.class, null));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.atm.AtmSDKSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                obj = objCreateFailure;
            }
            return (String) obj;
        }
    });
}
