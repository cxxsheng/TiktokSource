package com.ss.android.ugc.aweme.feed.experiments;

import X.C924200a35;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("preview_lucky_money_config")
/* loaded from: classes16.dex */
public final class LivePreviewRedPacketExp {

    @Group(isDefault = true, value = "默认关闭")
    public static final C924200a35 LIZ = new C924200a35();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(798));

    public static final C924200a35 LIZ() {
        return (C924200a35) LIZIZ.getValue();
    }
}
