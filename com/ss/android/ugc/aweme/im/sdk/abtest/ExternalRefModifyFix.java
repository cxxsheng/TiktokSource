package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("settings_external_ref_modify_fix")
/* loaded from: classes.dex */
public final class ExternalRefModifyFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ExternalRefModifyFix$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ExternalRefModifyFix$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            Lazy lazy = ExternalRefModifyFix.LIZ;
            boolean zBooleanValue = true;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("settings_external_ref_modify_fix", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.ExternalRefModifyFix$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
