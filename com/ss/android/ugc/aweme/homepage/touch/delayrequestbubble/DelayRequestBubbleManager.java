package com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble;

import X.AbstractC1021500ca1;
import X.C1013470cN4;
import X.C1021690caK;
import X.C1021720caN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.DelayRequestType;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DelayRequestBubbleManager {
    public static final DelayRequestBubbleManager LIZ = new DelayRequestBubbleManager();
    public static DelayRequestBubbleHandler LIZIZ = new DelayRequestBubbleHandler(AFLambdaS321S0000000_23.get$arr$(630));

    public final void LIZ(AbstractC1021500ca1 trigger, long j, String str, int i, C1013470cN4 c1013470cN4, DelayRequestType from) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(from, "from");
        DelayRequestBubbleHandler delayRequestBubbleHandler = LIZIZ;
        if (delayRequestBubbleHandler != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendDelayBubbleRequest: trigger:");
            sb.append(trigger);
            sb.append(" queueSize:");
            sb.append(delayRequestBubbleHandler.LIZJ().size());
            sb.append(" triggerStartTime:");
            sb.append(j);
            sb.append(" delayTime:");
            sb.append(i);
            sb.append(" from:");
            sb.append(from);
            ALog.i("RequestBubbleHandler", StringBuilderCache.release(sb));
            delayRequestBubbleHandler.b = i * 1000;
            C1021720caN c1021720caNLIZIZ = delayRequestBubbleHandler.LIZIZ(trigger);
            if (c1021720caNLIZIZ != null) {
                if (c1021720caNLIZIZ.LIZIZ.LIZIZ == j) {
                    c1021720caNLIZIZ.LIZIZ = new C1021690caK(str, j, c1013470cN4, from, System.currentTimeMillis());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("replace old request: trigger:");
                    sb2.append(trigger);
                    sb2.append(" oldRequest:");
                    sb2.append(c1021720caNLIZIZ);
                    ALog.i("RequestBubbleHandler", StringBuilderCache.release(sb2));
                    return;
                }
                delayRequestBubbleHandler.LJFF(c1021720caNLIZIZ);
            }
            delayRequestBubbleHandler.LIZJ().offer(new C1021720caN(trigger, new C1021690caK(str, j, c1013470cN4, from, System.currentTimeMillis())));
            delayRequestBubbleHandler.LJI();
        }
    }
}
