package com.bytedance.news.common.settings.internal;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.news.common.settings.SettingsConfigProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes37.dex */
public class MetaInfo {
    public static volatile MetaInfo INSTANCE;
    public SharedPreferences mSharedP;

    public String getLatestUpdateToken(String str) {
        return this.mSharedP.getString(convertKey("key_latest_update_token", str), "");
    }

    public String getStorageKeyUpdateToken(String str) {
        return this.mSharedP.getString(str, "");
    }

    public static MetaInfo getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (MetaInfo.class) {
                if (INSTANCE == null) {
                    INSTANCE = new MetaInfo(context);
                }
            }
        }
        return INSTANCE;
    }

    public boolean isOneSpMigrateDone(String str) {
        SharedPreferences sharedPreferences = this.mSharedP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_one_sp_migrate_");
        sb.append(str);
        return sharedPreferences.getBoolean(StringBuilderCache.release(sb), false);
    }

    public MetaInfo(Context context) {
        SettingsConfigProvider settingsConfigProvider = (SettingsConfigProvider) ServiceManager.getService(SettingsConfigProvider.class);
        if (settingsConfigProvider != null && settingsConfigProvider.getConfig() != null) {
            this.mSharedP = settingsConfigProvider.getConfig().getSharedPreferences(context, "__settings_meta.sp", 0, false);
        }
        if (this.mSharedP == null) {
            this.mSharedP = KevaSpAopHook.getSharedPreferences(context, "__settings_meta.sp", 0);
        }
    }

    public int getSettingsVersion(String str) {
        int iIntValue = 0;
        try {
            iIntValue = this.mSharedP.getInt(O.C("key_prefix_version_", str), 0);
            return iIntValue;
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.MetaInfo", "getSettingsVersion", "java/lang/ClassCastException", ProfileManager.VERSION);
            try {
                iIntValue = Integer.valueOf(this.mSharedP.getString(O.C("key_prefix_version_", str), "0")).intValue();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.news.com.set1.in.MetaInfo", "getSettingsVersion", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iIntValue;
        }
    }

    public void setOneSpMigrateDone(String str) {
        try {
            this.mSharedP.edit().putBoolean(O.C("key_one_sp_migrate_", str), true).apply();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.MetaInfo", "setOneSpMigrateDone", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public boolean needUpdate(String str, String str2) {
        return !getStorageKeyUpdateToken(str).equals(getLatestUpdateToken(str2));
    }

    public void setStorageKeyUpdateToken(String str, String str2) {
        this.mSharedP.edit().putString(str, str2).apply();
    }

    public static String convertKey(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public void setLatestUpdateToken(String str, String str2) {
        this.mSharedP.edit().putString(convertKey("key_latest_update_token", str2), str).apply();
    }

    public void setSettingsVersion(String str, int i) {
        try {
            this.mSharedP.edit().putInt(O.C("key_prefix_version_", str), i).apply();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.MetaInfo", "setSettingsVersion", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.mSharedP.edit().putString(O.C("key_prefix_version_", str), String.valueOf(i)).apply();
        }
    }
}
