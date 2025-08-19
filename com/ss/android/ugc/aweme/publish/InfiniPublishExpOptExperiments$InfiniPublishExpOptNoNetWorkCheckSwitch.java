package com.ss.android.ugc.aweme.publish;

import X.C1382910lyw;
import X.C2178201A6l;
import X.C2317371Fga;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("infini_publish_exp_opt_no_net_work_check_switch")
/* loaded from: classes24.dex */
public final class InfiniPublishExpOptExperiments$InfiniPublishExpOptNoNetWorkCheckSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(491));

    public static boolean LIZ() {
        Integer numValueOf;
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        Keva keva = C1382910lyw.LIZ;
        int intValue = SettingsManager.getInstance().getIntValue("auth_key_cache_timeout_s", 600);
        if (intValue > 0 && (numValueOf = Integer.valueOf(intValue)) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            UploadAuthKeyConfig uploadAuthKeyConfig = C1382910lyw.LIZIZ;
            if (uploadAuthKeyConfig != null && jCurrentTimeMillis - uploadAuthKeyConfig.g <= numValueOf.intValue() * 1000 && uploadAuthKeyConfig.a.c != null && uploadAuthKeyConfig.c.j != null && uploadAuthKeyConfig.d.j != null) {
                return false;
            }
        }
        if (C2178201A6l.LIZLLL(C2317371Fga.LIZ)) {
            return false;
        }
        return true;
    }
}
