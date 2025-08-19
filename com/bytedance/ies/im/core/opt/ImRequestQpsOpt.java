package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("im_request_api_opt")
/* loaded from: classes17.dex */
public final class ImRequestQpsOpt {

    @Group(isDefault = true, value = "线上默认关闭")
    public static final boolean DEFAULT = false;
    public static final ImRequestQpsOpt INSTANCE = new ImRequestQpsOpt();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(31));

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
