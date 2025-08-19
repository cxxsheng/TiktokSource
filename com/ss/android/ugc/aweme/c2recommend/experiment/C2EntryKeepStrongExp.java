package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C0USK;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("c2_entry_keep_strong")
/* loaded from: classes13.dex */
public final class C2EntryKeepStrongExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C0USK LIZ = new C0USK(0, 9999, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(394));

    public static boolean LIZ() {
        if (((C0USK) LIZIZ.getValue()).LIZIZ() > 0) {
            return true;
        }
        return false;
    }
}
