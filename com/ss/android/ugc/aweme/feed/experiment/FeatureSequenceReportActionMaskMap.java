package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("feature_sequence_acton_mask_map")
/* loaded from: classes.dex */
public final class FeatureSequenceReportActionMaskMap {
    public static final Lazy LIZ;

    @Group(isDefault = true)
    public static final Map<String, Integer> LIZIZ;
    public static final Lazy LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(308));
        LIZ = lazy;
        LIZIZ = (Map) lazy.getValue();
        LIZJ = LazyKt__LazyJVMKt.lazy((FeatureSequenceReportActionMaskMap$map$2) new Function0<Map<String, Integer>>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeatureSequenceReportActionMaskMap$map$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Integer> invoke() {
                try {
                    Map<String, Integer> map = (Map) SettingsManager.getInstance().getValueSafely("feature_sequence_acton_mask_map", Map.class, FeatureSequenceReportActionMaskMap.LIZIZ);
                    if (map == null) {
                        return (Map) FeatureSequenceReportActionMaskMap.LIZ.getValue();
                    }
                    return map;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ex.FeatureSequenceReportActionMaskMap$map$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return (Map) FeatureSequenceReportActionMaskMap.LIZ.getValue();
                }
            }
        });
    }
}
