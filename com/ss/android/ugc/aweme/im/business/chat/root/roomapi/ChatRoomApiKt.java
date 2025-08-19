package com.ss.android.ugc.aweme.im.business.chat.root.roomapi;

import X.C2121808Cv;
import X.C408230Fso;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.CardEntryResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface ChatRoomApiKt {
    public static final Companion LIZ = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiKt$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = ChatRoomApiKt.LIZ;
        }

        public static ChatRoomApiKt getApi() {
            ChatRoomApiKt.LIZ.getClass();
            return Companion.LIZ();
        }
    }

    @POST("/aweme/v1/im/service/enter_chat/")
    Object enterChat(@Header("im-request-tag") String str, @Body C408230Fso c408230Fso, Continuation<? super EnterChatResponse> continuation);

    @GET("im/group/get_fans_group_card/")
    ListenableFuture<CardEntryResponse> getCardItemStatus(@Query("from") int i, @Query("to_sec_uid") String str, @Query("is_new_style") boolean z);

    @FormUrlEncoded
    @POST("/aweme/v2/video/safety/check/")
    Object requestVideoSafetyCheck(@Field("item_ids") String str, @Field("refer_string") String str2, Continuation<? super C2121808Cv> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ChatRoomApiKt> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(411));

        public static ChatRoomApiKt LIZ() {
            return LIZIZ.getValue();
        }
    }
}
