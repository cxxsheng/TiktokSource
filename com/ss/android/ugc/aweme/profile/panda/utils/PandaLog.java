package com.ss.android.ugc.aweme.profile.panda.utils;

import X.InterfaceC1240890iHs;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PandaLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1340));

    @JvmStatic
    public static final void LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PANDA_");
        sb.append(tag);
        interfaceC1240890iHs.e(StringBuilderCache.release(sb), str, null);
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PANDA_");
        sb.append(tag);
        interfaceC1240890iHs.i(StringBuilderCache.release(sb), str);
    }

    @JvmStatic
    public static final void LIZJ(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PANDA_");
        sb.append(tag);
        interfaceC1240890iHs.e(StringBuilderCache.release(sb), str, th);
    }
}
