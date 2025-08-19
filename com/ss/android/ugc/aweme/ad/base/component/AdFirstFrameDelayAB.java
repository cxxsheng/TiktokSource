package com.ss.android.ugc.aweme.ad.base.component;

import X.C951770alY;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("ad_first_frame_delay")
/* loaded from: classes16.dex */
public final class AdFirstFrameDelayAB {

    @Group(isDefault = true, value = "关闭")
    public static final C951770alY LIZ = new C951770alY(false, "post", 5000, PageSessionHandleDelay.DEFAULT, true, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ;

    public static C951770alY LIZ() {
        return (C951770alY) LIZIZ.getValue();
    }

    static {
        new C951770alY(true, "post", 5000L, PageSessionHandleDelay.DEFAULT, true, CollectionsKt__CollectionsKt.emptyList());
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(688));
    }
}
