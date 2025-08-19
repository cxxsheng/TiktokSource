package com.ss.android.ugc.aweme.im.sdk.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class ShareStateResponse extends BaseResponse {

    @SerializedName("share_user")
    public ShareUserStruct[] mShareUserStructs;

    public static class ShareUserStruct implements Serializable {

        @SerializedName("sec_user_id")
        public String mSecUserId;

        @SerializedName("follow_status")
        public int mFollowStatus = -1;

        @SerializedName("share_status")
        public int mShareStatus = 2;

        public int getFollowStatus() {
            return this.mFollowStatus;
        }

        public String getSecUserId() {
            return this.mSecUserId;
        }

        public int getShareStatus() {
            return this.mShareStatus;
        }

        public String toUidString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShareUserStruct{sec_user_id=");
            sb.append(this.mSecUserId);
            sb.append(", follow_status=");
            sb.append(this.mFollowStatus);
            sb.append(", share_status=");
            sb.append(this.mShareStatus);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }
}
