package com.ss.android.ugc.aweme.ab;

import X.C0UR3;
import X.C792140UvZ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("anchor_inflate_opt")
/* loaded from: classes13.dex */
public final class AnchorInflateOpt {

    @Group(isDefault = true, value = "默认")
    public static final C0UR3 LIZ = new C0UR3(false, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ;

    static {
        new C0UR3(true, CollectionsKt__CollectionsJVMKt.listOf(new C792140UvZ("ALL", "ALL", 2, 2, 5000)));
        new C0UR3(true, CollectionsKt__CollectionsKt.listOf((Object[]) new C792140UvZ[]{new C792140UvZ("MainActivity", "ALL", 2, 2, 5000), new C792140UvZ("DetailActivity", "others_homepage", 2, 2, 5000)}));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(BalanceExecutionNormalLow.ID));
    }
}
