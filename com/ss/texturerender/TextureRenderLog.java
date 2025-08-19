package com.ss.texturerender;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class TextureRenderLog {
    public static OnLogListener mLogListener;
    public static ConcurrentHashMap<Integer, OnLogListenerExt> mLogListenerExts = new ConcurrentHashMap<>();

    public interface OnLogListener {
        int log(String str, String str2);
    }

    public interface OnLogListenerExt {
        void d(String str, String str2);

        void e(String str, String str2);

        void i(String str, String str2);

        void k(String str, String str2);

        void t(String str, String str2);

        void w(String str, String str2);
    }

    public static synchronized void log(int i, int i2, String str, String str2) {
        com_ss_texturerender_TextureRenderLog_com_ss_android_ugc_aweme_simradar_lancet_TextureRenderLancet_log(i, i2, str, str2);
    }

    public static synchronized void setOnLogListener(OnLogListener onLogListener) {
        mLogListener = onLogListener;
    }

    public static String getLogTag(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TR_");
        sb.append(obj.getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(obj.hashCode()));
        return StringBuilderCache.release(sb);
    }

    public static synchronized void setOnLogListenerExt(int i, OnLogListenerExt onLogListenerExt) {
        ConcurrentHashMap<Integer, OnLogListenerExt> concurrentHashMap = mLogListenerExts;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(Integer.valueOf(i), onLogListenerExt);
        }
    }

    public static void d(int i, String str, String str2) {
        log(1, i, str, str2);
    }

    public static void e(int i, String str, String str2) {
        log(6, i, str, str2);
    }

    public static void i(int i, String str, String str2) {
        log(2, i, str, str2);
    }

    public static void k(int i, String str, String str2) {
        log(4, i, str, str2);
    }

    public static void t(int i, String str, String str2) {
        log(3, i, str, str2);
    }

    public static void w(int i, String str, String str2) {
        log(5, i, str, str2);
    }

    public static void com_ss_texturerender_TextureRenderLog_com_ss_android_ugc_aweme_simradar_lancet_TextureRenderLancet_log(int i, int i2, String str, String str2) {
        if (PlayerSettingCenter.getTextureRenderLogMinLevel().intValue() <= i) {
            com_ss_texturerender_TextureRenderLog__log$___twin___(i, i2, str, str2);
        }
    }

    public static void notifyListener(int i, OnLogListenerExt onLogListenerExt, String str, String str2) {
        switch (i) {
            case 1:
                onLogListenerExt.d(str, str2);
                break;
            case 2:
                onLogListenerExt.i(str, str2);
                break;
            case 3:
                onLogListenerExt.t(str, str2);
                break;
            case 4:
                onLogListenerExt.k(str, str2);
                break;
            case 5:
                onLogListenerExt.w(str, str2);
                break;
            case 6:
                onLogListenerExt.e(str, str2);
                break;
        }
    }

    public static synchronized void com_ss_texturerender_TextureRenderLog__log$___twin___(int i, int i2, String str, String str2) {
        ConcurrentHashMap<Integer, OnLogListenerExt> concurrentHashMap = mLogListenerExts;
        if (concurrentHashMap != null) {
            if (i2 == -1) {
                Iterator<OnLogListenerExt> it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    notifyListener(i, it.next(), str, str2);
                }
            } else {
                OnLogListenerExt onLogListenerExt = concurrentHashMap.get(Integer.valueOf(i2));
                if (onLogListenerExt != null) {
                    notifyListener(i, onLogListenerExt, str, str2);
                }
                OnLogListenerExt onLogListenerExt2 = mLogListenerExts.get(-1);
                if (onLogListenerExt2 != null) {
                    notifyListener(i, onLogListenerExt2, str, str2);
                }
            }
        }
        OnLogListener onLogListener = mLogListener;
        if (onLogListener != null) {
            onLogListener.log(str, str2);
        }
    }
}
