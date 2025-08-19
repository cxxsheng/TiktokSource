package com.ss.android.ugc.aweme.c2recommend.service;

import X.C1AA1;
import X.C1AA2;
import X.C1AA3;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecFeedMotionEventFilterOpt;
import com.ss.android.ugc.aweme.c2recommend.experiment.FilterPolicy;
import com.ss.android.ugc.aweme.homepage.api.IMotionEventFilterDispatcher;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecFeedMotionEventFilter implements IMotionEventFilterDispatcher {
    public static volatile C2RecFeedMotionEventFilter LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.api.IMotionEventFilterDispatcher
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = false;
        if (!C1AA3.LIZ.get()) {
            C1AA3.LIZ();
        } else {
            int action = event.getAction();
            if (action != 0) {
                if (action != 2) {
                    C1AA3.LIZIZ = 0L;
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = C1AA3.LIZJ;
                int iIntValue = 0;
                int iIntValue2 = 0;
                for (Map.Entry entry : ((LinkedHashMap) C2RecFeedMotionEventFilterOpt.LIZJ).entrySet()) {
                    int iIntValue3 = ((Number) entry.getKey()).intValue();
                    if (iIntValue <= iIntValue3 && iIntValue3 <= i) {
                        iIntValue2 = ((Number) entry.getValue()).intValue();
                        iIntValue = ((Number) entry.getKey()).intValue();
                    }
                }
                Lazy lazy = C2RecFeedMotionEventFilterOpt.LIZLLL;
                int iLIZIZ = ((C1AA2) lazy.getValue()).LIZIZ();
                FilterPolicy filterPolicy = FilterPolicy.FILTER_POLICY_NONE;
                if (iLIZIZ > filterPolicy.getPolicy() && ((C1AA2) lazy.getValue()).LIZIZ() < FilterPolicy.FILTER_POLICY_MAX.getPolicy()) {
                    filterPolicy = FilterPolicy.values()[((C1AA2) lazy.getValue()).LIZIZ()];
                }
                int i2 = C1AA1.LIZ[filterPolicy.ordinal()];
                if (i2 == 1 ? jCurrentTimeMillis - C1AA3.LIZIZ < iIntValue2 : !(i2 != 2 || C1AA3.LIZJ <= 0 || jCurrentTimeMillis - C1AA3.LIZIZ >= iIntValue2)) {
                    z = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current move action[lastActionTime=");
                sb.append(C1AA3.LIZIZ);
                sb.append(", seq=");
                sb.append(C1AA3.LIZJ);
                sb.append(", span=");
                sb.append(jCurrentTimeMillis - C1AA3.LIZIZ);
                sb.append(", interval=");
                sb.append(iIntValue2);
                sb.append(", filter=");
                sb.append(z);
                sb.append(']');
                StringBuilderCache.release(sb);
                C1AA3.LIZ();
                C1AA3.LIZJ++;
                if (!z) {
                    C1AA3.LIZIZ = jCurrentTimeMillis;
                    return z;
                }
            } else {
                C1AA3.LIZIZ = System.currentTimeMillis();
                C1AA3.LIZJ = 0;
                C1AA3.LIZ();
                return false;
            }
        }
        return z;
    }
}
