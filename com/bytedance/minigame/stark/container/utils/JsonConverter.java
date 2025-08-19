package com.bytedance.minigame.stark.container.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes.dex */
public class JsonConverter {
    public static final Gson GSON = new Gson();

    public static <T> T fromJson(String str, Class<T> cls) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return (T) GSON.fromJson(str, (Class) cls);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.ut.JsonConverter", "fj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
