package com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation;

import X.C414910G8o;
import X.C414920G8p;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public interface CooperationItemRepo {
    public static final C414910G8o LIZ = C414910G8o.LIZ;

    @GET("/web/api/creator/monetize/official/cooperation/setup/entry_info")
    Object getCooperationItemInfo(Continuation<? super C414920G8p> continuation);
}
