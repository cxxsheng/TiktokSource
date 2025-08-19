package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("ad_learn_more_view_modify")
/* loaded from: classes.dex */
public final class NativeButtonMigrationSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NativeButtonMigrationSettings$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.NativeButtonMigrationSettings$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean zBooleanValue = false;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_learn_more_view_modify", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.NativeButtonMigrationSettings$isEnabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (((awemeRawAdLIZIZ2 == null || awemeRawAdLIZIZ2.getRit() != 40001) && ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getRit() != 28001)) || CommonAdUtilsKt.LJIIJ(aweme)) {
            return false;
        }
        return true;
    }
}
