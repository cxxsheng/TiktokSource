package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.api;

import X.C393510FOg;
import X.C393520FOh;
import X.C393530FOi;
import X.C393540FOj;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes54.dex */
public interface ITickleApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ITickleApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(193));
    }

    @POST("im/chatai/pet/tickle/")
    Object sendPetTickle(@Body C393540FOj c393540FOj, Continuation<? super C393520FOh> continuation);

    @POST("im/group_v2/tickle/send")
    Object sendTickle(@Body C393510FOg c393510FOg, Continuation<? super C393530FOi> continuation);
}
