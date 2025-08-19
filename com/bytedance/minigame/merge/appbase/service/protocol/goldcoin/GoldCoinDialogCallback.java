package com.bytedance.minigame.merge.appbase.service.protocol.goldcoin;

/* loaded from: classes4.dex */
public interface GoldCoinDialogCallback {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void onComplete();

    void onError(int i);
}
