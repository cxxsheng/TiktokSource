package com.ss.android.ugc.aweme.im.business.b2c.libra;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_b2c_disable_server_libra_query")
/* loaded from: classes.dex */
public final class IMB2CDisableServerLibraQuerySetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMB2CDisableServerLibraQuerySetting$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.b2c.libra.IMB2CDisableServerLibraQuerySetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Boolean boolValueOf;
            boolean zBooleanValue = false;
            try {
                boolValueOf = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_b2c_disable_server_libra_query", false));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.b2.libra.IMB2CDisableServerLibraQuerySetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
