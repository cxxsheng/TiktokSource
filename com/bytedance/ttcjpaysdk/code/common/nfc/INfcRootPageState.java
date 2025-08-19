package com.bytedance.ttcjpaysdk.code.common.nfc;

/* loaded from: classes50.dex */
public interface INfcRootPageState {

    public interface AppBackgroundListener {
        void onAppBackground();

        void onAppForeground();
    }

    public interface LifecycleListener {
        void onCreate();

        void onDestroy();

        void onPause();

        void onResume();

        void onStart();

        void onStop();
    }

    public interface NfcRootPageStateListener extends LifecycleListener, AppBackgroundListener {

        public static final class DefaultImpls {
            public static void onAppBackground(NfcRootPageStateListener nfcRootPageStateListener) {
            }

            public static void onAppForeground(NfcRootPageStateListener nfcRootPageStateListener) {
            }

            public static void onCreate(NfcRootPageStateListener nfcRootPageStateListener) {
            }

            public static void onDestroy(NfcRootPageStateListener nfcRootPageStateListener) {
            }

            public static void onPause(NfcRootPageStateListener nfcRootPageStateListener) {
            }

            public static void onStart(NfcRootPageStateListener nfcRootPageStateListener) {
            }

            public static void onStop(NfcRootPageStateListener nfcRootPageStateListener) {
            }
        }
    }

    boolean isVisibleAgain();

    void registerPageStateListener(NfcRootPageStateListener nfcRootPageStateListener);

    void unRegisterPageStateListener(NfcRootPageStateListener nfcRootPageStateListener);
}
