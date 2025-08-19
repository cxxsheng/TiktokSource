package com.ss.android.ugc.aweme.feed.utils;

import X.InterfaceC1240890iHs;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VVPLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(283));

    @JvmStatic
    public static final void LIZ(String str) {
        InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VVP_");
        sb.append("dataSetChanged()");
        interfaceC1240890iHs.e(StringBuilderCache.release(sb), str, null);
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VVP_");
        sb.append(tag);
        interfaceC1240890iHs.i(StringBuilderCache.release(sb), str);
    }
}
