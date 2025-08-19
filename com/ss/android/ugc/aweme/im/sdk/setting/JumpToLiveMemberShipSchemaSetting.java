package com.ss.android.ugc.aweme.im.sdk.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("jump_to_live_membership_schema")
/* loaded from: classes.dex */
public final class JumpToLiveMemberShipSchemaSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JumpToLiveMemberShipSchemaSetting$schemaPrefix$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.sdk.setting.JumpToLiveMemberShipSchemaSetting$schemaPrefix$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("jump_to_live_membership_schema", "aweme://webcast_lynxview?landscape_custom_gravity=1&type=fullscreen&gravity=bottom&height=5000&enable_latch=1&loader_name=forest&trans_status_bar=1&hide_nav_bar=1&container_bg_color=%23FFFFFF&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Ffansclub_lynx_douyin%2Fpages%2Fmain_entrance%2Ftemplate.js%3Fweb_bg_color%3D%252300000000%26out_room%3D1%26only_vip%3D1%26request_page%3Dim_other_fans%26anchor_id%3D");
        }
    });
}
