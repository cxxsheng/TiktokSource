package com.bytedance.sdk.openadsdk.playable;

/* loaded from: classes40.dex */
public class PlayableLog {
    public static Listener sAdapter;

    public interface Listener {
        void onDebug(String str, String str2);

        void onError(String str, String str2, Throwable th);
    }

    public static boolean canShowLog() {
        if (sAdapter != null) {
            return true;
        }
        return false;
    }

    public static void setListener(Listener listener) {
        sAdapter = listener;
    }

    public static void d(String str, String str2) {
        Listener listener = sAdapter;
        if (listener == null) {
            return;
        }
        listener.onDebug(str, str2);
    }

    public static void e(String str, String str2) {
        Listener listener = sAdapter;
        if (listener == null) {
            return;
        }
        listener.onError(str, str2, new Throwable());
    }

    public static void e(String str, String str2, Throwable th) {
        if (sAdapter == null) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        sAdapter.onError(str, str2, th);
    }
}
