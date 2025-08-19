package com.ss.android.ugc.aweme.detail.ab;

import X.C038K;
import X.C038L;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("search_app_landing_config")
/* loaded from: classes12.dex */
public final class SearchAppBannerUriSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C038L LIZ = new C038L("aweme://lynxview/?channel=morphling_normal&bundle=search_app_detail_guide_bar/index/template.js&should_full_screen=1&hide_nav_bar=1&enable_font_scale=1&use_gecko_first=1&surl=http://10.92.91.215:8787/output/search_app_detail_guide_bar/index/template.js", null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(176));

    public static List LIZ() {
        List<String> listLIZ;
        C038K c038kLIZ;
        C038K c038kLIZ2;
        C038L c038l = (C038L) SettingsManager.getInstance().getValueSafely("search_app_landing_config", C038L.class, LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAppBannerUriSettings.getPkgList: pkgList=");
        if (c038l != null && (c038kLIZ2 = c038l.LIZ()) != null) {
            listLIZ = c038kLIZ2.LIZ();
        } else {
            listLIZ = null;
        }
        sb.append(listLIZ);
        sb.append(' ');
        StringBuilderCache.release(sb);
        if (c038l == null || (c038kLIZ = c038l.LIZ()) == null) {
            return null;
        }
        return c038kLIZ.LIZ();
    }

    public static String LIZIZ() {
        String strLIZIZ;
        C038L c038l = (C038L) SettingsManager.getInstance().getValueSafely("search_app_landing_config", C038L.class, LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAppBannerUriSettings.getUri: uriString=");
        if (c038l != null) {
            strLIZIZ = c038l.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append(' ');
        StringBuilderCache.release(sb);
        if (c038l == null) {
            return null;
        }
        return c038l.LIZIZ();
    }
}
