package com.bytedance.minigame.merge.cpapi.impl.handler.share;

/* loaded from: classes30.dex */
public interface MessageSendCallback {
    public static final Companion Companion = Companion.$$INSTANCE;

    void onResult(int i, String str, int i2);

    public static final class Companion {
        public static final int RESULT_SEND_CANCEL = 0;
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int RESULT_SEND_FAIL = 1;
        public static final int RESULT_SEND_INVALID = 2;
        public static final int RESILT_SEND_SUCCEED = 3;

        public final int getRESILT_SEND_SUCCEED() {
            return RESILT_SEND_SUCCEED;
        }

        public final int getRESULT_SEND_CANCEL() {
            return RESULT_SEND_CANCEL;
        }

        public final int getRESULT_SEND_FAIL() {
            return RESULT_SEND_FAIL;
        }

        public final int getRESULT_SEND_INVALID() {
            return RESULT_SEND_INVALID;
        }
    }
}
