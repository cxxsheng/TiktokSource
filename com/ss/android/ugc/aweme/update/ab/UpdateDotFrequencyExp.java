package com.ss.android.ugc.aweme.update.ab;

import X.AbstractC192212101n;
import X.C192206101h;
import X.C192207101i;
import X.C192208101j;
import X.C192209101k;
import X.C192210101l;
import X.C192211101m;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

@ABKey("version_update_red_dot_strategy")
/* loaded from: classes33.dex */
public final class UpdateDotFrequencyExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C192208101j LIZ = new C192208101j(new C192207101i(3, null), new C192207101i(3, new C192206101h(3, 604800)), new C192207101i(3, new C192206101h(3, 604800)));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(736));

    public static C192207101i LIZ(AbstractC192212101n redDotModel) {
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
        if (redDotModel instanceof C192210101l) {
            return ((C192208101j) LIZIZ.getValue()).LIZJ();
        }
        if (redDotModel instanceof C192211101m) {
            return ((C192208101j) LIZIZ.getValue()).LIZ();
        }
        if (redDotModel instanceof C192209101k) {
            return ((C192208101j) LIZIZ.getValue()).LIZIZ();
        }
        return null;
    }
}
