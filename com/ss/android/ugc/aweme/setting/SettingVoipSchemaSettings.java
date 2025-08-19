package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("setting_voip_schema")
/* loaded from: classes.dex */
public final class SettingVoipSchemaSettings {

    @Group(isDefault = true, value = "default")
    public static final String DEFAULT = "";

    @Group(defaultIn = {1}, value = "抖音 voip schema")
    public static final String DEFAULT_DOUYIN = "aweme://webview_popup/?gravity=bottom&width_percent=100&disable_outside_click_close=0&height_percent=52&radius=20&close_by_gesture=1&mix_container_type=annie&mask_color=00000080&show_loading=0&url=https%3A%2F%2Fkefu.amemv.com%2Fhelpdesk%2Fhelpcenter%2Fportal_h5%2Fother_pages%2Fvoip-link%3Fentrance%3DPH1128-6";
    public static final SettingVoipSchemaSettings INSTANCE = new SettingVoipSchemaSettings();
    public static final Lazy schema$delegate = LazyKt__LazyJVMKt.lazy((SettingVoipSchemaSettings$schema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.SettingVoipSchemaSettings$schema$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                return ABManager.getInstance().getStringValue(true, "setting_voip_schema", 31744, SettingVoipSchemaSettings.DEFAULT_DOUYIN);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.SettingVoipSchemaSettings$schema$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
    });

    public final String getSchema() {
        Object value = schema$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final boolean hasVoipSchema() {
        if (getSchema().length() > 0) {
            return true;
        }
        return false;
    }
}
