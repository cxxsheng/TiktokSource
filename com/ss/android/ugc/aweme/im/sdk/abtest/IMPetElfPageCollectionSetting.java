package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1747570vT6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_page_collection")
/* loaded from: classes29.dex */
public final class IMPetElfPageCollectionSetting {

    @Group(isDefault = true, value = "线上 默认支持")
    public static final C1747570vT6 LIZ = new C1747570vT6(true, true, true, true, true, true, true, true, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(533));

    public static C1747570vT6 LIZ() {
        return (C1747570vT6) LIZIZ.getValue();
    }
}
