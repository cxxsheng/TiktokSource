package com.ss.android.download.api;

import android.content.Context;

/* loaded from: classes35.dex */
public interface ITTDownloadIntercept {
    public static final Companion Companion = Companion.$$INSTANCE;

    public interface Chain {
        Chain addIntercept(ITTDownloadIntercept iTTDownloadIntercept);

        Context getAppContext();

        ChainInfo getInfo();

        void proceed(int i);

        void proceed(String str);
    }

    public static abstract class ChainInfo {
    }

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void doProcess(Chain chain, int i);

    String getTag();
}
