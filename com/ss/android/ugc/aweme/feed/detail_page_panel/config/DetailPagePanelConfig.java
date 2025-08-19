package com.ss.android.ugc.aweme.feed.detail_page_panel.config;

import X.C816200VtH;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("detail_page_panel_config")
/* loaded from: classes13.dex */
public final class DetailPagePanelConfig {

    @Group(isDefault = true, value = "默认")
    public static final C816200VtH LIZ = new C816200VtH(0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(531));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(530));

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    @Deprecated(message = "无法判断 aweme", replaceWith = @ReplaceWith(expression = "DetailPagePanelProxy.isAwemeValidForRelatedRecommend", imports = {}))
    public static boolean LIZ(String str) {
        if (LIZIZ() && DetailPagePanelProxy.LIZLLL(str)) {
            return true;
        }
        return false;
    }
}
