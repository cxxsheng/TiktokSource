package com.bytedance.ug.sdk.luckydog.api.util;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes19.dex */
public class SharePrefHelper {
    public static final Map<String, SharePrefHelper> LIZJ = new HashMap();
    public final SharedPreferences LIZ;
    public final String LIZIZ;

    public static SharePrefHelper getInstance() {
        return getInstance("luckydog_sdk_config.prefs");
    }

    public final void LIZJ(String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(str);
            editorEdit.apply();
        }
    }

    public final void LIZIZ(String str) {
        ILuckyDogService iLuckyDogService;
        if (!TextUtils.isEmpty(this.LIZIZ) && (iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class)) != null) {
            iLuckyDogService.LJJJJL(this.LIZIZ, str);
        }
    }

    public SharePrefHelper(String str) {
        this.LIZIZ = "";
        try {
            this.LIZ = KevaSpAopHook.getSharedPreferences(LuckyDogApiConfigManager.INSTANCE.getAppContext(), str, 0);
            this.LIZIZ = str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.SharePrefHelper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static SharePrefHelper getInstance(String str) {
        SharePrefHelper sharePrefHelper;
        Map<String, SharePrefHelper> map = LIZJ;
        SharePrefHelper sharePrefHelper2 = (SharePrefHelper) ((HashMap) map).get(str);
        if (sharePrefHelper2 == null) {
            synchronized (SharePrefHelper.class) {
                sharePrefHelper = (SharePrefHelper) ((HashMap) map).get(str);
                if (sharePrefHelper == null) {
                    sharePrefHelper = new SharePrefHelper(str);
                    ((HashMap) map).put(str, sharePrefHelper);
                }
            }
            return sharePrefHelper;
        }
        return sharePrefHelper2;
    }

    public int getPref(String str, int i) {
        if (this.LIZ != null) {
            LIZIZ(str);
            return this.LIZ.getInt(str, i);
        }
        return i;
    }

    public final long LIZ(long j, String str) {
        if (this.LIZ != null) {
            LIZIZ(str);
            return this.LIZ.getLong(str, j);
        }
        return 0L;
    }

    public final void LIZLLL(long j, String str) {
        if (this.LIZ != null) {
            LIZIZ(str);
            SharedPreferences.Editor editorEdit = this.LIZ.edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
        }
    }

    public boolean getPref(String str, Boolean bool) {
        if (this.LIZ != null) {
            LIZIZ(str);
            return this.LIZ.getBoolean(str, bool.booleanValue());
        }
        return false;
    }

    public void setPref(String str, int i) {
        if (this.LIZ != null) {
            LIZIZ(str);
            SharedPreferences.Editor editorEdit = this.LIZ.edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        }
    }

    public String getPref(String str, String str2) {
        if (this.LIZ != null) {
            LIZIZ(str);
            return this.LIZ.getString(str, str2);
        }
        return "";
    }

    public void setPref(String str, boolean z) {
        if (this.LIZ != null) {
            LIZIZ(str);
            SharedPreferences.Editor editorEdit = this.LIZ.edit();
            editorEdit.putBoolean(str, z);
            editorEdit.apply();
        }
    }

    public void setPref(String str, String str2) {
        if (this.LIZ != null) {
            LIZIZ(str);
            SharedPreferences.Editor editorEdit = this.LIZ.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }
    }
}
