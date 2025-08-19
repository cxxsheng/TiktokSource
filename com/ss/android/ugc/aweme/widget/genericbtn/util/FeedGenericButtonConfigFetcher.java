package com.ss.android.ugc.aweme.widget.genericbtn.util;

import X.C1HHM;
import com.bytedance.ies.abmock.SettingsManager;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FeedGenericButtonConfigFetcher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.widget.genericbtn.util.FeedGenericButtonConfigFetcher$genericButtonConfigsJSON$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            Object valueSafely = SettingsManager.getInstance().getValueSafely("generic_button_configs", JsonObject.class, null);
            if (!(valueSafely instanceof JsonObject)) {
                return null;
            }
            return (JsonObject) valueSafely;
        }
    });
    public static final Map<String, C1HHM> LIZIZ = new LinkedHashMap();
}
