package com.ss.android.ugc.aweme.lancet;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("js_error_config")
/* loaded from: classes.dex */
public final class JsErrorConfig {

    @Group(isDefault = true, value = "线上")
    public static final String DEFAULT = "groupon_lynx_detail_components,201;groupon_lynx_detail_general_components,201;groupon_lynx_detail_takeout_components,201;groupon_lynx_detail_trip_components,201;groupon_lynx_detail_components_secondary,201;";
    public static final JsErrorConfig INSTANCE = new JsErrorConfig();
    public static final Lazy Config$delegate = LazyKt__LazyJVMKt.lazy((JsErrorConfig$Config$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.lancet.JsErrorConfig$Config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "js_error_config", 31744, JsErrorConfig.DEFAULT);
        }
    });

    public final String getConfig() {
        return (String) Config$delegate.getValue();
    }
}
