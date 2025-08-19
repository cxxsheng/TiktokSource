package com.ss.android.ugc.aweme.im.business.chat.feature.petai;

import X.C1745890vQO;
import X.C529390Kik;
import X.C529430Kio;
import X.C529650KjA;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.AggrInfoResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.DeleteTopicResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.GenMemoryResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SignArchiveResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncRequestResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIPetSyncMemoryRequest;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* loaded from: classes5.dex */
public interface PetAIApi {
    public static final C1745890vQO LIZ = C1745890vQO.LIZ;

    @POST("/aweme/v1/im/chatai/pet/aggr_info/")
    Object aggrInfo(@Body C529390Kik c529390Kik, Continuation<? super AggrInfoResponse> continuation);

    @POST("/aweme/v1/im/chatai/pet/aggr_info/")
    Object aggrInfo2(@Body JsonObject jsonObject, Continuation<? super String> continuation);

    @POST("/aweme/v1/im/chatai/pet/delete_memory/")
    Object deleteTopic(@Body C529650KjA c529650KjA, Continuation<? super DeleteTopicResponse> continuation);

    @POST("/aweme/v1/im/chatai/pet/gen_memory/")
    Object genMemory(@Body C529430Kio c529430Kio, Continuation<? super GenMemoryResponse> continuation);

    @POST("/aweme/v1/im/chatai/pet/sync_memory/")
    Object sendSyncRequest(@Header("Content-Type") String str, @Body ChatAIPetSyncMemoryRequest chatAIPetSyncMemoryRequest, Continuation<? super SyncRequestResponse> continuation);

    @POST("/aweme/v1/im/chatai/pet/sign_archive/")
    Object signArchive(@Body JsonObject jsonObject, Continuation<? super SignArchiveResponse> continuation);
}
