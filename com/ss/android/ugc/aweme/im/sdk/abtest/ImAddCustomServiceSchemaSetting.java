package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_customer_service_entry_chat_detail_schema")
/* loaded from: classes.dex */
public final class ImAddCustomServiceSchemaSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ImAddCustomServiceSchemaSetting$customServiceSchema$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("im_customer_service_entry_chat_detail_schema", "aweme://webview?hide_bar=1&hide_nav_bar=1&hide_back=1&hide_back_close=1&hide_back_button=1&bounce_disable=1&disable_bounce=1&disable_bounces=1&status_bar_color=white&should_full_screen=1&experimental_adjust_pan=1&experimental_fix_status_bar=1&url=https%3A%2F%2Flf3-csp.bytetos.com%2Fobj%2Fies-csp-resource%2Fies%2Fsummon_wap%2Fsummon_falcon%2Faweme%2Funite%2Fprod%2Findex.html%3Fapp_id%3D10001%26channel%3D1%26entrance%3DIM1128-1450%26should_full_screen%3D1%26experimental_adjust_pan%3D1%26experimental_fix_status_bar%3D1");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
