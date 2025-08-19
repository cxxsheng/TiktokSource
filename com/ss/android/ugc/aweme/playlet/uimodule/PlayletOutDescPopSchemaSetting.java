package com.ss.android.ugc.aweme.playlet.uimodule;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("playlet_out_desc_pop_schema")
/* loaded from: classes.dex */
public final class PlayletOutDescPopSchemaSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PlayletOutDescPopSchemaSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.playlet.uimodule.PlayletOutDescPopSchemaSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("playlet_out_desc_pop_schema", "sslocal://annie_redirect?entry=playlet_episode_panel_popup&from=out_feed&hide_episode_tab=1");
            if (stringValue == null) {
                Lazy lazy = PlayletOutDescPopSchemaSetting.LIZ;
                return "sslocal://annie_redirect?entry=playlet_episode_panel_popup&from=out_feed&hide_episode_tab=1";
            }
            return stringValue;
        }
    });
}
