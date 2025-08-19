package com.bytedance.caijing.sdk.infra.base.api.env;

import android.content.Context;

/* loaded from: classes35.dex */
public interface IDidCheckControl {

    public static final class DefaultImpls {
    }

    public interface DidCheckCallback {
        void onFetchResult(int i);
    }

    void fetchDid(Context context, DidCheckCallback didCheckCallback);

    boolean hasDid();
}
