package com.ss.android.ugc.aweme.profile.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;

/* loaded from: classes54.dex */
public final class ProfileEditPromptApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET("/aweme/v3/user/profile/prompt/")
        Observable<ProfileEditPromptResponse> fetchPrompt();
    }

    /* loaded from: classes46.dex */
    public static final class FreqCheckResult implements Serializable {

        @SerializedName("has_prompt")
        public final boolean hasPrompt;

        @SerializedName("has_toast")
        public final boolean hasToast;

        @SerializedName("prompt")
        public final String prompt = "";

        @SerializedName("toast")
        public final String toast = "";

        @SerializedName("code")
        public final int code = 1;

        public final int getCode() {
            return this.code;
        }

        public final boolean getHasPrompt() {
            return this.hasPrompt;
        }

        public final boolean getHasToast() {
            return this.hasToast;
        }

        public final String getPrompt() {
            return this.prompt;
        }

        public final String getToast() {
            return this.toast;
        }
    }

    public static final class ProfileEditPromptResponse extends BaseResponse implements Serializable {

        @SerializedName("protected_nickname")
        public final ProtectedNickname protectedNickname;

        @SerializedName("update_user_avatar")
        public final FreqCheckResult updateUserAvatar;

        @SerializedName("update_user_cover")
        public final FreqCheckResult updateUserCover;

        @SerializedName("update_user_unique_id")
        public final FreqCheckResult updateUserId;

        @SerializedName("update_user_nickname")
        public final FreqCheckResult updateUserNickName;

        @SerializedName("update_user_protected_nickname")
        public final FreqCheckResult updateUserProtectedNickname;

        @SerializedName("update_user_signature")
        public final FreqCheckResult updateUserSignature;

        @SerializedName("user_new")
        public final boolean userNew;

        public final ProtectedNickname getProtectedNickname() {
            return this.protectedNickname;
        }

        public final FreqCheckResult getUpdateUserAvatar() {
            return this.updateUserAvatar;
        }

        public final FreqCheckResult getUpdateUserCover() {
            return this.updateUserCover;
        }

        public final FreqCheckResult getUpdateUserId() {
            return this.updateUserId;
        }

        public final FreqCheckResult getUpdateUserNickName() {
            return this.updateUserNickName;
        }

        public final FreqCheckResult getUpdateUserProtectedNickname() {
            return this.updateUserProtectedNickname;
        }

        public final FreqCheckResult getUpdateUserSignature() {
            return this.updateUserSignature;
        }

        public final boolean getUserNew() {
            return this.userNew;
        }
    }

    /* loaded from: classes44.dex */
    public static final class ProtectedNickname implements Serializable {

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public final String content;

        @SerializedName(MiPushMessage.KEY_DESC)
        public final String desc;

        @SerializedName("has_right")
        public final Boolean hasRight;

        @SerializedName("review_status")
        public final Integer reviewStatus;

        public final ProtectedNickname copy(Boolean bool, String str, String str2, Integer num) {
            return new ProtectedNickname(bool, str, str2, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProtectedNickname)) {
                return false;
            }
            ProtectedNickname protectedNickname = (ProtectedNickname) obj;
            return Intrinsics.areEqual(this.hasRight, protectedNickname.hasRight) && Intrinsics.areEqual(this.desc, protectedNickname.desc) && Intrinsics.areEqual(this.content, protectedNickname.content) && Intrinsics.areEqual(this.reviewStatus, protectedNickname.reviewStatus);
        }

        public int hashCode() {
            Boolean bool = this.hasRight;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            String str = this.desc;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.content;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.reviewStatus;
            return iHashCode3 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProtectedNickname(hasRight=");
            sb.append(this.hasRight);
            sb.append(", desc=");
            sb.append(this.desc);
            sb.append(", content=");
            sb.append(this.content);
            sb.append(", reviewStatus=");
            sb.append(this.reviewStatus);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final Boolean getHasRight() {
            return this.hasRight;
        }

        public final Integer getReviewStatus() {
            return this.reviewStatus;
        }

        public ProtectedNickname() {
            this(Boolean.FALSE, null, null, null);
        }

        public ProtectedNickname(Boolean bool, String str, String str2, Integer num) {
            this.hasRight = bool;
            this.desc = str;
            this.content = str2;
            this.reviewStatus = num;
        }
    }

    @JvmStatic
    public static final Observable<ProfileEditPromptResponse> LIZ() {
        return LIZ.fetchPrompt();
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }
}
