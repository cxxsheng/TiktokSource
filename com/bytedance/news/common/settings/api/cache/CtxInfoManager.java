package com.bytedance.news.common.settings.api.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes37.dex */
public class CtxInfoManager {
    public static volatile CtxInfoManager sInstance;
    public final SharedPreferences mCtxInfoSp;

    public long geSettingsTime() {
        SharedPreferences sharedPreferences = this.mCtxInfoSp;
        if (sharedPreferences == null) {
            return 0L;
        }
        return sharedPreferences.getLong("key_settings_time", 0L);
    }

    public String getCtxInfo() {
        SharedPreferences sharedPreferences = this.mCtxInfoSp;
        if (sharedPreferences == null) {
            return "";
        }
        return sharedPreferences.getString("key_ctx_info", "");
    }

    public CtxInfoManager(Context context) {
        this.mCtxInfoSp = KevaSpAopHook.getSharedPreferences(context, "__ctx_info.sp", 0);
    }

    public static CtxInfoManager getInstance(Context context) {
        if (sInstance == null) {
            synchronized (CtxInfoManager.class) {
                if (sInstance == null) {
                    sInstance = new CtxInfoManager(context);
                }
            }
        }
        return sInstance;
    }

    public long geSdkSettingsTime(String str) {
        SharedPreferences sharedPreferences = this.mCtxInfoSp;
        if (sharedPreferences == null) {
            return 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_settings_time_");
        sb.append(str);
        return sharedPreferences.getLong(StringBuilderCache.release(sb), 0L);
    }

    public String getSdkCtxInfo(String str) {
        SharedPreferences sharedPreferences = this.mCtxInfoSp;
        if (sharedPreferences == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_ctx_info_");
        sb.append(str);
        return sharedPreferences.getString(StringBuilderCache.release(sb), "");
    }

    public synchronized void updateCtxInfo(String str) {
        this.mCtxInfoSp.edit().putString("key_ctx_info", str).apply();
    }

    public synchronized void updateSettingsTime(long j) {
        this.mCtxInfoSp.edit().putLong("key_settings_time", j).apply();
    }

    public synchronized void updateSdkCtxInfo(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.mCtxInfoSp.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_ctx_info_");
        sb.append(str);
        editorEdit.putString(StringBuilderCache.release(sb), str2).apply();
    }

    public synchronized void updateSdkSettingsTime(String str, long j) {
        SharedPreferences.Editor editorEdit = this.mCtxInfoSp.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_settings_time_");
        sb.append(str);
        editorEdit.putLong(StringBuilderCache.release(sb), j).apply();
    }
}
