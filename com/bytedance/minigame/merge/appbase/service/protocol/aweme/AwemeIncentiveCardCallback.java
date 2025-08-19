package com.bytedance.minigame.merge.appbase.service.protocol.aweme;

/* loaded from: classes4.dex */
public interface AwemeIncentiveCardCallback {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void onFailure(int i, String str);

    void onSuccess();
}
