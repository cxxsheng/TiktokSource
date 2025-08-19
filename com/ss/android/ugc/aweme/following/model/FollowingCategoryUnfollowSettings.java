package com.ss.android.ugc.aweme.following.model;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("following_category_unfollow")
/* loaded from: classes.dex */
public final class FollowingCategoryUnfollowSettings {
    public static final Lazy LIZ;
    public static final String LIZIZ;

    static {
        String str;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((FollowingCategoryUnfollowSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.following.model.FollowingCategoryUnfollowSettings$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return SettingsManager.getInstance().getStringValue("following_category_unfollow", "aweme://lynxview?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Frelation_lynx_follow_batch_management%2Fpages%2Fhome%2Ftemplate.js&dynamic=1&use_bdx=1&hide_nav_bar=1&trans_status_bar=1&enable_font_scale=1&channel=relation_lynx_follow_batch_management&bundle=pages%2Fhome%2Ftemplate.js");
            }
        });
        LIZ = lazy;
        if (TextUtils.isEmpty((String) lazy.getValue())) {
            str = "aweme://lynxview?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Frelation_lynx_follow_batch_management%2Fpages%2Fhome%2Ftemplate.js&dynamic=1&use_bdx=1&hide_nav_bar=1&trans_status_bar=1&enable_font_scale=1&channel=relation_lynx_follow_batch_management&bundle=pages%2Fhome%2Ftemplate.js";
        } else {
            str = (String) lazy.getValue();
        }
        LIZIZ = str;
    }
}
