package com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner;

import X.C393520FOh;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.POST;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes54.dex */
public interface ITransferOwnerApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ITransferOwnerApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(211));
    }

    @FormUrlEncoded
    @POST("im/group_v2/transfer_owner")
    Object transferOwner(@Field("conversation_short_id") String str, @Field("to_user_id") String str2, Continuation<? super C393520FOh> continuation);
}
