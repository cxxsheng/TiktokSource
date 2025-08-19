package com.ss.android.ugc.aweme.experiment;

import X.C1920050zxI;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("poi_pythia_perf_mark_config")
/* loaded from: classes33.dex */
public final class PoiPythiaPerfMarkExperiment {
    public static boolean LIZIZ;
    public static final HashSet<String> LIZ = new HashSet<>();

    @Group(isDefault = true, value = "对照组")
    public static final C1920050zxI LIZJ = new C1920050zxI(0, MapsKt__MapsKt.emptyMap());
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(199));
}
