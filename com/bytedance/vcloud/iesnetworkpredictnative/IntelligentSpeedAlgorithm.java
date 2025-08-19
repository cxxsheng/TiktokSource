package com.bytedance.vcloud.iesnetworkpredictnative;

import X.AbstractC20007813Ab;
import X.AnonymousClass1392;
import X.C13A1;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.iesnetworkpredictnative.NetworkSpeedManager;
import com.ss.android.ml.process.bl.MLConfigModel;
import com.ss.android.ml.process.bl.PreOPModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* loaded from: classes36.dex */
public class IntelligentSpeedAlgorithm implements NetworkSpeedManager.SpeedAlgorithm {
    public IFeatureSupplier featureSupplier;
    public volatile double mSpeed = -1.0d;

    /* loaded from: classes35.dex */
    public interface IFeatureSupplier {
        Map<String, Object> getFeatures();
    }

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

    public IntelligentSpeedAlgorithm(IFeatureSupplier iFeatureSupplier) {
        this.featureSupplier = iFeatureSupplier;
    }

    @Override // com.bytedance.vcloud.iesnetworkpredictnative.NetworkSpeedManager.SpeedAlgorithm
    public double getSpeed(Queue<SpeedRecord> queue, SpeedRecord[] speedRecordArr) {
        return this.mSpeed;
    }

    @Override // com.bytedance.vcloud.iesnetworkpredictnative.NetworkSpeedManager.SpeedAlgorithm
    public double calculate(Queue<SpeedRecord> queue, SpeedRecord[] speedRecordArr) throws IntelligentSpeedException {
        int i;
        String str;
        C13A1 c13a1Component = IntelligentSpeedModelClient.INSTANCE().component();
        if (c13a1Component != null && c13a1Component.LIZJ() && c13a1Component.LIZLLL()) {
            queue.toArray(speedRecordArr);
            HashMap map = new HashMap();
            int iMin = Math.min(speedRecordArr.length, queue.size());
            for (int i2 = iMin - 1; i2 >= 0; i2--) {
                int i3 = iMin - i2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("f");
                sb.append(i3);
                map.put(StringBuilderCache.release(sb), Float.valueOf((float) speedRecordArr[i2].getWeight()));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("s");
                sb2.append(i3);
                map.put(StringBuilderCache.release(sb2), Float.valueOf(((float) speedRecordArr[i2].getSpeed()) / 8000.0f));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("i");
                sb3.append(i3);
                map.put(StringBuilderCache.release(sb3), Float.valueOf(speedRecordArr[r10].getCurrentTime() - speedRecordArr[i2].getCurrentTime()));
            }
            map.putAll(this.featureSupplier.getFeatures());
            AnonymousClass1392 anonymousClass1392 = c13a1Component.LIZJ;
            MLConfigModel mLConfigModel = c13a1Component.LJ;
            List<PreOPModel> list = mLConfigModel.intput;
            if (list == null) {
                list = mLConfigModel.input;
            }
            this.mSpeed = ((AbstractC20007813Ab) anonymousClass1392).LIZIZ(map, list, mLConfigModel.output, mLConfigModel.feature_list);
            if (this.mSpeed == -1.0d) {
                if (!((AbstractC20007813Ab) c13a1Component.LIZJ).LJI) {
                    throw new IntelligentSpeedException(4, "evaluator is not initialized");
                }
                throw new IntelligentSpeedException(5, "evaluator calculate error");
            }
            return this.mSpeed;
        }
        this.mSpeed = -1.0d;
        if (c13a1Component == null) {
            i = 0;
            str = "component is null";
        } else {
            i = 3;
            str = "component is not initialized ready";
        }
        throw new IntelligentSpeedException(i, str);
    }
}
