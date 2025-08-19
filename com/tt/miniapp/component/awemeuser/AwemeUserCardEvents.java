package com.tt.miniapp.component.awemeuser;

import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.tt.miniapp.component.Event;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class AwemeUserCardEvents {
    public static final AwemeUserCardEvents INSTANCE = new AwemeUserCardEvents();

    public static final class OnClickFollow extends Event {
        public final boolean isFollowed;

        public final boolean isFollowed() {
            return this.isFollowed;
        }

        public OnClickFollow(boolean z) {
            super("onPreviewJumpIntoAwemePage");
            this.isFollowed = z;
        }
    }

    public static final class OnErrorEvent extends Event {
        public final String errMsg;
        public final int errNo;
        public final String errorType;

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final int getErrNo() {
            return this.errNo;
        }

        public final String getErrorType() {
            return this.errorType;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            JsonUtils.Companion companion = JsonUtils.Companion;
            companion.safePutObj(jsonObject, "errorCode", Integer.valueOf(this.errNo));
            companion.safePutObj(jsonObject, "errorMsg", this.errMsg);
            companion.safePutObj(jsonObject, "errorType", this.errorType);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnErrorEvent(int i, String errMsg, String errorType) {
            super("onFollowAwemeError");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.errNo = i;
            this.errMsg = errMsg;
            this.errorType = errorType;
        }
    }

    public static final class OnClickAvatar extends Event {
        public OnClickAvatar() {
            super("onClickAvatar");
        }
    }

    public static final class OnClickNickname extends Event {
        public OnClickNickname() {
            super("onClickNickname");
        }
    }

    public static final class OnClose extends Event {
        public OnClose() {
            super("on_close");
        }
    }

    public static final class OnFollowedWhenRefresh extends Event {
        public OnFollowedWhenRefresh() {
            super("onFollowedWhenRefresh");
        }
    }

    public static final class OnUserDataReady extends Event {
        public OnUserDataReady() {
            super("onUserDataReady");
        }
    }
}
