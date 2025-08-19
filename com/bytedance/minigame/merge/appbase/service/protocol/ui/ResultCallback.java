package com.bytedance.minigame.merge.appbase.service.protocol.ui;

/* loaded from: classes4.dex */
public interface ResultCallback {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void onFailed(int i, String str);

    void onSucceed();
}
