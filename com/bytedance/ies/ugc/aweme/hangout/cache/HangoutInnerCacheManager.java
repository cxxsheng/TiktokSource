package com.bytedance.ies.ugc.aweme.hangout.cache;

import X.C1758320vkR;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import io.reactivex.Observable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HangoutInnerCacheManager {
    public static final HangoutInnerCacheManager LIZ = new HangoutInnerCacheManager();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;

    public static CopyOnWriteArrayList LIZ() {
        return (CopyOnWriteArrayList) LIZJ.getValue();
    }

    public static C1758320vkR LIZIZ() {
        return (C1758320vkR) LIZIZ.getValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(47));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(46));
    }

    public static void LIZLLL() {
        if (LIZLLL && !LJ) {
            LJ = true;
            HangoutFeedRequestParam.Companion.getClass();
            HangoutFeedRequestParam hangoutFeedRequestParam = new HangoutFeedRequestParam();
            hangoutFeedRequestParam.sourceType(5);
            hangoutFeedRequestParam.add("is_cache", 1);
            hangoutFeedRequestParam.locationPermission(SimpleLocationHelper.Companion.isLocationEnabled());
            if (C2CommonParamExp.LIZ()) {
                hangoutFeedRequestParam.addUseCacheType(1);
            }
            hangoutFeedRequestParam.count(LIZIZ().LIZIZ);
            hangoutFeedRequestParam.updateRequestStartTime();
            Observable map = HangoutFeedApi.LIZ(hangoutFeedRequestParam).map(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(hangoutFeedRequestParam, 1), 1));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            CommonUtilsKt.LJIJ(map).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(hangoutFeedRequestParam, 2), 5), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(hangoutFeedRequestParam, 3), 5));
        }
    }

    public static boolean LIZJ(Aweme aweme) {
        HangoutClientExtra hangoutClientExtra;
        int value;
        if (aweme == null || (hangoutClientExtra = aweme.getHangoutClientExtra()) == null || 1 > (value = hangoutClientExtra.LIZ().getValue()) || value >= 3) {
            return false;
        }
        return true;
    }
}
