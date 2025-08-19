package com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("debug_als_private_component_names")
/* loaded from: classes.dex */
public final class DebugAlsPrivateComponentNamesSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DebugAlsPrivateComponentNamesSetting$privateComponents$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.DebugAlsPrivateComponentNamesSetting$privateComponents$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("debug_als_private_component_names", "ALSInternalLazyHelperComponent,ToolsFrescoMonitorComponent,BrightnessEnhanceComponent");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
