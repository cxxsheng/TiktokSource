package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C422601dt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("c2_hide_return_btn")
/* loaded from: classes.dex */
public final class C2HideSelectedButtonExp {

    @Group(isDefault = true, value = "线上")
    public static final C422601dt LIZ = new C422601dt(0, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((C2HideSelectedButtonExp$config$2) new Function0<C422601dt>() { // from class: com.ss.android.ugc.aweme.c2recommend.experiment.C2HideSelectedButtonExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C422601dt invoke() {
            ABManager aBManager = ABManager.getInstance();
            C422601dt c422601dt = C2HideSelectedButtonExp.LIZ;
            C422601dt c422601dt2 = (C422601dt) aBManager.getValueSafely(true, "c2_hide_return_btn", 31744, C422601dt.class, c422601dt);
            if (c422601dt2 != null) {
                return c422601dt2;
            }
            return c422601dt;
        }
    });

    public static boolean LIZ() {
        if (((C422601dt) LIZIZ.getValue()).LIZ() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        List<String> listLIZIZ;
        if (!LIZ() || (listLIZIZ = ((C422601dt) LIZIZ.getValue()).LIZIZ()) == null || !CollectionsKt___CollectionsKt.contains(listLIZIZ, str)) {
            return false;
        }
        return true;
    }
}
