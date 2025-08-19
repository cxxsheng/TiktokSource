package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("comment_report_lynx_url_settings")
/* loaded from: classes.dex */
public final class CommentReportStyleSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.comment.experiment.CommentReportStyleSetting$url$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("comment_report_lynx_url_settings", "aweme://lynxview_popup/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fies%2Fdouyin%2Freport%2Fdouyin_report%2Fpages%2Findex%2Ftemplate.js&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fies%2Fdouyin%2Freport%2Fdouyin_report%2Fpages%2Findex%2Ftemplate.js&channel=douyin_report&bundle=%2Fpages%2Findex%2Ftemplate.js&hide_nav_bar=true&should_full_screen=1&use_gecko_first=1&hide_source=1&keyboard_adjust=1&close_by_mask=1&close_by_gesture=1&mask_color=00000034&enter_from=comment_report&pipeline_id=203&enable_prefetch=1&loader_name=forest");
        }
    });
}
