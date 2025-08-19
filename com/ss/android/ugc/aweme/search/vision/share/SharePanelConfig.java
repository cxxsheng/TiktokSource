package com.ss.android.ugc.aweme.search.vision.share;

import X.C021K;
import X.C439201gZ;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("photo_search_share_panel_config")
/* loaded from: classes.dex */
public final class SharePanelConfig {
    public static final SharePanelConfig LIZ = new SharePanelConfig();

    @Group(isDefault = true, value = "默认空")
    public static final Set<C439201gZ> LIZIZ = SetsKt__SetsKt.mutableSetOf(new C439201gZ("ecom_photo_search_goods_feed_screen_shot", CollectionsKt__CollectionsKt.mutableListOf(new C021K("photo_search_share_icon", "分享截图", 1, null, 3, "share"))), new C439201gZ("ecom_photo_search_product_detail_screen_shot", CollectionsKt__CollectionsKt.mutableListOf(new C021K("photo_search_identify_icon", "识别图片", 1, "aweme://search/photo?search_channel=ecom_mms_sim_product&search_entrance=ecom_photo_search_screen_shot_panel&enter_method=ecom_photo_search_screen_shot_panel", 3, "identify"), new C021K("photo_search_share_icon", "分享截图", 1, null, 2, "share"), new C021K("photo_search_feedback_icon", "功能反馈", 1, "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Fhaohuo.jinritemai.com%2Fecommerce%2Ftrade%2Fweb%2Fpages%2Ffeedback?promotion_id=cpromotion_id&hide_nav_bar=1&trans_status_bar=1&new_same_button=true", 1, "feedback"))), new C439201gZ("ecom_photo_search_product_detail_gallery_screen_shot", CollectionsKt__CollectionsKt.mutableListOf(new C021K("photo_search_identify_icon", "识别图片", 1, "aweme://search/photo?search_channel=ecom_mms_sim_product&search_entrance=ecom_photo_search_gallery_screen_shot_panel&enter_method=ecom_photo_search_gallery_screen_shot_panel", 3, "identify"), new C021K("photo_search_share_icon", "分享截图", 1, null, 2, "share"), new C021K("photo_search_feedback_icon", "功能反馈", 1, "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Fhaohuo.jinritemai.com%2Fecommerce%2Ftrade%2Fweb%2Fpages%2Ffeedback?promotion_id=cpromotion_id&hide_nav_bar=1&trans_status_bar=1&new_same_button=true", 1, "feedback"))));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SharePanelConfig$config$2) new Function0<Set<? extends C439201gZ>>() { // from class: com.ss.android.ugc.aweme.search.vision.share.SharePanelConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends C439201gZ> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Set<C439201gZ> set = SharePanelConfig.LIZIZ;
            Set<? extends C439201gZ> set2 = (Set) settingsManager.getValueSafely("photo_search_share_panel_config", Set.class, set);
            if (set2 == null) {
                SharePanelConfig.LIZ.getClass();
                return set;
            }
            return set2;
        }
    });
}
