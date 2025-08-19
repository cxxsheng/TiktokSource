package com.ss.android.ugc.campaign.coin.alienation.large_amount_open;

import X.InterfaceC1032303u2;
import X.InterfaceC1033303uC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessOwnerHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class LargeAmountOpenFilter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS297S0000000_1.get$arr$(919));

    public static boolean LIZ() {
        Iterator<Map.Entry<Integer, InterfaceC1033303uC>> it = ((BusinessOwnerHandler) LIZ.getValue()).LIZ().entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1033303uC value = it.next().getValue();
            if ((value instanceof InterfaceC1032303u2) && ((InterfaceC1032303u2) value).LIZIZ()) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("is ");
                sb.append(value);
                campaignLogger.i("LargeAmountOpenFilter", StringBuilderCache.release(sb));
                return false;
            }
        }
        return true;
    }
}
