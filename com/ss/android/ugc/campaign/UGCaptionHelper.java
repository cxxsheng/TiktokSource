package com.ss.android.ugc.campaign;

import X.C0XV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS69S2100000_20;

/* loaded from: classes14.dex */
public final class UGCaptionHelper {
    public static final UGCaptionHelper LIZ = new UGCaptionHelper();

    public static void LIZIZ(C0XV2 c0xv2) {
        if (c0xv2 == null) {
            ALog.d("UGCaptionHelper", "show Caption fail caption null");
            return;
        }
        String strLIZLLL = c0xv2.LIZLLL();
        if (strLIZLLL == null) {
            ALog.d("UGCaptionHelper", "show Caption fail businessID null");
            return;
        }
        String strLJFF = c0xv2.LJFF();
        if (strLJFF == null) {
            ALog.d("UGCaptionHelper", "show Caption fail componentId null");
            return;
        }
        final ALambdaS69S2100000_20 aLambdaS69S2100000_20 = new ALambdaS69S2100000_20(strLIZLLL, c0xv2, strLJFF, 2);
        if (c0xv2.LJII() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("caption delay:");
            sb.append(c0xv2.LJII());
            ALog.d("UGCaptionHelper", StringBuilderCache.release(sb));
            ThreadUtils.LIZJ(c0xv2.LJII(), new Runnable() { // from class: X.0JbT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS69S2100000_20.invoke();
                }
            });
            return;
        }
        aLambdaS69S2100000_20.invoke();
    }

    public static void LIZ(Map map, EventMapBuilder eventMapBuilder) {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    eventMapBuilder.appendParam(str, (String) value);
                }
            }
        }
    }
}
