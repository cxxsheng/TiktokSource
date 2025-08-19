package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C1B4P;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("ml_banner_cover_preload")
/* loaded from: classes42.dex */
public final class MLBannerCoverPreloadExp {

    @Group(isDefault = true, value = "默认值")
    public static final C1B4P LIZ = new C1B4P(0, 6, 5000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(431));

    public static boolean LIZ() {
        if (((C1B4P) LIZIZ.getValue()).LIZ() == 1 && !IPadCommonServiceDelegate.INSTANCE.isPad() && !PageLayoutSetting.LIZ()) {
            return true;
        }
        return false;
    }
}
