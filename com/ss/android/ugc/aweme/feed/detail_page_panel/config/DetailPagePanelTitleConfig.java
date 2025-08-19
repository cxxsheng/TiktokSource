package com.ss.android.ugc.aweme.feed.detail_page_panel.config;

import X.C1080410e72;
import X.C1700380uEz;
import X.C779710UbW;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.InteractiveConfig;
import com.ss.ugc.aweme.SeriesInteractive;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("detail_page_panel_title_config")
/* loaded from: classes20.dex */
public final class DetailPagePanelTitleConfig {

    @Group(isDefault = true, value = "默认")
    public static final C779710UbW LIZ = new C779710UbW(MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_follow", "看作者更多更新"), TuplesKt.to("homepage_hot", "相关推荐")), MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_follow", "看作者更多更新"), TuplesKt.to("homepage_hot", "相关推荐")));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(301));

    public static String LIZ(Aweme aweme, String str) {
        Map<String, String> mapLIZ;
        String str2;
        SeriesStructV2 seriesStructV2;
        SeriesInteractive seriesInteractive;
        SeriesInteractive seriesInteractive2;
        InteractiveConfig interactiveConfig;
        String str3;
        if (C1700380uEz.LIZ(aweme)) {
            if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesInteractive = seriesStructV2.seriesInteractive) != null && seriesInteractive.enableConfig) {
                SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
                if (seriesStructV22 == null || (seriesInteractive2 = seriesStructV22.seriesInteractive) == null || (interactiveConfig = seriesInteractive2.interactiveConfig) == null || (str3 = interactiveConfig.recommendationModuleTitleCopy) == null) {
                    return "相关推荐";
                }
                return str3;
            }
            return "短剧推荐";
        }
        if (C1080410e72.LIZ(aweme) || str == null || (mapLIZ = ((C779710UbW) LIZIZ.getValue()).LIZ()) == null || (str2 = mapLIZ.get(str)) == null) {
            return "相关推荐";
        }
        return str2;
    }
}
