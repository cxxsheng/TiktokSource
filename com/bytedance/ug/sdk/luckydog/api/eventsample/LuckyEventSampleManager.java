package com.bytedance.ug.sdk.luckydog.api.eventsample;

import X.C1156610g5w;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyEventSampleManager {
    public final String LIZ = "sample_strategy_file";
    public final String LIZIZ = "sample_strategy_key";
    public JSONObject LIZJ = new JSONObject();
    public final int LIZLLL = 10000;
    public static final C1156610g5w LJI = new C1156610g5w();
    public static final String LJ = "LuckyEventSampleManager";
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(133));

    public final boolean LIZ(String str) {
        double dOptDouble = this.LIZJ.optDouble(str, -1.0d);
        double d = 0;
        if (dOptDouble < d) {
            return true;
        }
        String str2 = LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("allowSample() call, event:");
        sb.append(str);
        sb.append(", sampleRate: ");
        sb.append(dOptDouble);
        sb.append('}');
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        if (dOptDouble >= d) {
            double d2 = 100;
            if (dOptDouble <= d2) {
                int iNextInt = new Random().nextInt(this.LIZLLL);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("begin sample, event:");
                sb2.append(str);
                sb2.append(", sampleRate: ");
                sb2.append(dOptDouble);
                sb2.append(", randomInt: ");
                sb2.append(iNextInt);
                LuckyDogLogger.i(str2, StringBuilderCache.release(sb2));
                if (iNextInt % this.LIZLLL >= dOptDouble * d2) {
                    return false;
                }
                return true;
            }
        }
        LuckyDogLogger.i(str2, "采样率数值错误 直接上报");
        return true;
    }
}
