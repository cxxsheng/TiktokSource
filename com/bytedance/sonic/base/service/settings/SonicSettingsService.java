package com.bytedance.sonic.base.service.settings;

import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface SonicSettingsService extends SonicService {

    public static final class DefaultImpls {
        public static void onDestroy(SonicSettingsService sonicSettingsService) {
            SonicService.DefaultImpls.onDestroy(sonicSettingsService);
        }

        public static void onInit(SonicSettingsService sonicSettingsService, SonicApp sonicApp) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            SonicService.DefaultImpls.onInit(sonicSettingsService, sonicApp);
        }

        public static void onPause(SonicSettingsService sonicSettingsService) {
            SonicService.DefaultImpls.onPause(sonicSettingsService);
        }

        public static void onResume(SonicSettingsService sonicSettingsService) {
            SonicService.DefaultImpls.onResume(sonicSettingsService);
        }
    }

    @Deprecated(message = "should be removed")
    JSONArray arrayValueForKey(String str, JSONArray jSONArray);

    @Deprecated(message = "used once and should be removed")
    boolean boolValueForKey(String str, boolean z);

    JSONObject dictionaryValueForKey(String str, JSONObject jSONObject);

    @Deprecated(message = "should be removed")
    double doubleValueForKey(String str, double d);

    @Deprecated(message = "should be removed")
    int integerValueForKey(String str, int i);

    @Deprecated(message = "should be removed")
    String stringValueForKey(String str, String str2);
}
