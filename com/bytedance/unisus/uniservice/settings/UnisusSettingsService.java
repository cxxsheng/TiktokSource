package com.bytedance.unisus.uniservice.settings;

import android.content.Context;
import com.bytedance.unisus.uniservice.IUnisusService;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class UnisusSettingsService implements IUnisusService {
    public final Context context;
    public final ConcurrentHashMap<String, UnisusSettings> settingsMap = new ConcurrentHashMap<>();

    public UnisusSettingsService(Context context) {
        this.context = context;
    }

    public final UnisusSettings get(String str) {
        UnisusSettings unisusSettings = this.settingsMap.get(str);
        if (unisusSettings == null) {
            synchronized (this.settingsMap) {
                unisusSettings = this.settingsMap.get(str);
                if (unisusSettings == null) {
                    unisusSettings = new UnisusSettings(this.context, str);
                    this.settingsMap.put(str, unisusSettings);
                }
            }
        }
        return unisusSettings;
    }
}
