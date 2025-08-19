package com.bytedance.android.livesdk.livecommerce.utils;

import X.C624970OWm;
import X.C625010OWq;
import androidx.lifecycle.LiveData;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class ECLiveDegradeHelper {
    public static final ECLiveDegradeHelper LIZ = new ECLiveDegradeHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(204));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(203));

    public static ECLiveDegradeConfig LIZIZ() {
        return (ECLiveDegradeConfig) LIZJ.getValue();
    }

    public static int LIZJ(Integer num) {
        Boolean boolLIZLLL;
        C625010OWq c625010OWq = C624970OWm.LIZ.LIZ;
        if ((c625010OWq == null || (boolLIZLLL = c625010OWq.LIZLLL()) == null || boolLIZLLL.booleanValue()) && num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static int LIZ(Integer num, String str) {
        int iIntValue;
        IAdapterService iAdapterService;
        IStrategyService strategyService;
        LiveData decision;
        Integer num2;
        String strConcat = "live_ecom_dynamic_".concat(str);
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            try {
                iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ecl16", "gdydegcon", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null && (decision = strategyService.getDecision(strConcat, Integer.valueOf(LIZJ(num)))) != null && (num2 = (Integer) decision.getValue()) != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            ECLogService.INSTANCE.tag("LiveDegrade").d("get degrade config of [" + str + "]: " + iIntValue + " by dynamic. (dynamic_key: " + strConcat + ')');
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        } else {
            ECLogService.INSTANCE.tag("LiveDegrade").d("get degrade config of [" + str + "]: dynamic degrade is forbidden, return null.");
        }
        int iLIZJ = LIZJ(num);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveDegrade");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get degrade config of [");
        sb.append(str);
        sb.append("]: ");
        sb.append(iLIZJ);
        sb.append(" by static.");
        eCLoggerTag.d(StringBuilderCache.release(sb));
        return iLIZJ;
    }
}
