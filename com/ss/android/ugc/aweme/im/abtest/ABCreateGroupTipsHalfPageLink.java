package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_create_group_float_panel_promise_link")
/* loaded from: classes.dex */
public final class ABCreateGroupTipsHalfPageLink {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABCreateGroupTipsHalfPageLink$link$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.abtest.ABCreateGroupTipsHalfPageLink$link$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("im_create_group_float_panel_promise_link", "aweme://hunter_popup/?channel=im_commerce_reactlynx&bundle=page_douyin_rules%2Ftemplate.js&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_reactlynx%2Fpage_douyin_rules%2Ftemplate.js&use_bullet_container=1&should_full_screen=1&enable_prefetch=1&popup_enter_type=bottom&height={height_replace_value}&radius={radius_replace_value}&aspect_ratio=1.5&mix_container_type=annie&resize_duration=0.5&hide_nav_bar=1&not_show_top_safe_area=1");
        }
    });
}
