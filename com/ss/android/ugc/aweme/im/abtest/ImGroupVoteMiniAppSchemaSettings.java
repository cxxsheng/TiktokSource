package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_group_vote_miniapp_schema")
/* loaded from: classes.dex */
public final class ImGroupVoteMiniAppSchemaSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImGroupVoteMiniAppSchemaSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImGroupVoteMiniAppSchemaSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("im_group_vote_miniapp_schema", "sslocal://microapp?app_id=tted1b9ba67223efaa01&bdp_log=%7B%22launch_from%22%3A%22imcs%22%2C%22location%22%3A%22vote_mp%22%7D&launch_config=%7B%22xscreen_config%22%3A%7B%22capsule_button_type%22%3A0%2C%22dimming%22%3A1%2C%22drag_down%22%3A0%2C%22drag_up%22%3A0%2C%22offset_view_when_keyboard_show%22%3A1%2C%22rate%22%3A0.6%2C%22second_full_screen%22%3A0%2C%22top_nav_bar%22%3A1%2C%22top_radius%22%3A12%7D%7D&launch_mode=hostStack&scene=028001&start_page=pages%2Findex%2Findex&version=v2&version_type=current&bdpsum=480b958");
        }
    });
}
