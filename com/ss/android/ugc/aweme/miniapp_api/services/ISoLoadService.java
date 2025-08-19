package com.ss.android.ugc.aweme.miniapp_api.services;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes12.dex */
public interface ISoLoadService {
    Throwable loadByLibName(String str);

    Throwable loadByPath(String str);

    boolean shouldReportError(String str);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Boolean] */
        public static boolean shouldReportError(ISoLoadService iSoLoadService, String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1462946598) {
                    if (iHashCode != -347043031) {
                        if (iHashCode == 1981570103 && str.equals("mix_effect_module")) {
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                callScope.getCallResult().value = Boolean.TRUE;
                            }
                            return ((Boolean) callScope.getCallResult().value).booleanValue();
                        }
                        return true;
                    }
                    if (str.equals("mix_helium-rtc")) {
                        return false;
                    }
                    return true;
                }
                if (str.equals("effect_module")) {
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        callScope2.getCallResult().value = Boolean.TRUE;
                    }
                    return ((Boolean) callScope2.getCallResult().value).booleanValue();
                }
                return true;
            }
            return true;
        }
    }
}
