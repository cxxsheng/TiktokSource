package com.bytedance.android.livesdk.urge;

import X.C647410PKu;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface UrgeApi {
    public static final /* synthetic */ int LIZ = 0;

    @FormUrlEncoded
    @POST("/webcast/gift/send/")
    Observable<C941030aUE<C647410PKu>> sendGift(@Field("to_user_id") String str, @Field("sec_to_user_id") String str2, @Field("gift_id") long j, @Field("count") long j2, @Field("send_scene") int i);

    /* renamed from: com.bytedance.android.livesdk.urge.UrgeApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Observable sendGift$default(UrgeApi urgeApi, String str, String str2, long j, long j2, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 16) != 0) {
                    i = 256;
                }
                return urgeApi.sendGift(str, str2, j, j2, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendGift");
        }
    }
}
