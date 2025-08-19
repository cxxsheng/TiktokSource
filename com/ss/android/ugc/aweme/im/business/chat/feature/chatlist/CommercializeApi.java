package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist;

import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedFile;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes6.dex */
public final class CommercializeApi {
    public static final RealApi LIZ;

    /* loaded from: classes5.dex */
    public interface RealApi {
        @Multipart
        @POST("/aweme/v1/saiyan/im/illegal/image/upload/")
        Observable<BaseResponse> imIllegalImageUpload(@Query("sec_to_uid") String str, @Part("image") TypedFile typedFile);
    }

    static {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        LIZ = (RealApi) platformAbility.getNetwork().LJFF(RealApi.class, platformAbility.getLegacy().LIZIZ());
    }
}
