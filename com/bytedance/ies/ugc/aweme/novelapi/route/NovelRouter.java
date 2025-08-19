package com.bytedance.ies.ugc.aweme.novelapi.route;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.novelapi.NovelPluginUtil;
import com.bytedance.router.route.IRouteAction;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS102S1200000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NovelRouter implements IRouteAction {
    public static final a Companion = new a();

    public static final class a {
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (context != null && str != null) {
            Lazy lazy = NovelPluginUtil.LIZ;
            NovelPluginUtil.LIZ(new ALambdaS102S1200000_20(str, context, extra, 1), AFLambdaS415S0000000_2.get$arr$(15), context, "route", str, null);
            return null;
        }
        return null;
    }
}
