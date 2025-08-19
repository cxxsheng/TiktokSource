package com.ss.android.ugc.aweme.feed.avatar_entrance.ab;

import X.C816150VtC;
import X.C816160VtD;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_common_avatar_entrance")
/* loaded from: classes13.dex */
public final class FeedCommonAvatarEntranceExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C816150VtC LIZ = new C816150VtC(false, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(526));

    public static boolean LIZ() {
        C816160VtD c816160VtDLIZ;
        C816150VtC c816150VtC = (C816150VtC) LIZIZ.getValue();
        if (c816150VtC != null && (c816160VtDLIZ = c816150VtC.LIZ()) != null && c816160VtDLIZ.LIZIZ() && LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        C816150VtC c816150VtC = (C816150VtC) LIZIZ.getValue();
        if (c816150VtC != null && c816150VtC.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        C816160VtD c816160VtDLIZJ;
        C816150VtC c816150VtC = (C816150VtC) LIZIZ.getValue();
        if (c816150VtC != null && (c816160VtDLIZJ = c816150VtC.LIZJ()) != null && c816160VtDLIZJ.LIZIZ() && LIZIZ()) {
            return true;
        }
        return false;
    }
}
