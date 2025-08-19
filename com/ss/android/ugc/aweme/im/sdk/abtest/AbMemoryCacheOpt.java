package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1735660v9t;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_memory_cache_opt")
/* loaded from: classes29.dex */
public final class AbMemoryCacheOpt {

    @Group(isDefault = true, value = "线上")
    public static final C1735660v9t LIZ;
    public static final Lazy LIZIZ;

    public static C1735660v9t LIZ() {
        return (C1735660v9t) LIZIZ.getValue();
    }

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new C1735660v9t(bool, bool, null, null, null, Boolean.FALSE);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(LivePhotoEditExperiments.DEFAULT));
    }
}
