package com.ss.android.ugc.networkspeed;

import X.AbstractC20007813Ab;
import X.AnonymousClass1392;
import X.C13A1;
import X.C13CF;
import X.C13CI;
import X.C13CQ;
import X.C13CT;
import X.C13CX;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ml.process.bl.MLConfigModel;
import com.ss.android.ml.process.bl.PreOPModel;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;

/* loaded from: classes36.dex */
public final class IntelligentSpeedAlgorithm implements C13CI {
    public volatile double LIZ = -1.0d;
    public final C13CX LIZIZ;

    public static class IntelligentSpeedException extends Exception {
        public int code;
        public String msg;

        public int getCode() {
            return this.code;
        }

        public String getMsg() {
            return this.msg;
        }

        public IntelligentSpeedException(int i, String str) {
            this.code = i;
            this.msg = str;
        }
    }

    public IntelligentSpeedAlgorithm(C13CQ c13cq) {
        this.LIZIZ = c13cq;
    }

    @Override // X.C13CI
    public final double LIZIZ(Queue<C13CF> queue, C13CF[] c13cfArr) {
        return this.LIZ;
    }

    @Override // X.C13CI
    public final double LIZ(Queue<C13CF> queue, C13CF[] c13cfArr) throws IntelligentSpeedException {
        String str;
        C13A1 c13a1 = C13CT.LIZ.LIZ;
        int i = 0;
        if (c13a1 != null && c13a1.LIZJ() && c13a1.LIZLLL()) {
            queue.toArray(c13cfArr);
            HashMap map = new HashMap();
            int iMin = Math.min(c13cfArr.length, queue.size());
            for (int i2 = iMin - 1; i2 >= 0; i2--) {
                int i3 = iMin - i2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("f");
                sb.append(i3);
                map.put(StringBuilderCache.release(sb), Float.valueOf((float) c13cfArr[i2].b));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("s");
                sb2.append(i3);
                map.put(StringBuilderCache.release(sb2), Float.valueOf(((float) c13cfArr[i2].a) / 8000.0f));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("i");
                sb3.append(i3);
                map.put(StringBuilderCache.release(sb3), Float.valueOf(c13cfArr[r11].d - c13cfArr[i2].d));
            }
            ISpeedCalculatorConfig iSpeedCalculatorConfig = ((C13CQ) this.LIZIZ).LIZ;
            HashMap map2 = new HashMap();
            if (iSpeedCalculatorConfig.getIntelligentAlgoConfig() != null) {
                map2.put("country", "");
                map2.put("access", "");
                map2.put("signal", 0);
            }
            map.putAll(map2);
            AnonymousClass1392 anonymousClass1392 = c13a1.LIZJ;
            MLConfigModel mLConfigModel = c13a1.LJ;
            List<PreOPModel> list = mLConfigModel.intput;
            if (list == null) {
                list = mLConfigModel.input;
            }
            this.LIZ = ((AbstractC20007813Ab) anonymousClass1392).LIZIZ(map, list, mLConfigModel.output, mLConfigModel.feature_list);
            if (this.LIZ == -1.0d) {
                if (!((AbstractC20007813Ab) c13a1.LIZJ).LJI) {
                    throw new IntelligentSpeedException(4, "evaluator is not initialized");
                }
                throw new IntelligentSpeedException(5, "evaluator calculate error");
            }
            return this.LIZ;
        }
        this.LIZ = -1.0d;
        if (c13a1 == null) {
            str = "component is null";
        } else {
            i = 3;
            str = "component is not initialized ready";
        }
        throw new IntelligentSpeedException(i, str);
    }
}
