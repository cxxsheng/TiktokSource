package com.bytedance.bdlocation.traceroute.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes52.dex */
public class TraceRouterCache {
    public static TraceRouterCache instance;
    public SharedPreferences mSharedPreferences;

    private boolean getBooleanValue(String str) {
        return this.mSharedPreferences.getBoolean(str, false);
    }

    private int getIntValue(String str) {
        return this.mSharedPreferences.getInt(str, 0);
    }

    public TraceRouterCache(Context context) {
        this.mSharedPreferences = KevaSpAopHook.getSharedPreferences(context, "TraceRouterCache", 0);
    }

    private String getStringValue(String str) {
        return this.mSharedPreferences.getString(str, "");
    }

    public long getLongValue(String str) {
        return this.mSharedPreferences.getLong(str, 0L);
    }

    public static TraceRouterCache getInstance(Context context) {
        if (instance == null) {
            synchronized (TraceRouterCache.class) {
                if (instance == null) {
                    instance = new TraceRouterCache(context);
                }
            }
        }
        return instance;
    }

    private void setBooleanValue(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    private void setIntValue(String str, int i) {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    private void setStringValue(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public void setLongValue(String str, long j) {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }
}
