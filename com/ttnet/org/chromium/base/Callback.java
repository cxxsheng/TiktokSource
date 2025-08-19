package com.ttnet.org.chromium.base;

/* loaded from: classes3.dex */
public interface Callback<T> {
    Runnable bind(T t2);

    void onResult(T t2);

    public static abstract class Helper {
        public static void runRunnable(Runnable runnable) {
            runnable.run();
        }

        public static void onObjectResultFromNative(Callback callback, Object obj) {
            callback.onResult(obj);
        }

        public static void onBooleanResultFromNative(Callback callback, boolean z) {
            callback.onResult(Boolean.valueOf(z));
        }

        public static void onIntResultFromNative(Callback callback, int i) {
            callback.onResult(Integer.valueOf(i));
        }

        public static void onLongResultFromNative(Callback callback, long j) {
            callback.onResult(Long.valueOf(j));
        }

        public static void onTimeResultFromNative(Callback callback, long j) {
            callback.onResult(Long.valueOf(j));
        }
    }

    /* renamed from: com.ttnet.org.chromium.base.Callback$-CC, reason: invalid class name */
    public final /* synthetic */ class CC<T> {
        public static Runnable $default$bind(final Callback callback, final Object obj) {
            return new Runnable() { // from class: X.0HUz
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onResult(obj);
                }
            };
        }
    }
}
