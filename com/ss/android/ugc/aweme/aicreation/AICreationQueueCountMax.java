package com.ss.android.ugc.aweme.aicreation;

import X.C0GUH;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("tools_ai_creation_asyncqueue_max_count")
/* loaded from: classes36.dex */
public final class AICreationQueueCountMax implements C0GUH {
    public static final AICreationQueueCountMax LIZ = new AICreationQueueCountMax();

    @Group(isDefault = true, value = "default")
    public static final AICreationQueueCountConfig LIZIZ = new AICreationQueueCountConfig(true, 5, 24);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(137));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(138));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(140));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(139));

    @Override // X.C0GUH
    public final void LIZIZ() {
    }

    @Override // X.C0GUH
    public final boolean getEnable() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    @Override // X.C0GUH
    public final int getExpireTime() {
        return ((Number) LJFF.getValue()).intValue();
    }

    @Override // X.C0GUH
    public final int getMaxCount() {
        return ((Number) LJ.getValue()).intValue();
    }
}
