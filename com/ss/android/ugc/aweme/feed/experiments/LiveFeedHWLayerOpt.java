package com.ss.android.ugc.aweme.feed.experiments;

import X.C922310a02;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_feed_hwlayer_opt")
/* loaded from: classes16.dex */
public final class LiveFeedHWLayerOpt {

    @Group(isDefault = true, value = "本地配置")
    public static final C922310a02 LIZ = new C922310a02();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(782));

    public static final C922310a02 LIZ() {
        return (C922310a02) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ().LIZ() && LIZ().LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ().LIZ() && LIZ().LIZIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (LIZ().LIZ() && LIZ().LJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ() {
        if (LIZ().LIZ() && LIZ().LJFF()) {
            return true;
        }
        return false;
    }
}
