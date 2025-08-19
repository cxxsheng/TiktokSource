package com.ss.android.ugc.aweme.experiment;

import X.C018B;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class MemoryLowerFontOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(751));

    @JvmStatic
    public static final boolean LIZ() {
        if (FileCacheManagerServiceImpl.LJIIJ().isDeepCleanDowngrade()) {
            return true;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            Lazy lazy = MemoryFontOptSwitch.LIZ;
            if (((Boolean) lazy.getValue()).booleanValue() || C018B.LIZ) {
                return true;
            }
            if (((Boolean) lazy.getValue()).booleanValue() && DeviceInfo.getAvailableInternalStorageSize() / 1073741824 <= 2) {
                return true;
            }
            return false;
        }
        callScope.getCallResult();
        return false;
    }
}
