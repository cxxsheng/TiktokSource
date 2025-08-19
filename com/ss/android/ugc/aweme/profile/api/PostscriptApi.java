package com.ss.android.ugc.aweme.profile.api;

import X.C19449810wP;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes33.dex */
public final class PostscriptApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/send/follow/verify/")
        Task<SendFollowVerify> sendFollowVerify(@Field("to_user_id") String str, @Field("msg_text") String str2);
    }

    public static final class SendFollowVerify extends BaseResponse implements Serializable {
        public static final C19449810wP Companion = new Object() { // from class: X.10wP
        };

        @SerializedName("raw_check_code")
        public final int rawCheckCode;

        public final SendFollowVerify copy(int i) {
            return new SendFollowVerify(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SendFollowVerify) {
                return CheckNpe.checkEqual(((SendFollowVerify) obj).getObjects(), getObjects());
            }
            return false;
        }

        public final Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.rawCheckCode)};
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public String toString() {
            return CheckNpe.toStringFormat("PostscriptApi$SendFollowVerify:%s", getObjects());
        }

        public final int getRawCheckCode() {
            return this.rawCheckCode;
        }

        public SendFollowVerify() {
            this(0);
        }

        public final boolean imSendSuccess() {
            int i = this.status_code;
            if (i == 0 || i == 1) {
                return true;
            }
            return false;
        }

        public final boolean isSuccess() {
            if (this.status_code != 3) {
                return true;
            }
            return false;
        }

        public SendFollowVerify(int i) {
            this.rawCheckCode = i;
        }
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }

    public static Task LIZ(String toUserId, String msgText) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(msgText, "msgText");
        return LIZ.sendFollowVerify(toUserId, msgText);
    }
}
