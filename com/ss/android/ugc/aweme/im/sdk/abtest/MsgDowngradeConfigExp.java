package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C404130FmC;
import X.C576760Mcx;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_msg_common_downgrade_config")
/* loaded from: classes6.dex */
public final class MsgDowngradeConfigExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C404130FmC LIZ = new C404130FmC(null);
    public static final Lazy LIZIZ;

    static {
        new C404130FmC(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("86", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("0", new C576760Mcx(999999L, "暂不支持查看此类型消息,请前往“抖音”查看", "暂不支持查看此类型消息,请前往“抖音”查看", Boolean.FALSE))))));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(310));
    }
}
