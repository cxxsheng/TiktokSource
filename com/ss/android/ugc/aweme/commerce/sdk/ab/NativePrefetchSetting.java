package com.ss.android.ugc.aweme.commerce.sdk.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("native_prefetch_enable")
/* loaded from: classes.dex */
public final class NativePrefetchSetting {
    public static final Lazy LIZ;

    static {
        new LinkedHashMap();
        LIZ = LazyKt__LazyJVMKt.lazy((NativePrefetchSetting$setting$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.ab.NativePrefetchSetting$setting$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JsonObject invoke() {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Lazy lazy = NativePrefetchSetting.LIZ;
                return (JsonObject) settingsManager.getValueSafely("native_prefetch_enable", JsonObject.class, null);
            }
        });
    }
}
