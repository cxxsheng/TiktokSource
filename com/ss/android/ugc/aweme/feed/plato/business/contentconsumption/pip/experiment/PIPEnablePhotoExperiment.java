package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("feed_pip_enable_photo_ab")
/* loaded from: classes28.dex */
public final class PIPEnablePhotoExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(371));
    public static final Lazy LIZIZ = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(368));
    public static final Lazy LIZJ = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(369));
    public static final Lazy LIZLLL = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(370));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
