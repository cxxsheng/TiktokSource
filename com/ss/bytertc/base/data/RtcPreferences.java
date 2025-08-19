package com.ss.bytertc.base.data;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.bytertc.engine.utils.LogUtil;
import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public class RtcPreferences {
    public static volatile RtcPreferences sInstance;
    public final SharedPreferences mSharedPreferences;

    private void clearCache() {
        this.mSharedPreferences.edit().clear().commit();
    }

    public static RtcPreferences getInstance() {
        return instance(ContextUtils.getApplicationContext());
    }

    public RtcPreferences(Context context) {
        this.mSharedPreferences = KevaSpAopHook.getSharedPreferences(context, "rtc_preference", 0);
    }

    public void remove(String str) {
        if (str == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static RtcPreferences instance(Context context) {
        try {
            if (sInstance == null) {
                synchronized (RtcPreferences.class) {
                    if (context != null) {
                        if (sInstance == null) {
                            sInstance = new RtcPreferences(context);
                        }
                    } else {
                        throw new RuntimeException("unable to init RtcPreferences without context");
                    }
                }
            }
            return sInstance;
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.dat.RtcPreferences", "instance", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            return null;
        }
    }

    public int getInt(String str, int i) {
        return this.mSharedPreferences.getInt(str, i);
    }

    public void putInt(String str, int i) {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public void putString(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public String getString(String str, String str2) throws UnsupportedEncodingException {
        String string = this.mSharedPreferences.getString(str, str2);
        try {
            string.getBytes("utf-8");
            return string;
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.dat.RtcPreferences", "gstr", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            LogUtil.e("RtcPreferences", "Unable to get bytes use utf-8", e);
            return "";
        }
    }
}
