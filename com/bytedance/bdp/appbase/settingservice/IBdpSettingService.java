package com.bytedance.bdp.appbase.settingservice;

import X.C492250JCa;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IBdpSettingService extends IBdpService {
    public static final C492250JCa Companion = new Object() { // from class: X.0JCa
    };

    JSONArray getExceptionPopupRegex();

    JSONObject getMiniAppSetting();

    JSONObject getMiniAppSetting(String... strArr);

    JSONObject getMiniGameSetting(String... strArr);

    JSONObject getNetRespFilterSettings();

    int getPopupDetectionSettings();

    void updateMiniAppSettings(String str, boolean z, boolean z2, long j);

    void updateMiniGameSettings(String str, boolean z, boolean z2, long j);
}
