package com.ss.android.ugc.aweme.teen.commonfeed.abtest;

import X.C1308930k3c;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("teen_enable_auto_play")
/* loaded from: classes22.dex */
public final class TeenEnableAutoPlayExperiment {

    @Group(isDefault = true, value = "无自动连播功能")
    public static final C1308930k3c LIZ = new C1308930k3c(false, false);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(545));
        LIZIZ = lazy;
        LIZJ = ((C1308930k3c) lazy.getValue()).LIZJ();
    }
}
