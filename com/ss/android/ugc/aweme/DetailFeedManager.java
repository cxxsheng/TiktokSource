package com.ss.android.ugc.aweme;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DetailFeedManager {
    public static final DetailFeedManager LIZ = new DetailFeedManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(3));

    public static DetailFeedService LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DetailFeedService) value;
    }

    public static boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZ().isDetailActivity(context);
    }

    @JvmStatic
    public static final boolean LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LIZ.getClass();
        return LIZ().preloadView(activity, 1, 1);
    }

    @JvmStatic
    public static final Aweme LIZLLL(String str, String str2) {
        LIZ.getClass();
        return LIZ().queryAweme(str, str2);
    }
}
