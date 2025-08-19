package com.bytedance.bdp.appbase.settings;

import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpAppSettingsService extends IBdpService {
    SettingsResponse requestBdpSettings(Context context, SettingsRequest settingsRequest);
}
