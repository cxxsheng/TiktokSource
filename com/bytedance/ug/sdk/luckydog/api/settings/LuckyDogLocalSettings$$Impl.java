package com.bytedance.ug.sdk.luckydog.api.settings;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.internal.InstanceCreator;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes52.dex */
public class LuckyDogLocalSettings$$Impl implements LuckyDogLocalSettings {
    public static final Gson GSON = new Gson();
    public final ConcurrentHashMap<String, Object> mCachedSettings = new ConcurrentHashMap<>();
    public final InstanceCreator mInstanceCreator = new InstanceCreator() { // from class: X.0Aww
        @Override // com.bytedance.news.common.settings.internal.InstanceCreator
        public final <T> T create(Class<T> cls) {
            return null;
        }
    };
    public Storage mStorage;

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public String getBdnEnv() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_bdn_evn")) {
            return this.mStorage.getString("key_bdn_evn");
        }
        return "";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public String getColdPopData() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_cold_pop_data")) {
            return this.mStorage.getString("key_cold_pop_data");
        }
        return "";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public int getColdRequestFailTimes() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_cold_request_fail_times")) {
            return this.mStorage.getInt("key_cold_request_fail_times");
        }
        return 0;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public String getDynamicSettings() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_dynamic_setttings")) {
            return this.mStorage.getString("key_dynamic_setttings");
        }
        return "";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public long getLastServerTime() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_last_server_time")) {
            return this.mStorage.getLong("key_last_server_time");
        }
        return 0L;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public String getPollSettings() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_poll_settings")) {
            return this.mStorage.getString("key_poll_settings");
        }
        return "";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public String getPollSettingsDg() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_poll_settings_dg")) {
            return this.mStorage.getString("key_poll_settings_dg");
        }
        return "";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public String getStaticSettings() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_static_settings")) {
            return this.mStorage.getString("key_static_settings");
        }
        return "";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public long getTimeInterval() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_time_interval")) {
            return this.mStorage.getLong("key_time_interval");
        }
        return 0L;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public long getTimeManagerOldBoot() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_boot_time")) {
            return this.mStorage.getLong("key_boot_time");
        }
        return 0L;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public String getColdPopupSet() {
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_cold_popup_set")) {
            try {
                return (String) GSON.fromJson(this.mStorage.getString("key_cold_popup_set"), new TypeToken<String>() { // from class: X.0Awy
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.LuckyDogLocalSettings$$Impl", "getColdPopupSet", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return "";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public LinkedHashSet<String> getNotificationSet() {
        LinkedHashSet<String> linkedHashSet;
        if (this.mCachedSettings.containsKey("key_notification_set")) {
            return (LinkedHashSet) this.mCachedSettings.get("key_notification_set");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_notification_set")) {
            try {
                linkedHashSet = (LinkedHashSet) GSON.fromJson(this.mStorage.getString("key_notification_set"), new TypeToken<LinkedHashSet<String>>() { // from class: X.0Awv
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.LuckyDogLocalSettings$$Impl", "getNotificationSet", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet == null) {
            return linkedHashSet;
        }
        this.mCachedSettings.put("key_notification_set", linkedHashSet);
        return linkedHashSet;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public LinkedHashSet<String> getPopupSet() {
        LinkedHashSet<String> linkedHashSet;
        if (this.mCachedSettings.containsKey("key_popup_set")) {
            return (LinkedHashSet) this.mCachedSettings.get("key_popup_set");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_popup_set")) {
            try {
                linkedHashSet = (LinkedHashSet) GSON.fromJson(this.mStorage.getString("key_popup_set"), new TypeToken<LinkedHashSet<String>>() { // from class: X.0Awt
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.LuckyDogLocalSettings$$Impl", "getPopupSet", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet == null) {
            return linkedHashSet;
        }
        this.mCachedSettings.put("key_popup_set", linkedHashSet);
        return linkedHashSet;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public LinkedHashSet<Long> getReceivePopupIdSet() {
        LinkedHashSet<Long> linkedHashSet;
        if (this.mCachedSettings.containsKey("key_receive_popup_id_set")) {
            return (LinkedHashSet) this.mCachedSettings.get("key_receive_popup_id_set");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_receive_popup_id_set")) {
            try {
                linkedHashSet = (LinkedHashSet) GSON.fromJson(this.mStorage.getString("key_receive_popup_id_set"), new TypeToken<LinkedHashSet<Long>>() { // from class: X.0Aws
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.LuckyDogLocalSettings$$Impl", "getReceivePopupIdSet", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet == null) {
            return linkedHashSet;
        }
        this.mCachedSettings.put("key_receive_popup_id_set", linkedHashSet);
        return linkedHashSet;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public LinkedHashSet<Long> getShownLottieIdSet() {
        LinkedHashSet<Long> linkedHashSet;
        if (this.mCachedSettings.containsKey("key_shown_lottie_id_set")) {
            return (LinkedHashSet) this.mCachedSettings.get("key_shown_lottie_id_set");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_shown_lottie_id_set")) {
            try {
                linkedHashSet = (LinkedHashSet) GSON.fromJson(this.mStorage.getString("key_shown_lottie_id_set"), new TypeToken<LinkedHashSet<Long>>() { // from class: X.0Awx
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.LuckyDogLocalSettings$$Impl", "getShownLottieIdSet", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet == null) {
            return linkedHashSet;
        }
        this.mCachedSettings.put("key_shown_lottie_id_set", linkedHashSet);
        return linkedHashSet;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public LinkedHashSet<Long> getShownNotificationIdSet() {
        LinkedHashSet<Long> linkedHashSet;
        if (this.mCachedSettings.containsKey("key_shown_notification_id_set")) {
            return (LinkedHashSet) this.mCachedSettings.get("key_shown_notification_id_set");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_shown_notification_id_set")) {
            try {
                linkedHashSet = (LinkedHashSet) GSON.fromJson(this.mStorage.getString("key_shown_notification_id_set"), new TypeToken<LinkedHashSet<Long>>() { // from class: X.0Awu
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.LuckyDogLocalSettings$$Impl", "getShownNotificationIdSet", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet == null) {
            return linkedHashSet;
        }
        this.mCachedSettings.put("key_shown_notification_id_set", linkedHashSet);
        return linkedHashSet;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public LinkedHashSet<Long> getShownPopupIdSet() {
        LinkedHashSet<Long> linkedHashSet;
        if (this.mCachedSettings.containsKey("key_shown_popup_id_set")) {
            return (LinkedHashSet) this.mCachedSettings.get("key_shown_popup_id_set");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("key_shown_popup_id_set")) {
            try {
                linkedHashSet = (LinkedHashSet) GSON.fromJson(this.mStorage.getString("key_shown_popup_id_set"), new TypeToken<LinkedHashSet<Long>>() { // from class: X.0Awr
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.LuckyDogLocalSettings$$Impl", "getShownPopupIdSet", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet == null) {
            return linkedHashSet;
        }
        this.mCachedSettings.put("key_shown_popup_id_set", linkedHashSet);
        return linkedHashSet;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setBdnEnv(String str) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_bdn_evn", str);
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setColdPopData(String str) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_cold_pop_data", str);
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setColdRequestFailTimes(int i) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putInt("key_cold_request_fail_times", i);
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setDynamicSettings(String str) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_dynamic_setttings", str);
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setLastServerTime(long j) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putLong("key_last_server_time", j);
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setPollSettings(String str) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_poll_settings", str);
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setPollSettingsDg(String str) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_poll_settings_dg", str);
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setStaticSettings(String str) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_static_settings", str);
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setTimeInterval(long j) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putLong("key_time_interval", j);
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setTimeManagerOldBoot(long j) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putLong("key_boot_time", j);
            this.mStorage.apply();
        }
    }

    public LuckyDogLocalSettings$$Impl(Storage storage) {
        this.mStorage = storage;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setColdPopupSet(String str) {
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_cold_popup_set", GsonProtectorUtils.toJson(GSON, str));
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setNotificationSet(LinkedHashSet<String> linkedHashSet) {
        this.mCachedSettings.remove("key_notification_set");
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_notification_set", GsonProtectorUtils.toJson(GSON, linkedHashSet));
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setPopupSet(LinkedHashSet<String> linkedHashSet) {
        this.mCachedSettings.remove("key_popup_set");
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_popup_set", GsonProtectorUtils.toJson(GSON, linkedHashSet));
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setReceivePopupIdSet(LinkedHashSet<Long> linkedHashSet) {
        this.mCachedSettings.remove("key_receive_popup_id_set");
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_receive_popup_id_set", GsonProtectorUtils.toJson(GSON, linkedHashSet));
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setShownLottieIdSet(LinkedHashSet<Long> linkedHashSet) {
        this.mCachedSettings.remove("key_shown_lottie_id_set");
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_shown_lottie_id_set", GsonProtectorUtils.toJson(GSON, linkedHashSet));
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setShownNotificationIdSet(LinkedHashSet<Long> linkedHashSet) {
        this.mCachedSettings.remove("key_shown_notification_id_set");
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_shown_notification_id_set", GsonProtectorUtils.toJson(GSON, linkedHashSet));
            this.mStorage.apply();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings
    public void setShownPopupIdSet(LinkedHashSet<Long> linkedHashSet) {
        this.mCachedSettings.remove("key_shown_popup_id_set");
        Storage storage = this.mStorage;
        if (storage != null) {
            storage.putString("key_shown_popup_id_set", GsonProtectorUtils.toJson(GSON, linkedHashSet));
            this.mStorage.apply();
        }
    }
}
