package com.ss.android.ugc.aweme.feed.experiment;

import X.C0CX5;
import X.C19909712oO;
import X.C19909812oP;
import X.C1FRX;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("click_video_pre_render_opt")
/* loaded from: classes36.dex */
public final class ClickVideoPreOptExperiment {

    @Group(isDefault = true, value = "默认")
    public static final ClickVideoPreOptConfig LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;

    public static ClickVideoPreOptConfig LIZ() {
        return (ClickVideoPreOptConfig) LIZIZ.getValue();
    }

    static {
        ClickVideoPreOptConfig clickVideoPreOptConfig;
        if (C1FRX.LIZ()) {
            clickVideoPreOptConfig = new ClickVideoPreOptConfig(true, CollectionsKt__CollectionsJVMKt.listOf("homepage_mediumvideo"), null, new C19909712oO(false), new C19909812oP(false, false, 3, null), new C0CX5(0), false, false, true);
        } else {
            clickVideoPreOptConfig = new ClickVideoPreOptConfig(false, null, null, new C19909712oO(false), new C19909812oP(false, false, 3, null), new C0CX5(0), false, false, true);
        }
        LIZ = clickVideoPreOptConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(382));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(384));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(381));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(383));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(385));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(386));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(387));
    }

    public static boolean LIZIZ(String str) {
        if (str == null || !LIZ().getEnable()) {
            return false;
        }
        List<String> whiteList = LIZ().getWhiteList();
        if (whiteList != null && whiteList.contains("all")) {
            return true;
        }
        List<String> whiteList2 = LIZ().getWhiteList();
        if (whiteList2 == null || !whiteList2.contains(str)) {
            return false;
        }
        return true;
    }
}
