package com.ss.android.ugc.aweme.profile.api;

import X.C19384910lw;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.profile.model.User;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* loaded from: classes33.dex */
public interface GetUserWithScene {
    public static final C19384910lw LIZ = C19384910lw.LIZ;

    @GET
    ListenableFuture<User> queryUserWithScene(@Url String str);
}
