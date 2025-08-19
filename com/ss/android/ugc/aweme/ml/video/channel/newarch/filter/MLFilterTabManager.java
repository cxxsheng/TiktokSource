package com.ss.android.ugc.aweme.ml.video.channel.newarch.filter;

import X.C388001Vz;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFilterTabLandingExperiment;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFilterTabListExperiment;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MLFilterTabManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MLFilterTabManager$filterTabList$2) new Function0<List<? extends C388001Vz>>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.filter.MLFilterTabManager$filterTabList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends C388001Vz> invoke() {
            PadFilterTabListExperiment.LIZ.getClass();
            return (List) PadFilterTabListExperiment.LIZJ.getValue();
        }
    });
    public static String LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    static {
        String str = (String) PadFilterTabLandingExperiment.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-landingTabValue>(...)");
        LIZIZ = str;
        LIZJ = LazyKt__LazyJVMKt.lazy((MLFilterTabManager$videoDataCache$2) new Function0<HashMap<String, List<Aweme>>>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.filter.MLFilterTabManager$videoDataCache$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, List<Aweme>> invoke() {
                return new HashMap<>();
            }
        });
        LIZLLL = LazyKt__LazyJVMKt.lazy((MLFilterTabManager$positionCache$2) new Function0<HashMap<String, Pair<? extends Integer, ? extends Integer>>>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.filter.MLFilterTabManager$positionCache$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, Pair<? extends Integer, ? extends Integer>> invoke() {
                return new HashMap<>();
            }
        });
    }
}
