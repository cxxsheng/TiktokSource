package com.ss.android.ugc.aweme.im.group.impl.business.album.api;

import X.C0LTB;
import X.C0LV4;
import X.C548020LUn;
import X.C556880Llz;
import X.C556910Lm2;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public interface ISharedAlbumApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ISharedAlbumApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(271));
    }

    @POST("im/friend_album/media/add")
    Object addMedia(@Body C556910Lm2 c556910Lm2, Continuation<? super C548020LUn> continuation);

    @POST("im/friend_album/media/delete")
    Object deleteMedia(@Body C556880Llz c556880Llz, Continuation<? super C0LV4> continuation);

    @GET("im/friend_album/media/get")
    Object getMediaList(@Query("conv_short_id") Long l, @Query("album_id") long j, @Query("media_ids") String str, @Query("cursor") long j2, @Query("limit") int i, Continuation<? super C0LTB> continuation);
}
