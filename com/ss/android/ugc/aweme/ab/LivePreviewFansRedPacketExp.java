package com.ss.android.ugc.aweme.ab;

import X.C922350a06;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("preview_fans_lucky_money_config")
/* loaded from: classes16.dex */
public final class LivePreviewFansRedPacketExp {
    public static final LivePreviewFansRedPacketExp LIZ = new LivePreviewFansRedPacketExp();

    @Group(isDefault = true, value = "默认关闭")
    public static final C922350a06 LIZIZ = new C922350a06();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(684));

    public static final C922350a06 LIZ() {
        return (C922350a06) LIZJ.getValue();
    }
}
