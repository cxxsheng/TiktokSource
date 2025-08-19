package com.ss.android.ugc.aweme.c2page.impl.experiment;

import X.C1234010i6m;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("c2_image_prf_monitor_opt")
/* loaded from: classes21.dex */
public final class C2ImgPrfMonitorExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1234010i6m LIZ = new C1234010i6m(0, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(477));

    public static boolean LIZ(Object obj) {
        Lazy lazy = LIZIZ;
        Integer numLIZIZ = ((C1234010i6m) lazy.getValue()).LIZIZ();
        if (numLIZIZ == null || numLIZIZ.intValue() != 1 || !(obj instanceof String)) {
            return false;
        }
        List<String> listLIZ = ((C1234010i6m) lazy.getValue()).LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listLIZ.contains(obj)) {
            return false;
        }
        return true;
    }
}
