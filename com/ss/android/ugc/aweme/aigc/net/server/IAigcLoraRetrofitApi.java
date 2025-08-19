package com.ss.android.ugc.aweme.aigc.net.server;

import X.C01QH;
import X.C0GI9;
import X.C0GPC;
import X.C474801mJ;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface IAigcLoraRetrofitApi {
    @POST("/aweme/v1/ai/portrait/create/model/")
    Object createAiProfileModel(@Body C0GI9 c0gi9, Continuation<? super AiProfileTaskResponse> continuation);

    @POST("/aweme/v1/ai/delete/")
    Object deleteAITask(@Body AITaskDeleteRequest aITaskDeleteRequest, Continuation<? super AITaskDeleteResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/ai/portrait/delete/model/list/")
    Object deleteAiPortraitModelList(@Field("model_id_list") String str, Continuation<? super C474801mJ> continuation);

    @GET("/aweme/v1/ai/portrait/record/list/")
    Object getAIPortraitRecordList(@Query("user_id") long j, @Query("model_id_list") String str, @Query("task_status_list") String str2, @Query("cursor") Long l, @Query("count") Long l2, @Query("record_type_list") String str3, Continuation<? super C0GPC> continuation);

    @GET("/aweme/v1/aigc_recommend/keyword/")
    Object getAiLoraRecommendKeywords(Continuation<? super AiLoraRecommendKeywordResponse> continuation);

    @GET("/aweme/v1/ai/portrait/profile/model/list/")
    Object getAiPortraitModelList(Continuation<? super AiPortraitModelListResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/ai/portrait/update/model/info/")
    Object updateAiPortraitModelInfo(@Field("update_type") int i, @Field("model_id") String str, Continuation<? super C01QH> continuation);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AiRecordTypeEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AiRecordTypeEnum[] $VALUES;
        public static final AiRecordTypeEnum RecordTypeAiEffect;
        public static final AiRecordTypeEnum RecordTypeAiPortrait;
        public final int value;

        public static EnumEntries<AiRecordTypeEnum> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static AiRecordTypeEnum[] values() {
            return (AiRecordTypeEnum[]) $VALUES.clone();
        }

        static {
            AiRecordTypeEnum aiRecordTypeEnum = new AiRecordTypeEnum("RecordTypeAiPortrait", 0, 1);
            RecordTypeAiPortrait = aiRecordTypeEnum;
            AiRecordTypeEnum aiRecordTypeEnum2 = new AiRecordTypeEnum("RecordTypeAiEffect", 1, 2);
            RecordTypeAiEffect = aiRecordTypeEnum2;
            AiRecordTypeEnum[] aiRecordTypeEnumArr = {aiRecordTypeEnum, aiRecordTypeEnum2};
            $VALUES = aiRecordTypeEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(aiRecordTypeEnumArr);
        }

        public static AiRecordTypeEnum valueOf(String str) {
            return (AiRecordTypeEnum) Enum.valueOf(AiRecordTypeEnum.class, str);
        }

        public AiRecordTypeEnum(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
