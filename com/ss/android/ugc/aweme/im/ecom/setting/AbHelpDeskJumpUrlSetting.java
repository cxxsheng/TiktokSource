package com.ss.android.ugc.aweme.im.ecom.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("slide_bar_help_desk_jump_url")
/* loaded from: classes.dex */
public final class AbHelpDeskJumpUrlSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AbHelpDeskJumpUrlSetting$jumpUrl$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.ecom.setting.AbHelpDeskJumpUrlSetting$jumpUrl$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("slide_bar_help_desk_jump_url", "aweme://webview?hide_back_button=1&url=https%3A%2F%2Fhelpdesk.bytedance.com%2Fsites%2Fstandalone%2Fhelpcenter%2Fhome-aweme%2Findex.html%3Fbiz_id%3D12%26hide_nav_bar%3D1%26should_full_screen%3D1%26hotlineSolution%3D4%26rifle_mega_object_id%3Dfcf9d457-ad92-479f-822e-aa5f197336f8%26font_scale%3D1.15%26hide_loading%3D1&hide_bar=1&hide_back_close=1&disable_bounces=1&hide_back=1&hide_nav_bar=1&disable_bounce=1&bounce_disable=1&status_bar_color=black&hide_loading=1");
            if (stringValue == null) {
                Lazy lazy = AbHelpDeskJumpUrlSetting.LIZ;
                return "aweme://webview?hide_back_button=1&url=https%3A%2F%2Fhelpdesk.bytedance.com%2Fsites%2Fstandalone%2Fhelpcenter%2Fhome-aweme%2Findex.html%3Fbiz_id%3D12%26hide_nav_bar%3D1%26should_full_screen%3D1%26hotlineSolution%3D4%26rifle_mega_object_id%3Dfcf9d457-ad92-479f-822e-aa5f197336f8%26font_scale%3D1.15%26hide_loading%3D1&hide_bar=1&hide_back_close=1&disable_bounces=1&hide_back=1&hide_nav_bar=1&disable_bounce=1&bounce_disable=1&status_bar_color=black&hide_loading=1";
            }
            return stringValue;
        }
    });
}
