package com.ss.android.ugc.aweme.im.service.experiment;

import X.C0XN5;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("im_message_tab_dotview_opt")
/* loaded from: classes14.dex */
public final class ImRedPointSizeOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C0XN5 LIZ = new C0XN5();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(462));

    public static C0XN5 LIZ() {
        return (C0XN5) LIZIZ.getValue();
    }
}
