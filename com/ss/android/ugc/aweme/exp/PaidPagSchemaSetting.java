package com.ss.android.ugc.aweme.exp;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("has_paid_page_schema")
/* loaded from: classes.dex */
public final class PaidPagSchemaSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PaidPagSchemaSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.exp.PaidPagSchemaSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("has_paid_page_schema", "sslocal://annie_redirect?entry=revisit_scene_charge_list");
            if (stringValue == null) {
                return "sslocal://annie_redirect?entry=revisit_scene_charge_list";
            }
            return stringValue;
        }
    });
}
