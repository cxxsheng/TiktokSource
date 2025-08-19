package com.ss.android.ugc.aweme.commercialize.feed.atm;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("spider_rules_built_in_package_enable")
/* loaded from: classes.dex */
public final class SpiderLocalRulesSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SpiderLocalRulesSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.atm.SpiderLocalRulesSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            Object obj = ProfileManager.VERSION;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Lazy lazy = SpiderLocalRulesSettings.LIZ;
                objCreateFailure = String.valueOf(settingsManager.getValueSafely("spider_rules_built_in_package_enable", String.class, ProfileManager.VERSION));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.atm.SpiderLocalRulesSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                obj = objCreateFailure;
            } else {
                Lazy lazy2 = SpiderLocalRulesSettings.LIZ;
            }
            return (String) obj;
        }
    });
}
