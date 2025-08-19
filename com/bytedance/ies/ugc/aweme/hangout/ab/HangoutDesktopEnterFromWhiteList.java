package com.bytedance.ies.ugc.aweme.hangout.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("AWEHangoutDesktopEnterFromWhiteList")
/* loaded from: classes17.dex */
public final class HangoutDesktopEnterFromWhiteList {

    @Group(isDefault = true, value = "默认拦截所有未知入口")
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(36));
}
