package com.bytedance.android.livesdkapi.model;

/* loaded from: classes34.dex */
public interface ListenLiveEventHandler {
    void handleListenLiveSwitch(ListenLiveStatus listenLiveStatus);

    void logDuration(String str);

    public static final class DefaultImpls {
        public static /* synthetic */ void logDuration$default(ListenLiveEventHandler listenLiveEventHandler, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "";
                }
                listenLiveEventHandler.logDuration(str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logDuration");
        }
    }
}
