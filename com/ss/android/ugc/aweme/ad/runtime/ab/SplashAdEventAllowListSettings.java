package com.ss.android.ugc.aweme.ad.runtime.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("splash_ad_event_allow_list")
/* loaded from: classes.dex */
public final class SplashAdEventAllowListSettings {

    @Group(isDefault = true)
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SplashAdEventAllowListSettings$allowList$2) new Function0<HashSet<String>>() { // from class: com.ss.android.ugc.aweme.ad.runtime.ab.SplashAdEventAllowListSettings$allowList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashSet<String> invoke() {
            Object objCreateFailure;
            HashSet<String> hashSet;
            String[] strArr = SplashAdEventAllowListSettings.LIZ;
            try {
                objCreateFailure = (String[]) SettingsManager.getInstance().getValueSafely("splash_ad_event_allow_list", String[].class, SplashAdEventAllowListSettings.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ru.ab.SplashAdEventAllowListSettings$allowList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String[] strArr2 = SplashAdEventAllowListSettings.LIZ;
            String[] strArr3 = SplashAdEventAllowListSettings.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = strArr3;
            }
            Object[] objArr = (Object[]) objCreateFailure;
            if (objArr != null && (hashSet = ArraysKt___ArraysKt.toHashSet(objArr)) != null) {
                return hashSet;
            }
            return new HashSet<>();
        }
    });
}
