package com.bytedance.caijing.sdk.infra.base.api.container;

/* loaded from: classes26.dex */
public interface ICJPreRenderCallback {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    public static final class DefaultImpls {
    }

    void onFailed(int i, String str);

    void onSuccess(String str);
}
