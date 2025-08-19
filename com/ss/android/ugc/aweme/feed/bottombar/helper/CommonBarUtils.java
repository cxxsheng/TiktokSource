package com.ss.android.ugc.aweme.feed.bottombar.helper;

import X.C1701660uH3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS489S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommonBarUtils {
    public static final Function3<BottomBarInfo, VideoItemParams, IBottomBarProvider, Map<Function0<Boolean>, String>> LIZ = AFLambdaS489S0000000_33.get$arr$(2);

    public static boolean LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams, IBottomBarProvider iBottomBarProvider) {
        Intrinsics.checkNotNullParameter(bottomBarInfo, "bottomBarInfo");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        for (Map.Entry<Function0<Boolean>, String> entry : LIZ.invoke(bottomBarInfo, videoItemParams, iBottomBarProvider).entrySet()) {
            if (!entry.getKey().invoke().booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hide by ");
                sb.append(entry.getValue());
                C1701660uH3.LIZ(StringBuilderCache.release(sb));
                return false;
            }
        }
        C1701660uH3.LIZ("visible!");
        return true;
    }
}
