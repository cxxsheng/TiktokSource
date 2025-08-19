package com.ss.android.ugc.aweme.playlet.tab.exp;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("playlet_float_tips_reward_popup_schema")
/* loaded from: classes.dex */
public final class PlayletWidgetCoinSuccessDialogUrlSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PlayletWidgetCoinSuccessDialogUrlSetting$url$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.playlet.tab.exp.PlayletWidgetCoinSuccessDialogUrlSetting$url$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("playlet_float_tips_reward_popup_schema", "sslocal://polaris/lynxview_popup?surl=https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/luckycat/lynx/ug_widget_lynx_popup/popup/template.js&use_xbridge3=1&use_bullet_container=1&ug_activity_id=ug_widget_lynx_popup&dynamic_settings_keys=&static_settings_keys_decoded=activity_info.lynxPopup.activity_common.fe_resource&polling_settings_keys_decoded=&enable_dynamic_v8=1&bullet_storage_keys=&user_domain_storage_keys=__lynxPopup__boostify_storage_data&enable_animax=1&resize_duration=0");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
