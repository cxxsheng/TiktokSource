package com.ss.android.ugc.aweme.following.model;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("following_category_live")
/* loaded from: classes.dex */
public final class FollowingCategoryLiveSettings {
    public static final Lazy LIZ;
    public static final String LIZIZ;

    static {
        String str;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((FollowingCategoryLiveSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.following.model.FollowingCategoryLiveSettings$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return SettingsManager.getInstance().getStringValue("following_category_live", "aweme://lynxview/?channel=relation_lynx_follow_page_live&bundle=pages%2Flive%2Ftemplate.js&use_bdx=1&dynamic=1&title=%E6%AD%A3%E5%9C%A8%E7%9B%B4%E6%92%AD&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Frelation_lynx_follow_page_live%2Fpages%2Flive%2Ftemplate.js");
            }
        });
        LIZ = lazy;
        if (TextUtils.isEmpty((String) lazy.getValue())) {
            str = "aweme://lynxview/?channel=relation_lynx_follow_page_live&bundle=pages%2Flive%2Ftemplate.js&use_bdx=1&dynamic=1&title=%E6%AD%A3%E5%9C%A8%E7%9B%B4%E6%92%AD&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Frelation_lynx_follow_page_live%2Fpages%2Flive%2Ftemplate.js";
        } else {
            str = (String) lazy.getValue();
        }
        LIZIZ = str;
    }
}
