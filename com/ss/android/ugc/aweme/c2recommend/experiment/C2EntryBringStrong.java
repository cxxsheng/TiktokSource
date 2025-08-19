package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C470560IQp;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

@ABKey("c2_entry_bring_strong")
/* loaded from: classes4.dex */
public final class C2EntryBringStrong {

    @Group(isDefault = true, value = "线上")
    public static final C470560IQp LIZ = new C470560IQp(0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(388));

    public static C470560IQp LIZ() {
        return (C470560IQp) LIZIZ.getValue();
    }
}
