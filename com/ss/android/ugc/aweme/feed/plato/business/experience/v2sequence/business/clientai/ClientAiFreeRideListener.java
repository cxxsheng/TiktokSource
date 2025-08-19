package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.clientai;

import X.C030M;
import X.C030W;
import X.C03B2;
import X.C03B3;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FeatureFreeRideListener;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class ClientAiFreeRideListener implements FeatureFreeRideListener {
    public static final HashMap<String, HashMap<String, C030W>> LIZIZ = new HashMap<>();

    public static ClientAiFreeRideListener LIZIZ() {
        return new ClientAiFreeRideListener();
    }

    static {
        ClientAiFeatureConfigs clientAiFeatureConfigs = ClientAiFeatureConfigAB.LIZ;
        List<ClientAiFeatureConfig> list = (List) ClientAiFeatureConfigAB.LIZIZ.getValue();
        if (list != null) {
            for (ClientAiFeatureConfig clientAiFeatureConfig : list) {
                List<String> pathList = clientAiFeatureConfig.getPathList();
                if (pathList != null) {
                    for (String str : pathList) {
                        if (!StringsKt__StringsKt.isBlank(str)) {
                            HashMap<String, HashMap<String, C030W>> map = LIZIZ;
                            HashMap<String, C030W> map2 = map.get(str);
                            if (map2 == null) {
                                map2 = new HashMap<>();
                                map.put(str, map2);
                            }
                            String sequenceName = clientAiFeatureConfig.getSequenceName();
                            if (sequenceName == null || (StringsKt__StringsKt.isBlank(sequenceName) && (sequenceName = clientAiFeatureConfig.getBusinessKey()) == null)) {
                                sequenceName = clientAiFeatureConfig.getBusinessKey();
                            }
                            map2.put(sequenceName, new C030W(clientAiFeatureConfig));
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FeatureFreeRideListener
    public final void LIZ(C030M context) {
        C030W c030w;
        String sequence;
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap<String, C030W> map = LIZIZ.get(context.LIZ);
        if (map != null && (c030w = map.get(context.LIZJ)) != null) {
            String path = context.LIZ;
            Intrinsics.checkNotNullParameter(path, "path");
            IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(C030W.f);
            if (featureCore == null) {
                C03B3 c03b3 = C03B3.LIZ;
                if (C03B3.LIZJ) {
                    C03B2 c03b2 = C03B3.LIZIZ;
                    c03b2.getClass();
                    c03b2.LIZJ(path).LIZLLL = 1;
                    return;
                }
                return;
            }
            Object valueForKey = featureCore.createInMemoryKVStore(c030w.b.getBusinessName()).getValueForKey(c030w.b.getBusinessKey());
            if (valueForKey == null) {
                return;
            }
            c030w.a.LIZ(valueForKey);
            String sequenceName = c030w.b.getSequenceName();
            if (sequenceName != null && !StringsKt__StringsKt.isBlank(sequenceName)) {
                sequence = c030w.b.getSequenceName();
            } else {
                sequence = c030w.b.getBusinessKey();
            }
            C03B3 c03b32 = C03B3.LIZ;
            Intrinsics.checkNotNullParameter(sequence, "sequence");
            if (!C03B3.LIZJ) {
                return;
            }
            C03B2 c03b22 = C03B3.LIZIZ;
            c03b22.getClass();
            c03b22.LIZJ(path).LIZJ.add(sequence);
        }
    }
}
