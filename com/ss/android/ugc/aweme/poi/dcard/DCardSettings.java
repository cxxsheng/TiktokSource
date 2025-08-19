package com.ss.android.ugc.aweme.poi.dcard;

import X.C1012210cL2;
import X.C1012220cL3;
import X.C1012230cL4;
import X.C20994084f;
import X.C776890USu;
import X.C779790Ube;
import X.C781902uk;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("poi_dcard_settings")
/* loaded from: classes17.dex */
public final class DCardSettings {

    @Group(isDefault = true)
    public static final C1012210cL2 LIZ = new C1012210cL2(new C781902uk(CollectionsKt__CollectionsKt.emptyList()), new C779790Ube(0, Boolean.FALSE), new C776890USu(0), new C1012230cL4(null, Double.valueOf(0.0d)), new C1012220cL3(null, Double.valueOf(0.0d)), new C20994084f(null), Boolean.FALSE);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(791));

    public static C1012210cL2 LIZ() {
        return (C1012210cL2) LIZIZ.getValue();
    }
}
