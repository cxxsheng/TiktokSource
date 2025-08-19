package com.ss.android.ugc.aweme.trade.goods.container.view.lynx;

/* loaded from: classes38.dex */
public interface LynxLoader {
    void cancel();

    public static final class LoadTimeoutException extends Throwable {
        public LoadTimeoutException() {
            super("timeoutForLoad");
        }
    }
}
