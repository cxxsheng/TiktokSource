package com.ss.android.ugc.aweme.longvideonew;

import X.AnonymousClass1463;
import X.C1681750tkw;
import android.content.Context;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("seek_bar_exclusion_system_config")
/* loaded from: classes28.dex */
public final class SeekBarSystemExclusionAb {

    @Group(isDefault = true, value = "线上对照")
    public static final C1681750tkw LIZ = new C1681750tkw(0, 58, 48, 0, new ArrayList(), false, 18);
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        new C1681750tkw(1, 25, 35, 0, CollectionsKt__CollectionsJVMKt.listOf("all_detail"), false, 18);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(476));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(475));
    }

    public static boolean LIZ(Context context, String str) {
        List<String> listLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!((Boolean) LIZJ.getValue()).booleanValue()) {
            return false;
        }
        if ((context instanceof AnonymousClass1463) && (listLJFF = ((C1681750tkw) LIZIZ.getValue()).LJFF()) != null && listLJFF.contains("all_detail")) {
            return true;
        }
        List<String> listLJFF2 = ((C1681750tkw) LIZIZ.getValue()).LJFF();
        if (listLJFF2 == null) {
            return false;
        }
        return CollectionsKt___CollectionsKt.contains(listLJFF2, str);
    }
}
