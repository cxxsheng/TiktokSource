package com.bytedance.bdp.serviceapi.hostimpl.aweme;

/* loaded from: classes30.dex */
public interface FollowAwemeCallback {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void onFailure(int i, String str);

    void onFollowAwemeResult(Boolean bool);
}
