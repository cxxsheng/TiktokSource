package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("watch_history_popup_schema")
/* loaded from: classes13.dex */
public final class WatchHistoryPopupSchemaSetting {
    public static final WatchHistoryPopupSchemaSetting INSTANCE = new WatchHistoryPopupSchemaSetting();

    @Group("default")
    public static final String DEFAULT = "aweme://lynxview_popup/?popup_enter_type=bottom&height=279&close_by_mask=1&mask_color=00000080&use_gecko_first=1&channel=fe_lynx_history&bundle=popup/template.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_arch%2Ffe_lynx_history%2Fpopup%2Ftemplate.js";
    public static final Lazy schema$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(880));

    public final String getDEFAULT() {
        return DEFAULT;
    }

    public final String getSchema() {
        return (String) schema$delegate.getValue();
    }
}
