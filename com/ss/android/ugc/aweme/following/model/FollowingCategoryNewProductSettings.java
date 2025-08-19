package com.ss.android.ugc.aweme.following.model;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("following_category_product")
/* loaded from: classes.dex */
public final class FollowingCategoryNewProductSettings {
    public static final Lazy LIZ;
    public static final String LIZIZ;

    static {
        String str;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((FollowingCategoryNewProductSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.following.model.FollowingCategoryNewProductSettings$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return SettingsManager.getInstance().getStringValue("following_category_product", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Fclient_ecom_shop_list%2Fapp%2Ftemplate.js&should_full_screen=1&hide_nav_bar=1&shop_list_type=1&web_bg_color=%23FFFFFFFF&status_bar_bg_color=%23FFFFFFFF&status_bar_color=black");
            }
        });
        LIZ = lazy;
        if (TextUtils.isEmpty((String) lazy.getValue())) {
            str = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Fclient_ecom_shop_list%2Fapp%2Ftemplate.js&should_full_screen=1&hide_nav_bar=1&shop_list_type=1&web_bg_color=%23FFFFFFFF&status_bar_bg_color=%23FFFFFFFF&status_bar_color=black";
        } else {
            str = (String) lazy.getValue();
        }
        LIZIZ = str;
    }
}
