package com.ss.android.ugc.aweme.commercialize.feed.mannor.commonutils;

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

@SettingsKey("mannor_settings")
/* loaded from: classes.dex */
public final class MannorSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MannorSettings$value$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.mannor.commonutils.MannorSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            Object objCreateFailure;
            Object obj = null;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Lazy lazy = MannorSettings.LIZ;
                objCreateFailure = (JsonObject) settingsManager.getValueSafely("mannor_settings", JsonObject.class, null);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.com42.MannorSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (JsonObject) obj;
        }
    });
}
