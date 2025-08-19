package com.ss.android.ugc.aweme.longvideoplus.highlights;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("long_video_highlight_panel_schema")
/* loaded from: classes.dex */
public final class LongVideoHighlightPanelSchema {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LongVideoHighlightPanelSchema$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.longvideoplus.highlights.LongVideoHighlightPanelSchema$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("long_video_highlight_panel_schema", "sslocal://annie_redirect?entry=highlight_panel");
            if (stringValue == null) {
                Lazy lazy = LongVideoHighlightPanelSchema.LIZ;
                return "sslocal://annie_redirect?entry=highlight_panel";
            }
            return stringValue;
        }
    });
}
